package fr.summumnetwork.skyblockmod.client.gameplay.areas;

import com.google.common.collect.Sets;
import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.AreaAvailableGui;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.AreaEditGui;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.common.network.impl.client.CAreaUpdatePlayPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.StringTextComponent;

import java.util.Objects;
import java.util.Set;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaManager {

    private final GameplayManager gameplayManager;
    private final Set<Area> areas;

    private Area currentArea;
    private AreaPacketData editingArea;

    public AreaManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.areas = Sets.newHashSet();
    }

    public void init() {
        SkyblockMod.getInstance().getLogger().info("[AreaManager] Initializing AreaManager !");
    }

    public void registerArea(Area area) {
        if (!isAreaRegistered(area.getId())) {
            SkyblockMod.getInstance().getLogger().info("[AreaManager] REGISTERING NEW AREA " + new Gson().toJson(area));
            this.areas.add(area);
            return;
        }
        SkyblockMod.getInstance().getLogger().info("[AreaManager] UPDATING AREA " + new Gson().toJson(area));
        this.updateArea(area);
    }

    private void updateArea(Area area) {
        this.areas.stream().filter(area1 -> Objects.equals(area1.getId(), area.getId())).findFirst().ifPresent(this.areas::remove);
        this.areas.add(area);
    }

    public void deleteArea(Area area) {
        SkyblockMod.getInstance().getLogger().info("[AreaManager] DELETING AREA " + new Gson().toJson(area));
        this.areas.stream().filter(area1 -> Objects.equals(area1.getId(), area.getId())).findFirst().ifPresent(this.areas::remove);
    }

    public void showAvailableMenu() {
        this.gameplayManager.getMinecraft().setScreen(new AreaAvailableGui(this));
    }

    public void showEditMenu(Area area) {
        this.gameplayManager.getMinecraft().setScreen(new AreaEditGui(this, area));
    }

    public void applyEditedAreaChanges() {
        new CAreaUpdatePlayPacket(this.editingArea).sendToServer();
        this.editingArea = null;

        Minecraft.getInstance().setScreen(null);
    }

    public void enterArea(Area area) {
        this.setCurrentArea(area);

        Minecraft.getInstance().gui.getChat().addMessage(new StringTextComponent("[ClientMessage] You entered area " + area.getName()));
    }

    public void onLoggedOut() {
        this.areas.clear();
    }

    private boolean isAreaRegistered(String areaId) {
        return this.areas.stream().anyMatch(area -> Objects.equals(area.getId(), areaId));
    }

    public Set<Area> getAreas() {
        return areas;
    }

    public GameplayManager getGameplayManager() {
        return gameplayManager;
    }

    public AreaPacketData getEditingArea() {
        return editingArea;
    }

    public Area getCurrentArea() {
        return currentArea;
    }

    public void setCurrentArea(Area currentArea) {
        this.currentArea = currentArea;
    }

    public void setEditingArea(AreaPacketData editingArea) {
        this.editingArea = editingArea;
    }
}
