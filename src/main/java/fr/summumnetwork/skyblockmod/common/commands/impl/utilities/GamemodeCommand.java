package fr.summumnetwork.skyblockmod.common.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.common.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.GameType;

public class GamemodeCommand extends CommandExecutor {
    public GamemodeCommand() {super("gamemode");}

    @CommandHandler(parameters = {CommandParameters.GAMEMODES})
    public int handle(CommandContext<CommandSource> context, String gamemode){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if(gamemode.equals("0") || gamemode.equals("survival")){
            player.setGameMode(GameType.SURVIVAL);
            PlayerUtils.showInformationInChat(player, ServerResponses.SET_GAMEMODE.getMessage() + "Survie");
        } else if (gamemode.equals("1") || gamemode.equals("creative")){
            player.setGameMode(GameType.CREATIVE);
            PlayerUtils.showInformationInChat(player, ServerResponses.SET_GAMEMODE.getMessage() + "Créatif");
        } else if (gamemode.equals("2") || gamemode.equals("adventure")){
            player.setGameMode(GameType.ADVENTURE);
            PlayerUtils.showInformationInChat(player, ServerResponses.SET_GAMEMODE.getMessage() + "Aventure");
        } else if (gamemode.equals("3") || gamemode.equals("spectator")){
            player.setGameMode(GameType.SPECTATOR);
            PlayerUtils.showInformationInChat(player, ServerResponses.SET_GAMEMODE.getMessage() + "Spectateur");
        } else {
            PlayerUtils.showInformationInChat(player, ServerResponses.NO_GAMEMODE_SET.getMessage());
        }
        return 0;
    }
}
