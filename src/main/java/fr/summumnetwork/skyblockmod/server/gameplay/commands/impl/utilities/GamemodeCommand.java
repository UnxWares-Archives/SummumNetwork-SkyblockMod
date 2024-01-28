package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.GameType;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class GamemodeCommand extends CommandExecutor {
    public GamemodeCommand() {
        super("gamemode", "gm");
    }

    @CommandHandler(parameters = {StringArgumentType.class})
    public int handle(CommandContext<CommandSource> context, String gamemode) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().getPlayerOrException();
        if (gamemode.equals("0") || gamemode.equals("survival")) {
            player.setGameMode(GameType.SURVIVAL);
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.gamemode.set.survival"));
        } else if (gamemode.equals("1") || gamemode.equals("creative")) {
            player.setGameMode(GameType.CREATIVE);
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.gamemode.set.creative"));
        } else if (gamemode.equals("2") || gamemode.equals("adventure")){
            player.setGameMode(GameType.ADVENTURE);
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.gamemode.set.adventure"));
        } else if (gamemode.equals("3") || gamemode.equals("spectator")){
            player.setGameMode(GameType.SPECTATOR);
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.gamemode.set.spectator"));
        } else {
            PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.gamemode.set.error"));
        }
        return 0;
    }
}
