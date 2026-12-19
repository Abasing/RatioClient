/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import net.badlion.a.UI;
import net.badlion.a.Vt;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.h;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL11;

public class ci {
    private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");

    public static void a(Xk xk2, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a((double)xk2.getX(), (double)xk2.getY(), (double)xk2.getZ(), 1.0, 1.0, 1.0, aCN2, bl2, bl3, f2);
    }

    public static void a(Xk xk2, aCN aCN2, float f2, boolean bl2, boolean bl3, float f3) {
        ci.a((double)xk2.getX(), (double)xk2.getY(), (double)xk2.getZ(), 1.0, 1.0, 1.0, aCN2, bl2, f2, bl3, f3);
    }

    public static void a(UI uI2, double d2, double d3, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a(uI2, d2, d3, aCN2, 1.0f, bl2, bl3, f2);
    }

    public static void a(UI uI2, double d2, double d3, aCN aCN2, float f2, boolean bl2, boolean bl3, float f3) {
        double d4 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f3;
        double d5 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f3;
        double d6 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f3;
        ci.a(d4 - d2 / 2.0, d5, d6 - d2 / 2.0, d2, d3, d2, aCN2, bl2, f2, bl3, f3);
    }

    public static void a(Vector3ic vector3ic, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a((double)vector3ic.get(0), (double)vector3ic.get(1), (double)vector3ic.get(2), 1.0, 1.0, 1.0, aCN2, bl2, bl3, f2);
    }

    public static void a(Vector3ic vector3ic, aCN aCN2, float f2, boolean bl2, boolean bl3, float f3) {
        ci.a((double)vector3ic.get(0), (double)vector3ic.get(1), (double)vector3ic.get(2), 1.0, 1.0, 1.0, aCN2, bl2, f2, bl3, f3);
    }

    public static void a(Vector3dc vector3dc, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a(vector3dc.get(0), vector3dc.get(1), vector3dc.get(2), 1.0, 1.0, 1.0, aCN2, bl2, bl3, f2);
    }

