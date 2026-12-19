/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.aND;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.gG;
import net.badlion.a.gq;
import net.badlion.a.gv;
import net.badlion.a.lB;
import net.badlion.a.nc;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.ap;

public class gz {
    private final aND sE = new aND(0.0f, 5.0f);
    private final aCN sF = new aCN(-1);
    private boolean enabled = true;
    private f sG;

    public void z(int n2, int n3) {
        if (!this.enabled) {
            return;
        }
        if (this.sG != null) {
            nc nc2;
            double d2 = this.sG.getX();
            double d3 = this.sG.getY();
            dE dE2 = db.getInstance().fu();
            dE2.ia().setValue(true);
            db.getInstance().fI().l(lB.qS());
            db.getInstance().fD().mV().a(new gq(this.sG, -((double)n2 - d2), -((double)n3 - d3)));
            gv gv2 = db.getInstance().fD();
            if (gv2.mV().v(n2, n3) && (nc2 = db.getInstance().fI().r(nc.rb())) != null) {
                if (nc2.sm() == null) {
                    nc2.sa();
                } else {
                    nc2.sl();
                }
            }
        }
    }

    public void c(int n2, int n3, boolean bl2) {
        if (!this.enabled) {
            return;
        }
        this.sG = !bl2 ? this.A(n2, n3) : null;
    }

    public void render() {
        dE dE2;
        int n2;
        int n3;
        int n4;
        int n5;
        if (!this.enabled) {
            return;
        }
        if (this.sG != null) {
            int n6 = (int)this.sG.getX();
            int n7 = (int)this.sG.getY();
            int n8 = (int)this.sG.getWidth();
            n5 = (int)this.sG.getHeight();
            n4 = -1988048;
            db.iW.aes();
            db.iW.s(n6, n7, 0.0f);
            db.iY.a(-1.0, -1.0, (double)(n8 + 1), (double)(n5 + 1), 0x33FFFFFF);
            db.iY.a(0.0, -1.0, (double)n8, 0.0, n4);
            db.iY.a(-1.0, 0.0, 0.0, (double)n5, n4);
            db.iY.a((double)n8, 0.0, (double)(n8 + 1), (double)n5, n4);
            db.iY.a(0.0, (double)n5, (double)n8, (double)(n5 + 1), n4);
            db.iW.aet();
            n3 = yQ.aD(db.minecraft.kY());
            n2 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
            gv gv2 = db.getInstance().fD();
            gv2.mW().a(this.sG, n3, n2);
        }
        if ((dE2 = db.getInstance().fu()).ia().isFalse()) {
            this.sF.dL(this.sE.bHo().floatValue());
            for (f f2 : db.getInstance().getWrapper().getModProfileManager().aon().cr()) {
                n5 = (int)f2.getX();
                n4 = (int)f2.getY();
                n3 = (int)f2.getWidth();
                n2 = (int)f2.getHeight();
                int n9 = this.sF.brc();
                int n10 = 2;
                db.iW.aes();
                db.iW.s(n5, n4, 0.0f);
                db.iY.a((double)(-n10), (double)(-n10), (double)(n3 + n10), 0.0, n9);
                db.iY.a((double)(-n10), 0.0, 0.0, (double)n2, n9);
                db.iY.a((double)n3, 0.0, (double)(n3 + n10), (double)n2, n9);
                db.iY.a((double)(-n10), (double)n2, (double)(n3 + n10), (double)(n2 + n10), n9);
                db.iW.aet();
            }
            this.sE.update();
            if (this.sE.isFinished()) {
                this.sE.g(Float.valueOf(this.sE.bHp().floatValue() > 0.0f ? 0.0f : 1.0f));
            }
        }
    }

    private f A(int n2, int n3) {
        for (f f2 : db.getInstance().getWrapper().getModProfileManager().aon().cr()) {
            if (!ap.b(n2, n3, (double)f2.getX(), f2.getY(), (double)f2.getWidth(), f2.getHeight())) continue;
            return f2;
        }
        return null;
    }

    public gG.a B(int n2, int n3) {
        if (!this.enabled) {
            return null;
        }
        if (this.sG != null) {
            if (this.C(n2, n3)) {
                return gG.a.HAND;
            }
            return gG.a.MOVE;
        }
        return null;
    }

    private boolean C(int n2, int n3) {
        gv gv2 = db.getInstance().fD();
        float f2 = gv2.j(this.sG.getY(), this.sG.getHeight());
        int n4 = gv2.mY();
        int n5 = (int)this.sG.getX() + gv2.mZ();
        int n6 = (int)(this.sG.getX() + this.sG.getWidth()) - gv2.mZ() - n4;
        return ap.b(n2, n3, (double)n5, f2, (double)n4, n4) || ap.b(n2, n3, (double)n6, f2, (double)n4, n4);
    }

    public void setEnabled(boolean bl2) {
        this.enabled = bl2;
    }
}

