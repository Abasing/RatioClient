/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;

public class atU
extends Ys {
    public atU() {
        super(LC.cW("Clan Wars"), LC.cW("Toggles the GommeHD Clan Wars overlay"), false, new Yv[0]);
        this.iconDimension = new aU(118, 119);
        this.hasModOptions = false;
    }

    @Override
    public void init() {
        this.offsetX = -2;
        super.init();
    }

    @Override
    public void reset() {
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
    }
}

