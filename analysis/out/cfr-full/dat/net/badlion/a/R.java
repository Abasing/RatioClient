/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cy
 *  org.joml.Vector4f
 *  yo
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.aOk;
import net.badlion.a.aOq;
import net.badlion.a.aPx;
import net.badlion.a.eB;
import net.badlion.a.eF;
import net.badlion.a.eH;
import net.badlion.a.eq;
import net.badlion.a.o;
import net.badlion.a.s;
import net.badlion.a.u;
import net.badlion.a.v;
import net.badlion.a.x;
import org.joml.Vector4f;

public class r
implements eH {
    public pr cL;
    public o controller;

    public r(o o2) {
        this.controller = o2;
    }

    @Override
    public Vector4f a(eB eB2, float f2, float f3, float f4, float f5) {
        return this.controller.a(this.cL, eB2, f2, f3, f4, f5);
    }

    @Override
    public eq q(String string) {
        return this.controller.cr.meshes.get(string);
    }

    @Override
    public eF.a cE() {
        return this.controller.cm.oY;
    }

    @Override
    public UI cF() {
        return new aOq(this.cL);
    }

    @Override
    public void a(eB eB2) {
        this.controller.a(eB2);
    }

    @Override
    public void a(Vg vg2) {
        this.controller.cE = vg2 == null ? null : (zx)vg2.aaV();
    }

    @Override
    public void o(float f2) {
        this.controller.cF = f2;
    }

    @Override
    public void l(boolean bl2) {
        this.controller.cG = bl2;
    }

    @Override
    public void a(aOk aOk2, double d2, double d3, double d4, double d5, double d6, double d7) {
        if (aOk2 == aOk.POPCORN) {
            ave.A().j.a(new v(this.cL.o, d2, d3, d4, d6));
        } else if (aOk2 == aOk.SALT) {
            ave.A().j.a(new x(this.cL.o, d2, d3, d4, d5, d6, d7));
        } else if (aOk2 == aOk.END_ROD) {
            ave.A().j.a(new u(this.cL.o, d2, d3, d4, d5, d6, d7));
        } else {
            cy cy2 = bec.getParticle(aOk2);
            if (cy2 != null) {
                this.cL.o.a(cy2, d2, d3, d4, d5, d6, d7, new int[0]);
            }
        }
    }

    @Override
    public void a(Vg vg2, double d2, double d3, double d4, double d5, double d6, double d7) {
        int n2;
        cy cy2;
        if (vg2 == null) {
            return;
        }
        zw zw2 = ((zx)vg2.aaV()).b();
        if (zw2 instanceof yo) {
            cy2 = cy.L;
            n2 = afh.a(((yo)zw2).d());
        } else {
            cy2 = cy.K;
            n2 = zw.b(zw2);
        }
        this.cL.o.a(cy2, d2, d3, d4, d5, d6, d7, n2, vg2.aaI());
    }

    @Override
    public void b(Vg vg2) {
        zw zw2 = ((zx)vg2.aaV()).b();
        if (zw2 instanceof yo) {
            bgd bgd2 = ave.A().ae();
            ave.A().P().a(bmh.g);
            bgd2.a(((yo)zw2).d().Q(), 1.0f);
        }
    }

    @Override
    public void b(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.controller.cq.add(new s(this, d2, d3, d4, d5, d6, d7));
    }

    @Override
    public void a(double d2, double d3, double d4, double d5, double d6, double d7, VN vN2) {
        if (vN2 == null) {
            return;
        }
        this.cL.o.a(d2, d3, d4, d5, d6, d7, ((aPx)vN2).bJp());
    }
}

