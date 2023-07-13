package fr.summumnetwork.skyblockmod.server.gameplay.commands;

import com.google.common.collect.Lists;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import net.minecraft.command.arguments.BlockPosArgument;
import net.minecraft.command.arguments.EntityArgument;
import net.minecraft.command.arguments.Vec3Argument;

import java.util.ArrayList;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum CommandParameters {

    STRING(Lists.newArrayList(), StringArgumentType.string()),
    INT(Lists.newArrayList(), IntegerArgumentType.integer()),
    FLOAT(Lists.newArrayList(), FloatArgumentType.floatArg()),
    PLAYER(Lists.newArrayList(), EntityArgument.players()),
    VEC3(Lists.newArrayList(), Vec3Argument.vec3()),
    BLOCKPOS(Lists.newArrayList(), BlockPosArgument.blockPos()),
    OPTIONAL_STRING(Lists.newArrayList(), StringArgumentType.string(), false, true),
    OPTIONAL_INT(Lists.newArrayList(), IntegerArgumentType.integer(), false, true),
    OPTIONAL_FLOAT(Lists.newArrayList(), FloatArgumentType.floatArg(), false, true),
    OPTIONAL_PLAYER(Lists.newArrayList(), EntityArgument.players(), false, true),
    OPTIONAL_VEC3(Lists.newArrayList(), Vec3Argument.vec3(), false, true),
    OPTIONAL_BLOCKPOS(Lists.newArrayList(), BlockPosArgument.blockPos(), false, true),

    YES_OR_NO(Lists.newArrayList("yes", "no"), StringArgumentType.string(), true),
    WARPS_LIST(PositionsDatabase.selectFromTableAndList(PositionsDatabase.selectFromTable("name", "warps"), "list"), StringArgumentType.string(), true),
    WARPS(PositionsDatabase.selectFromTable("name", "warps"), StringArgumentType.string(), true),
    GAMEMODES(Lists.newArrayList("0","1","2","3","survival","creative","adventure","spectator"), StringArgumentType.string(), true)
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
