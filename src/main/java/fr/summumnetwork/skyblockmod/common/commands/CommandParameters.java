package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.arguments.EntityArgument;

import javax.annotation.Nullable;
import java.util.ArrayList;

public enum CommandParameters {

    STRING(Lists.newArrayList(), StringArgumentType.string()),
    INT(Lists.newArrayList(), IntegerArgumentType.integer()),
    FLOAT(Lists.newArrayList(), FloatArgumentType.floatArg()),
    PLAYER(Lists.newArrayList(), EntityArgument.players()),
    ;

    final ArrayList<String> variants;
    final ArgumentType type;
    final Boolean asCustomVariants;

    CommandParameters(ArrayList<String> variants, ArgumentType type) {
        this.variants = variants;
        this.type = type;
        this.asCustomVariants = false;
    }

    CommandParameters(ArrayList<String> variants, ArgumentType type, Boolean asCustomVariants) {
        this.variants = variants;
        this.type = type;
        this.asCustomVariants = asCustomVariants;
    }

    public ArrayList<String> getVariants() {
        return variants;
    }

    public ArgumentType getType() {
        return type;
    }

    public Boolean getAsCustomVariants() {
        return asCustomVariants;
    }
}
