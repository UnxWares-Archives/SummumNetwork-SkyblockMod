package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.afklocations;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.IntegerArgumentType;
import fr.summumnetwork.skyblockmod.common.arguments.OptionalStringArgumentType;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.server.gameplay.afklocations.AFKLocationsManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.warps.WarpsManager;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.util.Optional;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class SetafkCommand extends CommandExecutor {

    private final AFKLocationsManager afkLocationsManager;
    public SetafkCommand() {
        super("setafk");
        this.afkLocationsManager = SkyblockMod.getServerManager().getGameplayManager().getAfkLocationsManager();
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        this.handleWithId(context, null);
        return 0;
    }

    @CommandHandler(parameters = { StringArgumentType.class })
    public int handleWithId(CommandContext<CommandSource> context, String id) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        final Vector3d position = new Vector3d(Math.round(player.getPositionVec().x*100.0)/100.0, Math.round(player.getPositionVec().y*100.0)/100.0, Math.round(player.getPositionVec().z*100.0)/100.0);
        final Vector2f rotation = new Vector2f(Math.round(player.rotationYaw*100f)/100f, Math.round(player.rotationPitch*100f)/100f);

        final AFKLocation afkLocation = new AFKLocation();
        if (id != null) afkLocation.setId(id);
        afkLocation.setDimension(player.getServerWorld().getDimensionKey().getLocation());
        afkLocation.setPosition(position);
        afkLocation.setRotation(rotation);

        afkLocationsManager.setAFKLocation(player, afkLocation);

        return 0;
    }
}
