package fr.summumnetwork.skyblockmod.client.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Sets;
import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.AreaAvailableGui;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.AreaEditGui;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;

import java.util.Set;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaManager {

    private final GameplayManager gameplayManager;
    private final Set<Area> areas;

    private Area currentArea;
    private Area editingArea;

    public AreaManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.areas = Sets.newHashSet();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[AreaManager] Initializing AreaManager !");
    }

    public void registerArea(Area area) {
        if (!isAreaRegistered(area.getId())) {
            SkyblockMod.LOGGER.info("[AreaManager] REGISTERING NEW AREA " + new Gson().toJson(area));
            this.areas.add(area);
            return;
        }
        SkyblockMod.LOGGER.info("[AreaManager] UPDATING AREA " + new Gson().toJson(area));
        this.updateArea(area);
    }

    private void updateArea(Area area) {
        this.areas.stream().filter(area1 ->  area1.getId() == area.getId()).findFirst().ifPresent(this.areas::remove);
        this.areas.add(area);
    }

    public void showAvailableMenu() {
        this.gameplayManager.getMinecraft().setScreen(new AreaAvailableGui(this));
    }

    public void showEditMenu(Area area) {
        this.gameplayManager.getMinecraft().setScreen(new AreaEditGui(this, area));
    }

    private boolean isAreaRegistered(int areaId) {
        return this.areas.stream().anyMatch(area -> area.getId() == areaId);
    }

    public Set<Area> getAreas() {
        return areas;
    }

    public GameplayManager getGameplayManager() {
        return gameplayManager;
    }

    public void setEditingArea(Area editingArea) {
        this.editingArea = editingArea;
    }
}
