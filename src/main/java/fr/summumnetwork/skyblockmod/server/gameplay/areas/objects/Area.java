package fr.summumnetwork.skyblockmod.server.gameplay.areas.objects;

import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.util.List;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class Area {

    private final int id;
    private final String name;
    private final int priority;

    private final long time;
    private final boolean overrideTime;

    private final WeatherType weather;
    private final boolean overrideWeather;

    private final List<AreaFlags> flags;

    private final ResourceLocation dimension;
    private final Vector3d aPosition, bPosition;

    public Area(int id, String name, int priority, long time, boolean overrideTime, WeatherType weather, boolean overrideWeather, List<AreaFlags> flags, ResourceLocation dimension, Vector3d aPosition, Vector3d bPosition) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.time = time;
        this.overrideTime = overrideTime;
        this.weather = weather;
        this.overrideWeather = overrideWeather;
        this.flags = flags;
        this.dimension = dimension;
        this.aPosition = aPosition;
        this.bPosition = bPosition;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public long getTime() {
        return time;
    }

    public boolean isOverrideTime() {
        return overrideTime;
    }

    public WeatherType getWeather() {
        return weather;
    }

    public boolean isOverrideWeather() {
        return overrideWeather;
    }

    public List<AreaFlags> getFlags() {
        return flags;
    }

    public ResourceLocation getDimension() {
        return dimension;
    }

    public Vector3d getaPosition() {
        return aPosition;
    }

    public Vector3d getbPosition() {
        return bPosition;
    }
}
