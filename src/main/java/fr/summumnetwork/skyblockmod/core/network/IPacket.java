package fr.summumnetwork.skyblockmod.core.network;

import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class IPacket<T extends IPacketData> {

    private final T data;

    public IPacket(T data) {
        this.data = data;
    }

    protected void read(PacketBuffer input) {
        this.data.read(input);
    }

    protected void write(PacketBuffer output) {
        this.data.write(output);
    }

    protected abstract void process(Supplier<NetworkEvent.Context> context);
    protected void processServer(Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> process(context));
        context.get().setPacketHandled(true);
    }

    protected void processClient(Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> process(context)));
        context.get().setPacketHandled(true);
    }

    protected abstract int getId();

    public T getData() {
        return data;
    }
}
