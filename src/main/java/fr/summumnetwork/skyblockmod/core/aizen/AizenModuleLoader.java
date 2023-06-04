package fr.summumnetwork.skyblockmod.core.aizen;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.ClassFinder;

import java.io.IOException;
import java.util.List;

public class AizenModuleLoader {

    public void loadClientModules() {
        List<Class<? extends AizenModule>> modules = getModulesClass("fr.summumnetwork.skyblockmod.client");

        loadModules(modules, AizenModuleSide.CLIENT);
    }


    public void loadServerModules() {
        List<Class<? extends AizenModule>> modules = getModulesClass("fr.summumnetwork.skyblockmod.server");

        loadModules(modules, AizenModuleSide.SERVER);
    }

    private void loadModules(List<Class<? extends AizenModule>> modules, AizenModuleSide side) {
        modules.forEach(module -> {
            AizenModuleDescriptor descriptor = module.getAnnotation(AizenModuleDescriptor.class);

            if (descriptor == null) return;
            if (descriptor.side() != side) return;

            SkyblockMod.LOGGER.info("[AizenLoader] Loading module: " + descriptor.id() + " (v" + descriptor.version() + ")");

            try {
                AizenModule aModule = module.newInstance();
                aModule.onLoad();
            } catch (InstantiationException | IllegalAccessException e) {
                SkyblockMod.LOGGER.error("[AizenLoader] Failed to load module: " + descriptor.id());
                throw new RuntimeException(e);
            }
        });
    }

    private List<Class<? extends AizenModule>> getModulesClass(String packageName) {
        List<Class<? extends AizenModule>> modulesClasses = Lists.newArrayList();

        try {
            List<Class<?>> classes = ClassFinder.getClassesInPackage(packageName);

            classes.forEach(aClass -> {
                if (aClass.isAnnotationPresent(AizenModuleDescriptor.class) && AizenModule.class.isAssignableFrom(aClass))
                    modulesClasses.add((Class<? extends AizenModule>) aClass);
            });
        } catch (IOException | ClassNotFoundException e) {
            SkyblockMod.LOGGER.error("[AizenLoader] SEVERE ERROR FAILED TO LOAD CLASSES !");
            throw new RuntimeException(e);
        }
        return modulesClasses;
    }
}
