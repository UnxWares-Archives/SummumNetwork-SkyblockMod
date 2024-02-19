package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.monitors.TpsMonitor;
import net.minecraft.command.CommandSource;
import net.minecraft.util.text.StringTextComponent;

public class TpsCommand extends CommandExecutor {

    public TpsCommand() {
        super("tps");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) {
        context.getSource().sendFeedback(new StringTextComponent(String.valueOf(TpsMonitor.getServerTps())), false);
        return 0;
    }
}
