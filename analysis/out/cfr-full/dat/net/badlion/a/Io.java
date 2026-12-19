/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ay;
import net.badlion.a.IR;
import net.badlion.a.Ji;
import net.badlion.a.Kc;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aCN;
import net.badlion.a.gI;
import net.badlion.a.gM;
import net.badlion.a.zI;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.co;

public class Io
extends Ay<Io> {
    private co<Boolean> akS = null;
    private boolean selected = false;

    public Io(Vl vl2) {
        this.d(new zu[]{new zI(vl2).bT("sba-profile-viewer-item")});
    }

    public Io(Vl vl2, String string) {
        this.d(new zu[]{new zI(vl2).bT("sba-profile-viewer-item" + string)});
    }

    public Io(UX uX2) {
        this.c(Kc.TICK);
        this.d(new zu[]{new zI(uX2).bT("sba-profile-viewer-item")});
    }

    public Io(UX uX2, String string) {
        this.c(Kc.TICK);
        this.d(new zu[]{new zI(uX2).bT("sba-profile-viewer-item" + string)});
    }

    public Io(Vg vg2) {
        this.c(Kc.TICK);
        this.d(new zu[]{new zI(vg2).bT("sba-profile-viewer-item")});
    }

    public Io(Vg vg2, String string) {
        this.c(Kc.TICK);
        this.d(new zu[]{new zI(vg2).bT("sba-profile-viewer-item" + string)});
    }

    @Override
    public void a(IR iR2) {
        this.Gn();
        gM<?> gM2 = this.nv();
        aCN aCN2 = this.Yl ? gM2.oh() : gM2.getColor();
        Ji ji2 = gM2.oe();
        if (ji2 != null && ji2.IA()) {
            gI.c(this.x, this.y, this.width, this.height, ji2.IC() ? ji2.IG() : 0.0f, ji2.IE() ? ji2.II() : 0.0f, ji2.ID() ? ji2.IH() : 0.0f, ji2.IF() ? ji2.IJ() : 0.0f, aCN2);
        } else {
            gI.a(this.x, this.y, this.width, this.height, aCN2);
        }
        this.a(gM2.op(), ji2);
    }

    public Io r(co<Boolean> co2) {
        this.akS = co2;
        return this;
    }

    private void Gn() {
        boolean bl2 = this.isSelected();
        if (bl2 != this.selected) {
            this.selected = bl2;
            if (this.selected) {
                this.bT("tab-active");
            } else {
                this.bU("tab-active");
            }
        }
    }

    private boolean isSelected() {
        if (this.akS == null) {
            return false;
        }
        return this.akS.get();
    }
}

