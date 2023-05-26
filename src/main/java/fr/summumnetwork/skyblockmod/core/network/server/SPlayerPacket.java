package fr.summumnetwork.skyblockmod.core.network.server;

import fr.summumnetwork.skyblockmod.client.rendering.screen.radio.RadioPlayerScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class SPlayerPacket {

    public SPlayerPacket() {

    }

    public static void encode(SPlayerPacket packet, PacketBuffer packetBuffer) {
    }

    public static SPlayerPacket decode(PacketBuffer packetBuffer) {
        return new SPlayerPacket();
    }

    public static void handle(SPlayerPacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> handlePacket(packet, context))
        );
        context.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public static void handlePacket(SPlayerPacket packet, Supplier<NetworkEvent.Context> context) {
        Minecraft.getInstance().setScreen(new RadioPlayerScreen());
    }

}
