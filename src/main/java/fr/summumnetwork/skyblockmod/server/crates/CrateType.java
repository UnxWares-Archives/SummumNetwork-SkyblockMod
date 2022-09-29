package fr.summumnetwork.skyblockmod.server.crates;

import java.util.stream.Stream;

public enum CrateType {

    DAILY("daily");

    String id;

    CrateType(String id) {
        this.id = id;
    }

    public static Stream<CrateType> stream() {
        return Stream.of(CrateType.values());
    }

    public String getId() {
        return id;
    }
}
