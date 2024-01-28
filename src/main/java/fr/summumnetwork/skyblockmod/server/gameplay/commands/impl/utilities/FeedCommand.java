package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;

public class FeedCommand extends CommandExecutor {

    public FeedCommand() {
        super("feed");
    }

    @CommandHandler(parameters = {})
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().getPlayerOrException();
        player.getFoodData().setFoodLevel(20);
        player.getFoodData().setSaturation(20.0F);
        PlayerUtils.showInformationInChat(player, new TranslationTextComponent("commands.feed.use.success"));
        return 0;
    }
}
