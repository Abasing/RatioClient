/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.amu;

public class amg {
    public static final amg bxj = new amg(false, false, amu.NONE, false);
    @aBP
    private final boolean aote;
    @aBP
    private final boolean etherwarp;
    @aBP
    private final amu pickaxeTier;
    @aBP
    private final boolean pearls;

    public amg(boolean bl2, boolean bl3, boolean bl4) {
        this(bl2, bl3, amu.NONE, bl4);
    }

    public amg(boolean bl2, boolean bl3, amu amu2, boolean bl4) {
        this.aote = bl2;
        this.etherwarp = bl3;
        this.pickaxeTier = amu2;
        this.pearls = bl4;
    }

    public static amg a(amg amg2, amg amg3) {
        if (amg2.pearls != amg3.pearls) {
            return amg2.pearls ? amg2 : amg3;
        }
        if (amg2.etherwarp != amg3.etherwarp) {
            return amg2.etherwarp ? amg2 : amg3;
        }
        if (amg2.aote != amg3.aote) {
            return amg2.aote ? amg2 : amg3;
        }
        if (amg2.pickaxeTier.ordinal() != amg3.pickaxeTier.ordinal()) {
            return amg2.pickaxeTier.ordinal() > amg3.pickaxeTier.ordinal() ? amg2 : amg3;
        }
        return amg2;
    }

    public boolean c(amg amg2) {
        if (this.pearls && !amg2.pearls) {
            return false;
        }
        if (this.aote && !amg2.aote) {
            return false;
        }
        return !this.etherwarp || amg2.etherwarp;
    }

    public boolean d(amg amg2) {
        if (amg2.pearls && !this.pearls) {
            return false;
        }
        if (amg2.etherwarp && !this.etherwarp) {
            return false;
        }
        if (amg2.aote && !this.aote) {
            return false;
        }
        if (this.pickaxeTier == amu.NONE && amg2.pickaxeTier == amu.ANY) {
            return false;
        }
        return amg2.pickaxeTier.ordinal() <= this.pickaxeTier.ordinal() + 1;
    }

    public boolean equals(Object object) {
        if (!(object instanceof amg)) {
            return false;
        }
        amg amg2 = (amg)object;
        return amg2.etherwarp == this.etherwarp && amg2.aote == this.aote && amg2.pickaxeTier == this.pickaxeTier;
    }

    public amu aML() {
        return this.pickaxeTier;
    }

    public amg b(amu amu2) {
        return new amg(this.aote, this.etherwarp, amu2, this.pearls);
    }

    public amg fw(boolean bl2) {
        return new amg(this.aote, bl2, this.pickaxeTier, this.pearls);
    }

    public amg fx(boolean bl2) {
        return new amg(bl2, this.etherwarp, this.pickaxeTier, this.pearls);
    }

    public amg fy(boolean bl2) {
        return new amg(this.aote, this.etherwarp, this.pickaxeTier, bl2);
    }

    public boolean aMR() {
        return this.etherwarp;
    }

    public boolean aMS() {
        return this.aote;
    }

    public boolean aMT() {
        return this.pearls;
    }
}

