package fr.summumnetwork.skyblockmod.common.arguments;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.command.ISuggestionProvider;
import net.minecraft.command.arguments.ILocationArgument;
import net.minecraft.command.arguments.LocalLocationArgument;
import net.minecraft.command.arguments.LocationInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.server.ServerWorld;

import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class BlockPosArgumentType extends AbstractArgumentType<ILocationArgument> {

    @Override
    public AbstractArgumentType<ILocationArgument> instance() {
        return new BlockPosArgumentType();
    }

    @Override
    protected ILocationArgument parseValue(StringReader reader) throws CommandSyntaxException {
        return (reader.canRead() && reader.peek() == '^' ? LocalLocationArgument.parse(reader) : LocationInput.parseInt(reader));
    }

    @Override
    public boolean isOptional() {
        return false;
    }

    @Override
    public BlockPos getValue(CommandContext<CommandSource> context, String name) throws CommandSyntaxException {
        BlockPos blockpos = context.getArgument(name, ILocationArgument.class).getBlockPos(context.getSource());
        if (!context.getSource().getLevel().hasChunkAt(blockpos)) {
            throw new SimpleCommandExceptionType(new TranslationTextComponent("argument.pos.unloaded")).create();
        } else {
            if (!ServerWorld.isInWorldBounds(blockpos)) {
                throw new SimpleCommandExceptionType(new TranslationTextComponent("argument.pos.outofworld")).create();
            } else {
                return blockpos;
            }
        }
    }

    @Override
    protected CompletableFuture<Suggestions> suggestValues(CommandContext<?> context, SuggestionsBuilder builder) {
        String s = builder.getRemaining();
        Collection<ISuggestionProvider.Coordinates> collection;
        if (!s.isEmpty() && s.charAt(0) == '^') {
            collection = Collections.singleton(ISuggestionProvider.Coordinates.DEFAULT_LOCAL);
        } else {
            collection = ((ISuggestionProvider)context.getSource()).getRelevantCoordinates();
        }

        return ISuggestionProvider.suggestCoordinates(s, collection, builder, Commands.createValidator(this::parse));
    }
}
