package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.home;

import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class HomeCommand extends CommandExecutor {
    public HomeCommand() {
        super("home");
    }

    @CommandHandler
    public int handle() {

        return 0;
    }
}
