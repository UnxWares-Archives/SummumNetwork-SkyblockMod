package fr.summumnetwork.skyblockmod.server.commands.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.StaffManager;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class StaffCommand extends CommandExecutor {

    /*private static final StaffManager staffManager = SkyblockMod.getServerManager().getGameplayManager().getStaffManager();

    public StaffCommand() {
        super("staff");
    }

    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().asPlayer();
        staffManager.setStaffMode(player);
        return 0;
    }*/
}
