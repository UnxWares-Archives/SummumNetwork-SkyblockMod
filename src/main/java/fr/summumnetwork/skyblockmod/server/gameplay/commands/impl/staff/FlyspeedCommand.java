package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.common.arguments.FloatArgumentType;
import fr.summumnetwork.skyblockmod.core.network.data.AbilitiesPacketData;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

public class FlyspeedCommand extends CommandExecutor {

    public FlyspeedCommand() {
        super("flyspeed");
    }

    @CommandHandler(parameters = {FloatArgumentType.class})
    public int handle(CommandContext<CommandSource> context, Float speed) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();
        final AbilitiesPacketData abilitiesPacketData = new AbilitiesPacketData();
        abilitiesPacketData.setFlyingSpeed(speed/20);
        new fr.summumnetwork.skyblockmod.core.network.impl.server.SAbilitiesPacket(abilitiesPacketData).sendToClient(player);
        return 0;
    }
}
