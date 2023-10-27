package fr.summumnetwork.skyblockmod.server.gameplay.areas;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaDeletePacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaEnteringPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaRegisterPacket;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.*;
import java.util.concurrent.CompletableFuture;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaManager {

    private final GameplayManager gameplayManager;
    private final AreaRepository repository;
    private final Map<ServerPlayerEntity, Area> currentPlayerArea;

    public AreaManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new AreaRepository(gameplayManager);
        this.currentPlayerArea = Maps.newConcurrentMap();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[AreaManager] Initializing AreaManager !");

        this.gameplayManager.getGameSyncManager().addRepository(this.repository);
    }

    public void registerArea(Area area) {
        if (this.repository.getAreas().stream().noneMatch(a -> a.getId() == area.getId())) {
            SkyblockMod.LOGGER.info("[AreaManager] REGISTERING NEW AREA " + new Gson().toJson(area));
            final CompletableFuture<Area> createdAreaFuture = this.repository.create(area);

            createdAreaFuture.thenAccept(createdArea -> {
                SkyblockMod.LOGGER.info("[AreaManager] Successfully created area with id " + createdArea.getId());
                new S2CAreaRegisterPacket(new AreaPacketData(createdArea)).sendToAllClients();
            }).exceptionally(exception -> {
                SkyblockMod.LOGGER.info("[AreaManager] Failed to create area " + area.getName());
                return null;
            });
            return;
        }
        SkyblockMod.LOGGER.info("[AreaManager] UPDATING AREA " + new Gson().toJson(area));
        final CompletableFuture<Area> updatedAreaFuture = this.repository.update(area);

        updatedAreaFuture.thenAccept(updatedArea -> {
            SkyblockMod.LOGGER.info("[AreaManager] Successfully updated area with id " + updatedArea.getId());
            new S2CAreaRegisterPacket(new AreaPacketData(updatedArea)).sendToAllClients();
        }).exceptionally(exception -> {
            SkyblockMod.LOGGER.info("[AreaManager] Failed to update area " + area.getName());
            return null;
        });
    }

    public void createArea(Area area) {
        area.setTime(6000L);
        area.setOverrideTime(false);
        area.setWeather(WeatherType.CLEAR);
        area.setOverrideWeather(false);
        this.registerArea(area);
    }

    public void deleteArea(int id) {
        final Optional<Area> optionalArea = this.repository.getAreaById(id);

        if (!optionalArea.isPresent()) {
            SkyblockMod.LOGGER.warn("[AreaManager] Failed to delete area id " + id);
            return;
        }

        final Area area = optionalArea.get();
        final CompletableFuture<Area> deletedAreaFuture = this.repository.delete(area);

        deletedAreaFuture.thenAccept(deletedArea -> {
            SkyblockMod.LOGGER.info("[AreaManager] Successfully deleted area with id " + deletedArea.getId());
            new S2CAreaDeletePacket(new AreaPacketData(deletedArea)).sendToAllClients();
        }).exceptionally(exception -> {
            SkyblockMod.LOGGER.info("[AreaManager] Failed to delete area with id " + id);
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

        Objects.requireNonNull(player).displayClientMessage(new TranslationTextComponent("area.skyblockmod.entering", area.getName()), true);
        new S2CAreaEnteringPacket(new AreaPacketData(area)).sendToClient(player);
    }

    private Optional<Area> getAreaInRange(Vector3d position, ResourceLocation dimension) {
        return this.repository.getAreas().stream()
                .filter(area -> area.getDimension().equals(dimension))
                .filter(area -> area.isInAreaBounds(position))
                .min(Comparator.comparingInt(Area::getPriority));
    }

    public void printLog() {
        Gson gson = new Gson();

        for (Area area : this.repository.getAreas()) {
            SkyblockMod.LOGGER.info(gson.toJson(area));
        }
    }

    public Optional<Area> getDefaultArea() {
        return this.repository.getAreas().stream().filter(area -> area.getId() == 1).findFirst();
    }

    public Set<Area> getAreas() {
        return this.repository.getAreas();
    }
}