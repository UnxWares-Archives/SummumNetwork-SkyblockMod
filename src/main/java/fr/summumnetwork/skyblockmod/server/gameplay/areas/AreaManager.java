package fr.summumnetwork.skyblockmod.server.gameplay.areas;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.common.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.common.network.impl.server.SAreaDeletePlayPacket;
import fr.summumnetwork.skyblockmod.common.network.impl.server.SAreaEnteringPlayPacket;
import fr.summumnetwork.skyblockmod.common.network.impl.server.SAreaRegisterPlayPacket;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.server.ServerProxy;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaManager {

    private final AreaRepository repository;
    private final Map<ServerPlayerEntity, Area> currentPlayerArea;

    public AreaManager() {
        this.repository = new AreaRepository();
        this.currentPlayerArea = Maps.newConcurrentMap();
    }

    public void init() {
        SkyblockMod.getInstance().getLogger().info("[AreaManager] Initializing AreaManager !");

        ServerManager.getServerSyncManager().addRepository(this.repository);
    }

    public void registerArea(ServerPlayerEntity player, Area area) {
        System.out.println("Checking area with id: " + area.getId());
        if (this.repository.getAreas().stream().noneMatch(a -> Objects.equals(a.getId(), area.getId()))) {
            SkyblockMod.getInstance().getLogger().info("[AreaManager] REGISTERING NEW AREA " + new Gson().toJson(area));
            final CompletableFuture<Area> createdAreaFuture = this.repository.create(area);

            createdAreaFuture.thenAccept(createdArea -> {
                SkyblockMod.getInstance().getLogger().info("[AreaManager] Successfully created area with id " + createdArea.getId());
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.created.success"));

                new SAreaRegisterPlayPacket(new AreaPacketData(createdArea)).sendToAllClients();
            }).exceptionally(exception -> {
                SkyblockMod.getInstance().getLogger().info("[AreaManager] Failed to create area " + area.getName());
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.created.failed"));

                return null;
            });
            return;
        }
        SkyblockMod.getInstance().getLogger().info("[AreaManager] UPDATING AREA " + new Gson().toJson(area));
        final CompletableFuture<Area> updatedAreaFuture = this.repository.update(area);

        updatedAreaFuture.thenAccept(updatedArea -> {
            SkyblockMod.getInstance().getLogger().info("[AreaManager] Successfully updated area with id " + updatedArea.getId());
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.updated.success"));

            new SAreaRegisterPlayPacket(new AreaPacketData(updatedArea)).sendToAllClients();
        }).exceptionally(exception -> {
            SkyblockMod.getInstance().getLogger().info("[AreaManager] Failed to update area " + area.getName());
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.updated.failed"));

            return null;
        });
    }

    public void createArea(ServerPlayerEntity player, Area area) {
        area.setTime(6000L);
        area.setOverrideTime(false);
        area.setWeather(WeatherType.CLEAR);
        area.setOverrideWeather(false);
        area.setFlags(Arrays.stream(AreaFlag.values()).collect(Collectors.toMap(flag -> flag, flag -> false)));
        this.registerArea(player, area);
    }

    public void deleteArea(ServerPlayerEntity player, String id) {
        final Optional<Area> optionalArea = this.repository.getAreaById(id);

        if (!optionalArea.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[AreaManager] Failed to delete area id " + id);
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.deleted.failed"));

            return;
        }

        final Area area = optionalArea.get();
        final CompletableFuture<Area> deletedAreaFuture = this.repository.delete(area);

        deletedAreaFuture.thenAccept(deletedArea -> {
            SkyblockMod.getInstance().getLogger().info("[AreaManager] Successfully deleted area with id " + deletedArea.getId());
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.deleted.success"));

            new SAreaDeletePlayPacket(new AreaPacketData(deletedArea)).sendToAllClients();
        }).exceptionally(exception -> {
            SkyblockMod.getInstance().getLogger().info("[AreaManager] Failed to delete area with id " + id);
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.deleted.failed"));

            return null;
        });
    }

    public void checkPlayerArea(ServerPlayerEntity player) {
        final Optional<Area> optionalArea = this.getAreaInRange(player.position(), player.getLevel().dimension().location());
        final Area area = optionalArea.orElseGet(() -> this.getDefaultArea().orElse(null));

        if (this.currentPlayerArea.get(player) == null) {
            this.changeArea(player, area);
            return;
        }

        if (this.currentPlayerArea.get(player).equals(area)) return;
        this.changeArea(player, area);
    }

    private void changeArea(ServerPlayerEntity player, Area area) {
        if (this.currentPlayerArea.get(player) != null) this.currentPlayerArea.replace(player, area);
        else this.currentPlayerArea.put(player, area);

        new SAreaEnteringPlayPacket(new AreaPacketData(area)).sendToClient(player);
    }

    public Optional<Area> getAreaInRange(Vector3d position, ResourceLocation dimension) {
        return this.repository.getAreas().stream()
                .filter(area -> area.getDimension().equals(dimension))
                .filter(area -> area.isInAreaBounds(position))
                .min(Comparator.comparingInt(Area::getPriority));
    }

    public void printLog() {
        Gson gson = new Gson();

        for (Area area : this.repository.getAreas()) {
            SkyblockMod.getInstance().getLogger().info(gson.toJson(area));
        }
    }

    public void migrateFlags(ServerPlayerEntity player, String id) {
        Optional<Area> optionalArea = this.repository.getAreaById(id);

        if (!optionalArea.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[AreaManager] Failed to debug flag area id " + id);
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.migrateflags.failed"));

            return;
        }

        Area area = optionalArea.get();

        area.setFlags(Arrays.stream(AreaFlag.values()).collect(Collectors.toMap(flag -> flag, flag -> false)));
        new SAreaRegisterPlayPacket(new AreaPacketData(area)).sendToAllClients();

        SkyblockMod.getInstance().getLogger().info("[AreaManager] Successfully migrated flag area with id " + id);
        PlayerUtils.sendChatMessage(player, new TranslationTextComponent("command.skyblockmod.area.migrateflags.success"));
    }

    public Optional<Area> getDefaultArea() {
        final Optional<Area> optionalArea = this.repository.getAreas().stream().filter(Area::isDefault).findFirst();
        if (optionalArea.isPresent()) return optionalArea;

        final Area defaultArea = new Area("Default Area", 100, true,
                6000L, false, WeatherType.CLEAR, false,
                Arrays.stream(AreaFlag.values()).collect(Collectors.toMap(flag -> flag, flag -> false)),
                ServerProxy.getServer().overworld().dimension().location(),
                new Vector3d(0, 0, 0), new Vector3d(0, 0, 0));

        try {
            Area createdDefaultArea = this.repository.create(defaultArea).join();

            SkyblockMod.getInstance().getLogger().info("[AreaManager] Successfully created area default area with id " + createdDefaultArea.getId());
            new SAreaRegisterPlayPacket(new AreaPacketData(createdDefaultArea)).sendToAllClients();

            return Optional.of(createdDefaultArea);
        } catch (Exception exception) {
            SkyblockMod.getInstance().getLogger().warn("[AreaManager] Failed to create area default area !");
            return Optional.empty();
        }
    }

    public Set<Area> getAreas() {
        return this.repository.getAreas();
    }

    public Optional<Area> getPlayerArea(ServerPlayerEntity player) {
        return Optional.ofNullable(this.currentPlayerArea.get(player));
    }
}