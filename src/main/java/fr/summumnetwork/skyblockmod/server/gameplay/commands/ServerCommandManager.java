package fr.summumnetwork.skyblockmod.server.gameplay.commands;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.aizen.AizenModule;
import fr.summumnetwork.skyblockmod.core.aizen.AizenModuleDescriptor;
import fr.summumnetwork.skyblockmod.core.aizen.AizenModuleSide;
import fr.summumnetwork.skyblockmod.core.utils.ClassFinder;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.command.arguments.BlockPosArgument;
import net.minecraft.command.arguments.EntityArgument;
import net.minecraft.command.arguments.Vec3Argument;
import net.minecraft.entity.player.PlayerEntity;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@AizenModuleDescriptor(id = "commands_server", version = "1.0", side = AizenModuleSide.SERVER)
public class ServerCommandManager implements AizenModule {

    private static final ArrayList<CommandExecutor> commands = Lists.newArrayList();

    @Override
    public void onLoad() {
        List<Class<? extends CommandExecutor>> commandExecutors = Lists.newArrayList();

        try {
            List<Class<?>> classes = ClassFinder.getClassesInPackage("fr.summumnetwork.skyblockmod.server.gameplay.commands.impl");

            classes.forEach(aClass -> {
                if (aClass.isAnnotationPresent(CommandEntry.class) && CommandExecutor.class.isAssignableFrom(aClass))
                    commandExecutors.add((Class<? extends CommandExecutor>) aClass);
            });
        } catch (IOException | ClassNotFoundException e) {
            SkyblockMod.LOGGER.error("[CommandManager] SEVERE ERROR FAILED TO LOAD CLASSES !");
            throw new RuntimeException(e);
        }

        commandExecutors.forEach(aClass -> {
            CommandEntry entry = aClass.getAnnotation(CommandEntry.class);

            if (entry == null) return;

            try {
                CommandExecutor executor = aClass.newInstance();
                commands.add(executor);
            } catch (InstantiationException | IllegalAccessException e) {
                SkyblockMod.LOGGER.error("[CommandManager] Failed to load command: " + aClass.getName());
            }

        });
    }

    public static void registerCommands(CommandDispatcher<CommandSource> dispatcher) {
        commands.forEach(command -> ServerCommandManager.registerCommand(dispatcher, command));
    }

