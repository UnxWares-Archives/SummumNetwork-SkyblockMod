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
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaPacket;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.*;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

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
                WeatherType.CLEAR, false,
                null, dimension,
                new Vector3d(Math.round(aPosition.x()), Math.round(aPosition.y()), Math.round(aPosition.z())),
                new Vector3d(Math.round(bPosition.x()), Math.round(bPosition.y()), Math.round(bPosition.z())));
        this.repository.save(testArea);
        this.areas.add(testArea);

        final AreaPacketData data = new AreaPacketData(testArea);
        new S2CAreaPacket(S2CAreaPacket.PacketType.REGISTER, data).sendToAllClients();
        SkyblockMod.LOGGER.info("[AreaManager] Successfully created " + name + String.format("(id: %s)", testArea.getId()));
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
    }

    private Optional<Area> getAreaInRange(Vector3d position, ResourceLocation dimension) {
        return this.areas.stream()
                .filter(area -> area.getDimension().equals(dimension))
                .filter(area -> area.isInAreaBounds(position))
                .min(Comparator.comparingInt(Area::getPriority));
    }

    public void printLog() {
        Gson gson = new Gson();

        for (Area area : this.areas) {
            SkyblockMod.LOGGER.info(gson.toJson(area));
        }
    }

    public Optional<Area> getDefaultArea() {
        return this.areas.stream().filter(area -> area.getId() == 0).findFirst();
    }

    public Set<Area> getAreas() {
        return areas;
    }
}