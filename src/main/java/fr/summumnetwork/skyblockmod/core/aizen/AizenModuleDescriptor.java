package fr.summumnetwork.skyblockmod.core.aizen;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface AizenModuleDescriptor {

    public String id() default "";
    public String version() default "";
    public AizenModuleSide side() default AizenModuleSide.NULL;
}
