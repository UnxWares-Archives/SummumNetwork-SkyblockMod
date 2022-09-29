package fr.summumnetwork.skyblockmod.core.network.server;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.client.render.gui.CrateScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.ArrayList;
import java.util.function.Supplier;

public class SOpenCratePacket {

    public SOpenCratePacket() {
    }

    public static void encode(SOpenCratePacket packet, PacketBuffer packetBuffer) {

    }

    public static SOpenCratePacket decode(PacketBuffer packetBuffer) {
        return new SOpenCratePacket();
    }

    public static void handle(SOpenCratePacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> handlePacket(packet, context))
        );
        context.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public static void handlePacket(SOpenCratePacket packet, Supplier<NetworkEvent.Context> context) {
        //Minecraft.getInstance().setScreen(new CrateScreen());
    }
}
