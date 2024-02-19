package fr.summumnetwork.skyblockmod.core.network.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.core.network.IPacketData;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.util.Map;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaPacketData implements IPacketData {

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

    public AreaPacketData() {}

    public AreaPacketData(Area area) {
        this.id = area.getId();
        this.name = area.getName();
        this.priority = area.getPriority();
        this.isDefault = area.isDefault();
        this.time = area.getTime();
        this.overrideTime = area.isOverrideTime();
        this.weather = area.getWeather();
        this.overrideWeather = area.isOverrideWeather();
        this.flags = area.getFlags();
        this.dimension = area.getDimension();
        this.aPosition = area.getaPosition();
        this.bPosition = area.getbPosition();
    }

    @Override
    public void read(PacketBuffer input) {
        this.id = input.readString();
        this.name = input.readString();
        this.priority = input.readInt();
        this.isDefault = input.readBoolean();
        this.time = input.readLong();
        this.overrideTime = input.readBoolean();
        this.weather = WeatherType.getById(input.readInt());
        this.overrideWeather = input.readBoolean();

        final int flagsSize = input.readInt();
        this.flags = Maps.newHashMap();
        for (int i = 0; i < flagsSize; i++) {
            AreaFlag flag = input.readEnumValue(AreaFlag.class);
            this.flags.put(flag, input.readBoolean());
        }

        this.dimension = input.readResourceLocation();
        this.aPosition = new Vector3d(input.readDouble(), input.readDouble(), input.readDouble());
        this.bPosition = new Vector3d(input.readDouble(), input.readDouble(), input.readDouble());
    }

    @Override
    public void write(PacketBuffer output) {
        output.writeString(this.id);
        output.writeString(this.name);
        output.writeInt(this.priority);
        output.writeBoolean(this.isDefault);
        output.writeLong(this.time);
        output.writeBoolean(this.overrideTime);
        output.writeInt(this.weather.getId());
        output.writeBoolean(this.overrideWeather);

        output.writeInt(this.flags.size());
        for (Map.Entry<AreaFlag, Boolean> entry : this.flags.entrySet()) {
            output.writeEnumValue(entry.getKey());
            output.writeBoolean(entry.getValue());
        }

        output.writeResourceLocation(this.dimension);
        output.writeDouble(this.aPosition.getX());
        output.writeDouble(this.aPosition.getY());
        output.writeDouble(this.aPosition.getZ());
        output.writeDouble(this.bPosition.getX());
        output.writeDouble(this.bPosition.getY());
        output.writeDouble(this.bPosition.getZ());
    }

    public Area getArea() {
        return new Area(this.getId(), this.getName(), this.getPriority(), this.isDefault(),
                this.getTime(), this.isOverrideTime(), this.getWeather(), this.isOverrideWeather(),
                this.getFlags(), this.getDimension(), this.getaPosition(), this.getbPosition());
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
}
