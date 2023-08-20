package fr.summumnetwork.skyblockmod.server.gameplay.commands;

import fr.summumnetwork.skyblockmod.common.arguments.AbstractArgumentType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CommandHandler {

    String value() default "";

    String permission() default "";

    Class<? extends AbstractArgumentType>[] parameters() default {};
}
