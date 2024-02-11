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

public class FloatArgumentType extends AbstractArgumentType<Float> {

    @Override
    public AbstractArgumentType<Float > instance() {
        return new FloatArgumentType();
    }

    @Override
    protected Float parseValue(StringReader reader) throws CommandSyntaxException {
        final int start = reader.getCursor();
        final float result = reader.readFloat();
        if (result < Float.MIN_VALUE) {
            reader.setCursor(start);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.integerTooLow().createWithContext(reader, result, Float.MIN_VALUE);
        }
        if (result > Float.MAX_VALUE) {
            reader.setCursor(start);
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.integerTooHigh().createWithContext(reader, result, Float.MAX_VALUE);
        }
        return result;
    }

    @Override
    protected CompletableFuture<Suggestions> suggestValues(CommandContext<?> context, SuggestionsBuilder builder) {
        return Suggestions.empty();
    }

    @Override
    public Object getValue(CommandContext<CommandSource> context, String name) throws CommandSyntaxException {
        return context.getArgument(name, Float.class);
    }

    @Override
    public boolean isOptional() {
        return false;
    }
}
