/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import net.badlion.a.Wf;
import net.badlion.a.Xk;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class anu
extends Ys {
    private transient HashSet<Xk> bBn;
    private transient Vector2d bBo;
    private transient boolean border;

    public anu(Vector2d vector2d, boolean bl2) {
        super("ParticleBlockHighlight", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.bBn = new HashSet();
        this.bBo = vector2d;
        this.border = bl2;
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.WORLD_RENDER);
        this.registerEvent(a.PARTICLE_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!(ais2.isEnabled() && asw.isOnSkyblock() && db.minecraft.kA() != null && this.aPS())) {
            this.bBn.clear();
            return;
        }
        if (event instanceof fY) {
            this.aPT();
        }
        if (event instanceof fT) {
            this.KO();
        }
        if (event instanceof ft) {
            this.b((ft)event);
        }
    }

    protected void b(ft ft2) {
    }

    protected boolean aPS() {
        return false;
    }

    protected boolean z(Xk xk2) {
        return true;
    }

    protected U aPR() {
        return U.cEf;
    }

    protected void KO() {
        ArrayList<Xk> arrayList = new ArrayList<Xk>();
        for (Xk xk2 : this.bBn) {
            if (this.z(xk2)) continue;
            arrayList.add(xk2);
        }
        for (Xk xk2 : arrayList) {
            this.bBn.remove(xk2);
        }
    }

    public void A(Xk xk2) {
        this.bBn.add(xk2);
    }

    protected void aPT() {
        U u2 = this.aPR();
        db.iW.adZ();
        db.iW.aen();
        db.iW.adT();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.aes();
        Vector3d vector3d = bi.l(db.ja.afe());
        db.iW.b((Vector3dc)vector3d.negate());
        Wf wf2 = db.ja;
        W.a(u2);
        for (Xk xk2 : this.bBn) {
            wf2.a(this.border ? 3 : 7, Wf.a.POSITION);
            double d2 = xk2.getX();
            double d3 = xk2.getY();
            double d4 = xk2.getZ();
            double d5 = this.bBo.get(0);
            double d6 = this.bBo.get(1);
            d2 += 0.5 - d5 / 2.0;
            d4 += 0.5 - d5 / 2.0;
            if (this.border) {
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d6).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d6).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d6).endVertex();
                wf2.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d5).endVertex();
                wf2.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
                wf2.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            } else {
                wf2.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d6).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d5).endVertex();
                wf2.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d6).endVertex();
                wf2.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d6).endVertex();
            }
            wf2.RH();
        }
        db.iW.aet();
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
    }
}

