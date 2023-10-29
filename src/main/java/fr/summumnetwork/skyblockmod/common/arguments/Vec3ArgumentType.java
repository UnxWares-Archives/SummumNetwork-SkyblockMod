package fr.summumnetwork.skyblockmod.common.arguments;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.command.ISuggestionProvider;
import net.minecraft.command.arguments.ILocationArgument;
import net.minecraft.command.arguments.LocalLocationArgument;
import net.minecraft.command.arguments.LocationInput;

import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class Vec3ArgumentType extends AbstractArgumentType<ILocationArgument> {

    @Override
    public AbstractArgumentType<ILocationArgument> instance() {
        return new Vec3ArgumentType();
    }

    @Override
    protected ILocationArgument parseValue(StringReader reader) throws CommandSyntaxException {
        return reader.canRead() && reader.peek() == '^' ? LocalLocationArgument.parse(reader) : LocationInput.parseDouble(reader, true);
    }

    @Override
    protected CompletableFuture<Suggestions> suggestValues(CommandContext<?> context, SuggestionsBuilder builder) {
        String s = builder.getRemaining();
        Collection<ISuggestionProvider.Coordinates> collection;
        if (!s.isEmpty() && s.charAt(0) == '^') {
            collection = Collections.singleton(ISuggestionProvider.Coordinates.DEFAULT_LOCAL);
        } else {
            collection = ((ISuggestionProvider)context.getSource()).getAbsoluteCoordinates();
        }

        return ISuggestionProvider.suggestCoordinates(s, collection, builder, Commands.createValidator(this::parse));
    }

    @Override
    public Object getValue(CommandContext<CommandSource> context, String name) throws CommandSyntaxException {
        return context.getArgument(name, ILocationArgument.class).getPosition(context.getSource());
    }

    @Override
    public boolean isOptional() {
        return false;
    }
}
