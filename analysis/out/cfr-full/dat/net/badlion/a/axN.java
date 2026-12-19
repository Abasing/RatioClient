/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XT;
import net.badlion.a.axf;
import net.badlion.a.axp;
import net.badlion.a.fo;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class axn
extends axp {
    private final XT clH;

    public axn(axf axf2, String string, XT xT2) {
        super(axf2, string, a.WORLD_SWITCH);
        this.clH = xT2;
    }

    @Override
    protected void f(Event event) {
        fo fo2 = (fo)event;
        if (fo2.kA().ani() == this.clH) {
            this.complete();
        }
    }
}

