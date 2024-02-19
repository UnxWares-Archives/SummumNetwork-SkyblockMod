package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.RegistryKey;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.apache.logging.log4j.core.jmx.Server;

import javax.annotation.Nullable;
import java.util.UUID;

public class PlayerUtils {
    @Deprecated
    public static void showInformationInChat(PlayerEntity player, String information) {
        player.sendMessage(new StringTextComponent(information), UUID.randomUUID());
    }
    public static void showInformationInChat(PlayerEntity player, ITextComponent information) {
        player.sendMessage(information, Util.DUMMY_UUID);
    }

    @OnlyIn(value = Dist.DEDICATED_SERVER)
    public static void setRespawnPoint(ServerPlayerEntity player, RegistryKey<World> dimension, @Nullable BlockPos pos, float p_242111_3_, boolean p_242111_4_, boolean p_242111_5_) {
        player.func_242111_a(dimension, pos, p_242111_3_, p_242111_4_, p_242111_5_);
    }

    public static void teleportTo(PlayerEntity player, BlockPos pos) {
        player.setPositionAndRotation(pos.getX(), pos.getY(), pos.getZ(), player.rotationYaw, player.rotationPitch);
        player.setPositionAndUpdate(pos.getX(), pos.getY(), pos.getZ());
    }

    public static void teleportTo(PlayerEntity player, BlockPos pos, Vector2f rotation) {
        player.setPositionAndRotation(pos.getX(), pos.getY(), pos.getZ(), rotation.x, rotation.y);
        player.setPositionAndUpdate(pos.getX(), pos.getY(), pos.getZ());
    }
}
