package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.spawn.SpawnManager;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.StaffManager;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class StaffCommand extends CommandExecutor {

    private static final StaffManager staffManager = SkyblockMod.getServerManager().getGameplayManager().getStaffManager();

    public StaffCommand() {
        super("staff");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().getPlayerOrException();
        staffManager.setStaffMode(player);
        return 0;
    }
}
