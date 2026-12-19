/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.apZ;

public enum aqa {
    SULPHUR_SKITTER("Sulphur Skitter", 40, 60, 80, 120),
    OBFUSCATED_FISH_1("Obfuscated 1", 16, 24, 32, 48),
    STEAMING_HOT_FLOUNDER("Steaming Hot Flounder", 20, 28, 40, 60),
    GUSHER("Gusher", 32, 48, 64, 96),
    BLOBFISH("Blobfish", 4, 8, 12, 16),
    OBFUSCATED_FISH_2("Obfuscated 2", 40, 60, 80, 120),
    SLUGFISH("Slugfish", 40, 60, 80, 120),
    FLYFISH("Flyfish", 32, 48, 64, 96),
    OBFUSCATED_FISH_3("Obfuscated 3", 400, 700, 1000, 1300),
    LAVA_HORSE("Lavahorse", 12, 16, 20, 24),
    MANA_RAY("Mana Ray", 40, 60, 80, 120),
    VOLCANIC_STONEFISH("Volcanic Stonefish", 20, 28, 40, 60),
    VANILLE("Vanille", 80, 120, 160, 240),
    SKELETON_FISH("Skeleton Fish", 32, 48, 64, 96),
    MOLDFIN("Moldfin", 32, 48, 64, 96),
    SOUL_FISH("Soul Fish", 32, 48, 64, 96),
    KARATE_FISH("Karate Fish", 40, 60, 80, 120),
    GOLDEN_FISH("Golden Fish", 400, 700, 1000, 1300);

    private final String sackName;
    private final EnumMap<apZ, Integer> filletPerTier;

    private aqa(String string2, int n3, int n4, int n5, int n6) {
        this.sackName = string2;
        this.filletPerTier = new EnumMap(apZ.class);
        this.filletPerTier.put(apZ.BRONZE, n3);
        this.filletPerTier.put(apZ.SILVER, n4);
        this.filletPerTier.put(apZ.GOLD, n5);
        this.filletPerTier.put(apZ.DIAMOND, n6);
    }

    private String getSackName() {
        return this.sackName;
    }

    public int getFillet(apZ apZ2) {
        return this.filletPerTier.get((Object)apZ2);
    }

    public static Optional<aqa> ofId(String string) {
        try {
            return Optional.of(aqa.valueOf(string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return Optional.empty();
        }
    }

    public static void addSackNames(Map<String, String> map) {
        for (aqa aqa2 : aqa.values()) {
            for (apZ apZ2 : apZ.values()) {
                map.put(aqa2.getSackName() + " " + (Object)((Object)apZ2), aqa2.name() + "_" + (Object)((Object)apZ2));
            }
        }
    }
}

