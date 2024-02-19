package fr.summumnetwork.skyblockmod.server.gameplay.commands;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.AbstractArgumentType;
import fr.summumnetwork.skyblockmod.core.registries.ArgumentsRegistry;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.text.StringTextComponent;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class CommandManager {

    private static final ArrayList<CommandExecutor> commands = Lists.newArrayList();

    public void init() {
        SkyblockMod.LOGGER.info("[CommandManager] Registering arguments !");
        ArgumentsRegistry.register();

        SkyblockMod.LOGGER.info("[CommandManager] Initializing commands !");
        for (CommandRegistry v : CommandRegistry.values()) {
            commands.add(v.getCommand());
        }
    }

    public static void registerCommands(CommandDispatcher<CommandSource> dispatcher) {
        commands.forEach(command -> CommandManager.registerCommand(dispatcher, command));
    }

    public static void registerCommand(CommandDispatcher<CommandSource> dispatcher, CommandExecutor executor) {
        Arrays.stream(executor.getLiterals()).forEach(literal -> {
            //Setup argument builder
            LiteralArgumentBuilder<CommandSource> argumentBuilder = Commands.literal(literal);

            //Setup a Map for multi cmd
            HashMap<Method, String> methodsToCombine = Maps.newHashMap();

            //Get all method of executor
            for (Method method : executor.getClass().getDeclaredMethods()) {

                //Verify and get annotation
                if (!method.isAnnotationPresent(CommandHandler.class)) continue;
                CommandHandler details = method.getAnnotation(CommandHandler.class);

                //Verify if method return statement is a Integer
                if (!method.getReturnType().toString().equals("int")) return;

                //If are not sub commands
                if (details.value().isEmpty()) {
                    //If are not parameters
                    if (details.parameters().length == 0) {
                        argumentBuilder.executes((context) -> performCommand(context, Lists.newArrayList(), details, method, executor));
                    }
                    //They are parameters to handle
                    else {
                        ArrayList<AbstractArgumentType<?>> parameters = Lists.newArrayList();

                        Arrays.stream(details.parameters()).forEach(param -> {
                            try {
                                parameters.add(param.newInstance());
                            } catch (InstantiationException | IllegalAccessException e) {
                                SkyblockMod.LOGGER.error("[CommandManager] Failed to create new argument ", e);
                                throw new RuntimeException(e);
                            }
                        });

                        argumentBuilder.then(genCommand(parameters, details, method, executor));
                    }

                } else {
                    methodsToCombine.put(method, details.value());
                }
            }

            methodsToCombine.forEach(((method, name) -> {

                CommandHandler details = method.getAnnotation(CommandHandler.class);

                if (details.parameters().length == 0) {
                    argumentBuilder.then(Commands.literal(name).executes(context -> performCommand(context, Lists.newArrayList(), details, method, executor)));
                } else {
                    ArrayList<AbstractArgumentType<?>> parameters = Lists.newArrayList();

                    Arrays.stream(details.parameters()).forEach(param -> {
                        try {
                            parameters.add(param.newInstance());
                        } catch (InstantiationException | IllegalAccessException e) {
                            SkyblockMod.LOGGER.error("[CommandManager] Failed to create new argument ", e);
                            throw new RuntimeException(e);
                        }
                    });

                    argumentBuilder.then(Commands.literal(name).then(genCommand(parameters, details, method, executor)));
                }
            }));

            dispatcher.register(argumentBuilder);
        });
    }

    private static ArgumentBuilder genCommand(ArrayList<AbstractArgumentType<?>> parameters, CommandHandler details, Method method, CommandExecutor executor) {
        //Get last Possible parameter
        final AbstractArgumentType lastParam = parameters.get(parameters.size() -1);

        //Create a Builder from the last parameter
        ArgumentBuilder lastPotentialArg = Commands.argument(String.valueOf(parameters.size() - 1), lastParam.instance()).suggests(lastParam::listSuggestions
        ).executes(ctx -> performCommand(ctx, parameters, details, method, executor));

        ArgumentBuilder lastArg = null;

        if (lastParam.isOptional()) {
            try {
                AbstractArgumentType<?> beforeLastArg = parameters.get(parameters.size() - 2);

                lastArg = Commands.argument(String.valueOf(parameters.size() - 2), beforeLastArg.instance()).suggests(
                        parameters.get(parameters.size() - 2)::listSuggestions)
                        .executes(ctx -> performCommand(ctx, parameters, details, method, executor))
                        .then(lastPotentialArg);
            } catch (ArrayIndexOutOfBoundsException e) {
                SkyblockMod.LOGGER.error("[CommandManager] An error occurred on loading " + executor.getLiterals() + ": last parameter cannot be optional if is single");
                return Commands.literal("");
            }
        } else lastArg = lastPotentialArg;

        //Initialize FirstArg builder by LastArg
        ArgumentBuilder firstArg = lastArg;

        //Browse each param
        for (int i = parameters.size() - 1; i >= 0; i--) {
            //Skip last param
            if (i == parameters.size() -1) continue;
            if (parameters.size() - 2 == i && lastParam.isOptional()) continue;

            //Get current param
            AbstractArgumentType<?> currentParam = parameters.get(i);

            //Replace firstArg by the current param
            firstArg = Commands.argument(String.valueOf(i), currentParam.instance())
                    .suggests(currentParam::listSuggestions)
                    .then(lastArg);

            //Replace lastArg by firstArg
            lastArg = firstArg;
        }

        //Add firstArg to the builder
        return firstArg;
    }

    private static int performCommand(CommandContext<CommandSource> context, ArrayList<AbstractArgumentType<?>> parameters, CommandHandler details, Method method, CommandExecutor executor) {
        //Verify if player is online
        if (!isPlayerOnline(context)) return 1;
        //Verify permission
        if (!asPlayerPermission(context, details)) return 1;

        //Process user Response
        List<Object> responseParam = Lists.newArrayList(context);
        AtomicInteger index = new AtomicInteger();
        AtomicInteger paramErr = new AtomicInteger();

        AtomicBoolean paramError = new AtomicBoolean(false);

        parameters.forEach(param -> {
            AbstractArgumentType<?> type = param.instance();

            try {
                responseParam.add(type.getValue(context, String.valueOf(index.getAndIncrement())));
            } catch (CommandSyntaxException e) {
                context.getSource().sendErrorMessage(new StringTextComponent(e.getMessage()));
                paramError.set(true);
            }
        });

        if (paramError.get()) return 0;

        //Execute function
        int retValue = 1;

        try {
            Object[] args = responseParam.toArray();
            retValue = (int) method.invoke(executor.getClass().newInstance(), args);
        } catch (Exception e) {
            if (SkyblockMod.DEBUG_MODE) e.printStackTrace();

            SkyblockMod.LOGGER.error("[CommandManager] An error on executing command " + executor.getLiterals() + ": " + e.getMessage());
            return 1;
        }

        if (paramErr.get() == 1) return 1;
        return retValue;
    }

    private static boolean isPlayerOnline(CommandContext<CommandSource> context) {
        PlayerEntity player = (PlayerEntity) context.getSource().getEntity();

        //Verify if player is online
        return player != null;
    }

    private static boolean asPlayerPermission(CommandContext<CommandSource> context, CommandHandler details) {
        PlayerEntity player = (PlayerEntity) context.getSource().getEntity();

        if (!details.permission().isEmpty()) {
            //TODO PERMISSIONS
        }
        return true;
    }
}