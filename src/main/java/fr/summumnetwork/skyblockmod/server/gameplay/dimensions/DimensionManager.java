package fr.summumnetwork.skyblockmod.server.gameplay.dimensions;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.RegistryKey;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.registry.Registry;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.util.ITeleporter;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class DimensionManager {

    private final Map<DimensionInfo, RegistryKey<World>> dimRegistry;

    private List<DimensionInfo> dimensionInfos;

    public DimensionManager() {
        this.dimRegistry = Maps.newHashMap();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[DimensionManager] Initializing server dimensions !");
        this.dimensionInfos = SkyblockMod.getServerManager().getConfigManager().getServerConfig().getDimensions();
        this.registerStaticDimensions();
        this.registerDynamicDimensions();
    }

    private void registerStaticDimensions() {
        for (DimensionRegistry value : DimensionRegistry.values()) {
            Optional<DimensionInfo> dimInfo = this.dimensionInfos.stream().filter(dimensionInfo -> dimensionInfo.getName().equals(value.getName())).findFirst();
            if (!dimInfo.isPresent()) throw new RuntimeException("Failed to get DimensionInfo for " + value.getName());

            final DimensionInfo info = dimInfo.get();
            final RegistryKey<World> registryKey = RegistryKey.create(Registry.DIMENSION_REGISTRY, new ResourceLocation(SkyblockMod.MOD_ID, info.getName()));

            SkyblockMod.LOGGER.info("[DimensionManager] Registering " + info.getName() + " dimension");
            this.dimRegistry.put(info, registryKey);
        }
    }

    private void registerDynamicDimensions() {
        this.dimensionInfos.forEach(dimensionInfo -> {
            if (this.dimRegistry.containsKey(dimensionInfo) || dimensionInfo.getName().equals("overworld")) return;

            final RegistryKey<World> registryKey = RegistryKey.create(Registry.DIMENSION_REGISTRY, new ResourceLocation(SkyblockMod.MOD_ID, dimensionInfo.getName()));

            SkyblockMod.LOGGER.info("[DimensionManager] Registering " + dimensionInfo.getName() + " dimension");
            this.dimRegistry.put(dimensionInfo, registryKey);
        });
    }

    public void changeDimension(ServerPlayerEntity player, ServerWorld destinationWorld) {
        final DimensionInfo dimInfo = this.getDimensionInfoByWorld(destinationWorld);

        player.changeDimension(destinationWorld, new ITeleporter() {

            @Override
            public Entity placeEntity(Entity entity, ServerWorld currentWorld, ServerWorld destWorld, float yaw, Function<Boolean, Entity> repositionEntity) {
                entity.setLevel(destinationWorld);
                destinationWorld.addDuringPortalTeleport((ServerPlayerEntity) entity);
                entity.moveTo(dimInfo.getSpawnX(), dimInfo.getSpawnY(), dimInfo.getSpawnZ(), dimInfo.getSpawnYaw(), dimInfo.getSpawnPitch());
                entity.teleportTo(dimInfo.getSpawnX(), dimInfo.getSpawnY(), dimInfo.getSpawnZ());
                return entity;
            }

            @Override
            public boolean playTeleportSound(ServerPlayerEntity player, ServerWorld sourceWorld, ServerWorld destWorld) {
                return false;
            }
        });

        /* Change Player Respawn Point */
        BlockPos pos = new BlockPos(dimInfo.getSpawnX(), dimInfo.getSpawnY(), dimInfo.getSpawnZ());

        player.setRespawnPosition(destinationWorld.dimension(), pos, 0.0f, true, false);
    }

    public ServerWorld getWorldByName(String name) {
        for (Map.Entry<DimensionInfo, RegistryKey<World>> entry : this.dimRegistry.entrySet()) {
            if (!entry.getKey().getName().equals(name)) continue;

            RegistryKey<World> registryKey = entry.getValue();
            return ServerManager.getServer().getLevel(registryKey);
        }
        return null;
    }

    public DimensionInfo getDimensionInfoByWorld(ServerWorld world) {
        if (world.equals(ServerManager.getServer().overworld())) {
            Optional<DimensionInfo> overworldInfo = this.dimensionInfos.stream().filter(dimensionInfo -> dimensionInfo.getName().equals("spawn")).findFirst();
            return overworldInfo.orElse(null);
        }

        for (Map.Entry<DimensionInfo, RegistryKey<World>> entry : this.dimRegistry.entrySet()) {
            if (world.dimension().equals(entry.getValue())) return entry.getKey();
        }
        return null;
    }

    public ServerWorld getWorldByResourceLocation(ResourceLocation location) {
        if (location.getNamespace().equals(SkyblockMod.MOD_ID)) {
            for (Map.Entry<DimensionInfo, RegistryKey<World>> entry : this.dimRegistry.entrySet()) {
                if (!entry.getValue().getRegistryName().equals(location)) continue;
                return ServerManager.getServer().getLevel(entry.getValue());
            }
            return null;
        }

        if (location.getNamespace().equals("minecraft")) {
            for (ServerWorld world : ServerManager.getServer().getAllLevels()) {
                if (location.getPath().equals(world.dimension().location().getPath())) return world;
            }
            return null;
        }

        return null;
    }
}
