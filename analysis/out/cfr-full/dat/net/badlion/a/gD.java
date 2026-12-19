/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aBP;

@Deprecated
public class gD {
    @aBP
    private boolean adjustable = true;
    @aBP
    private Map<String, a> lockedMods = new HashMap<String, a>();
    @aBP
    private Map<String, a> snappedMods = new HashMap<String, a>();

    public Map<String, a> nc() {
        return this.snappedMods;
    }

    public Map<String, a> nd() {
        return this.lockedMods;
    }

    public static enum a {
        TOP(false, true, 0.0),
        LEFT(true, false, 0.0),
        RIGHT(true, false, 1.0),
        BOTTOM(false, true, 1.0),
        CENTER_HORIZONTAL(false, true, 0.5),
        CENTER_VERTICAL(true, false, 0.5),
        NONE(false, false, 0.0);

        public boolean x;
        public boolean y;
        public double sizeMult;

        private a(boolean bl2, boolean bl3, double d2) {
            this.x = bl2;
            this.y = bl3;
            this.sizeMult = d2;
        }
    }
}

