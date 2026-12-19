/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.Vw;
import net.badlion.a.Wf;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.arM;
import net.badlion.a.db;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class arL {
    private transient ArrayList<UI> bUf = new ArrayList();
    private transient boolean bUg = true;
    private transient boolean bUh = false;
    private transient int bUi = -1;
    private transient int bUj = -1;
    private transient int bUk = -1;
    private transient int bUl = -1;
    private transient boolean bUm = false;

    public void tick() {
        UI uI2;
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null || uP2 == null) {
            return;
        }
        int n2 = this.gD((int)uP2.lO());
        int n3 = this.gD((int)uP2.lQ());
        if (!this.bUf.isEmpty() && this.aZu() && this.bUh && (uI2 = this.bUf.get(0)).isDead()) {
            this.aZs();
        }
        if (n2 != this.bUk || n3 != this.bUl || this.bUm) {
            this.aZt();
            this.bUm = false;
        }
        this.bUk = n2;
        this.bUl = n3;
    }

    public void aZs() {
        this.bUm = true;
    }

    public void aZt() {
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null || uP2 == null) {
            return;
        }
        int n2 = this.gD((int)uP2.lO());
        int n3 = this.gD((int)uP2.lQ());
        this.c(yc2, uP2);
        if (!this.bUh) {
            this.bUk = n2;
            this.bUl = n3;
            return;
        }
        boolean bl2 = !this.bUf.isEmpty();
        this.bUf.clear();
        for (UI uI2 : yc2.getEntities()) {
            if (!uI2.WQ() || !this.W(uI2) || uI2.isDead()) continue;
            this.bUf.add(uI2);
        }
        Collections.sort(this.bUf, new arM(this));
        if (this.bUf.isEmpty() && bl2 && n2 == this.bUi && n3 == this.bUj) {
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            ais2.aDi().aXp();
        }
    }

    public void cM(float f2) {
        if (this.bUf.size() > 0 && this.aZu() && this.bUh) {
            UI uI2 = this.bUf.get(0);
            this.a(uI2, f2, this.aZv(), this.bUg ? "Biggest" : "Smallest", this.aZv());
            if (this.aZx() || this.bUf.size() == 1) {
                return;
            }
            this.a(this.bUf.get(1), f2, this.aZw(), "", this.aZw());
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (ais2.blazeSolverRenderLine.isTrue()) {
                this.a(this.bUf.get(0), this.bUf.get(1), this.aZv());
            }
            if (this.bUf.size() == 2) {
                return;
            }
            if (ais2.blazeSolverRenderLine.isTrue()) {
                this.a(this.bUf.get(1), this.bUf.get(2), this.aZw());
            }
        }
    }

    private void c(Yc yc2, UP uP2) {
        Xk xk2;
        int n2 = this.gD((int)uP2.lO()) + 17 - 43 + 8;
        int n3 = this.gD((int)uP2.lQ()) + 16 - 43 + 8;
        int n4 = 18;
        int n5 = 68;
        Xk xk3 = db.minecraft.Vr().T(n2, n4, n3);
        if (yc2.k(xk3).alW().akr()) {
            this.bUg = true;
            this.bUh = true;
            this.bUi = this.gD((int)uP2.lO());
            this.bUj = this.gD((int)uP2.lQ());
        }
        if (yc2.k(xk2 = db.minecraft.Vr().T(n2, n5, n3)).alW().akr()) {
            this.bUg = false;
            this.bUh = true;
            this.bUi = this.gD((int)uP2.lO());
            this.bUj = this.gD((int)uP2.lQ());
        }
    }

    private void a(UI uI2, float f2, aCN aCN2, String string, aCN aCN3) {
        boolean bl2;
        Wf wf2 = db.ja;
        double d2 = uI2.Xu() + (uI2.lO() - uI2.Xu()) * (double)f2;
        double d3 = uI2.Xv() + (uI2.lP() - uI2.Xv()) * (double)f2;
        double d4 = uI2.Xw() + (uI2.lQ() - uI2.Xw()) * (double)f2;
        Vector3dc vector3dc = db.ja.afe();
        double d5 = vector3dc.x();
        double d6 = vector3dc.y();
        double d7 = vector3dc.z();
        float f3 = 2.0f;
        float f4 = (float)(d2 - 0.5 - d5);
        float f5 = (float)(d2 + 0.5 - d5);
        float f6 = (float)(d3 - d6);
        float f7 = (float)(d3 + (double)f3 - d6);
        float f8 = (float)(d4 - 0.5 - d7);
        float f9 = (float)(d4 + 0.5 - d7);
        int n2 = (int)(aCN2.bqZ() * 255.0f);
        int n3 = (int)(aCN2.bra() * 255.0f);
        int n4 = (int)(aCN2.brb() * 255.0f);
        int n5 = (int)(aCN2.getAlpha() * 255.0f);
        db.iW.aen();
        db.iW.adS();
        db.iW.aej();
        boolean bl3 = bl2 = this.aZy() == a.OUTLINE;
        if (bl2) {
            db.iW.ci(5.0f);
            GL11.glPolygonMode((int)1032, (int)6913);
        }
        db.iW.adX();
        db.iW.dM(false);
        db.iW.aea();
        this.a(wf2, f4, f5, f6, f7, f8, f9, n2, n3, n4, n5);
        if (bl2) {
            db.iW.ci(1.0f);
            GL11.glPolygonMode((int)1032, (int)6914);
        }
        if (!this.aZx() && !string.equals("")) {
            this.a(uI2.lO(), uI2.lP() + (double)f3, uI2.lQ(), string, aCN3);
        }
        db.iW.adY();
        db.iW.dM(true);
        db.iW.adT();
        db.iW.aei();
        db.iW.aem();
    }

    private void a(UI uI2, UI uI3, aCN aCN2) {
        Vector3dc vector3dc = db.ja.afe();
        double d2 = vector3dc.x();
        double d3 = vector3dc.y();
        double d4 = vector3dc.z();
        int n2 = (int)(aCN2.bqZ() * 255.0f);
        int n3 = (int)(aCN2.bra() * 255.0f);
        int n4 = (int)(aCN2.brb() * 255.0f);
        int n5 = (int)(aCN2.getAlpha() * 255.0f);
        double d5 = uI2.lO() - d2;
        double d6 = uI2.lP() - d3 + 0.5;
        double d7 = uI2.lQ() - d4;
        double d8 = uI3.lO() - d2;
        double d9 = uI3.lP() - d3 + 0.5;
        double d10 = uI3.lQ() - d4;
        Wf wf2 = db.ja;
        db.iW.aen();
        db.iW.adS();
        db.iW.aej();
        db.iW.ci(5.0f);
        GL11.glPolygonMode((int)1032, (int)6913);
        db.iW.adX();
        db.iW.dM(false);
        db.iW.aea();
        wf2.a(1, Wf.a.POSITION_COLOR);
        wf2.A(d5, d6, d7).p(n2, n3, n4, n5).endVertex();
        wf2.A(d8, d9, d10).p(n2, n3, n4, n5).endVertex();
        wf2.RH();
        db.iW.ci(1.0f);
        GL11.glPolygonMode((int)1032, (int)6914);
        db.iW.adY();
        db.iW.dM(true);
        db.iW.adT();
        db.iW.aei();
        db.iW.aem();
    }

    private void a(double d2, double d3, double d4, String string, aCN aCN2) {
        Vw vw2 = db.minecraft.getRenderManager();
        Vt vt2 = db.minecraft.UO();
        int n2 = vt2.cq(string) / 2;
        double d5 = d2 - vw2.acs();
        double d6 = d3 - vw2.act();
        double d7 = d4 - vw2.acu();
        float f2 = -vw2.getPlayerViewY();
        float f3 = vw2.getPlayerViewX();
        float f4 = 180.0f;
        db.iW.aes();
        db.iW.aem();
        db.iW.z(d5, d6 + 1.0, d7);
        db.iW.A(f2, 0.0f, 1.0f, 0.0f);
        db.iW.A(f3, 1.0f, 0.0f, 0.0f);
        db.iW.A(f4, 0.0f, 0.0f, 1.0f);
        db.iW.r(0.05f, 0.05f, 0.05f);
        db.iW.adY();
        vt2.a(string, -n2, 0, aCN2, true, false);
        db.iW.dM(true);
        db.iW.aea();
        db.iW.aet();
    }

    private void a(Wf wf2, float f2, float f3, float f4, float f5, float f6, float f7, int n2, int n3, int n4, int n5) {
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(f2, f4, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f5, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f5, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f4, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f5, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f4, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f4, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f5, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f5, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f4, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f4, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f5, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f4, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f4, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f5, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f5, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f5, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f5, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f5, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f5, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f4, f6).p(n2, n3, n4, n5).endVertex();
        wf2.A(f3, f4, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f4, f7).p(n2, n3, n4, n5).endVertex();
        wf2.A(f2, f4, f6).p(n2, n3, n4, n5).endVertex();
        wf2.RH();
    }

    private int gD(int n2) {
        return (int)Math.floor((n2 + 8) / 32) * 32 - 8;
    }

    private boolean aZu() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        return this.W(uP2);
    }

    private boolean W(UI uI2) {
        int n2 = this.gD((int)uI2.lO());
        int n3 = this.gD((int)uI2.lQ());
        return n2 == this.bUi && n3 == this.bUj;
    }

    private aCN aZv() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.blazeLargeTextColor;
    }

    private aCN aZw() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.blazeSmallTextColor;
    }

    private boolean aZx() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons().blazeSolverSimpleMode.booleanValue();
    }

    private a aZy() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons().blazeSolverMode;
    }

    public void reset() {
        this.bUf = new ArrayList();
        this.bUg = true;
        this.bUh = false;
        this.bUi = -1;
        this.bUj = -1;
        this.bUk = -1;
        this.bUl = -1;
    }

    static /* synthetic */ boolean a(arL arL2) {
        return arL2.bUg;
    }

    public static enum a {
        OUTLINE,
        CUBE;

    }
}

