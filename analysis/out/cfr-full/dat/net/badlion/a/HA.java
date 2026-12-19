/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ab;
import net.badlion.a.Kc;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gM;
import net.badlion.a.uT;

public class HA
extends Ab<HA> {
    protected final uT aju;
    protected boolean Hx = false;
    protected boolean selected = false;

    public HA(uT uT2) {
        this.aju = uT2;
        this.a(Kc.RENDER, Kc.MOUSE_HOVER, Kc.MOUSE_CLICK);
        this.bT("resource-pack-element-hover");
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        boolean bl2 = super.m(n2, n3, n4);
        if (!bl2 && !this.selected && this.H(n2, n3)) {
            this.selected = true;
            bl2 = true;
            this.aju.l(this);
        }
        return bl2;
    }

    @Override
    public boolean d(int n2, int n3, boolean bl2) {
        if (bl2) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n2, n3);
        return this.Hx;
    }

    @Override
    protected aCN d(gM<?> gM2) {
        if (db.eX() && this.FR()) {
            return gM2.oh();
        }
        return super.d(gM2);
    }

    public boolean FR() {
        return this.Hx;
    }

    public void FS() {
        this.selected = false;
    }

    public void focus() {
        this.selected = true;
    }
}

