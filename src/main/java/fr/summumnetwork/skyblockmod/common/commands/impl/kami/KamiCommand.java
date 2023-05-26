package fr.summumnetwork.skyblockmod.common.commands.impl.kami;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.common.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Objects;

@OnlyIn(Dist.CLIENT)
public class KamiCommand extends CommandExecutor {

    private final KamiModulesManager kamiModulesManager = SkyblockMod.getClientManager().getKamiModulesManager();

    public KamiCommand() {
        super("kami");
    }

    @CommandHandler()
    public int handle(CommandContext<CommandSource> context) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        String enabledModuleDiscriminator = TextFormatting.WHITE + "[" + TextFormatting.GREEN + "+" + TextFormatting.WHITE + "]";
        String disabledModuleDiscriminator = TextFormatting.WHITE + "[" + TextFormatting.RED + "-" + TextFormatting.WHITE + "]";

        this.kamiModulesManager.getRegisteredModules().forEach((id, module) -> {
            String moduleStatus = this.kamiModulesManager.isModuleEnabled(id) ? enabledModuleDiscriminator : disabledModuleDiscriminator;

            PlayerUtils.showInformationInChat(Objects.requireNonNull(player), moduleStatus + " -> " + id);
        });

        return 0;
    }

    @CommandHandler(value = "enable", parameters = {CommandParameters.STRING})
    public int handleEnable(CommandContext<CommandSource> context, String id) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();

        this.kamiModulesManager.enableModule(id);

        PlayerUtils.showInformationInChat(Objects.requireNonNull(player), TextFormatting.WHITE + "[" + TextFormatting.GREEN + id + TextFormatting.WHITE + "]" +
                " Module Enabled !");

        return 0;
    }

    @CommandHandler(value = "disable", parameters = {CommandParameters.STRING})
    public int handleDisable(CommandContext<CommandSource> context, String id) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();

        this.kamiModulesManager.disableModule(id);

        PlayerUtils.showInformationInChat(Objects.requireNonNull(player), TextFormatting.WHITE + "[" + TextFormatting.GREEN + id + TextFormatting.WHITE + "]" +
                " Module Disabled !");

        return 0;
    }
}
