package fr.summumnetwork.skyblockmod.core.init;

import com.mojang.brigadier.CommandDispatcher;
import fr.summumnetwork.skyblockmod.common.commands.*;
import net.minecraft.command.CommandSource;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class ModCommands {

    public static void register(CommandDispatcher<CommandSource> dispatcher){
        RadioCommand.register(dispatcher);
        PlayerCommand.register(dispatcher);
        FurnaceCommand.register(dispatcher);
        TestCommand.register(dispatcher);
        ConvertCommand.register(dispatcher);
        CrateCommand.register(dispatcher);
        GamemodeCommand.register(dispatcher);
        SpawnerCommand.register(dispatcher);
        SetwarpCommand.register(dispatcher);
        WarpCommand.register(dispatcher);
        DelwarpCommand.register(dispatcher);
        SethomeCommand.register(dispatcher);
        HomeCommand.register(dispatcher);
        DelhomeCommand.register(dispatcher);
    }
}
