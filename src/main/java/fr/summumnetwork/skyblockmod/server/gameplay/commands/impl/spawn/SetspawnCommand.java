package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.spawn;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.spawn.SpawnManager;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class SetspawnCommand extends CommandExecutor {

    private final SpawnManager spawnManager;

    public SetspawnCommand() {
        super("setspawn");
        this.spawnManager = SkyblockMod.getServerManager().getGameplayManager().getSpawnManager();
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().asPlayer();

        final Vector3d position = new Vector3d(Math.round(player.getPositionVec().x*100.0)/100.0, Math.round(player.getPositionVec().y*100.0)/100.0, Math.round(player.getPositionVec().z*100.0)/100.0);
        final Vector2f rotation = new Vector2f(Math.round(player.rotationYaw*100f)/100f, Math.round(player.rotationPitch*100f)/100f);

        final Spawn spawn = new Spawn();
        spawn.setDimension(player.getServerWorld().getDimensionKey().getLocation());
        spawn.setPosition(position);
        spawn.setRotation(rotation);

        spawnManager.setSpawn(player, spawn);

        return 0;
    }
}
