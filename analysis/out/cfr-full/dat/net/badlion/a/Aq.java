/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adp$a
 *  arm
 *  auh
 *  auh$a
 *  cj
 *  jy
 *  nb
 *  org.joml.Vector3d
 *  ps
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.XG;
import net.badlion.a.aga;
import net.badlion.a.ahU;
import net.badlion.a.ahX;
import net.badlion.a.ahY;
import net.badlion.a.ahZ;
import net.badlion.a.db;
import net.badlion.a.sA;
import org.joml.Vector3d;

public class aQ
extends bew
implements ahX {
    public aQ(ave ave2, adm adm2, bcy bcy2, nb nb2) {
        super(ave2, adm2, bcy2, nb2);
        this.bA.c = true;
        this.bA.b = true;
        db.getInstance().fC().wr().a(this);
        db.getInstance().fI().k(sA.class);
        db.getInstance().getWrapper().getActiveModProfile().getReplay().azq();
    }

    @Override
    public boolean dK() {
        pk pk2 = ave.A().ac();
        return pk2 != null && !pk2.equals(this);
    }

    @Override
    public void m(double d2, double d3, double d4) {
        this.n(this.s + d2, this.t + d3, this.u + d4);
    }

    @Override
    public void n(double d2, double d3, double d4) {
        this.p = this.s = d2;
        this.P = this.s;
        this.q = this.t = d3;
        this.Q = this.t;
        this.r = this.u = d4;
        this.R = this.u;
        float f2 = this.J / 2.0f;
        float f3 = this.K;
        this.a(new aug(d2 - (double)f2, d3, d4 - (double)f2, d2 + (double)f2, d3 + (double)f3, d4 + (double)f2));
    }

    @Override
    public void d(float f2, float f3) {
        this.B = this.z = XG.cz(f2);
        this.A = this.y = f3;
    }

    @Override
    public void t_() {
        pk pk2;
        ahU ahU2 = db.getInstance().fC().wr().aBO();
        aga aga2 = db.getInstance().fC().ayt();
        if (aga2.ayY() != null || aga2.ayX() != null) {
            this.a(aga2);
        }
        if (ahU2 instanceof ahY && (pk2 = ave.A().ac()) instanceof wn) {
            this.bi.c = 0;
            this.bi.a[0] = ((wn)pk2).bZ();
        }
        if (ahU2 instanceof ahZ) {
            super.t_();
            this.bA.b = true;
        }
    }

    @Override
    public void forceUpdate() {
        ++this.W;
        this.t_();
    }

    @Override
    public void a(aga aga2) {
        if (aga2.ayX() != null && db.minecraft.kA() != null) {
            for (UP uP2 : db.minecraft.kA().ang()) {
                if (!uP2.WI().equals(aga2.ayX().WI())) continue;
                db.minecraft.d(uP2);
                db.getInstance().fC().wr().q(uP2);
                break;
            }
        } else if (aga2.ayY() != null) {
            this.n(aga2.ayY().x, aga2.ayY().y, aga2.ayY().z);
            this.d(aga2.aza(), aga2.azb());
        }
        aga2.ayZ();
    }

    @Override
    public void dL() {
        this.h = this.f;
        this.i = this.g;
        this.g += (this.z - this.g) * 0.5f;
        this.f += (this.y - this.f) * 0.5f;
    }

    @Override
    public Vector3d dM() {
        return new Vector3d(this.s, this.t, this.u);
    }

    @Override
    public float getPitch() {
        return this.B;
    }

    @Override
    public float getYaw() {
        return this.A;
    }

    @Override
    public Vector3d dN() {
        return new Vector3d(this.P, this.Q, this.R);
    }

    @Override
    public void dO() {
        auh auh2 = ave.A().s;
        if (auh2 != null && auh2.a == auh.a.c && auh2.d != null && (auh2.d instanceof wn || auh2.d instanceof ps)) {
            db.getInstance().fC().wr().q(auh2.d.getBadlionEntity());
        }
    }

    @Override
    public boolean dP() {
        pk pk2 = ave.A().ac();
        return pk2 != null && !pk2.equals(this) && pk2 instanceof wn;
    }

    @Override
    public UI F(int n2) {
        pk pk2 = this.o.a(n2);
        return pk2 == null ? null : pk2.getBadlionEntity();
    }

    @Override
    public boolean ad() {
        return false;
    }

    @Override
    public boolean ae() {
        return false;
    }

    @Override
    public boolean a(cj cj2, cq cq2, zx zx2) {
        return false;
    }

    @Override
    public void Z() {
    }

    @Override
    public boolean v() {
        if (this.dK()) {
            UUID uUID = db.minecraft.Vj().WI();
            bdc bdc2 = ave.A().u().a(uUID);
            return bdc2 != null && bdc2.b() == adp.a.e;
        }
        return false;
    }

    @Override
    public boolean ax() {
        if (this.dK()) {
            return ave.A().ac().ax();
        }
        return true;
    }

    @Override
    public boolean aj() {
        if (this.dK()) {
            return ave.A().ac().aj();
        }
        return false;
    }

    @Override
    public boolean a(arm arm2) {
        if (this.dK()) {
            return ave.A().ac().a(arm2);
        }
        return false;
    }

    @Override
    public boolean at() {
        if (this.dK()) {
            return ave.A().ac().at();
        }
        return false;
    }

    @Override
    public boolean ab() {
        if (this.dK()) {
            return ave.A().ac().ab();
        }
        return false;
    }

    @Override
    public boolean V() {
        if (this.dK()) {
            return ave.A().ac().V();
        }
        return false;
    }

    @Override
    public jy i() {
        pk pk2 = ave.A().ac();
        if (pk2 != null && !pk2.equals(this) && pk2 instanceof bet) {
            return ((bet)pk2).i();
        }
        return super.i();
    }

    @Override
    public String l() {
        pk pk2 = this.c.ac();
        if (pk2 != null && !pk2.equals(this) && pk2 instanceof bet) {
            return ((bet)pk2).l();
        }
        return super.l();
    }

    @Override
    public float l(float f2) {
        pk pk2 = ave.A().ac();
        if (pk2 != null && !pk2.equals(this) && pk2 instanceof wn) {
            return ((wn)pk2).l(f2);
        }
        return 0.0f;
    }
}

