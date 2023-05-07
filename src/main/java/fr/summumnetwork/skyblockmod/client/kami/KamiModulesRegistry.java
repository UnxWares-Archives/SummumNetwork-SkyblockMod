package fr.summumnetwork.skyblockmod.client.kami;

import fr.summumnetwork.skyblockmod.client.kami.impl.TestKamiModule;

import java.util.stream.Stream;

public enum KamiModulesRegistry {

    TEST("test_module", TestKamiModule.class);

    private final String id;
    private final KamiModule kamiModule;

    KamiModulesRegistry(String id, Class<? extends KamiModule> module) {
        this.id = id;

        try {
            this.kamiModule = module.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public String getId() {
        return id;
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
