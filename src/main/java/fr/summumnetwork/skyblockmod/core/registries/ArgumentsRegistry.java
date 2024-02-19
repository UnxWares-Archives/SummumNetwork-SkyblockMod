package fr.summumnetwork.skyblockmod.core.registries;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.common.arguments.*;
import net.minecraft.command.arguments.ArgumentSerializer;
import net.minecraft.command.arguments.ArgumentTypes;

public class ArgumentsRegistry {

    public static void register() {
        ArgumentTypes.register("skyblockmod:string", StringArgumentType.class, new ArgumentSerializer<>(StringArgumentType::new));
        ArgumentTypes.register("skyblockmod:integer", IntegerArgumentType.class, new ArgumentSerializer<>(IntegerArgumentType::new));
        ArgumentTypes.register("skyblockmod:optional_integer", OptionalIntegerArgumentType.class, new ArgumentSerializer<>(OptionalIntegerArgumentType::new));
        ArgumentTypes.register("skyblockmod:phrase_string", PhraseStringArgumentType.class, new ArgumentSerializer<>(PhraseStringArgumentType::new));
        ArgumentTypes.register("skyblockmod:blockpos", BlockPosArgumentType.class, new ArgumentSerializer<>(BlockPosArgumentType::new));
        ArgumentTypes.register("skyblockmod:vec3", Vec3ArgumentType.class, new ArgumentSerializer<>(Vec3ArgumentType::new));
        ArgumentTypes.register("skyblockmod:float", FloatArgumentType.class, new ArgumentSerializer<>(FloatArgumentType::new));
    }
}
