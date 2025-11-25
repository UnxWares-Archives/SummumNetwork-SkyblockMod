package fr.summumnetwork.skyblockmod.server.commands.areas;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector3d;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaCommand extends CommandExecutor {

    /*private final AreaManager areaManager;

    public AreaCommand() {
        super("area");
        this.areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();
    }

    public int menu(CommandContext<CommandSource> context) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        new SAreaMenuPlayPacket().sendToClient(player);

        return 0;
    }

    public int create(CommandContext<CommandSource> context, String name, Vector3d aPosition, Vector3d bPosition, int priority) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        final Area area = new Area();
        area.setName(name);
        area.setPriority(priority);
        area.setDimension(player.getServerWorld().getDimensionKey().getLocation());
        area.setaPosition(aPosition);
        area.setbPosition(bPosition);
        this.areaManager.createArea(player, area);

        return 0;
    }

    public int delete(CommandContext<CommandSource> context, String id) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        this.areaManager.deleteArea(player, id);
        return 0;
    }

    public int print(CommandContext<CommandSource> context) {
        this.areaManager.printLog();

        return 0;
    }

    public int migrateFlags(CommandContext<CommandSource> context, String id) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        this.areaManager.migrateFlags(player, id);
        return 0;
    }*/
}
