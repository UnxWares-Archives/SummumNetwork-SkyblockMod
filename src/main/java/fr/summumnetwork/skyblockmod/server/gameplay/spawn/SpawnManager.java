package fr.summumnetwork.skyblockmod.server.gameplay.spawn;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionManager;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.server.ServerWorld;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class SpawnManager {

    private final GameplayManager gameplayManager;
    private final SpawnRepository repository;

    public SpawnManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new SpawnRepository(gameplayManager);
    }

    public void init(){
        SkyblockMod.LOGGER.info("[SpawnManager] Initializing SpawnManager !");

        this.gameplayManager.getGameSyncManager().addRepository(this.repository);
    }

    public void setSpawn(ServerPlayerEntity player, Spawn spawn){
        if (this.repository.getSpawn().isPresent()){
            spawn.setId(this.repository.getSpawn().get().getId());
            final CompletableFuture<Spawn> updatedSpawnFuture = this.repository.update(spawn);

            updatedSpawnFuture.thenAccept(updatedSpawn -> {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.spawn.updated.success"));
            }).exceptionally(exception -> {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.spawn.updated.failed"));
                return null;
            });
            return;
        }
        final CompletableFuture<Spawn> createdSpawnFuture = this.repository.create(spawn);
        createdSpawnFuture.thenAccept(createdSpawn -> {
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.spawn.created.success"));
        }).exceptionally(exception -> {
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.spawn.created.failed"));
            return null;
        });
    }

    public void teleportAtSpawn(ServerPlayerEntity player){
        final Optional<Spawn> optionalSpawn = this.repository.getSpawn();

        if (!optionalSpawn.isPresent()){
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.spawn.teleport.failed"));
            return;
        }

        final Spawn spawn = optionalSpawn.get();

        if (!player.getServerWorld().getDimensionKey().getLocation().equals(spawn.getDimension())){
            final Optional<ServerWorld> serverWorld = gameplayManager.getDimensionManager().getWorldByResourceLocation(spawn.getDimension());
            if (!serverWorld.isPresent()) return;
            gameplayManager.getDimensionManager().changeDimension(player, serverWorld.get());
        }
        PlayerUtils.teleportTo(player, new BlockPos(spawn.getPosition().x, spawn.getPosition().y, spawn.getPosition().z), new Vector2f(spawn.getRotation().y, spawn.getRotation().x));

        PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.spawn.teleport.success"));
    }

    public Optional<Spawn> getSpawn() {
        return this.repository.getSpawn();
    }
}