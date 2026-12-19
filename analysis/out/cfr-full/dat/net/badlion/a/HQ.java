/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Hp;
import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.Kd;
import net.badlion.a.XG;
import net.badlion.a.Xv;
import net.badlion.a.aCN;
import net.badlion.a.agO;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.uc;
import net.badlion.a.yM;

public class Hq
extends Hp<Hq> {
    private List<agO> ajg = new ArrayList<agO>();
    private boolean ajh = false;
    private int aji = -1;

    public Hq() {
        super(null, true);
        this.a(Kc.KEY_PRESS, Kc.MOUSE_CLICK, Kc.MOUSE_DOUBLE_CLICK);
    }

    @Override
    public void f(IR iR2) {
        float f2;
        float f3 = this.width / this.aeR;
        float f4 = 10.0f;
        float f5 = this.y + this.height - f4 - 1.0f;
        db.iW.adZ();
        db.iW.adT();
        for (Long object : db.getInstance().fC().ayk().aCi()) {
            float agO2 = (float)object.longValue() / 1000.0f;
            float aCN2 = this.x + agO2 * f3 - this.height / 2.0f;
            gI.a(aCN2, this.y, this.height, this.height, aCN.afV, gP.xk);
        }
        int n2 = 0;
        for (agO agO3 : this.ajg) {
            aCN f10 = this.aji == n2 ? new aCN().dL(0.5f) : new aCN();
            f2 = (float)agO3.getTime() / 1000.0f;
            if (f2 < this.aeR) {
                float f6 = this.x + f2 * f3 - f4 / 2.0f;
                gI.a(f6, f5, f4, f4, f10, gP.xj);
            }
            ++n2;
        }
        if (this.aji >= 0 && this.aji < this.ajg.size() && this.ajh) {
            if (db.minecraft.cG(0)) {
                float f7 = db.minecraft.kY();
                agO agO2 = this.ajg.get(this.aji);
                float f8 = XG.v((f7 - this.x) / this.width, 0.0f, 1.0f);
                f2 = this.aeQ + (this.aeR - this.aeQ) * f8;
                agO2.eW((int)(f2 * 1000.0f));
            } else {
                this.ajh = false;
            }
        }
    }

    @Override
    public boolean a(int n2, int n3, int n4, Kd.a a2) {
        if (a2 == Kd.a.PRESS || a2 == Kd.a.DRAG) {
            float f2 = 10.0f;
            int n5 = 0;
            for (agO agO2 : this.ajg) {
                float f3 = this.x + (float)agO2.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                float f4 = this.y + this.height - f2 - 1.0f;
                if (Math.abs(f3 - (float)n2) < f2 && Math.abs(f4 - (float)n3) < f2) {
                    this.aji = n5;
                    this.ajh = a2 == Kd.a.DRAG;
                    return true;
                }
                ++n5;
            }
            this.aji = -1;
            this.ajh = false;
        }
        return super.a(n2, n3, n4, a2);
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        return this.H(n2, n3);
    }

    @Override
    public boolean n(int n2, int n3, int n4) {
        float f2 = 10.0f;
        int n5 = 0;
        for (agO agO2 : this.ajg) {
            float f3 = this.x + (float)agO2.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            float f4 = this.y + this.height - f2 - 1.0f;
            if (Math.abs(f3 - (float)n2) < f2 && Math.abs(f4 - (float)n3) < f2) {
                this.aji = n5;
                db.getInstance().fI().a((yM)new uc(this.ajg.get(this.aji)), true);
                return true;
            }
            ++n5;
        }
        return super.n(n2, n3, n4);
    }

    @Override
    public boolean d(char c2, int n2) {
        if (this.aji >= 0 && this.aji < this.ajg.size() && n2 == db.jG.j(Xv.a.KEY_DELETE)) {
            this.ajg.remove(this.aji);
            this.aji = -1;
            this.ajh = false;
        }
        return super.d(c2, n2);
    }

    public void q(List<agO> list) {
        this.ajg = list;
    }
}

