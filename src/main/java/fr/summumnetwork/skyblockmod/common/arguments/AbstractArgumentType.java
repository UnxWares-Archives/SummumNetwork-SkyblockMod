package fr.summumnetwork.skyblockmod.common.arguments;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class AbstractArgumentType<T> implements ArgumentType<T> {

    public abstract AbstractArgumentType<T> instance();

    @Override
    public T parse(StringReader reader) throws CommandSyntaxException {
        return parseValue(reader);
    }

    protected abstract T parseValue(StringReader reader) throws CommandSyntaxException;

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        if (!(context.getSource() instanceof CommandSource)) return Suggestions.empty();


        return suggestValues(context, builder);
    }

    protected abstract CompletableFuture<Suggestions> suggestValues(CommandContext<?> context, SuggestionsBuilder builder);

    public abstract Object getValue(final CommandContext<CommandSource> context, final String name) throws CommandSyntaxException;

    @Override
    public Collection<String> getExamples() {
        return ArgumentType.super.getExamples();
    }

    public abstract boolean isOptional();
}
