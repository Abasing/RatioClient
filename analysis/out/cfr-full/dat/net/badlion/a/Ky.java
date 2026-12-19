/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aBV;
import net.badlion.a.aFJ;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.ed;
import net.badlion.a.kA;
import net.badlion.a.kr;
import net.badlion.a.kz;

public class ky
extends kr {
    @aBV
    public static final String CR = LC.b("Spray Wheel", new Object[0]);

    public ky() {
        super(false, aNH.SPRAY);
    }

    @Override
    protected void qA() {
        this.CL.f(new kz(this));
    }

    @Override
    protected void qB() {
        this.CM.f(new kA(this));
    }

    @Override
    public String aH(String string) {
        ed ed2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        aFJ aFJ2 = ed2.Z(string);
        if (aFJ2 != null) {
            return aFJ2.getKey();
        }
        return null;
    }

    @Override
    public void am(int n2) {
        ed ed2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        db.getInstance().eY().bsE().a(ed2.W(n2));
    }
}

