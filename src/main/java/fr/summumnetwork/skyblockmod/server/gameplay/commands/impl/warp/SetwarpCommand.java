package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.warps.WarpsManager;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class SetwarpCommand extends CommandExecutor {

    private final WarpsManager warpsManager;
    public SetwarpCommand() {
        super("setwarp");
        this.warpsManager = SkyblockMod.getServerManager().getGameplayManager().getWarpsManager();
    }

    @CommandHandler(parameters = {StringArgumentType.class})
    public int handle(CommandContext<CommandSource> context, String name) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        final Vector3d position = new Vector3d(Math.round(player.getPositionVec().x*100.0)/100.0, Math.round(player.getPositionVec().y*100.0)/100.0, Math.round(player.getPositionVec().z*100.0)/100.0);
        final Vector2f rotation = new Vector2f(Math.round(player.rotationYaw*100f)/100f, Math.round(player.rotationPitch*100f)/100f);

        final Warp warp = new Warp();
        warp.setName(name);
        warp.setDimension(player.getServerWorld().getDimensionKey().getLocation());
        warp.setPosition(position);
        warp.setRotation(rotation);

        warpsManager.setWarp(player, warp);

        return 0;
    }
}
