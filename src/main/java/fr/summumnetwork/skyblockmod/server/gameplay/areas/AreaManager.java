package fr.summumnetwork.skyblockmod.server.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.objects.Area;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class AreaManager {

    private final GameplayManager gameplayManager;
    private final AreaRepository repository;
    private final Set<Area> areas;
    private final Map<ServerPlayerEntity, Area> currentPlayerArea;

    public AreaManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new AreaRepository();
        this.areas = Sets.newHashSet();
        this.currentPlayerArea = Maps.newConcurrentMap();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[AreaManager] Initializing AreaManager !");

        this.areas.add(this.repository.getDefaultArea());
        this.areas.addAll(this.repository.loadAll());
    }

    public void createArea(String name, Vector3d aPosition, Vector3d bPosition, int priority, ResourceLocation dimension) {
        final Area testArea = new Area(this.areas.size() + 1, name, priority,
                100L, false,
                null, false,
                null, dimension,
                new Vector3d(Math.round(aPosition.x()), Math.round(aPosition.y()), Math.round(aPosition.z())),
                new Vector3d(Math.round(bPosition.x()), Math.round(bPosition.y()), Math.round(bPosition.z())));
        this.repository.save(testArea);
        this.areas.add(testArea);
        SkyblockMod.LOGGER.info("[AreaManager] Successfully created " + name + String.format("(id: %s)", testArea.getId()));
    }

    public void printLog() {
        Gson gson = new Gson();

        SkyblockMod.LOGGER.info(gson.toJson(this.getDefaultArea()));

        for (Area area : this.areas) {
            SkyblockMod.LOGGER.info(gson.toJson(area));
        }
    }

    public void checkPlayerArea(ServerPlayerEntity player) {
        final Optional<Area> playerArea = Optional.ofNullable(this.currentPlayerArea.get(player));
        final Vector3d playerPosition = player.position();
        Area highestPriorityArea = null;

        /* Verify current player area*/
        if (playerArea.isPresent()) {
            final Area area = playerArea.get();
            if (this.isInAreaBounds(playerPosition, area) && area.getDimension().equals(player.getLevel().dimension().location())) highestPriorityArea = area;
        }

        for (Area area : this.areas) {
            if (!this.isInAreaBounds(playerPosition, area) || !area.getDimension().equals(player.getLevel().dimension().location())) continue;

            if (highestPriorityArea == null || area.getPriority() < highestPriorityArea.getPriority()) {
                highestPriorityArea = area;
            }
        }

        if (highestPriorityArea != null) {
            this.changePlayerArea(player, highestPriorityArea);
            return;
        }

        this.changePlayerArea(player, this.getDefaultArea());
    }

    private void changePlayerArea(ServerPlayerEntity player, Area area) {
        if (this.currentPlayerArea.containsKey(player) && this.currentPlayerArea.get(player) != null) {
            final Area currentArea = this.currentPlayerArea.get(player);
            if (currentArea.equals(area)) return;

            this.currentPlayerArea.replace(player, area);
            SkyblockMod.LOGGER.info("Changed area to " + area.getName());
            return;
        }
        this.currentPlayerArea.put(player, area);
        SkyblockMod.LOGGER.info("Changed area to " + area.getName());
    }

    private boolean isInAreaBounds(Vector3d vec, Area area) {
        final Vector3d aPosition = area.getaPosition();
        final Vector3d bPosition = area.getbPosition();

        double minX = Math.min(aPosition.x(), bPosition.x);
        double minY = Math.min(aPosition.y(), bPosition.y);
        double minZ = Math.min(aPosition.z(), bPosition.z);

        double maxX = Math.max(aPosition.x(), bPosition.x());
        double maxY = Math.max(aPosition.y(), bPosition.y());
        double maxZ = Math.max(aPosition.z(), bPosition.z());

        return vec.x() >= minX && vec.x() <= maxX &&
                vec.y() >= minY && vec.y() <= maxY &&
                vec.z() >= minZ && vec.z() <= maxZ;
    }

    private Area getDefaultArea() {
        for (Area area : this.areas) {
            if (area.getId() == 0) return area;
        }
        return null;
    }
}