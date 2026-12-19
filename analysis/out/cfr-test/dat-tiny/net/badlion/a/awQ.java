/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.awP;
import net.badlion.a.awR;
import net.badlion.a.awS;
import net.badlion.a.awT;

public abstract class awQ
extends Enum<awQ> {
    public static final /* enum */ awQ ALL = new awR("All");
    public static final /* enum */ awQ SINGLE_LAYER = new awS("Layers");
    public static final /* enum */ awQ ALL_BELOW = new awT("All below");
    public final String name;
    private static final /* synthetic */ awQ[] $VALUES;

    public static awQ[] values() {
        return (awQ[])$VALUES.clone();
    }

    public static awQ valueOf(String string) {
        return Enum.valueOf(awQ.class, string);
    }

    public abstract boolean shouldUseLayer(awP var1, int var2);

    private awQ(String string2) {
        this.name = string2;
    }

    public static awQ next(awQ awQ2) {
        awQ[] awQArray = awQ.values();
        return awQArray[(awQ2.ordinal() + 1) % awQArray.length];
    }

    /* synthetic */ awQ(String string, int n2, String string2, awR awR2) {
        this(string2);
    }

    static {
        $VALUES = new awQ[]{ALL, SINGLE_LAYER, ALL_BELOW};
    }
}

