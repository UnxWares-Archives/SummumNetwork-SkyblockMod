package fr.summumnetwork.skyblockmod.core.enums;

import java.util.stream.Stream;

public enum CrateType {

    DAILY("daily"),
    LEGEND("legend");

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
