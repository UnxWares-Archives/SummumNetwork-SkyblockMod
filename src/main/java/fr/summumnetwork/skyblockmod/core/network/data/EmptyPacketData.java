package fr.summumnetwork.skyblockmod.core.network.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.core.network.IPacketData;
import net.minecraft.network.PacketBuffer;

public class EmptyPacketData implements IPacketData {
    @Override
    public void read(PacketBuffer input) {

    }

    @Override
    public void write(PacketBuffer output) {

    }
}
