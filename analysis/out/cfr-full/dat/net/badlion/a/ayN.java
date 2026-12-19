/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.axS;
import net.badlion.a.ayo;
import net.badlion.a.ayt;
import net.badlion.clientcommon.util.Pair;

public abstract class ayn {
    private static final Pair<String, Class<ayn>>[] cny = new Pair[]{Pair.of("BLC", ayo.class), Pair.of("CSV", ayt.class)};
    protected final Collection<axS> cnz;

    public static Pair<String, Class<ayn>>[] bmL() {
        return cny;
    }

    public ayn(Collection<axS> collection) {
        this.cnz = collection;
    }

    public abstract String bmM();
}

