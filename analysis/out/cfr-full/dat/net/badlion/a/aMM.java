/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;

public enum amm {
    PARTICLES(LC.cW("Particles")),
    LINE(LC.cW("Lines")),
    ARROW(LC.cW("Arrows")),
    LINE_DASHED(LC.cW("Dashed Lines")),
    ARROW_DASHED(LC.cW("Dashed Arrows")),
    NONE(LC.cW("Disabled"));

    private final String displayName;

    private amm(String string2) {
        this.displayName = string2;
    }

    public String getDisplayName() {
        return LC.translate(this.displayName, new Object[0]);
    }
}

