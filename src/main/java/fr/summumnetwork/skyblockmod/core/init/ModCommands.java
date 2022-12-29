package fr.summumnetwork.skyblockmod.core.init;

import com.mojang.brigadier.CommandDispatcher;
import fr.summumnetwork.skyblockmod.common.commands.impl.crate.CrateCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.event.EventCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.home.DelhomeCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.home.HomeCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.home.SethomeCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.money.ConvertCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.player.PlayerCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.OldFurnaceCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.GamemodeCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.SpawnerCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.warp.DelwarpCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.warp.SetwarpCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.warp.WarpCommand;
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
        //OldFurnaceCommand.register(dispatcher);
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
