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
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import net.minecraft.client.entity.player.ClientPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.event.TickEvent;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class AreaManager {

    private final GameplayManager gameplayManager;
    private final Set<Area> areas;

    private Area currentArea;

    public AreaManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.areas = Sets.newHashSet();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[AreaManager] Initializing AreaManager !");
    }

    public void onClientTick(final TickEvent.ClientTickEvent e) {
        if (e.phase == TickEvent.Phase.END || this.gameplayManager.getMinecraft().getConnection() == null) return;
        if (!this.getDefaultArea().isPresent()) throw new IllegalStateException("[AreaManager] Failed to load default area");

        final Optional<Area> optionalArea = this.getAreaInRange();
        final Area area = optionalArea.orElseGet(() -> this.getDefaultArea().get());

        if (this.currentArea == null) {
            this.changeArea(area);
            return;
        }

        if (this.currentArea.equals(area)) return;
        this.changeArea(area);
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

    private void changeArea(Area area) {
        final ClientPlayerEntity player = this.gameplayManager.getMinecraft().player;

        this.currentArea = area;

        //TODO REPLACE WITH CUSTOM UI
        Objects.requireNonNull(player).displayClientMessage(new TranslationTextComponent("area.skyblockmod.entering", area.getName()), true);
    }

    private void updateArea(Area area) {
        this.areas.stream().filter(area1 ->  area1.getId() == area.getId()).findFirst().ifPresent(this.areas::remove);
        this.areas.add(area);
    }

    private Optional<Area> getAreaInRange() {
        ClientPlayerEntity player = Objects.requireNonNull(this.gameplayManager.getMinecraft().player);

        return this.areas.stream()
                .filter(area -> area.getDimension().equals(player.level.dimension().location()))
                .filter(area -> area.isInAreaBounds(player.position()))
                .min(Comparator.comparingInt(Area::getPriority));
    }

    private Optional<Area> getDefaultArea() {
        return this.areas.stream().filter(area -> area.getId() == 0).findFirst();
    }

    private boolean isAreaRegistered(int areaId) {
        return this.areas.stream().anyMatch(area -> area.getId() == areaId);
    }
}
