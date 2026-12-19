/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.pa;
import net.badlion.a.pc;
import net.badlion.a.pd;
import net.badlion.a.pe;
import net.badlion.a.pf;
import net.badlion.a.pg;
import net.badlion.a.ph;

public enum oY {
    PLAYER(LC.cW("Player"), pf.class),
    OVERALL(LC.cW("Overall"), pe.class),
    SLAYER(LC.cW("Slayer"), pg.class),
    CRIMSON_ISLE(LC.cW("Crimson Isles"), pa.class),
    LOADING("", pc.class),
    NO_STATS_FOUND("", pd.class);

    private final String fancyName;
    private final Class<? extends ph> providerClass;

    private oY(String string2, Class<? extends ph> clazz) {
        this.fancyName = string2;
        this.providerClass = clazz;
    }

    public Class<? extends ph> getProviderClass() {
        return this.providerClass;
    }

    public String getFancyName() {
        return LC.translate(this.fancyName, new Object[0]);
    }
}

