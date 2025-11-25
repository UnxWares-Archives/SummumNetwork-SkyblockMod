package fr.summumnetwork.skyblockmod.server.commands.staff;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.basemod.server.commands.CommandContext;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.network.data.AbilitiesPacketData;
import fr.summumnetwork.skyblockmod.common.network.impl.server.SAbilitiesPacket;
import net.minecraft.entity.player.ServerPlayerEntity;

public class FlyspeedCommand extends CommandExecutor {

    public FlyspeedCommand() {
        super("flyspeed");
    }

    public int handle(CommandContext context, Float speed) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getPlayer();
        final AbilitiesPacketData abilitiesPacketData = new AbilitiesPacketData();
        abilitiesPacketData.setFlyingSpeed(speed/20);
        new SAbilitiesPacket(abilitiesPacketData).sendToClient(player);
        return 0;
    }
}
