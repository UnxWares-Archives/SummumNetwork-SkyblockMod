package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.arguments.PhraseStringArgumentType;
import fr.summumnetwork.skyblockmod.core.utils.ColorInStringUtils;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;

import java.util.Objects;

public class BroadcastCommand extends CommandExecutor {

    public BroadcastCommand(){super("broadcast", "bc");}

    @CommandHandler(parameters = {PhraseStringArgumentType.class})
    public int handle(CommandContext<CommandSource> context, String message){
        for(ServerPlayerEntity playerEntities : ServerManager.getServer().getPlayerList().getPlayers()){
            PlayerUtils.showInformationInChat(playerEntities, new StringTextComponent(ColorInStringUtils.colorMessage(message)));
        }
        return 0;
    }
}
