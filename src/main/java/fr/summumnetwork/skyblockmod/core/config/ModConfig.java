package fr.summumnetwork.skyblockmod.core.config;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.DistExecutor;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class ModConfig {

    /* Client */
    public static ForgeConfigSpec CLIENT_SPECS;
    public static Client CLIENT;

    /* Server */
    public static ForgeConfigSpec SERVER_SPECS;

    static {
        /* Client */
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            final Pair<Client, ForgeConfigSpec> clientPair = new ForgeConfigSpec.Builder().configure(Client::new);
            CLIENT_SPECS = clientPair.getRight();
            CLIENT = clientPair.getLeft();
        });
    }

    public static class Client {

        private Client(@NotNull ForgeConfigSpec.Builder builder) {

            /*
             *
             * Client configurations
             *
             * */

            builder.comment(" SummumSkyblockMod client configuration ! ")
                    .push("client");

            builder.pop();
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
