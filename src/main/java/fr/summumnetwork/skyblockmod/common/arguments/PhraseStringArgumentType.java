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

public class PhraseStringArgumentType extends AbstractArgumentType<String> {

    @Override
    public AbstractArgumentType<String> instance() {
        return new PhraseStringArgumentType();
    }

    @Override
    protected String parseValue(StringReader reader) throws CommandSyntaxException {
        final String text = reader.getRemaining();
        reader.setCursor(reader.getTotalLength());
        return text;
    }

    @Override
    protected CompletableFuture<Suggestions> suggestValues(CommandContext<?> context, SuggestionsBuilder builder) {
        return Suggestions.empty();
    }

    @Override
    public Object getValue(CommandContext<CommandSource> context, String name) throws CommandSyntaxException {
        return context.getArgument(name, String.class);
    }

    @Override
    public boolean isOptional() {
        return false;
    }
}
