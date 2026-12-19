/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.HashSet;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UT;
import net.badlion.a.UX;
import net.badlion.a.Ve;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fR;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ay
extends ait {
    private static final Ve bGY = db.minecraft.UW().b(UX.CHEST).kC();
    private transient HashSet<a> bLw = new HashSet();
    private transient a bLx;

    public ay() {
        super("Treasure Chest Helper", "", false, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showTreasureChestHelper.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showTreasureChestHelper.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Treasure Chest Helper", new Object[0]);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.PARTICLE_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
    }

    @Override
    public void onEvent(Event event) {
        ft ft2;
        Object object;
        Object object2;
        if (asw.getCurrentLocation() == null || !asw.getCurrentLocation().isCrystalHollows()) {
            return;
        }
        if (event instanceof fY) {
            float f2 = db.minecraft.UR().ake();
            object2 = this.bLw.iterator();
            while (object2.hasNext()) {
                object = (a)object2.next();
                if (!((a)object).a(((a)object).equals(this.bLx), this, f2)) continue;
                this.bLx = object;
            }
        }
        if (event instanceof eL) {
            eL eL2 = (eL)event;
            object2 = eL2.kx();
            object = db.minecraft.kA().k((Xk)object2);
            a a2 = new a((Xk)object2);
            if (object.alW().akD().a(bGY)) {
                if (db.minecraft.UP().b((Xk)object2) <= 150.0 && !this.bLw.contains(a2)) {
                    this.bLw.add(a2);
                }
            } else if (this.bLw.contains(a2)) {
                this.bLw.remove(a2);
                if (a2.equals(this.bLx)) {
                    this.bLx = null;
                }
            }
        }
        if (event instanceof fR) {
            UP uP2 = db.minecraft.UP();
            if (this.bLx != null && uP2 != null && (object = new Vector3d(((fR)(object2 = (fR)event)).lO(), ((fR)object2).lP(), ((fR)object2).lQ())).distance(uP2.lO(), uP2.lP(), uP2.lQ()) <= 100.0) {
                if (((fR)object2).lM().equals("random.orb") && ((fR)object2).lS() == 1.0f && ((fR)object2).lR() == 1.0f) {
                    ++this.bLx.bLy;
                } else if (((fR)object2).lM().equals("mob.villager.no")) {
                    this.bLx.bLy = 0;
                }
            }
        }
        if (event instanceof ft && (ft2 = (ft)event).lq().XU()) {
            ft2.lq().p(1.0f, 0.0f, 0.0f);
            object2 = null;
            if (XG.F(ft2.lk() % 1.0, 0.1, 0.001)) {
                object2 = db.minecraft.Vr().T((int)ft2.lk() - 1, (int)ft2.ll(), (int)ft2.lm());
            }
            if (XG.F(ft2.lk() % 1.0, 0.9, 0.001)) {
                object2 = db.minecraft.Vr().T((int)ft2.lk() + 1, (int)ft2.ll(), (int)ft2.lm());
            }
            if (XG.F(ft2.lm() % 1.0, 0.1, 0.001)) {
                object2 = db.minecraft.Vr().T((int)ft2.lk(), (int)ft2.ll(), (int)ft2.lm() - 1);
            }
            if (XG.F(ft2.lm() % 1.0, 0.9, 0.001)) {
                object2 = db.minecraft.Vr().T((int)ft2.lk(), (int)ft2.ll(), (int)ft2.lm() + 1);
            }
            if (object2 != null) {
                object = new a((Xk)object2);
                boolean bl2 = false;
                for (a a3 : this.bLw) {
                    if (!a3.equals(object)) continue;
                    a3.bLz = ft2;
                    bl2 = true;
                }
                if (!bl2) {
                    this.bLw.add((a)object);
                    ((a)object).bLz = ft2;
                }
            }
        }
        super.onEvent(event);
    }

    private static class a {
        public int bLy = 0;
        public Xk blockPos;
        public ft bLz;
        private static final double bzf = 0.005;

        public a(Xk xk2) {
            this.blockPos = xk2;
        }

        public int hashCode() {
            return this.blockPos.hashCode();
        }

        public boolean equals(Object object) {
            if (object == null) {
                return false;
            }
            return this.blockPos.equals(((a)object).blockPos);
        }

        public boolean a(boolean bl2, ay ay2, float f2) {
            XX xX2 = db.minecraft.kA().k(this.blockPos);
            if (!xX2.alW().afN()) {
                return false;
            }
            UT uT2 = db.minecraft.kA().l(this.blockPos);
            if (uT2.ZC()) {
                return false;
            }
            boolean bl3 = this.aUX();
            if (this.bLz != null) {
                aCN aCN2;
                if (bl3) {
                    this.bLz.lq().p(0.0f, 1.0f, 0.0f);
                    aCN2 = new aCN(-16711936);
                } else {
                    this.bLz.lq().p(1.0f, 0.0f, 0.0f);
                    aCN2 = new aCN(-65536);
                }
                ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                if (ais2.treasureChestReplaceParticles.isTrue()) {
                    ci.a(this.bLz.lk() - 0.1, this.bLz.ll() - 0.1, this.bLz.lm() - 0.1, 0.2, 0.2, 0.2, aCN2, true, true, f2);
                }
            }
            if (bl2 || bl3) {
                ci.a((double)this.blockPos.getX() + 0.5, (double)this.blockPos.getY() + 1.2, (double)this.blockPos.getZ() + 0.5, "Progress: " + this.bLy, ay2.textModeSettings.iG().isTrue(), false, false, false, f2);
            }
            return bl3;
        }

        private boolean aUX() {
            if (this.bLz == null) {
                return false;
            }
            UP uP2 = db.minecraft.UP();
            Vector3d vector3d = uP2.WJ().normalize(bi.bBS()).mul(0.005);
            Vector3dc vector3dc = asA.bbe();
            for (double d2 = 0.0; d2 < 5.0; d2 += 0.005) {
                vector3dc = vector3dc.add((Vector3dc)vector3d, bi.bBS());
                double d3 = vector3dc.x();
                double d4 = vector3dc.y();
                double d5 = vector3dc.z();
                if (!XG.F(d3, this.bLz.lk(), 0.1) || !XG.F(d4, this.bLz.ll(), 0.1) || !XG.F(d5, this.bLz.lm(), 0.1)) continue;
                return true;
            }
            return false;
        }
    }
}

