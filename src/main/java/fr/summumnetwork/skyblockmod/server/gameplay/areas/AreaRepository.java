package fr.summumnetwork.skyblockmod.server.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.objects.Area;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.util.Collection;
import java.util.Collections;

public class AreaRepository implements IRepository<Area> {

    @Override
    public Collection<Area> loadAll() {
        return Collections.EMPTY_SET;
    }

    @Override
    public Area load() {
        return null;
    }

    @Override
    public void save(Area area) {
        SkyblockMod.LOGGER.info("[AreaRepository] Saving area id " + area.getId());
    }

    @Override
    public void delete(Area area) {

    }

    public Area getDefaultArea() {
        return new Area(0, "Default Area", 100,
                100L, false,
                WeatherType.CLEAR, false,
                null, new ResourceLocation("minecraft", "overworld"),
                new Vector3d(0, 0, 0), new Vector3d(0, 0, 0));
    }
}
