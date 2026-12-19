/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.text.WordUtils
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.WJ;
import net.badlion.a.db;
import org.apache.commons.lang3.text.WordUtils;

public enum asl {
    WITHER,
    SPIDER,
    UNDEAD,
    DRAGON,
    GOLD,
    DIAMOND,
    ICE,
    CRIMSON;

    private final String niceName = WordUtils.capitalizeFully((String)this.name());
    private final WJ resourceLocation = db.jd.n("skyblockaddons", "essences/" + this.name().toLowerCase(Locale.US) + ".png");

    public static asl fromName(String string) {
        for (asl asl2 : asl.values()) {
            if (!asl2.niceName.equals(string)) continue;
            return asl2;
        }
        return null;
    }

    public WJ getResourceLocation() {
        return this.resourceLocation;
    }
}

