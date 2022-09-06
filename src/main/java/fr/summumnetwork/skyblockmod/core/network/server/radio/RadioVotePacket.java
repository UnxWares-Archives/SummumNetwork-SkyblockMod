package fr.summumnetwork.skyblockmod.core.network.server.radio;

import fr.summumnetwork.skyblockmod.client.render.gui.island.GuiChooseIsland;
import fr.summumnetwork.skyblockmod.client.render.gui.radio.GuiRadioVote;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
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

public class RadioVotePacket {

    public String musicTitle;

    public RadioVotePacket(String musicTitle) {
        this.musicTitle = musicTitle;
    }

    public static void encode(RadioVotePacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeUtf(packet.musicTitle);
    }

    public static RadioVotePacket decode(PacketBuffer packetBuffer) {
        String message = packetBuffer.readUtf();
        return new RadioVotePacket(message);
    }

    public static void handle(RadioVotePacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> handlePacket(packet, context))
        );
        context.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public static void handlePacket(RadioVotePacket packet, Supplier<NetworkEvent.Context> context) {

        Minecraft.getInstance().setScreen(new GuiRadioVote());

    }

}
