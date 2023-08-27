package fr.summumnetwork.skyblockmod.server.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Sets;
import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaPacketData;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.util.Set;

public class AreaManager {

    private final GameplayManager gameplayManager;
    private final AreaRepository repository;
    private final Set<Area> areas;

    public AreaManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new AreaRepository();
        this.areas = Sets.newHashSet();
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
        new S2CAreaPacketData(S2CAreaPacketData.PacketType.REGISTER, testArea).sendToAllClients();
        SkyblockMod.LOGGER.info("[AreaManager] Successfully created " + name + String.format("(id: %s)", testArea.getId()));
    }

    public void printLog() {
        Gson gson = new Gson();

        for (Area area : this.areas) {
            SkyblockMod.LOGGER.info(gson.toJson(area));
        }
    }

    public Set<Area> getAreas() {
        return areas;
    }
}