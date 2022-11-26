package fr.summumnetwork.skyblockmod.core.init;

import com.mojang.brigadier.CommandDispatcher;
import fr.summumnetwork.skyblockmod.common.commands.crate.CrateCommand;
import fr.summumnetwork.skyblockmod.common.commands.event.EventCommand;
import fr.summumnetwork.skyblockmod.common.commands.home.DelhomeCommand;
import fr.summumnetwork.skyblockmod.common.commands.home.HomeCommand;
import fr.summumnetwork.skyblockmod.common.commands.home.SethomeCommand;
import fr.summumnetwork.skyblockmod.common.commands.money.ConvertCommand;
import fr.summumnetwork.skyblockmod.common.commands.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.common.commands.radio.player.PlayerCommand;
import fr.summumnetwork.skyblockmod.common.commands.utilities.FurnaceCommand;
import fr.summumnetwork.skyblockmod.common.commands.utilities.GamemodeCommand;
import fr.summumnetwork.skyblockmod.common.commands.utilities.SpawnerCommand;
import fr.summumnetwork.skyblockmod.common.commands.warp.DelwarpCommand;
import fr.summumnetwork.skyblockmod.common.commands.warp.SetwarpCommand;
import fr.summumnetwork.skyblockmod.common.commands.warp.WarpCommand;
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
        EventCommand.register(dispatcher);
    }
}
