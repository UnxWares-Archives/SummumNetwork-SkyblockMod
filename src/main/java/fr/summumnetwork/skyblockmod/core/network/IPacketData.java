package fr.summumnetwork.skyblockmod.core.network;

import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkEvent;

import java.io.IOException;
import java.util.function.Supplier;

public interface IPacketData {

    void read(PacketBuffer input);
    void write(PacketBuffer output);
    void process(Supplier<NetworkEvent.Context> context);
    default void processServer(Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> process(context));
        context.get().setPacketHandled(true);
    };
    default void processClient(Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> process(context)));
        context.get().setPacketHandled(true);
    };
    int getId();
}
