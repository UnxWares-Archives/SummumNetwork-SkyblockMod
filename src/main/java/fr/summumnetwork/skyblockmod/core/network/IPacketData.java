package fr.summumnetwork.skyblockmod.core.network;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.network.PacketBuffer;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public interface IPacketData {
    void read(PacketBuffer input);
    void write(PacketBuffer output);
}
