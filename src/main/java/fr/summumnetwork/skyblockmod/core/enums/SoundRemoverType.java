package fr.summumnetwork.skyblockmod.core.enums;

import java.util.stream.Stream;

public enum SoundRemoverType {

    TIER1("tier1"),
    TIER2("tier2"),
    TIER3("tier3"),
    TIER4("tier4");

    String id;

    SoundRemoverType(String id) {
        this.id = id;
    }

    public static Stream<SoundRemoverType> stream() {
        return Stream.of(SoundRemoverType.values());
    }

    public String getId() {
        return id;
    }
}
