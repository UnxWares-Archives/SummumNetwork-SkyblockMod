package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.common.arguments.FloatArgumentType;
import fr.summumnetwork.skyblockmod.core.network.data.AbilitiesPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAbilitiesPacket;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

public class WalkspeedCommand extends CommandExecutor {

    public WalkspeedCommand() {
        super("walkspeed");
    }

    @CommandHandler(parameters = {FloatArgumentType.class})
    public int handle(CommandContext<CommandSource> context, Float speed) throws CommandSyntaxException {
        /*final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        final AbilitiesPacketData abilitiesPacketData = new AbilitiesPacketData();
        abilitiesPacketData.setWalkingSpeed(speed/10);
        new S2CAbilitiesPacket(abilitiesPacketData).sendToClient(player);*/
        return 0;
    }
}
