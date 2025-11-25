package fr.summumnetwork.skyblockmod.server.commands.staff;

import fr.summumnetwork.basemod.server.commands.CommandExecutor;

public class MaintenanceCommand extends CommandExecutor {

    /*private final GameApiManager gameApiManager = SkyblockMod.getServerManager().getGameplayManager().getGameApiManager();

    public MaintenanceCommand() {
        super("maintenance");
    }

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
    }*/
}
