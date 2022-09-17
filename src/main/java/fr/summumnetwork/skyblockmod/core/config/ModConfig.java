package fr.summumnetwork.skyblockmod.core.config;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.kami.modules.IKamiModule;
import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class ModConfig {

    public static final ForgeConfigSpec CLIENT_SPECS;
    public static final Client CLIENT;

    static {
        final Pair<Client, ForgeConfigSpec> clientPair = new ForgeConfigSpec.Builder().configure(Client::new);
        CLIENT_SPECS = clientPair.getRight();
        CLIENT = clientPair.getLeft();
    }

    public static class Client {
        private Map<Class<? extends IKamiModule>, ForgeConfigSpec.BooleanValue> modules = new HashMap<Class<? extends IKamiModule>, ForgeConfigSpec.BooleanValue>();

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

            builder.comment(" Hello, I'm Kami and this is my config ")
                    .push("kami");

            try {
                KamiManager.kamiModules.forEach((module, isActive) -> {
                    try {
                        IKamiModule kamiModule = module.newInstance();

                        modules.put(module, builder.comment("State of " + kamiModule.getModuleName())
                                .define(kamiModule.getModuleName(), false));

                    } catch (InstantiationException | IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                });

            } catch (Exception e) {
                e.printStackTrace();
            }

            builder.pop();
        }
        public Map<Class<? extends IKamiModule>, ForgeConfigSpec.BooleanValue> getModules() {
            return this.modules;
        }
    }
}
