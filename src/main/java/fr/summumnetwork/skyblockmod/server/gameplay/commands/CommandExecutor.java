package fr.summumnetwork.skyblockmod.server.gameplay.commands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

public class CommandExecutor {

    private final String[] literals;

    public CommandExecutor(String... literals) {
        this.literals = literals;
    }

    public String[] getLiterals() {
        return literals;
    }
}
