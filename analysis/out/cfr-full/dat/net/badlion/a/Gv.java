/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.Wf;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fp;
import net.badlion.a.gA;
import net.badlion.a.gC;
import net.badlion.a.gD;
import net.badlion.a.gG;
import net.badlion.a.go;
import net.badlion.a.gq;
import net.badlion.a.gs;
import net.badlion.a.gt;
import net.badlion.a.gx;
import net.badlion.a.lD;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.cv;
import net.badlion.clientcommon.util.h;
import org.lwjgl.opengl.GL11;

public class gv {
    private static final gD.a[] sy = gD.a.values();
    private boolean sz = false;
    private go sA = new go();
    private final gA sB = new gA(this);
    private final gt sC = new gt(this);
    private final gx sD = new gx(this);

    public void open() {
        this.sz = true;
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Edit Gui").Qr());
    }

    public void close() {
        db.getInstance().fD().mV().t(db.minecraft.kY(), db.minecraft.kZ());
        boolean bl2 = this.sz;
        this.sz = false;
        if (bl2) {
            db.getInstance().getModProfileManager().aoe();
            gG gG2 = db.getInstance().fE();
            if (gG2 != null) {
                gG2.cL();
            }
        }
        this.sC.mM();
    }

    public void a(fp fp2) {
        this.sD.a(fp2);
    }

