/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.Yc;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fq;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class g
extends ait {
    private transient List<a> bGb;
    private transient UP ri;
    private transient Vector3d bGc;
    private transient int adj = 0;
    private transient Yc qA;
    private transient ais skyblockAddons;

    public g() {
        super("Breadcrumbs", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableBreadCrumbs.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableBreadCrumbs.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Enable Breadcrumbs", new Object[0]);
    }

    private boolean aTa() {
        if (asw.getCurrentLocation() == null) {
            return false;
        }
        boolean bl2 = asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT;
        boolean bl3 = asw.getCurrentLocation().isCrystalHollows();
        if (this.skyblockAddons != null && (this.skyblockAddons.enableBreadCrumbsOnlyDwarvenMines.isTrue() || this.skyblockAddons.enableBreadCrumbsOnlyCrystalHollows.isTrue())) {
            if (this.skyblockAddons.enableBreadCrumbsOnlyDwarvenMines.isTrue() && bl2 && !bl3) {
                return true;
            }
            return this.skyblockAddons.enableBreadCrumbsOnlyCrystalHollows.isTrue() && bl3;
        }
        return true;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.aTa()) {
            return;
        }
        if (event instanceof fY) {
            this.aTb();
        }
        if (event instanceof fq) {
            if (this.qA == null) {
                this.qA = db.minecraft.kA();
            } else if (this.qA != db.minecraft.kA()) {
                if (this.bGb != null) {
                    this.bGb.clear();
                }
                this.qA = db.minecraft.kA();
                this.ri = null;
            }
            if (this.ri == null) {
                this.ri = db.minecraft.UP();
            }
            Vector3d vector3d = new Vector3d(this.ri.lO(), this.ri.lP(), this.ri.lQ());
            if (this.bGc == null) {
                this.bGc = vector3d;
            } else if (((fq)event).lh() && this.bGc.distance((Vector3dc)vector3d) >= 1.0) {
                this.bGc = vector3d;
                this.aTc();
            }
        }
        if (event instanceof fT) {
            if (this.skyblockAddons == null) {
                this.skyblockAddons = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            }
            ++this.adj;
        }
        super.onEvent(event);
    }

    private void aTb() {
        if (this.bGb == null) {
            return;
        }
        db.iW.aes();
        db.iW.aen();
        db.iW.dM(false);
        db.iW.adT();
        db.iW.adZ();
        db.iW.aW(770, 771);
        Vector3d vector3d = bi.l(db.ja.afe());
        db.iW.b((Vector3dc)vector3d.negate());
        Wf wf2 = db.ja;
        aCN aCN2 = this.skyblockAddons.breadCrumbsColor;
        double d2 = this.skyblockAddons.breadCrumbsSize.doubleValue();
        Iterator<a> iterator = this.bGb.iterator();
        a a2 = null;
        while (iterator.hasNext()) {
            a a3 = iterator.next();
            if (a3.bGe <= this.adj) {
                iterator.remove();
                continue;
            }
            if (this.skyblockAddons.breadCrumbsLine.isTrue() && a2 != null) {
                this.a(a2.bGd, a3.bGd);
            }
            Vector3d vector3d2 = a3.bGd;
            ass ass2 = new ass(vector3d2.x, vector3d2.y, vector3d2.z, vector3d2.x + d2, vector3d2.y + 0.5 * d2, vector3d2.z + d2);
            wf2.a(7, Wf.a.POSITION_COLOR);
            wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.RH();
            a2 = a3;
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
        db.iW.dM(true);
        db.iW.adY();
        db.iW.aet();
    }

    private void a(Vector3d vector3d, Vector3d vector3d2) {
        U u2 = this.skyblockAddons.breadCrumbsLineColor.Ay();
        Wf wf2 = db.ja;
        double d2 = this.skyblockAddons.breadCrumbsSize.doubleValue();
        GL11.glLineWidth((float)this.skyblockAddons.breadCrumbsLineThickness.intValue());
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
        wf2.a(3, Wf.a.POSITION);
        wf2.A(vector3d.x + d2 / 2.0, vector3d.y + 0.25 * d2, vector3d.z + d2 / 2.0).endVertex();
        wf2.A(vector3d2.x + d2 / 2.0, vector3d2.y + 0.25 * d2, vector3d2.z + d2 / 2.0).endVertex();
        wf2.RH();
    }

    private void aTc() {
        if (this.bGb == null) {
            this.bGb = new ArrayList<a>();
        }
        if (!this.bGb.isEmpty()) {
            if (this.bGb.get((int)(this.bGb.size() - 1)).bGd.distance((Vector3dc)this.bGc) >= (double)this.skyblockAddons.breadCrumbsDistance.intValue()) {
                this.bGb.add(new a(this.bGc, this.adj + this.skyblockAddons.breadCrumbsDuration.intValue() * 20));
            }
        } else {
            this.bGb.add(new a(this.bGc, this.adj + this.skyblockAddons.breadCrumbsDuration.intValue() * 20));
        }
    }

    private static class a {
        public Vector3d bGd;
        public int bGe;

        public a(Vector3d vector3d, int n2) {
            this.bGd = vector3d;
            this.bGe = n2;
        }
    }
}

