package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.GameApiManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.MaintenanceManager;
import fr.summumnetwork.skyblockmod.server.objects.ServerProfile;
import net.minecraft.command.CommandSource;

public class MaintenanceCommand extends CommandExecutor {

    private final GameApiManager gameApiManager = SkyblockMod.getServerManager().getGameplayManager().getGameApiManager();

    public MaintenanceCommand() {
        super("maintenance");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) {
        final ServerProfile serverProfile = gameApiManager.getServerProfile();

        if (gameApiManager.getServerProfile().isMaintenance()){
            serverProfile.setMaintenance(false);
            gameApiManager.updateServerProfile(serverProfile);
            return 0;
        }
        serverProfile.setMaintenance(true);
        gameApiManager.updateServerProfile(serverProfile);
        SkyblockMod.getServerManager().getGameplayManager().getMaintenanceManager().kickAllPlayers();
        return 0;
    }
}
