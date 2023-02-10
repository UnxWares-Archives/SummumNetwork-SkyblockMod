package fr.summumnetwork.skyblockmod.core.network.server;

import fr.summumnetwork.skyblockmod.client.render.gui.TectScreen;
import fr.summumnetwork.skyblockmod.client.render.gui.island.ChooseIslandScreen;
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

public class STestPacket {

    public String message;

    public STestPacket(String message) {
        this.message = message;
    }

    public static void encode(STestPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeUtf(packet.message);
    }

    public static STestPacket decode(PacketBuffer packetBuffer) {
        String message = packetBuffer.readUtf();
        return new STestPacket(message);
    }

    public static void handle(STestPacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> handlePacket(packet, context))
        );
        context.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public static void handlePacket(STestPacket packet, Supplier<NetworkEvent.Context> context) {
        Minecraft.getInstance().player.addItem(new ItemStack(Items.DIAMOND));

        Minecraft.getInstance().setScreen(new TectScreen());

    }

}
