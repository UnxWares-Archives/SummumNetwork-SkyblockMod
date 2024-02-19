package fr.summumnetwork.skyblockmod.common.objects.areas;

import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Map;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class Area {

    private String id;
    private String name;
    private int priority;
    private boolean isDefault;

    private long time;
    private boolean overrideTime;

    private WeatherType weather;
    private boolean overrideWeather;

    private Map<AreaFlag, Boolean> flags;

    private ResourceLocation dimension;
    private Vector3d aPosition, bPosition;

    @OnlyIn(Dist.CLIENT)
    private boolean isHighlighted;

    public Area() {

    }

    public Area(String name, int priority, boolean isDefault, long time, boolean overrideTime, WeatherType weather, boolean overrideWeather, Map<AreaFlag, Boolean> flags, ResourceLocation dimension, Vector3d aPosition, Vector3d bPosition) {
        this.name = name;
        this.priority = priority;
        this.isDefault = isDefault;
        this.time = time;
        this.overrideTime = overrideTime;
        this.weather = weather;
        this.overrideWeather = overrideWeather;
        this.flags = flags;
        this.dimension = dimension;
        this.aPosition = aPosition;
        this.bPosition = bPosition;
    }

    public Area(String id, String name, int priority, boolean isDefault, long time, boolean overrideTime, WeatherType weather, boolean overrideWeather, Map<AreaFlag, Boolean> flags, ResourceLocation dimension, Vector3d aPosition, Vector3d bPosition) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.isDefault = isDefault;
        this.time = time;
        this.overrideTime = overrideTime;
        this.weather = weather;
        this.overrideWeather = overrideWeather;
        this.flags = flags;
        this.dimension = dimension;
        this.aPosition = aPosition;
        this.bPosition = bPosition;
    }

    public boolean isInAreaBounds(Vector3d vec) {
        final Vector3d minVec = new Vector3d(
                Math.min(this.getaPosition().getX(), this.getbPosition().getX()),
                Math.min(this.getaPosition().getY(), this.getbPosition().getY()),
                Math.min(this.getaPosition().getZ(), this.getbPosition().getZ()));
        final Vector3d maxVec = new Vector3d(
                Math.max(this.getaPosition().getX(), this.getbPosition().getX()),
                Math.max(this.getaPosition().getY(), this.getbPosition().getY()),
                Math.max(this.getaPosition().getZ(), this.getbPosition().getZ()));

        return vec.getX() >= minVec.getX() && vec.getX() <= maxVec.getX() &&
                vec.getY() >= minVec.getY() && vec.getY() <= maxVec.getY() &&
                vec.getZ() >= minVec.getZ() && vec.getZ() <= maxVec.getZ();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public void setDefault(boolean aDefault) {
        isDefault = aDefault;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public boolean isOverrideTime() {
        return overrideTime;
    }

    public void setOverrideTime(boolean overrideTime) {
        this.overrideTime = overrideTime;
    }

    public WeatherType getWeather() {
        return weather;
    }

    public void setWeather(WeatherType weather) {
        this.weather = weather;
    }

    public boolean isOverrideWeather() {
        return overrideWeather;
    }

    public void setOverrideWeather(boolean overrideWeather) {
        this.overrideWeather = overrideWeather;
    }

    public Map<AreaFlag, Boolean> getFlags() {
        return flags;
    }

    public void setFlags(Map<AreaFlag, Boolean> flags) {
        this.flags = flags;
    }

    public void setFlag(AreaFlag flag, boolean value) {
        if (this.flags.get(flag) == null) {
            this.flags.put(flag, value);
            return;
        }
        this.flags.replace(flag, value);
    }

    public ResourceLocation getDimension() {
        return dimension;
    }

    public void setDimension(ResourceLocation dimension) {
        this.dimension = dimension;
    }

    public Vector3d getaPosition() {
        return aPosition;
    }

    public void setaPosition(Vector3d aPosition) {
        this.aPosition = aPosition;
    }

    public Vector3d getbPosition() {
        return bPosition;
    }

    public void setbPosition(Vector3d bPosition) {
        this.bPosition = bPosition;
    }

    @OnlyIn(Dist.CLIENT)
    public boolean isHighlighted() {
        return isHighlighted;
    }

    @OnlyIn(Dist.CLIENT)
    public void setHighlighted(boolean highlighted) {
        isHighlighted = highlighted;
    }
}
