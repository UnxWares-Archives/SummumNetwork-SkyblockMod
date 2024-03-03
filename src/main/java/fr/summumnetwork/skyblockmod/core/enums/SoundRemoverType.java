package fr.summumnetwork.skyblockmod.core.enums;

import java.util.Objects;
import java.util.stream.Stream;

public enum SoundRemoverType {

    TIER1(1),
    TIER2(2),
    TIER3(3),
    TIER4(4);

    Integer id;

    SoundRemoverType(Integer id) {
        this.id = id;
    }

    public static Stream<SoundRemoverType> stream() {
        return Stream.of(SoundRemoverType.values());
    }

    public Integer getId() {
        return id;
    }

    public static SoundRemoverType getTierById(Integer id){
        for (SoundRemoverType v : values()) {
            if (Objects.equals(v.getId(), id)) return v;
        }
        return null;
    }
}
