package fr.summumnetwork.skyblockmod.core.config;

import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.kami.modules.IKamiModule;
import fr.summumnetwork.skyblockmod.client.kami.modules.IKamiSettings;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.DistExecutor;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;

public class ModConfig {

    /* Client */
    public static ForgeConfigSpec CLIENT_SPECS;
    public static Client CLIENT;

    /* Server */
    public static ForgeConfigSpec SERVER_SPECS;
    public static Server SERVER;

    static {
        /* Client */
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            final Pair<Client, ForgeConfigSpec> clientPair = new ForgeConfigSpec.Builder().configure(Client::new);
            CLIENT_SPECS = clientPair.getRight();
            CLIENT = clientPair.getLeft();
        });

        /* Server */
        DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> () -> {
            final Pair<Server, ForgeConfigSpec> serverPair = new ForgeConfigSpec.Builder().configure(Server::new);
            SERVER_SPECS = serverPair.getRight();
            SERVER = serverPair.getLeft();
        });
    }

    public static class Client {
        private Map<Class<? extends IKamiModule>, ForgeConfigSpec.BooleanValue> kamiModules = new HashMap<Class<? extends IKamiModule>, ForgeConfigSpec.BooleanValue>();
        private Map<Enum, ForgeConfigSpec.BooleanValue> kamiSettings = new HashMap<Enum, ForgeConfigSpec.BooleanValue>();

        private Client(@NotNull ForgeConfigSpec.Builder builder) {

            /*
             *
             * Client configurations
             *
             * */

            builder.comment(" SummumSkyblockMod client configuration ! ")
                    .push("client");

            builder.pop();

            /*
            *
            * Kami configurations
            *
            * */


            // Kami modules start
            builder.comment(" Hello, I'm Kami and this is my config ")
                    .push("kami_modules");


            KamiManager.kamiModules.forEach((module, isActive) -> {
                try {
                    IKamiModule kamiModule = module.newInstance();
                    kamiModules.put(module, builder.comment("State of " + kamiModule.getModuleName())
                            .define(kamiModule.getModuleName(), false));
                } catch (InstantiationException | IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            });

            // Kami modules end
            builder.pop();

            // Kami modules settings start
            builder.push("kami_modules_settings");

            KamiManager.kamiModules.forEach((module, isActive) -> {
                try {
                    IKamiModule kamiModule = module.newInstance();
                    builder.push(kamiModule.getModuleName());

                    if (IKamiSettings.class.isAssignableFrom(module)) {
                        IKamiSettings kamiSettings = (IKamiSettings) module.newInstance();
                        kamiSettings.getModuleSettings().forEach((setting, state) -> {
                            this.kamiSettings.put(setting, builder.comment( "State of " + setting.name() + " setting")
                                    .define(setting.name(), false));
                        });
                    }

                    builder.pop();

                } catch (InstantiationException | IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            });

            // Kami modules settings end
            builder.pop();
        }
        public Map<Class<? extends IKamiModule>, ForgeConfigSpec.BooleanValue> getKamiModules() {
            return this.kamiModules;
        }

        public Map<Enum, ForgeConfigSpec.BooleanValue> getKamiSettings() {
            return kamiSettings;
        }
    }

    public static class Server {

        private Server(@NotNull ForgeConfigSpec.Builder builder) {

            /*
             *
             * Client configurations
             *
             * */

            builder.comment(" SummumSkyblockMod server configuration ! ")
                    .push("server");

            builder.comment("TEst")
                            .define("Starting", "Hello World !");

            builder.pop();

        }
    }
}
