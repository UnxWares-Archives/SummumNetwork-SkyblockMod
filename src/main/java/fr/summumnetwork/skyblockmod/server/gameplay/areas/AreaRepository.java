package fr.summumnetwork.skyblockmod.server.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.objects.Area;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;

import java.util.Collection;
import java.util.Collections;

public class AreaRepository implements IRepository<Area> {

    @Override
    public Collection<Area> loadAll() {
        return Collections.EMPTY_SET;
    }

    @Override
    public void save(Area area) {
        SkyblockMod.LOGGER.info("[AreaRepository] Saving area id " + area.getId());
    }

    @Override
    public void delete(Area area) {

    }
}
