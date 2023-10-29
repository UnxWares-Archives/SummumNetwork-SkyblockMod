package fr.summumnetwork.skyblockmod.server.utils.gson;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface GsonExclude {
}
