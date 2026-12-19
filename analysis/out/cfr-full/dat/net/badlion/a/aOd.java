/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aod
extends aiP {
    private static final aCN bDh = new aCN(0x66FF0000);
    private final List<a> bDi = new ArrayList<a>();

    @aiG
    public void c(fY fY2) {
        float f2 = db.minecraft.UR().ake();
        for (a a2 : this.bDi) {
            a2.cM(f2);
        }
    }

    @aiG
    private void b(ft ft2) {
        if (!asw.isInTheRift()) {
            return;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.riftOrbHelper.isFalse()) {
            return;
        }
        if (ft2.lq().XT() && (double)ft2.lq().Yd() < 0.2 && ft2.lq().Yd() > 0.0f) {
            for (a a2 : this.bDi) {
                if (!a2.O(ft2.lk(), ft2.ll(), ft2.lm())) continue;
                return;
            }
            if ((double)ft2.lq().Yc() > 0.8 && (double)ft2.lq().Ye() > 0.8) {
                this.bDi.add(new a(ft2.lk(), ft2.ll(), ft2.lm()));
            }
        }
    }

    @aiG
    public void e(fT fT2) {
        if (!asw.isInTheRift()) {
            this.bDi.clear();
            return;
        }
        Iterator<a> iterator = this.bDi.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isDead()) continue;
            iterator.remove();
        }
    }

    private static class a {
        private static final double bDj = 1.3;
        private static final int bDk = 100;
        private final Vector3dc[] bDl = new Vector3dc[100];
        private double x;
        private double y;
        private double z;
        private long bDm;
        private int bDn = 0;
        private int bDo = 0;

        public a(double d2, double d3, double d4) {
            this.x = d2;
            this.y = d3;
            this.z = d4;
            this.O(d2, d3, d4);
        }

        public boolean O(double d2, double d3, double d4) {
            if (Math.pow(this.x - d2, 2.0) + Math.pow(this.y - d3, 2.0) + Math.pow(this.z - d4, 2.0) < 6.960000000000001) {
                this.bDm = System.currentTimeMillis();
                this.bDn = (this.bDn + 1) % 99;
                if (this.bDo < 100) {
                    ++this.bDo;
                }
                this.bDl[this.bDn] = new Vector3d(d2, d3, d4);
                this.aQW();
                return true;
            }
            return false;
        }

        private void aQW() {
            if (this.bDo < 4) {
                Vector3dc vector3dc = this.bDl[this.bDn];
                this.x = vector3dc.get(0);
                this.y = vector3dc.get(1);
                this.z = vector3dc.get(2);
                return;
            }
            Vector3dc vector3dc = this.bDl[(this.bDn - (this.bDo - 1) + 100) % 99];
            Vector3dc vector3dc2 = this.bDl[(this.bDn - this.bDo / 3 + 100) % 99];
            Vector3dc vector3dc3 = this.bDl[(this.bDn - this.bDo * 2 / 3 + 100) % 99];
            Vector3dc vector3dc4 = this.bDl[this.bDn];
            if (vector3dc.distanceSquared(vector3dc4) < 0.010000000000000002) {
                return;
            }
            Vector3dc vector3dc5 = a.a(vector3dc, vector3dc2, vector3dc4, vector3dc3);
            if (Double.isNaN(vector3dc5.get(0))) {
                return;
            }
            this.x = vector3dc5.get(0);
            this.y = vector3dc5.get(1);
            this.z = vector3dc5.get(2);
        }

        private void cM(float f2) {
            if (this.bDo >= 5) {
                ci.a(this.x, this.y, this.z, 0.65f, bDh, true, f2);
            }
        }

        public boolean isDead() {
            return System.currentTimeMillis() - this.bDm > 500L;
        }

        private static Vector3dc a(Vector3dc vector3dc, Vector3dc vector3dc2, Vector3dc vector3dc3, Vector3dc vector3dc4) {
            Vector3d vector3d = vector3dc2.sub(vector3dc, new Vector3d());
            Vector3d vector3d2 = vector3dc3.sub(vector3dc, new Vector3d());
            Vector3d vector3d3 = vector3d.cross((Vector3dc)vector3d2, new Vector3d());
            double d2 = vector3d3.dot((Vector3dc)vector3d3);
            Vector3d vector3d4 = vector3d2.mul(vector3d.dot((Vector3dc)vector3d), new Vector3d()).sub((Vector3dc)vector3d.mul(vector3d2.dot((Vector3dc)vector3d2), new Vector3d())).cross((Vector3dc)vector3d3, new Vector3d()).div(2.0).div(d2).add(vector3dc);
            Vector3d vector3d5 = vector3d4.sub(vector3dc, new Vector3d());
            double d3 = Math.sqrt((Math.pow(1.3, 2.0) - vector3d5.dot((Vector3dc)vector3d5)) / d2);
            double d4 = -d3;
            Vector3d vector3d6 = vector3d3.mul(d3, new Vector3d()).add((Vector3dc)vector3d4);
            Vector3d vector3d7 = vector3d3.mul(d4, new Vector3d()).add((Vector3dc)vector3d4);
            double d5 = vector3dc4.distance((Vector3dc)vector3d6);
            double d6 = vector3dc4.distance((Vector3dc)vector3d7);
            if (Math.abs(d5 - 1.3) < Math.abs(d6 - 1.3)) {
                return vector3d6;
            }
            return vector3d7;
        }
    }
}

