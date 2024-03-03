package fr.summumnetwork.skyblockmod.core.network.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import fr.summumnetwork.skyblockmod.core.network.IPacketData;
import net.minecraft.client.audio.Sound;
import net.minecraft.network.PacketBuffer;

public class SoundRemoverMainPacketData implements IPacketData {

    private SoundRemoverType soundRemoverType;

    public SoundRemoverMainPacketData() {}

    public SoundRemoverMainPacketData(SoundRemoverType soundRemoverType) {
        this.soundRemoverType = soundRemoverType;
    }

    @Override
    public void read(PacketBuffer input) {
        this.soundRemoverType = SoundRemoverType.getTierById(input.readInt());
    }

    @Override
    public void write(PacketBuffer output) {
        output.writeInt(this.soundRemoverType.getId());
    }

    public SoundRemoverType getSoundRemoverType() {
        return soundRemoverType;
    }

    public void setSoundRemoverType(SoundRemoverType soundRemoverType) {
        this.soundRemoverType = soundRemoverType;
    }
}
