/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.WJ;
import net.badlion.a.db;

public enum alh {
    FANCY_GREEN(16, 16),
    FANCY_WHITE(16, 16),
    FANCY_CROSS(16, 16),
    FANCY_UNKNOWN(16, 16),
    HIGHRES_GREEN(21, 22),
    HIGHRES_WHITE(21, 22),
    HIGHRES_CROSS(21, 22),
    HIGHRES_UNKNOWN(21, 22),
    HYPIXEL_OLD_GREEN(7, 7),
    HYPIXEL_OLD_WHITE(8, 8),
    HYPIXEL_OLD_CROSS(8, 8),
    HYPIXEL_OLD_UNKNOWN(7, 7),
    HYPIXEL_NEW_GREEN(18, 18),
    HYPIXEL_NEW_WHITE(18, 18),
    HYPIXEL_NEW_CROSS(8, 8),
    HYPIXEL_NEW_UNKNOWN(10, 18),
    VANILLA_MAP_PLAYER(5, 7);

    private final int imgWidth;
    private final int imgHeight;
    private final WJ image;

    private alh(int n3, int n4) {
        this.imgWidth = n3;
        this.imgHeight = n4;
        this.image = db.jd.n("skyblockaddons", "dungeon/map_icon/" + this.name().toLowerCase(Locale.ROOT) + ".png");
    }

    public WJ getImage() {
        return this.image;
    }

    public int getTextureWidth() {
        return this.imgWidth;
    }

    public int getTextureHeight() {
        return this.imgHeight;
    }
}

