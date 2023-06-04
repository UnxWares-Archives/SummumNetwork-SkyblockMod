package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.common.commands.impl.kami.KamiCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.crate.CrateCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.money.ConvertCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.player.PlayerCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.spawn.SetspawnCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.spawn.SpawnCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.FurnaceCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.GamemodeCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.warp.DelwarpCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.warp.SetwarpCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.warp.WarpCommand;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;

import java.util.ArrayList;

public class CommandRegistry {
    private final ArrayList<CommandExecutor> COMMANDS = Lists.newArrayList();

    private final CommandExecutor FURNACE = register(new FurnaceCommand());
    private final CommandExecutor CRATE = register(new CrateCommand());
    private final CommandExecutor RADIO = register(new RadioCommand());
    private final CommandExecutor PLAYER = register(new PlayerCommand());
    private final CommandExecutor WARP = register(new WarpCommand());
    private final CommandExecutor SETWARP = register(new SetwarpCommand());
    private final CommandExecutor DELWARP = register(new DelwarpCommand());
    private final CommandExecutor CONVERT = register(new ConvertCommand());
    private final CommandExecutor GAMEMODE = register(new GamemodeCommand());
    private final CommandExecutor SETSPAWN = register(new SetspawnCommand());
    private final CommandExecutor SPAWN = register(new SpawnCommand());
    //private final CommandExecutor KAMI = register(new KamiCommand());

    private CommandExecutor register(CommandExecutor command) {
        COMMANDS.add(command);
        return command;
    }

    public ArrayList<CommandExecutor> getCommands() {
        return COMMANDS;
    }
}
