/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.Wa;
import net.badlion.a.Wf;
import net.badlion.a.Wj;
import net.badlion.a.aAC;
import net.badlion.a.aAE;
import net.badlion.a.aAF;
import net.badlion.a.aAH;
import net.badlion.a.aAu;
import net.badlion.a.aAw;
import net.badlion.a.db;
import org.joml.Vector3i;

public class aBc {
    public static final Wj crh = new Wj().dQ(true).dN(true).q(770, 771, 1, 0).dP(true);

    public void a(UP uP2, aAu aAu2, aAw aAw2, int n2, int n3, boolean bl2) {
        this.a(uP2, aAu2, aAw2, n2, n3, bl2, false);
    }

    public void a(UP uP2, aAu aAu2, aAw aAw2, int n2, int n3, boolean bl2, boolean bl3) {
        crh.setup();
        db.iW.aei();
        db.iW.aes();
        if (!bl2 && !db.getInstance().fr().is1_15AndUp() && uP2.lL()) {
            db.iW.s(0.0f, 0.2f, 0.0f);
        }
        float f2 = 0.0625f;
        Wa wa2 = uP2.Zw();
        wa2.a(aAw2.bps(), f2);
        aAH aAH2 = aAu2.d(aAw2.bps());
        if (aAH2 != null) {
            db.iW.r(f2, f2, f2);
            db.iW.s(aAw2.bpo(), aAw2.bpp(), aAw2.bpq());
            db.iW.r(aAw2.bil(), aAw2.bim(), aAw2.bpr());
            db.minecraft.UM().q(uP2.Zu());
            if (db.getInstance().fr().is1_17AndUp() && bl3) {
                db.ja.a(7, Wf.a.POSITION_TEX);
            } else {
                db.ja.a(7, Wf.a.ENTITY);
            }
            this.a(aAE.SOLID, aAH2, n2, n3);
            this.a(aAE.TRANSPARENT, aAH2, n2, n3);
            if (db.getInstance().fr().is1_17AndUp()) {
                db.minecraft.Va().dK(true);
            }
            db.ja.RH();
            if (db.getInstance().fr().is1_17AndUp()) {
                db.minecraft.Va().dK(false);
            }
        }
        db.iW.aet();
        crh.clear();
    }

    private void a(aAE aAE2, aAH aAH2, int n2, int n3) {
        for (aAF aAF2 : aAH2.a(aAE2)) {
            for (aAC aAC2 : aAC.SKIN_FACE_TYPES) {
                if (!aAF2.d(aAC2)) continue;
                this.a(aAF2, aAC2, n2, n3);
            }
        }
    }

    private void a(aAF aAF2, aAC aAC2, int n2, int n3) {
        Vector3i vector3i = aAC2.getNormal();
        switch (aAC2) {
            case UP: {
                this.f(aAF2.x, aAF2.y, aAF2.z, aAF2.cqT, aAF2.cqU, vector3i.x, vector3i.y, vector3i.z, n2, n3);
                break;
            }
            case DOWN: {
                this.e(aAF2.x, aAF2.y, aAF2.z, aAF2.cqT, aAF2.cqU, vector3i.x, vector3i.y, vector3i.z, n2, n3);
                break;
            }
            case NORTH: {
                this.d(aAF2.x, aAF2.y, aAF2.z, aAF2.cqT, aAF2.cqU, vector3i.x, vector3i.y, vector3i.z, n2, n3);
                break;
            }
            case SOUTH: {
                this.c(aAF2.x, aAF2.y, aAF2.z, aAF2.cqT, aAF2.cqU, vector3i.x, vector3i.y, vector3i.z, n2, n3);
                break;
            }
            case WEST: {
                this.a(aAF2.x, aAF2.y, aAF2.z, aAF2.cqT, aAF2.cqU, vector3i.x, vector3i.y, vector3i.z, n2, n3);
                break;
            }
            case EAST: {
                this.b(aAF2.x, aAF2.y, aAF2.z, aAF2.cqT, aAF2.cqU, vector3i.x, vector3i.y, vector3i.z, n2, n3);
            }
        }
    }

    private void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n2, int n3) {
        this.G(f2, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3 + 1.0f, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
    }

    private void b(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n2, int n3) {
        this.G(f2 + 1.0f, f3, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3 + 1.0f, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
    }

    private void c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n2, int n3) {
        this.G(f2, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
    }

    private void d(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n2, int n3) {
        this.G(f2 + 1.0f, f3 + 1.0f, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3 + 1.0f, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
    }

    private void e(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n2, int n3) {
        this.G(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3 + 1.0f, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3 + 1.0f, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3 + 1.0f, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
    }

    private void f(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int n2, int n3) {
        this.G(f2, f3, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2, f3, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3, f4).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
        this.G(f2 + 1.0f, f3, f4 + 1.0f).X(f5, f6).hD(n2).hE(n3).H(f7, f8, f9).bpE();
    }

    private aBc G(float f2, float f3, float f4) {
        db.ja.A(f2, f3, f4);
        return this;
    }

    private aBc X(float f2, float f3) {
        if (db.getInstance().fr().is1_15AndUp()) {
            db.ja.B(1.0f, 1.0f, 1.0f, 1.0f);
        }
        db.ja.b(f2, f3);
        return this;
    }

    private aBc hD(int n2) {
        db.ja.di(n2);
        return this;
    }

    private aBc hE(int n2) {
        if (db.getInstance().fr().is1_15AndUp()) {
            db.ja.dk(n2);
        }
        return this;
    }

    private aBc H(float f2, float f3, float f4) {
        db.ja.u(f2, f3, f4);
        return this;
    }

    private aBc bpE() {
        db.ja.endVertex();
        return this;
    }
}

