package fr.summumnetwork.skyblockmod.common.arguments;/*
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

import java.util.concurrent.CompletableFuture;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class OptionalIntegerArgumentType extends AbstractArgumentType<Integer> {

    @Override
    public AbstractArgumentType<Integer> instance() {
        return new OptionalIntegerArgumentType();
    }

    @Override
    protected Integer parseValue(StringReader reader) throws CommandSyntaxException {
        final int start = reader.getCursor();
        final int result = reader.readInt();
        if (result < Integer.MIN_VALUE) {
            reader.setCursor(start);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.integerTooLow().createWithContext(reader, result, Integer.MIN_VALUE);
        }
        if (result > Integer.MAX_VALUE) {
            reader.setCursor(start);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.integerTooHigh().createWithContext(reader, result, Integer.MAX_VALUE);
        }
        return result;
    }

    @Override
    protected CompletableFuture<Suggestions> suggestValues(CommandContext<?> context, SuggestionsBuilder builder) {
        return Suggestions.empty();
    }

    @Override
    public Object getValue(CommandContext<CommandSource> context, String name) throws CommandSyntaxException {
        return context.getArgument(name, Integer.class);
    }

    @Override
    public boolean isOptional() {
        return true;
    }
}
