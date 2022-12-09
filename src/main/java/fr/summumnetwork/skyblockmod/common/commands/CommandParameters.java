package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.arguments.EntityArgument;

import java.util.ArrayList;

public enum CommandParameters {

    STRING(Lists.newArrayList("string", "as"), StringArgumentType.string()),
    INT(Lists.newArrayList("int"), IntegerArgumentType.integer()),
    FLOAT(Lists.newArrayList("float"), FloatArgumentType.floatArg()),
    PLAYER(Lists.newArrayList("player"), EntityArgument.players());

    final ArrayList<String> variants;
    final ArgumentType type;

    CommandParameters(ArrayList<String> variants, ArgumentType type) {
        this.variants = variants;
        this.type = type;
    }

    public ArrayList<String> getVariants() {
        return variants;
    }

    public ArgumentType getType() {
        return type;
    }
}
