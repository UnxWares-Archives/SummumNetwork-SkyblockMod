package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.IntegerArgumentType;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.common.arguments.Vec3ArgumentType;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaMenuPacket;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector3d;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaCommand extends CommandExecutor {

    private final AreaManager areaManager;

    public AreaCommand() {
        super("area");
        this.areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();
    }

    @CommandHandler(value = "menu")
    public int menu(CommandContext<CommandSource> context) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();

        new S2CAreaMenuPacket().sendToClient(player);

        return 0;
    }

    @CommandHandler(value = "create", parameters = {StringArgumentType.class, Vec3ArgumentType.class, Vec3ArgumentType.class, IntegerArgumentType.class})
    public int create(CommandContext<CommandSource> context, String name, Vector3d aPosition, Vector3d bPosition, int priority) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();

        final Area area = new Area();
        area.setName(name);
        area.setPriority(priority);
        area.setDimension(player.getLevel().dimension().location());
        area.setaPosition(aPosition);
        area.setbPosition(bPosition);
        this.areaManager.createArea(player, area);

        return 0;
    }

    @CommandHandler(value = "delete", parameters = {IntegerArgumentType.class})
    public int delete(CommandContext<CommandSource> context, String id) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();

        this.areaManager.deleteArea(player, id);
        return 0;
    }

    @CommandHandler(value = "print")
    public int print(CommandContext<CommandSource> context) {
        this.areaManager.printLog();

        return 0;
    }

    @CommandHandler(value = "migrateFlags", parameters = {IntegerArgumentType.class})
    public int migrateFlags(CommandContext<CommandSource> context, String id) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();

        this.areaManager.migrateFlags(player, id);
        return 0;
    }
}
