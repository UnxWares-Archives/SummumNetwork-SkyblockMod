package fr.summumnetwork.skyblockmod.core.network.server.radio;

import fr.summumnetwork.skyblockmod.client.rendering.screen.radio.GuiRadioVote;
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

public class SRadioVotePacket {

    public String musicTitle;

    public SRadioVotePacket(String musicTitle) {
        this.musicTitle = musicTitle;
    }

    public static void encode(SRadioVotePacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeUtf(packet.musicTitle);
    }

    public static SRadioVotePacket decode(PacketBuffer packetBuffer) {
        String message = packetBuffer.readUtf();
        return new SRadioVotePacket(message);
    }

    public static void handle(SRadioVotePacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> handlePacket(packet, context))
        );
        context.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public static void handlePacket(SRadioVotePacket packet, Supplier<NetworkEvent.Context> context) {
        Minecraft.getInstance().setScreen(new GuiRadioVote());
    }

}
