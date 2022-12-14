package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.core.permissions.ModPermissions;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.loading.FMLServerLaunchProvider;
import net.minecraftforge.fml.loading.FMLServiceProvider;
import org.codehaus.plexus.util.cli.Arg;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

public class CommandManager {

    private static final CommandRegistry registry = new CommandRegistry();

    public static void registerCommands(CommandDispatcher<CommandSource> dispatcher) {

        //Get all commands from registry
        registry.getCommands().forEach(executor -> {
            //Setup argument builder
            LiteralArgumentBuilder<CommandSource> argumentBuilder = Commands.literal(executor.getName());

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
                   if (details.parameters().length == 0) argumentBuilder.executes((context) -> performCommand(context, details, method, executor));

                   //They are parameters to handle
                   else {
                       ArrayList<CommandParameters> parameters = Lists.newArrayList();

                       parameters.addAll(Arrays.asList(details.parameters()));

                       /*parameters.get(0).getVariants().forEach(variant -> {
                           argumentBuilder.then(Commands.literal(variant));
                       });*/

                       //argumentBuilder.then(generateAllCommandArgument(parameters, details, method, executor));

                       generateAllCommandArgument(argumentBuilder, parameters, details, method, executor);
                   }

               }
            }
            dispatcher.register(argumentBuilder);
        });
    }

    private static ArgumentBuilder generateAllCommandArgument(ArgumentBuilder builder, ArrayList<CommandParameters> parameters, CommandHandler details, Method method, CommandExecutor executor) {
        /*if (parameters.size() == 1) {
            parameters.get(0).getVariants().forEach(variant ->
                    builder.then(Commands.literal(variant).executes(context ->
                            performCommand(context, details, method, executor))));
            return builder;
        }*/

        parameters.get(0).getVariants().forEach(variant -> {
            ArgumentBuilder finalBuilder = Commands.literal(variant);

            for (int i = parameters.size() - 1; i >= 0; i--) {
                if (i == parameters.size() - 1) continue;

                System.out.println(i);
            }



            /*parameters.get(1).getVariants().forEach(bVariant -> {
                ArgumentBuilder newC = Commands.literal(bVariant);
                System.out.println("Step 2");

                parameters.get(2).getVariants().forEach(cVariant -> {
                    ArgumentBuilder newD = Commands.literal(cVariant).executes(context -> performCommand(context, details, method, executor));
                    System.out.println("Step 3");

                    newC.then(newD);
                });

                finalBuilder.then(newC);
            });*/

            builder.then(finalBuilder);
        });

        return builder;

/*
        final ArgumentBuilder lastArg = Commands.argument(parameters.get(parameters.size() - 1).getVariants().get(0), StringArgumentType.string()).executes(context ->
                performCommand(context, details, method, executor));

        ArgumentBuilder middleArg = lastArg;
        ArgumentBuilder firstArg = lastArg;

        for (int i = parameters.size() - 1; i >= 0; i--) {
            if (i == parameters.size() - 1) continue;

            System.out.println(i);

            firstArg = Commands.argument(parameters.get(i).getVariants().get(0), StringArgumentType.string()).then(middleArg);

            middleArg = firstArg;
        }


        return firstArg;*/
    }

    private static ArrayList<ArgumentBuilder<CommandSource, LiteralArgumentBuilder<CommandSource>>> generateAllVariantsOfArgument(CommandParameters parameter, CommandHandler details, Method method, CommandExecutor executor) {
        ArrayList<ArgumentBuilder<CommandSource, LiteralArgumentBuilder<CommandSource>>> variants = Lists.newArrayList();

        for (String variant : parameter.getVariants()) {
            System.out.println("Generating variant : " + variant);

            variants.add(Commands.literal(variant)
                    .executes(context -> performCommand(context, details, method, executor)));
        }

        return variants;
    }

    private static int performCommand(CommandContext<CommandSource> context, CommandHandler details, Method method, CommandExecutor executor) {
        //Verify if player is online
        if (!isPlayerOnline(context)) return 1;

        //Verify permission
        if (!asPlayerPermission(context, details)) return 1;

        //Execute function
        int retValue = 1;

        try {
            retValue = (int) method.invoke(executor.getClass().newInstance(), context);
        } catch (IllegalAccessException | InvocationTargetException | InstantiationException e) {
            throw new RuntimeException(e);
        }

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
            if (!ModPermissions.asPlayerPermission(player.getStringUUID(), details.permission())) {
                MessageUtils.send(player, "Vous n'avez pas les perms");
                return false;
            }
        }
        return true;
    }
}