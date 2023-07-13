package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.crate;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import fr.summumnetwork.skyblockmod.core.enums.CrateType;
import fr.summumnetwork.skyblockmod.core.registries.ItemsRegistry;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandParameters;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;

import javax.annotation.Nullable;
import java.util.Objects;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class CrateCommand extends CommandExecutor {

    public CrateCommand() {
        super("crate");
    }

    @CommandHandler(value = "info", parameters = {CommandParameters.BLOCKPOS})
    public int handleInfo(CommandContext<CommandSource> context, BlockPos blockPos) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if (!(Objects.requireNonNull(player).getLevel().getBlockEntity(blockPos) instanceof CrateTile)) {
            PlayerUtils.showInformationInChat(player, ServerResponses.INCORRECT_BLOCK.getMessage());
            return 1;
        }
        CrateTile tile = (CrateTile) Objects.requireNonNull(player).getLevel().getBlockEntity(blockPos);

        if (Objects.requireNonNull(tile).getCrateType() == null) { PlayerUtils.showInformationInChat(player, ServerResponses.INCORRECT_BLOCK.getMessage()); return 1; }

        PlayerUtils.showInformationInChat(player, "============================");
        PlayerUtils.showInformationInChat(player, "    " + TextFormatting.GOLD + tile.getName() + " Crate");
        PlayerUtils.showInformationInChat(player, TextFormatting.GOLD + "# ID: " + TextFormatting.WHITE + tile.getCrateType().getId());
        PlayerUtils.showInformationInChat(player, TextFormatting.GOLD + "# PERMISSION: " + TextFormatting.WHITE + tile.getPermission());
        PlayerUtils.showInformationInChat(player, "----------------------------");

        return 0;
    }

    @CommandHandler(value = "set", parameters = { CommandParameters.BLOCKPOS, CommandParameters.STRING })
    public int handleSet(CommandContext<CommandSource> context, BlockPos blockPos, String pType) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if (!(Objects.requireNonNull(player).getLevel().getBlockEntity(blockPos) instanceof CrateTile)) {PlayerUtils.showInformationInChat(player, ServerResponses.INCORRECT_BLOCK.getMessage()); return 1;}
        CrateTile tile = (CrateTile) Objects.requireNonNull(player).getLevel().getBlockEntity(blockPos);

        for (CrateType type : CrateType.values()) {
            if (type.getId().equals(pType)) tile.setCrate(type);
        }

        return 0;
    }

    @CommandHandler(value = "key", parameters = { CommandParameters.STRING, CommandParameters.OPTIONAL_INT })
    public int handleKey(CommandContext<CommandSource> context, String pType, @Nullable Integer pAmount) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();

        int amount = 1;
        if (pAmount != null) amount = pAmount;

        for (CrateType type : CrateType.values()) {

            if (type.getId().equals(pType)) {
                ItemStack stack = new ItemStack(ItemsRegistry.CRATE_KEY.get(), amount);

                if (stack.getItem() instanceof CrateKeyItem) {
                    CrateKeyItem item = (CrateKeyItem) stack.getItem();

                    item.setType(type, stack);
                    player.addItem(stack);
                }
            }
        }

        return 0;
    }
}
