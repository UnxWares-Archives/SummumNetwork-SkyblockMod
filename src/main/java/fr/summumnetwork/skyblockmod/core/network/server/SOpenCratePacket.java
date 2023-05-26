package fr.summumnetwork.skyblockmod.core.network.server;

import fr.summumnetwork.skyblockmod.client.rendering.screen.CrateScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class SOpenCratePacket {

    String loots;
    ItemStack winingItem;
    public SOpenCratePacket(String loots, ItemStack winingItem) {
        this.loots = loots;
        this.winingItem = winingItem;
    }

    public static void encode(SOpenCratePacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeUtf(packet.loots);
        packetBuffer.writeItem(packet.winingItem);
    }

    public static SOpenCratePacket decode(PacketBuffer packetBuffer) {
        String loots = packetBuffer.readUtf();
        ItemStack winingItem = packetBuffer.readItem();
        return new SOpenCratePacket(loots, winingItem);
    }

    public static void handle(SOpenCratePacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> handlePacket(packet, context))
        );
        context.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public static void handlePacket(SOpenCratePacket packet, Supplier<NetworkEvent.Context> context) {
        Minecraft.getInstance().setScreen(new CrateScreen(packet.loots, packet.winingItem));
    }
}
