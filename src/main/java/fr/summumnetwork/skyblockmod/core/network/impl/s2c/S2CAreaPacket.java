package fr.summumnetwork.skyblockmod.core.network.impl.s2c;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import fr.summumnetwork.skyblockmod.core.network.S2CPacket;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.Objects;
import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class S2CAreaPacket extends S2CPacket<AreaPacketData> {

    private PacketType packetType;

    public S2CAreaPacket() {
        super(new AreaPacketData());
    }

    public S2CAreaPacket(PacketType packetType) {
        super(new AreaPacketData());
        this.packetType = packetType;
    }

    public S2CAreaPacket(PacketType packetType, AreaPacketData data) {
        super(data);
        this.packetType = packetType;
    }

    @Override
    protected void read(PacketBuffer input) {
        this.packetType = Objects.requireNonNull(PacketType.getById(input.readInt()));
        if (this.packetType != PacketType.SHOW_MENU) super.read(input);
    }

    @Override
    protected void write(PacketBuffer output) {
        output.writeInt(this.packetType.getId());
        if (this.packetType != PacketType.SHOW_MENU) super.write(output);
    }

    @Override
    public void process(Supplier<NetworkEvent.Context> context) {
        System.out.println("PACKET TYPE " + this.packetType);
        System.out.println("PROCESS PACKET AREA DATA : " + this.packetType + " " + this.getData().getId());

        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        if (this.packetType.equals(PacketType.REGISTER)) {
            areaManager.registerArea(this.getData().getArea());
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
