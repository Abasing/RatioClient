/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3d
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.VF;
import net.badlion.a.VH;
import net.badlion.a.Vw;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.YN;
import net.badlion.a.YQ;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;

public class l {
    @aBP
    public aCN creeperLineColor = new aCN(-1);
    @aBP
    public MutableDouble creeperLineWidth = new MutableDouble(3.0);
    @aBP
    public MutableBoolean doCreeperRoom = new MutableBoolean(false);
    @aBP
    public b mode = b.BOTH;
    transient UI bGw;
    final transient List<Pair<Vector3d, Vector3d>> bGx = new ArrayList<Pair<Vector3d, Vector3d>>();
    transient int bGy = 0;
    transient double bGz = 2.147483647E9;
    transient double bGA = -2.147483648E9;

    public void a(YQ yQ2) {
        yQ2.a(new YN[]{new alo((YN)new Zh(LC.b("Creeper Room Solver", new Object[0]), this.doCreeperRoom, mutableBoolean -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().refreshSettingsPage()), "sba_solvers_creeperroom", () -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().refreshSettingsPage()).b(this.doCreeperRoom.isTrue(), new Zj(LC.b("Creeper Line Color", new Object[0]), this.creeperLineColor).aoK(), new Zl(LC.b("Creeper Line Thickness", new Object[0]), this.creeperLineWidth, 1.0f, 10.0f, 0.1f), new Ze<b>(LC.b("Creeper Draw Mode", new Object[0]), this.mode, b.values(), b2 -> {
            this.mode = b2;
        }))});
    }

    public void onEvent(Event event) {
        if (!asw.isInDungeon()) {
            return;
        }
        if (event instanceof fT) {
            VF vF2 = db.minecraft.UY();
            if (vF2 != null) {
                List<VH> list = vF2.acT();
                boolean bl2 = false;
                for (VH vH2 : list) {
                    Xl xl2 = vH2.YU();
                    boolean bl3 = db.getInstance().fr().is1_16AndUp();
                    if (xl2 == null || !bl3 && !xl2.ajx() || !xl2.ajq().toLowerCase(Locale.ROOT).contains("creeper beams")) continue;
                    bl2 = true;
                    String string = xl2.ajq();
                    if (!string.contains("\u2714")) continue;
                    if (this.bGw != null) {
                        this.bGw = null;
                        this.bGx.clear();
                    }
                    return;
                }
                if (!bl2) {
                    if (this.bGw != null) {
                        this.bGw = null;
                        this.bGx.clear();
                    }
                    return;
                }
            }
            if (this.bGw == null) {
                this.tick();
            } else {
                ++this.bGy;
                if (this.bGy > 50) {
                    this.bGw = null;
                    this.bGx.clear();
                    this.bGy = 0;
                    db.jp.l(() -> this.tick());
                }
            }
            this.creeperLineColor.awq();
        }
        if (event instanceof fY) {
            this.render();
        }
    }