    public void render() {
        int n2 = yQ.aD(db.minecraft.kY());
        int n3 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
        double d2 = 2.0 / (double)cb.bCT() * 0.5;
        db.iW.aes();
        db.iW.y(d2, d2, 1.0);
        db.iW.s(0.0f, 0.0f, -30.0f);
        this.mV().r(n2, n3);
        db.iW.adZ();
        lD lD2 = db.getInstance().fI().r(lD.class);
        if (lD2 == null) {
            db.iY.f(0, 0, db.minecraft.UH(), db.minecraft.UI(), -1728053248);
        }
        this.sB.D(n2, n3);
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getGuiDebug().booleanValue()) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.badlionFontRenderer.a(0.0f, 0.0f, "mX: " + yQ.aD(db.minecraft.kY()), 12.0f, h.a.TITLE);
            db.badlionFontRenderer.a(0.0f, 12.0f, "mY: " + yQ.aE(db.minecraft.UG() - db.minecraft.kZ()), 12.0f, h.a.TITLE);
            db.badlionFontRenderer.a(0.0f, 24.0f, "width: " + db.minecraft.UH(), 12.0f, h.a.TITLE);
            db.badlionFontRenderer.a(0.0f, 36.0f, "height: " + db.minecraft.UI(), 12.0f, h.a.TITLE);
            db.badlionFontRenderer.a(0.0f, 48.0f, "scale: " + cb.bCT(), 12.0f, h.a.TITLE);
            db.badlionFontRenderer.a(0.0f, 72.0f, "resize corner: " + (this.mV().sp != null ? this.mV().sp.name() : "null"), 12.0f, h.a.TITLE);
            db.badlionFontRenderer.a(0.0f, 84.0f, "Mouse Down: " + db.minecraft.cG(0), 12.0f, h.a.TITLE);
            int n4 = 0;
            for (gq gq2 : this.mV().mN()) {
                db.badlionFontRenderer.a(0.0f, 84 + 12 * ++n4, "--DraggedMod: " + gq2.mz().getClass().getName(), 12.0f, h.a.TITLE);
            }
        }
        db.iW.aet();
    }

    private void mU() {
        int n2;
        GL11.glLineWidth((float)1.0f);
        db.iW.color(1.0f, 0.0f, 0.0f, 1.0f);
        int n3 = 4;
        double d2 = (double)db.minecraft.UH() / (double)n3;
        double d3 = (double)db.minecraft.UI() / (double)n3;
        db.ja.a(1, Wf.a.POSITION);
        for (n2 = 1; n2 <= n3; ++n2) {
            db.ja.A((double)n2 * d2, 0.0, 0.0).endVertex();
            db.ja.A((double)n2 * d2, db.minecraft.UI(), 0.0).endVertex();
        }
        for (n2 = 1; n2 <= n3; ++n2) {
            db.ja.A(0.0, (double)n2 * d3, 0.0).endVertex();
            db.ja.A(db.minecraft.UH(), (double)n2 * d3, 0.0).endVertex();
        }
        db.ja.RH();
    }

    public void y(int n2, int n3) {
        for (gq gq2 : this.mV().mN()) {
            Object object;
            double d2 = n2;
            double d3 = n3;
            d2 += gq2.mA();
            d3 += gq2.mB();
            d2 = Math.min(Math.max(d2, 0.0), (double)db.minecraft.UH());
            d3 = Math.min(Math.max(d3, 0.0), (double)db.minecraft.UI());
            if (this.mV().mN().size() == 1 && db.getInstance().getActiveModProfile().getBetterframesConfig().getSnapFitting().isTrue()) {
                object = this.a(gq2, d2, d3);
                d2 = (Double)((Pair)object).getA();
                d3 = (Double)((Pair)object).getB();
            }
            if ((object = gq2.mz()) != null) {
                this.mV().a((f)object, d2, d3);
            }
            for (f f2 : gq2.mD()) {
                this.sC.d(f2);
            }
        }
    }

    public Pair<Double, Double> a(gq gq2, double d2, double d3) {
        return this.a(gq2, d2, d3, sy);
    }

    public Pair<Double, Double> a(gq gq2, double d2, double d3, gD.a[] aArray) {
        double d4;
        double d5 = gq2.mz().getWidth();
        double d6 = gq2.mz().getHeight();
        HashMap<gD.a, cv<gC, gD.a, Double>> hashMap = new HashMap<gD.a, cv<gC, gD.a, Double>>();
        int n2 = 4;
        gs gs2 = new gs(d2, d3, d5, d6);
        int n3 = db.minecraft.UH();
        int n4 = db.minecraft.UI();
        int n5 = (int)((float)n4 / 2.0f);
        int n6 = (int)((float)n3 / 2.0f);
        for (gD.a object : gD.a.values()) {
            cv cv2;
            double d7;
            double d8;
            double d9;
            if (object == gD.a.NONE || !((d9 = Math.abs((d8 = (object.x ? gs2.mG() : gs2.mH()) + (d7 = object.x ? d5 : d6) * object.sizeMult) - (double)(object.x ? n6 : n5))) <= (double)n2) || (cv2 = (cv)hashMap.get((Object)object)) != null && !(d9 < (Double)cv2.getRight())) continue;
            hashMap.put(object, cv.b(new gC(n6, n5, n3, n4, true), object.x ? gD.a.LEFT : gD.a.TOP, d9));
        }
        for (f f2 : db.getInstance().getModProfileManager().aon().cr()) {
            gs gs3 = new gs(f2);
            if (gs3.a(gs2) || f2.equals(gq2.mz())) continue;
            for (gD.a a2 : aArray) {
                cv cv3;
                double d10;
                if (a2 == gD.a.NONE) continue;
                d4 = a2.x ? d5 : d6;
                double d11 = (a2.x ? gs2.mG() : gs2.mH()) + d4 * a2.sizeMult;
                if (a2 != gD.a.CENTER_HORIZONTAL && a2 != gD.a.CENTER_VERTICAL && (d10 = Math.abs(d11 - (a2.x ? gs3.mG() : gs3.mH()))) <= (double)n2) {
                    cv3 = (cv)hashMap.get((Object)a2);
                    if (this.c(a2.x ? gs2.mH() : gs2.mG(), a2.x ? gs2.mF() : gs2.mI(), a2.x ? gs3.mH() : gs3.mG(), a2.x ? gs3.mF() : gs3.mI())) {
                        d10 = -1.0;
                    }
                    if (cv3 == null || d10 < (Double)cv3.getRight()) {
                        hashMap.put(a2, cv.b(new gC(f2), a2.x ? gD.a.LEFT : gD.a.TOP, d10));
                    }
                }
                if (a2 != gD.a.TOP && a2 != gD.a.BOTTOM && a2 != gD.a.LEFT && a2 != gD.a.RIGHT && (d10 = Math.abs(d11 - (a2.x ? gs3.getCenterX() : gs3.getCenterY()))) <= (double)n2 && ((cv3 = (cv)hashMap.get((Object)a2)) == null || d10 < (Double)cv3.getRight())) {
                    hashMap.put(a2, cv.b(new gC(f2), a2.x ? gD.a.CENTER_VERTICAL : gD.a.CENTER_HORIZONTAL, d10));
                }
                if (a2 == gD.a.CENTER_HORIZONTAL || a2 == gD.a.CENTER_VERTICAL || !((d10 = Math.abs(d11 - (a2.x ? gs3.mI() : gs3.mF()))) <= (double)n2)) continue;
                cv3 = (cv)hashMap.get((Object)a2);
                if (this.c(a2.x ? gs2.mH() : gs2.mG(), a2.x ? gs2.mF() : gs2.mI(), a2.x ? gs3.mH() : gs3.mG(), a2.x ? gs3.mF() : gs3.mI())) {
                    d10 = -1.0;
                }
                if (cv3 != null && !(d10 < (Double)cv3.getRight())) continue;
                hashMap.put(a2, cv.b(new gC(f2), a2.x ? gD.a.RIGHT : gD.a.BOTTOM, d10));
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            gD.a a3 = (gD.a)((Object)entry.getKey());
            gD.a a4 = (gD.a)((Object)((cv)entry.getValue()).getMiddle());
            gC gC2 = (gC)((cv)entry.getValue()).getLeft();
            double d12 = a4.x ? gC2.getWidth() : gC2.getHeight();
            d4 = (a4.x ? gC2.getX() : gC2.getY()) + d12 * a4.sizeMult;
            if (a3.sizeMult == 0.0) {
                if (a3.x) {
                    d2 = d4;
                    continue;
                }
                d3 = d4;
                continue;
            }
            if (a3.sizeMult == 0.5) {
                if (a3.x) {
                    d2 = d4 - d5 * 0.5;
                    continue;
                }
                d3 = d4 - d6 * 0.5;
                continue;
            }
            if (a3.sizeMult != 1.0) continue;
            if (a3.x) {
                d2 = d4 - d5;
                continue;
            }
            d3 = d4 - d6;
        }
        gq2.e(hashMap);
        return new Pair<Double, Double>(d2, d3);
    }

    public gt mV() {
        return this.sC;
    }

    public gA mW() {
        return this.sB;
    }

    public boolean shouldRender() {
        return this.sz;
    }

    public boolean isOpen() {
        yM yM2 = db.getInstance().fI().Ac();
        boolean bl2 = db.eX() && yM2 != null && yM2.zN();
        return this.sz || bl2;
    }

    public go mX() {
        return this.sA;
    }

    public void a(go go2) {
        this.sA = go2;
    }

    private boolean c(double d2, double d3, double d4, double d5) {
        double d6 = d3 - d2;
        double d7 = 1.0;
        if (Math.abs(d2 - d4) <= d7) {
            return true;
        }
        if (Math.abs(d3 - d5) <= d7) {
            return true;
        }
        if (d4 - d2 > d7 && d4 - d2 < d6 + d7) {
            return true;
        }
        if (d5 - d3 < d7 && Math.abs(d5 - d3) < d6 + d7) {
            return true;
        }
        return d4 - d2 < d7 && d5 - d3 > d7;
    }

    public float j(float f2, float f3) {
        int n2 = this.mZ();
        int n3 = this.mY();
        return f2 + f3 - (float)n3 - (float)n2;
    }

    public int mY() {
        return 16;
    }

    public int mZ() {
        return 4;
    }
}

