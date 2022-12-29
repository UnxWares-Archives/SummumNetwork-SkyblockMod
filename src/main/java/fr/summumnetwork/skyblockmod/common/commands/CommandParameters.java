package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.arguments.EntityArgument;

import java.util.ArrayList;

public enum CommandParameters {

    STRING(Lists.newArrayList(), StringArgumentType.string()),
    INT(Lists.newArrayList(), IntegerArgumentType.integer()),
    FLOAT(Lists.newArrayList(), FloatArgumentType.floatArg()),
    PLAYER(Lists.newArrayList(), EntityArgument.players()),
    OPTIONAL_STRING(Lists.newArrayList(), StringArgumentType.string(), false, true),
    OPTIONAL_INT(Lists.newArrayList(), IntegerArgumentType.integer(), false, true),
    OPTIONAL_FLOAT(Lists.newArrayList(), FloatArgumentType.floatArg(), false, true),
    OPTIONAL_PLAYER(Lists.newArrayList(), EntityArgument.players(), false, true),

    ;

    private final ArrayList<String> variants;
    private final ArgumentType type;
    private final Boolean asCustomVariants;
    private final Boolean isOptional;

    CommandParameters(ArrayList<String> variants, ArgumentType type) {
        this.variants = variants;
        this.type = type;
        this.asCustomVariants = false;
        this.isOptional = false;
    }

    CommandParameters(ArrayList<String> variants, ArgumentType type, boolean asCustomVariants) {
        this.variants = variants;
        this.type = type;
        this.asCustomVariants = asCustomVariants;
        this.isOptional = false;
    }

    CommandParameters(ArrayList<String> variants, ArgumentType type, boolean asCustomVariants, boolean isOptional) {
        this.variants = variants;
        this.type = type;
        this.asCustomVariants = asCustomVariants;
        this.isOptional = isOptional;
    }

    public ArrayList<String> getVariants() {
        return variants;
    }

    public ArgumentType getType() {
        return type;
    }

    public Boolean asCustomVariants() {
        return asCustomVariants;
    }

    public Boolean isOptional() {
        return isOptional;
    }
}
