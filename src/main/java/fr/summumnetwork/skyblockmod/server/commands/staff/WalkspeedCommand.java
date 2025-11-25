package fr.summumnetwork.skyblockmod.server.commands.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import net.minecraft.command.CommandSource;

public class WalkspeedCommand extends CommandExecutor {

    public WalkspeedCommand() {
        super("walkspeed");
    }

    public int handle(CommandContext<CommandSource> context, Float speed) throws CommandSyntaxException {
        /*final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        final AbilitiesPacketData abilitiesPacketData = new AbilitiesPacketData();
        abilitiesPacketData.setWalkingSpeed(speed/10);
        new S2CAbilitiesPacket(abilitiesPacketData).sendToClient(player);*/
        return 0;
    }
}
