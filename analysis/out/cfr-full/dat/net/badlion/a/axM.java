/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.axf;
import net.badlion.a.axp;
import net.badlion.a.eJ;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class axm
extends axp {
    private final String clG;

    public axm(axf axf2, String string, String string2) {
        super(axf2, string, a.ADVANCEMENT_COMPLETE);
        this.clG = string2;
    }

    @Override
    protected void f(Event event) {
        eJ eJ2 = (eJ)event;
        if (eJ2.kv().ais().equals(this.clG)) {
            this.complete();
        }
    }
}