    private void tick() {
        if (db.minecraft.kA() == null) {
            return;
        }
        List<UI> list = db.minecraft.kA().getEntities();
        for (UI uI2 : list) {
            if (uI2.Xy()) {
                if (uI2.lP() < 74.0 || uI2.lP() > 80.0) continue;
                for (int i2 = -1; i2 < 2; ++i2) {
                    block2: for (int i3 = -1; i3 < 3; ++i3) {
                        for (int i4 = -1; i4 < 2; ++i4) {
                            XH xH2 = new XH();
                            xH2.dW((int)uI2.lO() + i2);
                            xH2.dX((int)uI2.lP() - i3);
                            xH2.dY((int)uI2.lQ() + i4);
                            XX xX2 = db.minecraft.kA().k(xH2);
                            if (!xX2.alW().akS() && !xX2.alW().akT()) continue;
                            this.bGw = uI2;
                            this.aTg();
                            continue block2;
                        }
                    }
                }
            }
            if (this.bGw == null) continue;
            break;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aTg() {
        int n2;
        if (this.bGw == null) {
            return;
        }
        int n3 = (int)this.bGw.lP() - 15;
        int n4 = (int)this.bGw.lQ() - 15;
        int n5 = n2 + 30;
        int n6 = n3 + 30;
        int n7 = n4 + 30;
        XH xH2 = new XH();
        ArrayList<Vector3d> arrayList = new ArrayList<Vector3d>();
        for (n2 = (int)this.bGw.lO() - 15; n2 < n5; ++n2) {
            for (int i2 = n3; i2 < n6; ++i2) {
                for (int i3 = n4; i3 < n7; ++i3) {
                    if (i2 < 69 || i2 > 85) continue;
                    xH2.dW(n2);
                    xH2.dX(i2);
                    xH2.dY(i3);
                    XX xX2 = db.minecraft.kA().k(xH2);
                    if (!xX2.alW().akS() && !xX2.alW().akT()) continue;
                    arrayList.add(xH2.akg().add(0.5, 0.5, 0.5));
                }
            }
        }
        if (this.bGw.lP() < this.bGz) {
            this.bGz = this.bGw.lP();
        }
        if (this.bGw.lP() + 1.7 > this.bGA) {
            this.bGA = this.bGw.lP() + 1.7;
        }
        a a2 = new a();
        this.a(new Vector3d(this.bGw.lO(), this.bGw.lP() + 0.5, this.bGw.lQ()), a2);
        a2.minY = this.bGz - 1.0;
        a2.maxY = this.bGA - 0.4;
        List<Pair<Vector3d, Vector3d>> list = this.bGx;
        synchronized (list) {
            this.a(arrayList, a2);
        }
    }

    private void a(List<Vector3d> list, a a2) {
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Object object;
            Vector3d vector3d = list.get(i2);
            double d2 = this.e(vector3d);
            double d3 = 2.147483647E9;
            Object object2 = null;
            for (int i3 = 0; i3 < list.size(); ++i3) {
                double d4;
                double d5;
                double d6;
                if (i3 == i2) continue;
                object = list.get(i3);
                double d7 = this.e((Vector3d)object);
                double d8 = ((Vector3d)object).x - vector3d.x;
                double d9 = ((Vector3d)object).z - vector3d.z;
                if ((d2 < 5.0 || d7 < 5.0) && (d6 = Math.toDegrees(Math.atan2(d5 = Math.abs(vector3d.y - ((Vector3d)object).y), d4 = Math.sqrt(d8 * d8 + d9 * d9)))) < 55.0 || !this.a(vector3d, (Vector3d)object, a2) || !((d4 = d8 * d8 + d9 * d9 + (d5 = ((Vector3d)object).y - vector3d.y) * d5) < d3)) continue;
                d3 = d4;
                object2 = object;
            }
            if (object2 == null) continue;
            list.remove(vector3d);
            list.remove(object2);
            Xk xk2 = db.minecraft.Vr().T((int)Math.round(vector3d.get(0) - 0.5), (int)Math.round(vector3d.get(1) - 0.5), (int)Math.round(vector3d.get(2) - 0.5));
            object = db.minecraft.kA().k(xk2);
            Xk xk3 = db.minecraft.Vr().T((int)Math.round(object2.get(0) - 0.5), (int)Math.round(object2.get(1) - 0.5), (int)Math.round(object2.get(2) - 0.5));
            XX xX2 = db.minecraft.kA().k(xk3);
            if (object.alW().akT()) {
                vector3d = null;
                object2 = null;
            }
            this.bGx.add(new Pair<Vector3d, Object>(vector3d, object2));
            this.a(list, a2);
        }
    }

    private double e(Vector3d vector3d) {
        double d2 = this.bGw.lO() - vector3d.x;
        double d3 = this.bGw.lQ() - vector3d.z;
        return d2 * d2 + d3 * d3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void render() {
        List<Pair<Vector3d, Vector3d>> list = this.bGx;
        synchronized (list) {
            if (this.bGw != null) {
                Color color;
                Vector3d vector3d;
                float f2;
                if (!db.minecraft.kA().getEntities().contains(this.bGw)) {
                    this.bGw = null;
                    return;
                }
                if (this.bGx.size() == 0) {
                    this.aTg();
                    if (this.bGx.size() == 0) {
                        this.bGw = null;
                        return;
                    }
                }
                if (this.mode == b.LINE) {
                    db.iW.color(this.creeperLineColor.bqZ(), this.creeperLineColor.bra(), this.creeperLineColor.brb(), this.creeperLineColor.getAlpha());
                }
                db.iW.adW();
                db.iW.adZ();
                db.iW.aW(770, 771);
                db.iW.aen();
                Wf wf2 = db.ja;
                Vw vw2 = db.minecraft.getRenderManager();
                double d2 = vw2.acs();
                double d3 = vw2.act();
                double d4 = vw2.acu();
                db.iW.z(-d2, -d3, -d4);
                GL11.glLineWidth((float)this.creeperLineWidth.getValue().floatValue());
                if (this.mode == b.LINE || this.mode == b.BOTH) {
                    float f3;
                    if (this.mode == b.LINE) {
                        wf2.a(1, Wf.a.POSITION);
                    } else {
                        wf2.a(1, Wf.a.POSITION_COLOR);
                    }
                    f2 = f3 = 1.0f / (float)this.bGx.size();
                    for (Pair<Vector3d, Vector3d> pair : this.bGx) {
                        Vector3d object = (Vector3d)pair.getA();
                        if (object != null) {
                            vector3d = (Vector3d)pair.getB();
                            wf2.A(object.x, object.y, object.z);
                            if (this.mode == b.BOTH) {
                                color = Color.getHSBColor(f2, 1.0f, 1.0f);
                                wf2.p(color.getRed(), color.getGreen(), color.getBlue(), (int)(this.creeperLineColor.getAlpha() * 255.0f));
                            }
                            wf2.endVertex();
                            wf2.A(vector3d.x, vector3d.y, vector3d.z);
                            if (this.mode == b.BOTH) {
                                color = Color.getHSBColor(f2, 1.0f, 1.0f);
                                wf2.p(color.getRed(), color.getGreen(), color.getBlue(), (int)(this.creeperLineColor.getAlpha() * 255.0f));
                            }
                            wf2.endVertex();
                        }
                        f2 += f3;
                    }
                    wf2.RH();
                }
                if (this.mode == b.BOTH || this.mode == b.OUTLINE) {
                    wf2.a(7, Wf.a.POSITION_COLOR);
                    a a2 = new a();
                    float f4 = f2 = 1.0f / (float)this.bGx.size();
                    for (Pair pair : this.bGx) {
                        vector3d = (Vector3d)pair.getA();
                        if (vector3d != null) {
                            color = Color.getHSBColor(f4, 1.0f, 1.0f);
                            this.a(vector3d, a2);
                            a2.ae(0.025);
                            this.a(a2, color);
                            Vector3d vector3d2 = (Vector3d)pair.getB();
                            this.a(vector3d2, a2);
                            a2.ae(0.025);
                            this.a(a2, color);
                        }
                        f4 += f2;
                    }
                    wf2.RH();
                }
                GL11.glLineWidth((float)1.0f);
                db.iW.z(d2, d3, d4);
                db.iW.aem();
                db.iW.aea();
                db.iW.adV();
            }
        }
    }

    private void a(Vector3d vector3d, a a2) {
        a2.minX = vector3d.x - 0.5;
        a2.maxX = a2.minX + 1.0;
        a2.minY = vector3d.y - 0.5;
        a2.maxY = a2.minY + 1.0;
        a2.minZ = vector3d.z - 0.5;
        a2.maxZ = a2.minZ + 1.0;
    }

    private void a(a a2, Color color) {
        Wf wf2 = db.ja;
        int n2 = color.getRed();
        int n3 = color.getGreen();
        int n4 = color.getBlue();
        int n5 = (int)(this.creeperLineColor.getAlpha() * 255.0f);
        wf2.A(a2.maxX, a2.minY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.maxY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.maxY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.minY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.minY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.maxY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.maxY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.minY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.maxY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.maxY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.maxY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.maxY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.minY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.minY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.minY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.minY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.minY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.minY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.maxY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.maxX, a2.maxY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.minY, a2.minZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.minY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.maxY, a2.maxZ).p(n2, n3, n4, n5).endVertex();
        wf2.A(a2.minX, a2.maxY, a2.minZ).p(n2, n3, n4, n5).endVertex();
    }

    private Vector3d T(double d2, double d3, double d4) {
        if (d2 == -0.0) {
            d2 = 0.0;
        }
        if (d3 == -0.0) {
            d3 = 0.0;
        }
        if (d4 == -0.0) {
            d4 = 0.0;
        }
        return new Vector3d(d2, d3, d4);
    }

    private Vector3d a(Vector3d vector3d, Vector3d vector3d2, double d2) {
        double d3;
        double d4 = vector3d2.x - vector3d.x;
        double d5 = vector3d2.y - vector3d.y;
        double d6 = vector3d2.z - vector3d.z;
        if (!(d4 * d4 < (double)1.0E-7f) && (d3 = (d2 - vector3d.x) / d4) >= 0.0 && d3 <= 1.0) {
            return this.T(vector3d.x + d4 * d3, vector3d.y + d5 * d3, vector3d.z + d6 * d3);
        }
        return null;
    }

    private Vector3d b(Vector3d vector3d, Vector3d vector3d2, double d2) {
        double d3;
        double d4 = vector3d2.x - vector3d.x;
        double d5 = vector3d2.y - vector3d.y;
        double d6 = vector3d2.z - vector3d.z;
        if (!(d5 * d5 < (double)1.0E-7f) && (d3 = (d2 - vector3d.y) / d5) >= 0.0 && d3 <= 1.0) {
            return this.T(vector3d.x + d4 * d3, vector3d.y + d5 * d3, vector3d.z + d6 * d3);
        }
        return null;
    }

    private Vector3d c(Vector3d vector3d, Vector3d vector3d2, double d2) {
        double d3;
        double d4 = vector3d2.x - vector3d.x;
        double d5 = vector3d2.y - vector3d.y;
        double d6 = vector3d2.z - vector3d.z;
        if (!(d6 * d6 < (double)1.0E-7f) && (d3 = (d2 - vector3d.z) / d6) >= 0.0 && d3 <= 1.0) {
            return this.T(vector3d.x + d4 * d3, vector3d.y + d5 * d3, vector3d.z + d6 * d3);
        }
        return null;
    }

    private double b(Vector3d vector3d, Vector3d vector3d2) {
        double d2 = vector3d2.x - vector3d.x;
        double d3 = vector3d2.y - vector3d.y;
        double d4 = vector3d2.z - vector3d.z;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    private boolean a(Vector3d vector3d, Vector3d vector3d2, a a2) {
        Vector3d vector3d3 = this.a(vector3d, vector3d2, a2.minX);
        Vector3d vector3d4 = this.a(vector3d, vector3d2, a2.maxX);
        Vector3d vector3d5 = this.b(vector3d, vector3d2, a2.minY);
        Vector3d vector3d6 = this.b(vector3d, vector3d2, a2.maxY);
        Vector3d vector3d7 = this.c(vector3d, vector3d2, a2.minZ);
        Vector3d vector3d8 = this.c(vector3d, vector3d2, a2.maxZ);
        if (a2.f(vector3d3)) {
            vector3d3 = null;
        }
        if (a2.f(vector3d4)) {
            vector3d4 = null;
        }
        if (a2.g(vector3d5)) {
            vector3d5 = null;
        }
        if (a2.g(vector3d6)) {
            vector3d6 = null;
        }
        if (a2.h(vector3d7)) {
            vector3d7 = null;
        }
        if (a2.h(vector3d8)) {
            vector3d8 = null;
        }
        Vector3d vector3d9 = null;
        if (vector3d3 != null) {
            vector3d9 = vector3d3;
        }
        if (vector3d4 != null && (vector3d9 == null || this.b(vector3d, vector3d4) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d4;
        }
        if (vector3d5 != null && (vector3d9 == null || this.b(vector3d, vector3d5) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d5;
        }
        if (vector3d6 != null && (vector3d9 == null || this.b(vector3d, vector3d6) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d6;
        }
        if (vector3d7 != null && (vector3d9 == null || this.b(vector3d, vector3d7) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d7;
        }
        if (vector3d8 != null && (vector3d9 == null || this.b(vector3d, vector3d8) < this.b(vector3d, vector3d9))) {
            vector3d9 = vector3d8;
        }
        return vector3d9 != null;
    }

    public static class a {
        public double minX;
        public double minY;
        public double minZ;
        public double maxX;
        public double maxY;
        public double maxZ;

        public a() {
        }

        public a(double d2, double d3, double d4, double d5, double d6) {
            this.minX = d2 - d5 / 2.0;
            this.maxX = d2 + d5;
            this.minY = d3;
            this.maxY = d3 + d6;
            this.minZ = d4 - d5 / 2.0;
            this.maxZ = d4 + d5;
        }

        public void ae(double d2) {
            this.minX -= d2;
            this.minY -= d2;
            this.minZ -= d2;
            this.maxX += d2;
            this.maxY += d2;
            this.maxZ += d2;
        }

        public boolean f(Vector3d vector3d) {
            if (vector3d == null) {
                return true;
            }
            return !(vector3d.y >= this.minY && vector3d.y <= this.maxY && vector3d.z >= this.minZ && vector3d.z <= this.maxZ);
        }

        public boolean g(Vector3d vector3d) {
            if (vector3d == null) {
                return true;
            }
            return !(vector3d.x >= this.minX && vector3d.x <= this.maxX && vector3d.z >= this.minZ && vector3d.z <= this.maxZ);
        }

        public boolean h(Vector3d vector3d) {
            if (vector3d == null) {
                return true;
            }
            return !(vector3d.x >= this.minX && vector3d.x <= this.maxX && vector3d.y >= this.minY && vector3d.y <= this.maxY);
        }
    }

    public static enum b {
        OUTLINE,
        LINE,
        BOTH;

    }
}

