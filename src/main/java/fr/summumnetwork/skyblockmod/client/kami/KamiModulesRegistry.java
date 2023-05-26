package fr.summumnetwork.skyblockmod.client.kami;

import fr.summumnetwork.skyblockmod.client.kami.impl.TestKamiModule;
import fr.summumnetwork.skyblockmod.client.kami.impl.debug.DebugMenuKamiModule;

import java.util.stream.Stream;

public enum KamiModulesRegistry {

    TEST("test_module", TestKamiModule.class),
    DEBUG_MENU("debug_menu", DebugMenuKamiModule.class, true);

    private final String id;
    private final KamiModule kamiModule;
    private final boolean isDebugModule;

    KamiModulesRegistry(String id, Class<? extends KamiModule> module) {
        this.id = id;
        this.isDebugModule = false;

        try {
            this.kamiModule = module.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    KamiModulesRegistry(String id, Class<? extends KamiModule> module, boolean isDebugModule) {
        this.id = id;
        this.isDebugModule = isDebugModule;

        try {
            this.kamiModule = module.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public String getId() {
        return id;
    }

    public boolean isDebugModule() {
        return isDebugModule;
    }

    public KamiModule getKamiModule() {
        return kamiModule;
    }

    public static Stream<KamiModulesRegistry> stream() {
        return Stream.of(KamiModulesRegistry.values());
    }

    public static KamiModulesRegistry findById(String id) {
        for (KamiModulesRegistry v : values()) {
            if (v.getId().equals(id)) return v;
        }

        return null;
    }
}