    public static void registerCommand(CommandDispatcher<CommandSource> dispatcher, CommandExecutor executor) {
        //Setup argument builder
        LiteralArgumentBuilder<CommandSource> argumentBuilder = Commands.literal(executor.getName());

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
                    ArrayList<CommandParameters> parameters = Lists.newArrayList();

                    parameters.addAll(Arrays.asList(details.parameters()));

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
                ArrayList<CommandParameters> parameters = Lists.newArrayList();

                parameters.addAll(Arrays.asList(details.parameters()));

                argumentBuilder.then(Commands.literal(name).then(genCommand(parameters, details, method, executor)));
            }
        }));

        dispatcher.register(argumentBuilder);
    }

    private static ArgumentBuilder genCommand(ArrayList<CommandParameters> parameters, CommandHandler details, Method method, CommandExecutor executor) {
        //Get last Possible parameter
        final CommandParameters lastParam = parameters.get(parameters.size() -1);

        //Create a Builder from the last parameter
        ArgumentBuilder lastPotentialArg = Commands.argument(String.valueOf(parameters.size() - 1), lastParam.getType()).suggests((ctx, sugBuild) ->
                buildSuggestions(ctx, sugBuild, lastParam)
        ).executes(ctx -> performCommand(ctx, parameters, details, method, executor));
        
        ArgumentBuilder lastArg = null;

        if (lastParam.isOptional()) {
            try {
                CommandParameters beforeLastArg = parameters.get(parameters.size() - 2);

                lastArg = Commands.argument(String.valueOf(parameters.size() - 2), beforeLastArg.getType()).suggests((ctx, sugBuild) ->
                                buildSuggestions(ctx, sugBuild, parameters.get(parameters.size() - 2))
                        ).executes(ctx -> performCommand(ctx, parameters, details, method, executor))
                        .then(lastPotentialArg);
            } catch (ArrayIndexOutOfBoundsException e) {
                SkyblockMod.LOGGER.error("[CommandManager] An error occurred on loading " + executor.getName() + ": last parameter cannot be optional if is single");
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
            CommandParameters currentParam = parameters.get(i);

            //Replace firstArg by the current param
            firstArg = Commands.argument(String.valueOf(i), currentParam.getType())
                    .suggests((ctx, sugBuild) -> buildSuggestions(ctx, sugBuild, currentParam))
                    .then(lastArg);

            //Replace lastArg by firstArg
            lastArg = firstArg;
        }

        //Add firstArg to the builder
        return firstArg;
    }

    private static CompletableFuture<? extends com.mojang.brigadier.suggestion.Suggestions> buildSuggestions(CommandContext<? extends Object> context, SuggestionsBuilder builder, CommandParameters param) {
        if (!param.asCustomVariants()) return param.getType().listSuggestions(context, builder);

        SuggestionsBuilder suggestionsBuilder =
                new SuggestionsBuilder(builder.getInput(), builder.getStart());

        param.getVariants().forEach(suggestionsBuilder::suggest);

        return suggestionsBuilder.buildFuture();
    }

    private static int performCommand(CommandContext<CommandSource> context, ArrayList<CommandParameters> parameters, CommandHandler details, Method method, CommandExecutor executor) {
        //Verify if player is online
        if (!isPlayerOnline(context)) return 1;
        //Verify permission
        if (!asPlayerPermission(context, details)) return 1;

        //Process user Response
        List<Object> responseParam = Lists.newArrayList(context);
        AtomicInteger index = new AtomicInteger();
        AtomicInteger paramErr = new AtomicInteger();

        parameters.forEach(param -> {
            ArgumentType<? extends Object> type = param.getType();

            //Verify type and get the response
            if (type instanceof StringArgumentType){
                try {
                    responseParam.add(StringArgumentType.getString(context, String.valueOf(index.getAndIncrement())));
                } catch (IllegalArgumentException e) {responseParam.add(null); }
            } else if (type instanceof IntegerArgumentType) {
                try {
                    responseParam.add(IntegerArgumentType.getInteger(context, String.valueOf(index.getAndIncrement())));
                } catch (IllegalArgumentException e) {responseParam.add(null);}
            } else if (type instanceof FloatArgumentType) {
                try {
                    responseParam.add(FloatArgumentType.getFloat(context, String.valueOf(index.getAndIncrement())));
                }catch (IllegalArgumentException e) {responseParam.add(null);}
            } else if (type instanceof EntityArgument){
                try {
                    responseParam.add(EntityArgument.getPlayers(context, String.valueOf(index.getAndIncrement())));
                } catch (CommandSyntaxException e) {
                    paramErr.set(1);
                } catch (IllegalArgumentException e) {responseParam.add(null);}
            } else if (type instanceof Vec3Argument) {
                try {
                    responseParam.add(Vec3Argument.getCoordinates(context, String.valueOf(index.getAndIncrement())));
                } catch (IllegalArgumentException e) {responseParam.add(null);}
            } else if (type instanceof BlockPosArgument) {
                try {
                    responseParam.add(BlockPosArgument.getLoadedBlockPos(context, String.valueOf(index.getAndIncrement())));
                } catch (CommandSyntaxException e) {
                    paramErr.set(1);
                } catch (IllegalArgumentException e) {responseParam.add(null);}
            }
        });

        //Execute function
        int retValue = 1;

        try {
            Object[] args = responseParam.toArray();
            retValue = (int) method.invoke(executor.getClass().newInstance(), args);
        } catch (Exception e) {
            if (SkyblockMod.DEBUG_MODE) e.printStackTrace();

            SkyblockMod.LOGGER.error("[CommandManager] An error on executing command " + executor.getName() + ": " + e.getMessage());
            return 1;
        }

        if (paramErr.get() == 1) return 1;
        return retValue;
    }

    private static boolean isPlayerOnline(CommandContext<CommandSource> context) {
        PlayerEntity player = (PlayerEntity) context.getSource().getEntity();

        //Verify if player is online
        if (player == null) return false;
        return true;
    }

    private static boolean asPlayerPermission(CommandContext<CommandSource> context, CommandHandler details) {
        PlayerEntity player = (PlayerEntity) context.getSource().getEntity();

        if (!details.permission().isEmpty()) {
            //TODO PERMISSIONS
        }
        return true;
    }
}