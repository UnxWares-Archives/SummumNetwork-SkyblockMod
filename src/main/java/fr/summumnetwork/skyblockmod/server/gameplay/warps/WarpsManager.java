package fr.summumnetwork.skyblockmod.server.gameplay.warps;

import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.common.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.server.ServerWorld;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class WarpsManager {

    private final WarpsRepository repository;

    public WarpsManager() {
        this.repository = new WarpsRepository();
    }

    public void init(){
        SkyblockMod.getInstance().getLogger().info("[WarpsManager] Initializing WarpsManager !");

        ServerManager.getServerSyncManager().addRepository(this.repository);
    }

    public void setWarp(ServerPlayerEntity player, Warp warp){
        if (this.repository.getWarps().stream().anyMatch(a -> Objects.equals(a.getName(), warp.getName()))){
            final Optional<Warp> optionalWarp = this.repository.getWarpByName(warp.getName());
            if  (!optionalWarp.isPresent()) {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.updated.failed"));
                return;
            }
            final Warp localWarp = optionalWarp.get();
            warp.setId(localWarp.getId());
            final CompletableFuture<Warp> updatedWarpFuture = this.repository.update(warp);

            updatedWarpFuture.thenAccept(updatedWarp -> {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.updated.success"));
            }).exceptionally(exception -> {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.updated.failed"));
                return null;
            });
            return;
        }
        final CompletableFuture<Warp> createdWarpFuture = this.repository.create(warp);
        createdWarpFuture.thenAccept(updatedWarp -> {
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.created.success"));
        }).exceptionally(exception -> {
            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.created.failed"));
            return null;
        });
    }

    public void teleportAtWarp(ServerPlayerEntity player, String name){
        if (this.repository.getWarps().stream().anyMatch(a -> Objects.equals(a.getName(), name))){
            final Optional<Warp> optionalWarp = this.repository.getWarpByName(name);
            if  (!optionalWarp.isPresent()) {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.exist.failed"));
                return;
            }
            final Warp localWarp = optionalWarp.get();

            if (!player.getLevel().dimension().location().equals(localWarp.getDimension())) {
                final Optional<ServerWorld> serverWorld = ServerManager.getDimensionManager().getWorldByResourceLocation(localWarp.getDimension());
                if (!serverWorld.isPresent()) return;
                ServerManager.getDimensionManager().changeDimension(player, serverWorld.get());
            }

            PlayerUtils.teleportTo(player, new BlockPos(localWarp.getPosition().x, localWarp.getPosition().y, localWarp.getPosition().z), localWarp.getRotation());

            PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.teleport.success"));

            return;
        }
        PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.teleport.failed"));
    }

    public void delWarp(ServerPlayerEntity player, String name){
        if (this.repository.getWarps().stream().anyMatch(a -> Objects.equals(a.getName(), name))){
            final Optional<Warp> optionalWarp = this.repository.getWarpByName(name);
            if  (!optionalWarp.isPresent()) {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.deleted.failed"));
                return;
            }
            final Warp localWarp = optionalWarp.get();
            final CompletableFuture<Warp> deletedWarpFuture = this.repository.delete(localWarp);
            deletedWarpFuture.thenAccept(deletedWarp -> {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.deleted.success"));
            }).exceptionally(exception -> {
                PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.deleted.failed"));
                return null;
            });
            return;
        }
        PlayerUtils.sendChatMessage(player, new TranslationTextComponent("commands.warp.exist.failed"));
    }
}