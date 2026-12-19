/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.Hp;
import net.badlion.a.Hq;
import net.badlion.a.IR;
import net.badlion.a.Iq;
import net.badlion.a.Jm;
import net.badlion.a.Kc;
import net.badlion.a.Kd;
import net.badlion.a.MO;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xv;
import net.badlion.a.aCN;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.agT;
import net.badlion.a.agV;
import net.badlion.a.ahC;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahF;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gM;
import net.badlion.a.gP;
import net.badlion.a.sA;
import net.badlion.a.tZ;
import net.badlion.a.ua;
import net.badlion.a.uh;
import net.badlion.a.ui;
import net.badlion.a.uj;
import net.badlion.a.uk;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ap;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class He
extends Hp<He> {
    private static final int aiM = 100;
    public static float aiN = 200.0f;
    private final float aiO = 1.0f;
    private final float Vq;
    private final float multiplier = 3.0f;
    private boolean aiP = false;
    private final List<ahF> aiQ = new ArrayList<ahF>();
    private float Ow;
    private boolean aiR = true;
    private final String aiS;
    private final List<MutableInt> XI = new ArrayList<MutableInt>();

    public He(String string, float f2, Iq.a a2) {
        super(a2, true);
        this.a(Kc.KEY_PRESS, Kc.MOUSE_CLICK, Kc.MOUSE_DOUBLE_CLICK);
        this.aiS = string;
        this.Vq = f2;
        this.D(0.0f, aiN);
        for (int i2 = 0; i2 <= 20; ++i2) {
            this.XI.add(new MutableInt(-1));
        }
    }

    @Override
    public void f(IR iR2) {
        this.g(iR2);
        this.Fy();
        agC agC2 = db.getInstance().fC().ayj().gc(this.aiS);
        if (agC2 == null) {
            return;
        }
        if (this.Fz() != null && this.aiP && this.isSingular()) {
            if (db.minecraft.cG(0)) {
                float f2 = db.minecraft.kY();
                float f3 = XG.v((f2 - this.x) / this.width, 0.0f, 1.0f);
                float f4 = this.aeQ + (this.aeR - this.aeQ) * f3;
                if (this.Fz() instanceof ahD) {
                    ahD ahD2 = (ahD)this.Fz();
                    ahE ahE2 = ahD2.aAV().contains(agD.bdX) ? agC2.aAn() : agC2.aAo();
                    ahD ahD3 = agC2.a(ahE2, ahD2, (int)(f4 * 1000.0f));
                    if (ahD3 != null) {
                        this.a(ahD3);
                    }
                } else if (this.Fz() instanceof ahC) {
                    ahC ahC2 = (ahC)this.Fz();
                    ahC2.setTime((int)(f4 * 1000.0f));
                } else if (this.Fz() instanceof agT) {
                    agT agT2 = (agT)this.Fz();
                    agT2.setTime((long)(f4 * 1000.0f));
                }
            } else {
                this.aiP = false;
            }
        }
    }

    @Override
    public boolean a(int n2, int n3, int n4, Kd.a a2) {
        Object object;
        agC agC2 = db.getInstance().fC().ayj().gc(this.aiS);
        if (agC2 == null) {
            return false;
        }
        float f2 = 5.0f;
        float f3 = this.y + this.height / 4.0f + f2;
        float f4 = this.y + this.height / 2.0f + f2;
        float f5 = this.y + f2;
        float f6 = this.y + this.height / 1.5f + f2;
        if (a2 == Kd.a.PRESS) {
            for (ahE object2 : agC2.getPaths()) {
                for (ahD ahD2 : object2.aAX()) {
                    float f7 = this.x + (float)ahD2.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                    float f8 = ahD2.aAV().contains(agD.bdX) ? f4 : f3;
                    if (!(Math.abs(f7 - (float)n2) < f2) || !(Math.abs(f8 - (float)n3) < f2)) continue;
                    this.a(ahD2);
                    return true;
                }
            }
            for (ahC ahC2 : agC2.aBj()) {
                float f9 = this.x + (float)ahC2.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                if (!(Math.abs(f9 - (float)n2) < f2) || !(Math.abs(f5 - (float)n3) < f2)) continue;
                this.a(ahC2);
                return true;
            }
            for (Pair pair : agC2.aBk()) {
                float f10 = this.x + (float)((agT)pair.getA()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                float f11 = this.x + (float)((agT)pair.getB()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                if (Math.abs(f10 - (float)n2) < f2 && Math.abs(f6 - (float)n3) < f2) {
                    this.a((ahF)pair.getA());
                    return true;
                }
                if (!(Math.abs(f11 - (float)n2) < f2) || !(Math.abs(f6 - (float)n3) < f2)) continue;
                this.a((ahF)pair.getB());
                return true;
            }
            this.aiP = false;
            object = (sA)this.Hv;
            if (!this.H(n2, n3) && !((sA)object).wz().H(n2, n3)) {
                this.FE();
            }
        } else if (a2 == Kd.a.DRAG) {
            if (this.FN()) {
                this.FE();
            }
            if (this.Fz() != null) {
                this.aiP = true;
            }
        }
        if (a2 == Kd.a.PRESS && n4 == 0 && ap.b(n2, n3, (double)this.x, this.y, (double)this.width, this.height + 5.0f) && (object = db.getInstance().fI().r(sA.class)) instanceof sA) {
            sA sA2 = (sA)object;
            for (He he2 : sA2.wB()) {
                if (he2 == this) continue;
                he2.FE();
            }
        }
        return super.a(n2, n3, n4, a2);
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        return this.H(n2, n3);
    }

    @Override
    public boolean n(int n2, int n3, int n4) {
        float f2 = 5.0f;
        float f3 = this.y + this.height / 4.0f + f2;
        float f4 = this.y + this.height / 2.0f + f2;
        float f5 = this.y + f2;
        float f6 = this.y + this.height / 1.5f + f2;
        agC agC2 = db.getInstance().fC().ayj().gc(this.aiS);
        if (agC2 == null) {
            return false;
        }
        for (ahE object : agC2.getPaths()) {
            for (ahD ahD2 : object.aAX()) {
                float f7 = this.x + (float)ahD2.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                float f8 = ahD2.aAV().contains(agD.bdX) ? f4 : f3;
                if (!(Math.abs(f7 - (float)n2) < f2) || !(Math.abs(f8 - (float)n3) < f2)) continue;
                uh uh2 = ahD2.aAV().contains(agD.bdY) ? new uj(this.Ow, agC2, agC2.aAo(), ahD2) : (ahD2.aAV().contains(agD.bdX) ? new uk(this.Ow, agC2, agC2.aAn(), ahD2) : new ui(this.Ow, agC2, agC2.aAo(), ahD2));
                this.FE();
                this.aiP = false;
                db.getInstance().fI().d(uh2, true);
                return true;
            }
        }
        for (ahC ahC2 : agC2.aBj()) {
            float f9 = this.x + (float)ahC2.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            if (!(Math.abs(f9 - (float)n2) < f2) || !(Math.abs(f5 - (float)n3) < f2)) continue;
            this.FE();
            this.aiP = false;
            db.getInstance().fI().d(new ua(this.Ow, ahC2), true);
            return true;
        }
        for (Pair pair : agC2.aBk()) {
            float f10 = this.x + (float)((agT)pair.getA()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            float f11 = this.x + (float)((agT)pair.getB()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            if (!(Math.abs(f10 - (float)n2) < f2 && Math.abs(f6 - (float)n3) < f2) && (!(Math.abs(f11 - (float)n2) < f2) || !(Math.abs(f6 - (float)n3) < f2))) continue;
            this.FE();
            this.aiP = false;
            db.getInstance().fI().d(new tZ((agT)pair.getA()), true);
            return true;
        }
        return false;
    }

    @Override
    public boolean d(char c2, int n2) {
        agC agC2 = db.getInstance().fC().ayj().gc(this.aiS);
        if (this.Fz() != null && n2 == db.jG.j(Xv.a.KEY_DELETE)) {
            if (this.Fz() instanceof ahD) {
                ahD ahD2 = (ahD)this.Fz();
                if (ahD2.aAV().contains(agD.bdX)) {
                    agC2.b(agC2.aAn(), ahD2);
                } else {
                    agC2.b(agC2.aAo(), ahD2);
                }
            } else if (this.Fz() instanceof ahC) {
                ahC ahC2 = (ahC)this.Fz();
                agC2.aBj().remove(ahC2);
            } else if (this.Fz() instanceof agT) {
                List<Pair<agT, agT>> list = agC2.aBk();
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    if (!list.get(i2).getA().equals(this.Fz()) && !list.get(i2).getB().equals(this.Fz())) continue;
                    Pair<agT, agT> pair = list.get(i2);
                    agV.a(pair.getA().aAB());
                    list.remove(i2);
                }
            }
            this.FE();
            this.aiP = false;
        }
        return super.d(c2, n2);
    }

    private void g(IR iR2) {
        float f2 = this.aeR - this.aeQ - 0.1f * (this.aeR - this.aeQ) / this.width;
        float f3 = (float)Math.ceil(f2 / 100.0f);
        float f4 = f2 / f3;
        int n2 = (int)Math.floor(f4);
        float f5 = this.width / f4;
        int n3 = (int)this.aeQ;
        float f6 = 0.0f;
        gM<?> gM2 = this.nv();
        Jm jm2 = gM2.om();
        for (int i2 = 0; i2 <= n2; ++i2) {
            float f7;
            float f8 = f7 = i2 % 5 == 0 ? 3.0f : 5.0f;
            if (f6 < this.width) {
                gI.a(this.x + f6, this.y + this.height - this.height / f7, 2.0f, this.height / f7, iR2.HH().getColor());
            }
            if (this.aiR && i2 % 5 == 0) {
                String string = String.format(Locale.ROOT, "%02d:%02d", n3 / 60, n3 % 60);
                float f9 = db.customFontManager.a(jm2.Jj(), jm2.Ji(), string);
                db.customFontManager.a(this.Hv, this.Wf, this.XI.get(i2 / 5), jm2.Jj(), this.x + f6 - f9 * 0.5f, this.y - jm2.Ji() / 2.0f, jm2.Ji(), string, MO.DESCENT, MO.ASCENT, 255, 255, 255, 255);
            }
            n3 = (int)((float)n3 + f3);
            f6 += f5;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void Fy() {
        float f2;
        float f3;
        float f4;
        aCN aCN2;
        float f5 = this.y + this.height / 4.0f;
        float f6 = this.y + this.height / 2.0f;
        float f7 = this.y;
        float f8 = this.y + this.height / 1.5f;
        float f9 = this.width / (this.aeR - this.aeQ);
        float f10 = 10.0f;
        agC agC2 = db.getInstance().fC().ayj().gc(this.aiS);
        if (agC2 == null) {
            return;
        }
        db.iW.adZ();
        db.iW.adT();
        for (ahD object2 : agC2.aAo().aAX()) {
            void var12_15;
            aCN f13;
            aCN aCN3 = f13 = object2.aAV().contains(agD.bdY) ? new aCN(-13421569) : new aCN(-15994324);
            float wf2 = (float)object2.getTime() / 1000.0f;
            if (!(wf2 >= this.aeQ) || !(wf2 <= this.aeR)) continue;
            if (this.c(object2)) {
                aCN aCN4 = new aCN().K(f13).dL(0.5f);
            } else {
                aCN aCN5 = f13;
            }
            float f11 = this.x + (wf2 - this.aeQ) * f9 - f10 / 2.0f;
            gI.a(f11, f5, f10, f10, (aCN)var12_15, gP.xd);
        }
        sA sA2 = (sA)this.Hv;
        Hq hq2 = sA2.wA();
        float f12 = hq2.getWidth() / (hq2.Gp() - hq2.Gq());
        GL11.glEnable((int)2848);
        db.iW.ci(2.0f);
        for (ahD ahD2 : agC2.aAn().aAX()) {
            aCN aCN6 = new aCN(-15994324);
            aCN2 = this.c(ahD2) ? new aCN().K(aCN6).dL(0.5f) : aCN6;
            f4 = (float)ahD2.getTime() / 1000.0f;
            f3 = (float)ahD2.d(agD.bdX).orElse((int)f4).intValue() / 1000.0f;
            if (!(f4 >= this.aeQ) || !(f4 <= this.aeR)) continue;
            float f13 = this.x + (f4 - this.aeQ) * f9 - f10 / 2.0f;
            gI.a(f13, f6, f10, f10, aCN2, gP.xe);
            f2 = XG.v(hq2.getX() + (f3 - hq2.Gq()) * f12 - f10 / 2.0f, 0.0f, hq2.getX() + (hq2.Gp() - hq2.Gq()) * f12 - f10 / 2.0f);
            db.iW.aen();
            db.ja.a(3, Wf.a.POSITION_COLOR);
            db.ja.A(f13 + 5.0f, this.y + 5.0f, 0.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            db.ja.A(f13 + 5.0f, this.y, 0.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            db.ja.A(f2 + f9 / 2.0f, hq2.getY() + hq2.getHeight(), 0.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            db.ja.A(f2 + f9 / 2.0f, hq2.getY(), 1.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            db.ja.RH();
            db.iW.aem();
        }
        db.iW.ci(1.0f);
        GL11.glDisable((int)2848);
        for (ahC ahC2 : agC2.aBj()) {
            aCN aCN7 = new aCN(-65536);
            aCN2 = this.c(ahC2) ? new aCN().K(aCN7).dL(0.5f) : aCN7;
            f4 = (float)ahC2.getTime() / 1000.0f;
            if (!(f4 >= this.aeQ) || !(f4 <= this.aeR)) continue;
            f3 = this.x + (f4 - this.aeQ) * f9 - f10 / 2.0f;
            gI.a(f3, f7, f10, f10, aCN2, gP.xc);
        }
        Wf wf2 = db.ja;
        db.iW.ci(2.0f);
        for (Pair<agT, agT> pair : agC2.aBk()) {
            float f14;
            float f15 = -1.0f;
            f4 = -1.0f;
            aCN aCN8 = pair.getA().getColor();
            aCN aCN9 = this.c(pair.getA()) || this.c(pair.getB()) ? new aCN().K(aCN8).dL(0.5f) : aCN8;
            f2 = (float)pair.getA().getTime() / 1000.0f;
            if (f2 >= this.aeQ && f2 <= this.aeR) {
                f15 = this.x + (f2 - this.aeQ) * f9 - f10 / 2.0f;
                gI.a(f15, f8, f10, f10, aCN9, gP.xc);
            }
            if ((f14 = (float)pair.getB().getTime() / 1000.0f) >= this.aeQ && f14 <= this.aeR) {
                f4 = this.x + (f14 - this.aeQ) * f9 - f10 / 2.0f;
                gI.a(f4, f8, f10, f10, aCN9, gP.xc);
            }
            if (f15 == -1.0f) continue;
            db.iW.aen();
            wf2.a(1, Wf.a.POSITION_COLOR);
            wf2.A(f15 + 1.0f, f8 + 5.0f, 1.0).B(aCN9.bqZ(), aCN9.bra(), aCN9.brb(), aCN9.getAlpha()).endVertex();
            wf2.A((double)f4 + 1.5, f8 + 5.0f, 1.0).B(aCN9.bqZ(), aCN9.bra(), aCN9.brb(), aCN9.getAlpha()).endVertex();
            wf2.RH();
            db.iW.aem();
        }
        db.iW.ci(1.0f);
    }

    private ahF Fz() {
        if (this.aiQ.size() != 0) {
            return this.aiQ.get(0);
        }
        return null;
    }

    private void a(ahF ahF2) {
        if (db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LCONTROL))) {
            if (!this.aiQ.contains(ahF2)) {
                this.aiQ.add(ahF2);
            }
        } else {
            this.aiQ.clear();
            this.aiQ.add(ahF2);
        }
    }

    private void b(ahF ahF2) {
        this.aiQ.add(ahF2);
    }

    private boolean c(ahF ahF2) {
        return this.aiQ.contains(ahF2);
    }

    private boolean isSingular() {
        return this.aiQ.size() == 1;
    }

    public void FA() {
        aiN = Math.min(this.aeR * this.multiplier, this.Vq);
        this.D(0.0f, aiN);
    }

    public void FB() {
        aiN = Math.max(this.aeR / this.multiplier, this.aiO);
        this.D(0.0f, aiN);
    }

    public float FC() {
        return this.Vq;
    }

    public float FD() {
        return this.Ow;
    }

    public void aJ(float f2) {
        this.Ow = f2;
    }

    public void FE() {
        this.aiQ.clear();
    }

    public List<ahF> FF() {
        return this.aiQ;
    }

    public He cs(boolean bl2) {
        this.aiR = bl2;
        return this;
    }

    public ahD FG() {
        return this.Fz() instanceof ahD && !((ahD)this.Fz()).aAV().contains(agD.bdX) ? (ahD)this.Fz() : null;
    }

    public ahD FH() {
        return this.Fz() instanceof ahD && ((ahD)this.Fz()).aAV().contains(agD.bdX) ? (ahD)this.Fz() : null;
    }

    public ahC FI() {
        return this.Fz() instanceof ahC ? (ahC)this.Fz() : null;
    }

    public agT FJ() {
        return this.Fz() instanceof agT ? (agT)this.Fz() : null;
    }

    public String FK() {
        return this.aiS;
    }
}

