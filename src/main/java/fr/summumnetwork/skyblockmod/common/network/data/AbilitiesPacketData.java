package fr.summumnetwork.skyblockmod.common.network.data;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.common.network.IPacketData;
import net.minecraft.network.PacketBuffer;

public class AbilitiesPacketData implements IPacketData {

    private float flyingSpeed = 57820;

    private float walkingSpeed = 57820;

    public AbilitiesPacketData() {}

    @Override
    public void read(PacketBuffer input) {
        this.flyingSpeed = input.readFloat();
        this.walkingSpeed = input.readFloat();
    }

    @Override
    public void write(PacketBuffer output) {
        output.writeFloat(this.flyingSpeed);
        output.writeFloat(this.walkingSpeed);
    }

    public float getFlyingSpeed() {
        return flyingSpeed;
    }

    public void setFlyingSpeed(float flyingSpeed) {
        this.flyingSpeed = flyingSpeed;
    }

    public float getWalkingSpeed() {
        return walkingSpeed;
    }

    public void setWalkingSpeed(float walkingSpeed) {
        this.walkingSpeed = walkingSpeed;
    }
}
