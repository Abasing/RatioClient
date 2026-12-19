/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.MT;
import net.badlion.a.VZ;
import net.badlion.a.Vj;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.Wm;
import net.badlion.a.XG;
import net.badlion.a.XR;
import net.badlion.a.Xy;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.bs;
import net.badlion.clientcommon.util.aF;
import org.lwjgl.opengl.GL11;

public class br {
    private transient int cch;
    private transient int cci;
    private transient long ccj;
    private transient double cck;
    private boolean ccl = true;
    private boolean ccm = true;
    private final Xy ccn;

    public br(Xy xy2, int n2) {
        this.ccn = xy2;
        this.cci = xy2.ke();
        this.cch = n2;
    }

    private void a(int n2, int n3, double d2, double d3) {
        bs bs2 = db.getInstance().getWrapper().getActiveModProfile().getPotionStatus();
        db.iW.aes();
        db.iW.y(2.0, 2.0, 2.0);
        db.iW.aen();
        float f2 = (int)((double)n2 * 0.5) + 6;
        float f3 = (int)((double)n3 * 0.5) + 6;
        db.iW.s(f2, f3, 0.0f);
        if (d2 > d3) {
            d2 = d3;
        }
        if (d2 <= 20.0 && this.cck != d2) {
            this.cck = d2;
            this.ccj = System.currentTimeMillis();
        }
        if (this.isStuck() || d2 <= 1.0) {
            bs2.bfp().add(this);
        }
        float f4 = this.ccn.akb() ? 1.0f : (float)(1.0 - d2 / d3) * 360.0f;
        aCN aCN2 = bs2.bfk();
        Wf wf2 = db.ja;
        GL11.glEnable((int)2848);
        if (aCN2.isEnabled()) {
            wf2.a(6, Wf.a.POSITION_COLOR);
            for (int i2 = 0; i2 <= 360; i2 += 10) {
                float f5 = (float)XG.dU(i2);
                float f6 = (float)XG.dV(i2);
                wf2.A((double)f5 * 5.7, (double)f6 * 5.7, 0.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            }
            wf2.RH();
        }
        if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_17AndUp()) {
            aF.glPushMatrix(false);
            aF.identity(false);
        }
        this.a(f4, bs2.bfl().doubleValue(), bs2.bfj());
        if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_17AndUp()) {
            aF.glPopMatrix(false);
        }
        GL11.glDisable((int)2848);
        db.iW.aem();
        db.iW.aet();
    }

    private boolean isStuck() {
        if (db.minecraft.Vs()) {
            return false;
        }
        return this.ccj + 500L - System.currentTimeMillis() <= 0L && this.cck == (double)this.cch;
    }

    private void a(double d2, double d3, aCN aCN2) {
        float f2 = 360.0 >= d2 ? 1.0f : -1.0f;
        double d4 = Math.abs(360.0 - d2);
        d4 %= 360.0;
        d2 -= (double)XG.w(d2 / 360.0);
        d2 = Math.toRadians(d2);
        d4 = Math.toRadians(d4);
        VZ vZ2 = db.jb;
        vZ2.p(d3);
        vZ2.m(3, false);
        double d5 = 0.0;
        boolean bl2 = false;
        while (d5 <= Math.PI * 2 && !bl2) {
            double d6 = Math.min(d5, d4);
            float f3 = (float)(5.7 * XG.sin(d2 + (double)f2 * d6));
            float f4 = (float)(-5.7 * XG.cos(d2 + (double)f2 * d6));
            bl2 = d5 >= d4;
            d6 = Math.min(d5 += Math.toRadians(10.0), d4);
            float f5 = (float)(5.7 * XG.sin(d2 + (double)f2 * d6));
            float f6 = (float)(-5.7 * XG.cos(d2 + (double)f2 * d6));
            vZ2.a(f3, f4, 0.0f, f5, f6, 0.0f, aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha());
        }
        vZ2.RH();
        vZ2.p(1.0);
    }

    public void a(Wm wm2, int n2, int n3, aCN aCN2, boolean bl2) {
        if (this.ccn != null && this.ccm) {
            int n4;
            Vj vj2 = db.minecraft.Ve().cV(this.bfg().ajY());
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.iW.n(770, 771, 1, 0);
            if (this.cch > this.cci) {
                this.cci = this.cch;
            }
            if (db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfq().isTrue()) {
                n4 = db.getInstance().fD().isOpen() ? 1 : 0;
                this.a(n2, n3, n4 != 0 ? (double)(this.cci - 1) : (double)this.cch, this.cci);
            }
            db.iW.y(0.5, 0.5, 0.5);
            n4 = 0;
            String string = this.bfd();
            if (this.ccl && !string.isEmpty()) {
                int n5 = !bl2 ? db.minecraft.UO().cq(string) : (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 12.0f, string);
                int n6 = 25 - n5 / 2 + n2 * 2;
                boolean bl3 = db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().getGraphicModeSettings().jp().isTrue();
                if (!bl2) {
                    db.minecraft.UO().a(string, n6, (int)((double)n3 * 0.5 * 4.0) + 32, aCN2, bl3, false);
                } else {
                    float f2 = 2.0f * (float)db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().getScaleY() * 0.9f;
                    db.iW.aes();
                    db.iW.s(n6 += 2, (float)((double)n3 * 0.5 * 4.0 + 29.0), 0.0f);
                    db.iW.r(1.0f / f2, 1.0f / f2, 1.0f);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 10.0f * f2, string, aCN2, bl3);
                    db.iW.aet();
                }
            } else {
                n4 += 3;
            }
            db.iW.y(2.0, 2.0, 2.0);
            double d2 = 0.6;
            if (db.getInstance().fr().is1_17AndUp()) {
                d2 -= 0.12;
            }
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.aes();
            db.iW.y(d2, d2, d2);
            if (db.getInstance().fr().is1_14AndUp()) {
                if (db.getInstance().fr().is1_21_6AndUp()) {
                    db.minecraft.UM().q(bs.ccq);
                } else {
                    db.minecraft.UM().q(bs.ccp);
                }
                float[] fArray = vj2.abr();
                double d3 = 1.0 / d2 * 2.0;
                int n7 = (int)(((double)n2 * 0.5 + 6.0) * d3);
                int n8 = (int)(((double)n3 * 0.5 + 6.0) * d3) - 8;
                wm2.a(n7 - 9, n7 + 9, n8 - 9, n8 + 9, 0, fArray[0], fArray[1], fArray[2], fArray[3]);
            } else {
                WJ wJ2;
                boolean bl4 = false;
                if (!vj2.abp()) {
                    bl4 = true;
                    wJ2 = bs.ccr.get(vj2.getName().split("\\.")[1]);
                    if (wJ2 == null) {
                        wJ2 = bs.cco;
                    }
                } else {
                    wJ2 = bs.cco;
                }
                db.minecraft.UM().q(wJ2);
                if (!bl4) {
                    int n9 = vj2.abq();
                    wm2.k((int)((double)(n2 + 7) / d2), (int)((double)(n3 + 4 + n4) / d2), n9 % 8 * 18, 198 + n9 / 8 * 18, 18, 18);
                } else {
                    gI.b((float)((int)((double)(n2 + 3) / d2)), (float)((int)((double)(n3 + n4) / d2)), 0.0f, 0.0f, 30.0f, 30.0f);
                }
            }
            db.iW.aet();
        }
        db.iW.aea();
    }

    public String bfd() {
        String string;
        if (db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfo().isTrue()) {
            if (this.ccn.akb()) {
                return "****";
            }
            int n2 = this.cch / 20 / 60;
            int n3 = this.cch / 20 % 60;
            StringBuilder stringBuilder = new StringBuilder();
            if (n2 > 0) {
                stringBuilder.append(n2).append("m");
            }
            if (n3 > 0) {
                stringBuilder.append(n3).append("s");
            }
            string = stringBuilder.toString();
        } else {
            if (this.ccn.akb()) {
                return "**:**";
            }
            int n4 = XG.cx(this.cch);
            int n5 = n4 / 20;
            int n6 = n5 / 60;
            string = (n5 %= 60) < 10 ? n6 + ":0" + n5 : n6 + ":" + n5;
        }
        return XR.t(string, this.cch);
    }

    public void go(boolean bl2) {
        this.ccl = bl2;
    }

    public void gp(boolean bl2) {
        this.ccm = bl2;
    }

    public void gT(int n2) {
        this.cci = n2;
    }

    public int bfe() {
        return this.cci;
    }

    public void gU(int n2) {
        this.cch = n2;
    }

    public int bff() {
        return this.cch;
    }

    public Xy bfg() {
        return this.ccn;
    }
}