    public static void a(Xk xk2, aCN aCN2, float f2, boolean bl2, float f3) {
        ci.a((double)xk2.getX(), (double)xk2.getY(), (double)xk2.getZ(), 1.0, 1.0, 1.0, aCN2, false, f2, bl2, f3);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a(d2, d3, d4, d5, d6, d7, aCN2, bl2, 1.0f, bl3, f2);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, aCN aCN2, boolean bl2, float f2, boolean bl3, float f3) {
        db.iW.aen();
        db.iW.adT();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.ci(f2);
        db.iW.aes();
        ci.bDd();
        if (!bl3) {
            db.iW.adX();
            db.iW.dM(false);
        }
        Wf wf2 = db.ja;
        aCN2.bind();
        wf2.a(bl2 ? 7 : 3, Wf.a.POSITION);
        if (bl2) {
            if (d6 != 0.0) {
                wf2.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
            }
            wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
            wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
            wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
            wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
            if (d6 != 0.0) {
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d7).endVertex();
            }
        } else {
            wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
            wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            wf2.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d7).endVertex();
        }
        wf2.RH();
        if (!bl3) {
            db.iW.adY();
            db.iW.dM(true);
        }
        db.iW.aet();
        db.iW.ci(1.0f);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl2, boolean bl3, boolean bl4, boolean bl5, aCN aCN2, float f2) {
        ci.a(d2, d3, d4, string, bl2, bl3, bl4, bl5, 1.0f, f2);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl2, boolean bl3, boolean bl4, float f2) {
        ci.a(d2, d3, d4, string, bl2, bl3, bl4, true, 1.0f, f2);
    }

    public static void a(Vector3d vector3d, String string, boolean bl2, boolean bl3, boolean bl4, boolean bl5, float f2) {
        ci.a(vector3d.get(0), vector3d.get(1), vector3d.get(2), string, bl2, bl3, bl4, bl5, 1.0f, f2);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl2, boolean bl3, boolean bl4, boolean bl5, float f2) {
        ci.a(d2, d3, d4, string, bl2, bl3, bl4, bl5, 1.0f, f2);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl2, boolean bl3, boolean bl4, boolean bl5, float f2, float f3) {
        ci.a(d2, d3, d4, string, bl2, bl3, bl4, bl5, f2, WY.RED.getModColor(), f3);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl2, boolean bl3, boolean bl4, boolean bl5, float f2, aCN aCN2, float f3) {
        db.iW.aes();
        UI uI2 = db.minecraft.Vj();
        double d5 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f3;
        double d6 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f3;
        double d7 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f3;
        Vector3d vector3d = new Vector3d(d5, d6, d7);
        if (bl5) {
            double d8 = vector3d.distanceSquared(d2, d3, d4);
            if (d8 > 2500.0) {
                f2 *= 5.0f;
                double d9 = db.minecraft.UP() == uI2 ? (double)db.minecraft.UP().Zq() : 0.0;
                Vector3d vector3d2 = new Vector3d(d2, d3, d4).sub(0.0, d9, 0.0).sub((Vector3dc)vector3d).normalize(50.0).add((Vector3dc)vector3d).add(0.0, d9, 0.0);
                d2 = vector3d2.x();
                d3 = vector3d2.y();
                d4 = vector3d2.z();
            } else {
                f2 = (float)((double)f2 * Math.max(1.0, Math.sqrt(d8) / 10.0));
            }
        }
        ci.bDd();
        db.iW.z(d2, d3, d4);
        if (!bl4) {
            db.iW.adX();
            db.iW.dM(false);
        }
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        float f4 = 1.6f * f2;
        float f5 = f4 * 0.016666668f;
        Vw vw2 = db.minecraft.getRenderManager();
        Vt vt2 = db.minecraft.UO();
        float f6 = -vw2.getPlayerViewY();
        float f7 = vw2.getPlayerViewX();
        int n2 = db.minecraft.UO().cq(string) / 2;
        db.iW.A(f6, 0.0f, 1.0f, 0.0f);
        db.iW.A(f7, 1.0f, 0.0f, 0.0f);
        db.iW.r(-f5, -f5, -f5);
        db.iW.adZ();
        db.iW.adW();
        db.iW.n(770, 771, 1, 0);
        if (bl2) {
            db.badlionFontRenderer.a((float)(-n2), -2.0f, string, 10.0f, h.a.TITLE, aCN2);
        } else {
            vt2.a(string, -n2, 0, aCN2, bl3, true);
        }
        if (!bl4) {
            db.iW.adY();
            db.iW.dM(true);
        }
        db.iW.aea();
        db.iW.aet();
    }

    public static void a(Vector3dc vector3dc, Vector3dc vector3dc2, aCN aCN2, float f2, boolean bl2, float f3) {
        ci.a(vector3dc.x(), vector3dc.y(), vector3dc.z(), vector3dc2.x(), vector3dc2.y(), vector3dc2.z(), aCN2, f2, bl2, false, f3);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, aCN aCN2, float f2, boolean bl2, float f3) {
        ci.a(d2, d3, d4, d5, d6, d7, aCN2, f2, bl2, false, f3);
    }

    public static void a(Vector3dc vector3dc, Vector3dc vector3dc2, aCN aCN2, float f2, boolean bl2, boolean bl3, float f3) {
        ci.a(vector3dc.x(), vector3dc.y(), vector3dc.z(), vector3dc2.x(), vector3dc2.y(), vector3dc2.z(), aCN2, f2, bl2, bl3, f3);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, aCN aCN2, float f2, boolean bl2, boolean bl3, float f3) {
        db.iW.adZ();
        db.iW.aen();
        db.iW.adT();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.aes();
        ci.bDd();
        db.iW.ci(f2);
        if (!bl2) {
            db.iW.adX();
            db.iW.dM(false);
        }
        Wf wf2 = db.ja;
        aCN2.bind();
        wf2.a(3, Wf.a.POSITION);
        wf2.A(d2, d3, d4).endVertex();
        wf2.A(d5, d6, d7).endVertex();
        wf2.RH();
        if (bl3) {
            ci.a(d2, d3, d4, d5, d6, d7, wf2);
        }
        if (!bl2) {
            db.iW.adY();
            db.iW.dM(true);
        }
        db.iW.aet();
        db.iW.ci(1.0f);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, double d7, Wf wf2) {
        Vector3d vector3d = new Vector3d(d2, d3, d4);
        Vector3d vector3d2 = new Vector3d(d5, d6, d7);
        double d8 = 0.3;
        double d9 = 0.2;
        Vector3d vector3d3 = vector3d2.sub((Vector3dc)vector3d, new Vector3d()).normalize(d8);
        Vector3d vector3d4 = vector3d3.cross((Vector3dc)vector3d3.rotateAxis(1.5707963267948966, 1.0, 1.0, 1.0, new Vector3d()), new Vector3d()).normalize(d9 / 2.0);
        Vector3d vector3d5 = vector3d4.cross((Vector3dc)vector3d3, new Vector3d()).normalize(d9 / 2.0);
        Vector3d vector3d6 = vector3d2.sub((Vector3dc)vector3d3, new Vector3d());
        Vector3d vector3d7 = vector3d6.add((Vector3dc)vector3d4, new Vector3d());
        Vector3d vector3d8 = vector3d6.sub((Vector3dc)vector3d4, new Vector3d());
        Vector3d vector3d9 = vector3d6.add((Vector3dc)vector3d5, new Vector3d());
        Vector3d vector3d10 = vector3d6.sub((Vector3dc)vector3d5, new Vector3d());
        db.iW.aej();
        wf2.a(4, Wf.a.POSITION);
        wf2.A(vector3d2.x(), vector3d2.y(), vector3d2.z()).endVertex();
        wf2.A(vector3d7.x(), vector3d7.y(), vector3d7.z()).endVertex();
        wf2.A(vector3d8.x(), vector3d8.y(), vector3d8.z()).endVertex();
        wf2.A(vector3d2.x(), vector3d2.y(), vector3d2.z()).endVertex();
        wf2.A(vector3d9.x(), vector3d9.y(), vector3d9.z()).endVertex();
        wf2.A(vector3d10.x(), vector3d10.y(), vector3d10.z()).endVertex();
        wf2.RH();
        db.iW.aei();
    }

    public static void b(Xk xk2, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a((double)xk2.getX(), bl3 ? 0.0 : (double)xk2.getY(), (double)xk2.getZ(), aCN2, bl2, f2);
    }

    public static void a(Vector3d vector3d, aCN aCN2, boolean bl2, boolean bl3, float f2) {
        ci.a(vector3d.get(0), bl3 ? 0.0 : vector3d.get(1), vector3d.get(2), aCN2, bl2, f2);
    }

    public static void a(double d2, double d3, double d4, aCN aCN2, boolean bl2, float f2) {
        db.iW.aes();
        ci.bDd();
        if (!bl2) {
            db.iW.adX();
            db.iW.dM(false);
        }
        db.iW.adT();
        db.iW.adZ();
        db.iW.aW(770, 771);
        int n2 = 255 - (int)Math.ceil(d3);
        double d5 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
        double d6 = XG.x(-d5 * 0.2 - (double)XG.w(-d5 * 0.1));
        double d7 = -1.0 + d6;
        double d8 = (double)n2 + d7;
        db.minecraft.UM().q(bnJ);
        db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
        db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.2).b(1.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n2, d4 + 0.2).b(1.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n2, d4 + 0.2).b(0.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.2).b(0.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.8).b(1.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n2, d4 + 0.8).b(1.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n2, d4 + 0.8).b(0.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.8).b(0.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.2).b(1.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n2, d4 + 0.2).b(1.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n2, d4 + 0.8).b(0.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.8).b(0.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.8).b(1.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n2, d4 + 0.8).b(1.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n2, d4 + 0.2).b(0.0, d7).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.2).b(0.0, d8).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        db.ja.RH();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
        if (!bl2) {
            db.iW.adY();
            db.iW.dM(true);
        }
        db.iW.aet();
    }

    public static void a(double d2, double d3, double d4, float f2, float f3, float f4) {
        db.iW.aes();
        db.iW.dM(false);
        db.iW.adY();
        db.iW.adZ();
        db.iW.dd(515);
        db.iW.aej();
        db.iW.n(770, 771, 1, 0);
        db.iW.adT();
        db.iW.aen();
        ci.bDd();
        Wf wf2 = db.ja;
        db.ja.a(8, Wf.a.POSITION);
        float f5 = 0.0f;
        float f6 = 0.1f;
        while ((double)f5 < Math.PI * 2) {
            float f7 = f2 * (float)XG.cos(f5);
            float f8 = f2 * (float)XG.sin(f5);
            wf2.A(d2 + (double)f7, d3 + (double)f3, d4 + (double)f8).endVertex();
            wf2.A(d2 + (double)f7, d3 + 0.0, d4 + (double)f8).endVertex();
            f5 += f6;
        }
        wf2.A(d2 + (double)f2, d3 + (double)f3, d4).endVertex();
        wf2.A(d2 + (double)f2, d3 + 0.0, d4).endVertex();
        wf2.RH();
        db.iW.aei();
        db.iW.aem();
        db.iW.adY();
        db.iW.dM(true);
        db.iW.aea();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
    }

    public static void a(double d2, double d3, double d4, float f2, aCN aCN2, boolean bl2, float f3) {
        db.iW.aes();
        db.iW.aen();
        db.iW.adT();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        aCN2.bind();
        if (!bl2) {
            db.iW.adX();
            db.iW.dM(false);
        }
        ci.bDd();
        Wf wf2 = db.ja;
        db.ja.a(8, Wf.a.POSITION);
        float f4 = 0.0f;
        float f5 = 0.1f;
        while ((double)f4 < Math.PI) {
            float f6 = (float)Math.min(Math.PI, (double)(f4 + f5));
            float f7 = (float)(-XG.cos((double)f6 + 1.5707963267948966));
            float f8 = (float)(-XG.cos((double)f4 + 1.5707963267948966));
            float f9 = (float)(-XG.cos((double)f6 + 1.5707963267948966));
            float f10 = (float)(-XG.cos((double)f4 + 1.5707963267948966));
            float f11 = f2 * (float)(-XG.cos(f4));
            float f12 = f2 * (float)(-XG.cos(f6));
            float f13 = 0.0f;
            while ((double)f13 < Math.PI * 2) {
                float f14 = f2 * (float)XG.cos(f13);
                float f15 = f2 * (float)XG.sin(f13);
                wf2.A(d2 + (double)(f14 * f7), d3 + (double)f12, d4 + (double)(f15 * f9)).endVertex();
                wf2.A(d2 + (double)(f14 * f8), d3 + (double)f11, d4 + (double)(f15 * f10)).endVertex();
                f13 += f5;
            }
            wf2.A(d2 + (double)(f2 * f7), d3 + (double)f12, d4).endVertex();
            wf2.A(d2 + (double)(f2 * f8), d3 + (double)f11, d4).endVertex();
            f4 = f6;
        }
        wf2.RH();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (!bl2) {
            db.iW.adY();
            db.iW.dM(true);
        }
        db.iW.aea();
        db.iW.aem();
        db.iW.aet();
    }

    private static void bDd() {
        db.iW.b((Vector3dc)db.ja.afe().negate(new Vector3d()));
    }
}

