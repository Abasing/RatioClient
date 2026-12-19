/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.Vg;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.akn;
import net.badlion.a.akp;
import net.badlion.a.db;
import net.badlion.a.ft;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class akv
extends akn {
    private static final aCN brC = new aCN(1.0f, 0.0f, 0.0f, 1.0f);
    private static final aCN brD = new aCN(1.0f, 0.0f, 0.0f, 0.39215687f);
    private final List<a> brE = new ArrayList<a>();
    private final Set<UI> brF = new HashSet<UI>();

    public akv() {
        super(akp.TENACITY);
    }

    @Override
    public void aIo() {
    }

    @Override
    public void aIp() {
        this.brE.clear();
        this.brF.clear();
    }

    @Override
    public void KO() {
        for (UI object : db.minecraft.kA().getEntities()) {
            UO uO2;
            Vg vg2;
            if (!object.WL() || this.brF.contains(object) || (vg2 = (uO2 = (UO)object).cI(0)).isEmpty() || !vg2.aaF().equals("coal_block")) continue;
            this.brF.add(object);
            this.brE.add(new a(uO2));
        }
        Iterator<Object> iterator = this.brE.iterator();
        while (iterator.hasNext()) {
            a a2 = (a)iterator.next();
            a2.tick();
            if (!a2.aEk()) continue;
            iterator.remove();
        }
    }

    @Override
    public void cM(float f2) {
        for (a a2 : this.brE) {
            a2.cM(f2);
        }
    }

    @Override
    public void a(ft ft2) {
        if (!ft2.lq().Ya()) {
            return;
        }
        a a2 = null;
        double d2 = 25.0;
        for (a a3 : this.brE) {
            double d3 = a3.z(ft2.lq());
            if (!(d3 < d2)) continue;
            d2 = d3;
            a2 = a3;
        }
        if (a2 != null) {
            a2.b(ft2);
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.dojoTenacityHelper.isTrue();
    }

    private static class a {
        private final UI brG;
        private final Vector3dc brH;
        private final Vector3d brI = new Vector3d(0.0, 0.0, 0.0);
        private int brJ = 0;
        private Xk brK = null;

        public a(UI uI2) {
            this.brG = uI2;
            this.brH = this.aIy();
        }

        public void cM(float f2) {
            Vector3dc vector3dc = this.aIy();
            Vector3d vector3d = vector3dc.add(this.H(50.0), new Vector3d());
            ci.a(vector3dc, (Vector3dc)vector3d, brC, 3.0f, true, f2);
            if (this.brK != null) {
                ci.a(this.brK, brC, 3.0f, false, true, f2);
                ci.a(this.brK, brD, 3.0f, true, true, f2);
            }
        }

        public void b(ft ft2) {
            Vector3dc vector3dc = this.aIz();
            Vector3d vector3d = new Vector3d(ft2.lk(), ft2.ll(), ft2.lm());
            ++this.brJ;
            this.brI.add((Vector3dc)vector3d.sub(vector3dc, new Vector3d()));
        }

        private Vector3dc aIx() {
            if (this.brJ == 0) {
                return this.brI;
            }
            return this.brI.div((double)this.brJ, new Vector3d());
        }

        private Vector3dc aIy() {
            Vector3dc vector3dc = this.aIx();
            return new Vector3d(this.brG.lO() + vector3dc.get(0), this.brG.lP() + vector3dc.get(1), this.brG.lQ() + vector3dc.get(2));
        }

        private Vector3dc aIz() {
            return new Vector3d(this.brG.lO(), this.brG.lP(), this.brG.lQ());
        }

        private Vector3dc H(double d2) {
            Vector3dc vector3dc = this.aIz();
            return vector3dc.sub(this.brH, new Vector3d()).normalize(d2);
        }

        public void tick() {
            Vector3dc vector3dc = this.aIy();
            Vector3dc vector3dc2 = this.H(0.1);
            for (int i2 = 0; i2 < 500; ++i2) {
                Xk xk2 = db.minecraft.Vr().T((int)Math.floor(vector3dc.x() + vector3dc2.x() * (double)i2), (int)Math.floor(vector3dc.y() + vector3dc2.y() * (double)i2), (int)Math.floor(vector3dc.z() + vector3dc2.z() * (double)i2));
                XX xX2 = db.minecraft.kA().k(xk2);
                if (xX2.alW().akK() || xX2.alW().aks() || xX2.alW().aaq()) continue;
                this.brK = xk2;
                return;
            }
            this.brK = null;
        }

        public boolean aEk() {
            return this.brG.isDead();
        }

        public double z(UI uI2) {
            Vector3dc vector3dc = this.aIy();
            return vector3dc.distance(uI2.lO(), uI2.lP(), uI2.lQ());
        }
    }
}

