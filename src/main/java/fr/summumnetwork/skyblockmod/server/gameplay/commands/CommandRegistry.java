package fr.summumnetwork.skyblockmod.server.gameplay.commands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.afklocations.AfkCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.afklocations.DelafkCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.afklocations.SetafkCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.areas.AreaCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.crate.CrateCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.dimension.DimTpCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.home.HomeCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.money.ConvertCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.spawn.SetspawnCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.spawn.SpawnCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff.*;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities.*;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp.DelwarpCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp.SetwarpCommand;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp.WarpCommand;

public enum CommandRegistry {

    CRATE(CrateCommand.class),
    HOME(HomeCommand.class),
    CONVERT(ConvertCommand.class),
    RADIO(RadioCommand.class),
    SPAWN(SpawnCommand.class),
    SET_SPAWN(SetspawnCommand.class),
    FURNACE(FurnaceCommand.class),
    GAMEMODE(GamemodeCommand.class),
    WARP(WarpCommand.class),
    SET_WARP(SetwarpCommand.class),
    DEL_WARP(DelwarpCommand.class),
    DIM_TP(DimTpCommand.class),
    TPS(TpsCommand.class),
    AREA(AreaCommand.class),
    SET_AFK(SetafkCommand.class),
    AFK(AfkCommand.class),
    DEL_AFK(DelafkCommand.class),
    FEED(FeedCommand.class),
    HEAL(HealCommand.class),
    BROADCAST(BroadcastCommand.class),
    ENDERCHEST(EnderChestCommand.class),
    CRAFT(CraftCommand.class),
    ANVIL(AnvilCommand.class),
    STAFF(StaffCommand.class),
    MAINTENANCE(MaintenanceCommand.class),
    TOP(TopCommand.class),
    FLYSPEED(FlyspeedCommand.class),
    WALKSPEED(WalkspeedCommand.class)
    ;

    private final CommandExecutor command;

    CommandRegistry(Class<? extends CommandExecutor> command) {
        try {
            this.command = command.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public CommandExecutor getCommand() {
        return command;
    }
}
