package fr.summumnetwork.skyblockmod.core.network.impl.s2c;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import fr.summumnetwork.skyblockmod.core.network.S2CPacketData;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.Objects;
import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class S2CAreaPacketData extends S2CPacketData {

    private PacketType packetType;
    private Area area;

    public S2CAreaPacketData() {}

    public S2CAreaPacketData(PacketType packetType) {
        this.packetType = packetType;
    }

    public S2CAreaPacketData(PacketType packetType, Area area) {
        this.packetType = packetType;
        this.area = area;
    }

    @Override
    public void read(PacketBuffer input) {
        this.packetType = PacketType.getById(input.readInt());

        if (Objects.equals(this.packetType, PacketType.SHOW_MENU)) return;

        final int id = input.readInt();
        final String name = input.readUtf();
        final int priority = input.readInt();
        final long time = input.readLong();
        final boolean isOverrideTime = input.readBoolean();
        final WeatherType weather = WeatherType.getById(input.readInt());
        final boolean isOverrideWeather = input.readBoolean();
        //TODO ADD FLAGS
        final ResourceLocation dimension = input.readResourceLocation();
        final double aPositionX = input.readDouble();
        final double aPositionY = input.readDouble();
        final double aPositionZ = input.readDouble();
        final Vector3d aPosition = new Vector3d(aPositionX, aPositionY, aPositionZ); //NOT IN PACKET DATA
        final double bPositionX = input.readDouble();
        final double bPositionY = input.readDouble();
        final double bPositionZ = input.readDouble();
        final Vector3d bPosition = new Vector3d(bPositionX, bPositionY, bPositionZ); //NOT IN PACKET DATA
        /* END OF PACKET DATA */
        this.area = new Area(id, name, priority,
                time, isOverrideTime, weather, isOverrideWeather, null,
                dimension, aPosition, bPosition);
    }

    @Override
    public void write(PacketBuffer output) {
        output.writeInt(this.packetType.getId());

        if (this.packetType.equals(PacketType.SHOW_MENU)) return;

        output.writeInt(this.area.getId());
        output.writeUtf(this.area.getName());
        output.writeInt(this.area.getPriority());
        output.writeLong(this.area.getTime());
        output.writeBoolean(this.area.isOverrideTime());
        output.writeInt(this.area.getWeather().getId()); // Weather ID
        output.writeBoolean(this.area.isOverrideWeather());
        //TODO ADD FLAGS
        output.writeResourceLocation(this.area.getDimension());
        output.writeDouble(this.area.getaPosition().x()); // aPosition X
        output.writeDouble(this.area.getaPosition().y()); // aPosition Y
        output.writeDouble(this.area.getaPosition().z()); // aPosition Z
        output.writeDouble(this.area.getbPosition().x()); // bPosition X
        output.writeDouble(this.area.getbPosition().y()); // bPosition Y
        output.writeDouble(this.area.getbPosition().z()); // bPosition Z
    }

    @Override
    public void process(Supplier<NetworkEvent.Context> context) {
        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        if (this.packetType.equals(PacketType.REGISTER)) {
            areaManager.registerArea(this.area);
        }
        if (this.packetType.equals(PacketType.SHOW_MENU)) {
            areaManager.showAvailableMenu();
        }
    }

    @Override
    public int getId() {
        return NetworkPacketDataRegistry.S2C_AREA.getId();
    }

    public enum PacketType {
        REGISTER(0),
        SHOW_MENU(1),
        DELETE(2),
        ;

        private final int id;

        PacketType(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }

        public static PacketType getById(int id) {
            for (PacketType v : values()) {
                if (v.getId() == id) return v;
            }
            return null;
        }
    }
}
