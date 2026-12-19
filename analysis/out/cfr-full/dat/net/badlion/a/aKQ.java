/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.akn;
import net.badlion.a.akp;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.clientcommon.mods.render.cJ;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class akq
extends akn {
    private static final aCN bro = new aCN(-65536);
    private static final aCN brp = new aCN(-16711936);
    private UI brq = null;
    private Vector3dc brr = null;
    private Vector3dc brs = null;
    private boolean brt = false;

    public akq() {
        super(akp.CONTROL);
    }

    @Override
    public void aIo() {
    }

    @Override
    public void aIp() {
        this.brq = null;
        this.brr = null;
        this.brs = null;
        this.brt = false;
    }

    @Override
    public void KO() {
        this.brs = this.brr;
        if (this.brq != null) {
            if (this.brr != null && this.brq.lO() == this.brq.Xu() && this.brq.lQ() == this.brq.Xw()) {
                return;
            }
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            int n2 = cJ.bgo() + 100;
            if (ais2.dojoControlHelperPingAccounting.isFalse()) {
                n2 = 0;
            }
            Vector3d vector3d = new Vector3d(this.brq.lO() + (this.brq.lO() - this.brq.Xu()) * 20.0 * (double)n2 / 1000.0, this.brq.lP() + (this.brq.lP() - this.brq.Xv()) * 20.0 * (double)n2 / 1000.0, this.brq.lQ() + (this.brq.lQ() - this.brq.Xw()) * 20.0 * (double)n2 / 1000.0);
            while (!db.minecraft.kA().k(db.minecraft.Vr().T((int)vector3d.x(), (int)vector3d.y(), (int)vector3d.z())).alW().akK()) {
                vector3d.add(0.0, 0.1, 0.0);
            }
            this.brr = vector3d;
            this.brt = ais2.dojoControlHelperHighlightHover.isTrue() && this.d(this.brr.x() - 1.0, this.brr.y(), this.brr.z() - 1.0, 2.0, 2.0);
        }
    }

    @Override
    public void cM(float f2) {
        if (this.brs == null) {
            return;
        }
        Vector3d vector3d = this.brr.sub(this.brs, new Vector3d());
        Vector3d vector3d2 = this.brs.add((Vector3dc)vector3d.mul((double)f2), new Vector3d());
        ci.a(vector3d2.x() - 0.5, vector3d2.y(), vector3d2.z() - 0.5, 1.0, 2.0, 1.0, this.brt ? brp : bro, false, 3.0f, true, f2);
    }

    @Override
    public void b(eV eV2) {
        if (this.brq != null) {
            return;
        }
        if (eV2.kw().WS()) {
            this.brq = eV2.kw();
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.dojoControlHelper.isTrue();
    }

    private boolean d(double d2, double d3, double d4, double d5, double d6) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        Vector3d vector3d = uP2.WJ().normalize(0.1, new Vector3d());
        Vector3d vector3d2 = uP2.Zm();
        if (!db.getInstance().fr().is1_16AndUp()) {
            vector3d2.add(0.0, (double)uP2.Zq(), 0.0);
        }
        double d7 = vector3d2.distance(d2 + d5 / 2.0, d3 + d6 / 2.0, d4 + d5 / 2.0);
        vector3d2.add((Vector3dc)vector3d.normalize(d7 - d5 - d6, new Vector3d()));
        for (double d8 = d7 - d5 - d6; d8 < d7 + d5 + d6; d8 += 0.1) {
            if (d2 < vector3d2.x() && d2 + d5 > vector3d2.x() && d3 < vector3d2.y() && d3 + d6 > vector3d2.y() && d4 < vector3d2.z() && d4 + d5 > vector3d2.z()) {
                return true;
            }
            vector3d2.add((Vector3dc)vector3d);
        }
        return false;
    }
}

