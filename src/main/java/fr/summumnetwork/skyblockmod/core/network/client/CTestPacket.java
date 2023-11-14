package fr.summumnetwork.skyblockmod.core.network.client;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class CTestPacket {

    public String message;

    public CTestPacket(String message) {
        this.message = message;
    }

    public static void encode(CTestPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeUtf(packet.message);
    }

    public static CTestPacket decode(PacketBuffer packetBuffer) {
        String message = packetBuffer.readUtf();
        return new CTestPacket(message);
    }

    public static void handle(CTestPacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            ServerPlayerEntity player = context.get().getSender();

            String message = packet.message;

            player.displayClientMessage(new StringTextComponent(message), true);
        });
        context.get().setPacketHandled(true);
    }
}
