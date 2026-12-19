/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aBN;

@aBN
public enum axg {
    SET_SEED(LC.cW("Set Seed"), "SS"),
    RANDOM_SEED(LC.cW("Random Seed"), "RS");

    private final String name;
    private final String shortName;

    private axg(String string2, String string3) {
        this.name = string2;
        this.shortName = string3;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }

    public String getShortName() {
        return this.shortName;
    }
}

