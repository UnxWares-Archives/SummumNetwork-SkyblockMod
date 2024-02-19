package fr.summumnetwork.skyblockmod.server.gameplay.afklocations;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.spawn.SpawnRepository;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.Util;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.server.ServerWorld;

import java.util.*;
import java.util.concurrent.CompletableFuture;

public class AFKLocationsManager {

    private final GameplayManager gameplayManager;
    private final AFKLocationsRepository repository;

    public AFKLocationsManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new AFKLocationsRepository(gameplayManager);
    }

    public void init(){
        SkyblockMod.LOGGER.info("[AFKLocationsManager] Initializing AFKLocationsManager !");

        this.gameplayManager.getGameSyncManager().addRepository(this.repository);
    }

    public void setAFKLocation(ServerPlayerEntity player, AFKLocation afkLocation){
        if (this.repository.getAfkLocations().stream().anyMatch(a -> Objects.equals(a.getId(), afkLocation.getId()))){
            final Optional<AFKLocation> optionalAFKLocation = this.repository.getAFKLocationById(afkLocation.getId());
            if  (!optionalAFKLocation.isPresent()) {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.updated.failed"));
                return;
            }
            final AFKLocation localAFKLocation = optionalAFKLocation.get();
            afkLocation.setId(localAFKLocation.getId());
            final CompletableFuture<AFKLocation> updatedAFKLocationFuture = this.repository.update(afkLocation);

            updatedAFKLocationFuture.thenAccept(updatedWarp -> {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.updated.success"));
            }).exceptionally(exception -> {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.updated.failed"));
                return null;
            });
            return;
        }
        final CompletableFuture<AFKLocation> createdAFKLocationFuture = this.repository.create(afkLocation);
        createdAFKLocationFuture.thenAccept(updatedWarp -> {
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.created.success"));
        }).exceptionally(exception -> {
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.created.failed"));
            return null;
        });
    }
    public void teleportAtAFK(ServerPlayerEntity player){
        final ArrayList<String> idsList = this.repository.getAfkLocationsIds();

        if (idsList.isEmpty()){
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.exist.failed"));
            return;
        }

        final Random random = new Random();
        final String randomLocation = idsList.get(random.nextInt(idsList.size()));

        if (this.repository.getAfkLocations().stream().anyMatch(a -> Objects.equals(a.getId(), randomLocation))){
            final Optional<AFKLocation> optionalAFKLocation = this.repository.getAFKLocationById(randomLocation);
            if (!optionalAFKLocation.isPresent()) {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.exist.failed"));
                return;
            }
            final AFKLocation localAFKLocation = optionalAFKLocation.get();

            if (!player.getServerWorld().getDimensionKey().getLocation().equals(localAFKLocation.getDimension())) {
                final Optional<ServerWorld> serverWorld = gameplayManager.getDimensionManager().getWorldByResourceLocation(localAFKLocation.getDimension());
                if (!serverWorld.isPresent()) return;
                gameplayManager.getDimensionManager().changeDimension(player, serverWorld.get());
            }
            player.setLocationAndAngles(localAFKLocation.getPosition().x, localAFKLocation.getPosition().y, localAFKLocation.getPosition().z, localAFKLocation.getRotation().y, localAFKLocation.getRotation().x);
            player.setPositionAndUpdate(localAFKLocation.getPosition().x, localAFKLocation.getPosition().y, localAFKLocation.getPosition().z);

            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.teleport.success"));

            return;
        }
        PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.teleport.failed"));
    }

    public void delAFKLocation(ServerPlayerEntity player, String id){
        if (this.repository.getAfkLocations().stream().anyMatch(a -> Objects.equals(a.getId(), id))){
            final Optional<AFKLocation> optionalAFKLocation = this.repository.getAFKLocationById(id);
            if  (!optionalAFKLocation.isPresent()) {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.deleted.failed"));
                return;
            }
            final AFKLocation localAFKLocation = optionalAFKLocation.get();
            final CompletableFuture<AFKLocation> deletedAFKLocationFuture = this.repository.delete(localAFKLocation);
            deletedAFKLocationFuture.thenAccept(deletedWarp -> {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.deleted.success"));
            }).exceptionally(exception -> {
                PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.deleted.failed"));
                return null;
            });
            return;
        }
        PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.afklocations.exist.failed"));
    }

    public void list(ServerPlayerEntity player) {
        player.sendMessage(new TranslationTextComponent("commands.afklocations.list.title"), Util.DUMMY_UUID);
        this.repository.getAfkLocations().forEach(afkLocation -> player.sendMessage(new TranslationTextComponent("commands.afklocations.list.entry", afkLocation.getId(), afkLocation.getPosition()), Util.DUMMY_UUID));
    }
}