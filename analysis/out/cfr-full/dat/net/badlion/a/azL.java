/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aBN;

@aBN
public enum azl {
    ABUSIVE_LANGUAGE(LC.cW("Abusive language")),
    HARASSMENT(LC.cW("Harassment")),
    RUDE_LANGUAGE(LC.cW("Rude language")),
    TROLLING(LC.cW("Trolling"));

    private final String string;

    private azl(String string2) {
        this.string = string2;
    }

    public String getLocalizedName() {
        return LC.translate(this.string, new Object[0]);
    }
}

