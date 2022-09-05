package fr.summumnetwork.skyblockmod.core.init;

import com.mojang.brigadier.CommandDispatcher;
import fr.summumnetwork.skyblockmod.common.commands.RadioCommand;
import net.minecraft.command.CommandSource;

public class ModCommands {

    public static void register(CommandDispatcher<CommandSource> dispatcher){
        RadioCommand.register(dispatcher);
    }
}
