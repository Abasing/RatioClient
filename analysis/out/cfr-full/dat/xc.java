/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  auh
 *  cj
 *  pe
 *  pf
 *  wy
 *  zy
 */
import java.util.List;

public class xc
extends wy {
    public zx c;

    public xc(adm adm2) {
        super(adm2);
    }

    public xc(adm adm2, pr pr2, int n2) {
        this(adm2, pr2, new zx((zw)zy.bz, 1, n2));
    }

    public xc(adm adm2, pr pr2, zx zx2) {
        super(adm2, pr2);
        this.c = zx2;
    }

    public xc(adm adm2, double d2, double d3, double d4, int n2) {
        this(adm2, d2, d3, d4, new zx((zw)zy.bz, 1, n2));
    }

    public xc(adm adm2, double d2, double d3, double d4, zx zx2) {
        super(adm2, d2, d3, d4);
        this.c = zx2;
    }

    protected float m() {
        return 0.05f;
    }

    protected float j() {
        return 0.5f;
    }

    protected float l() {
        return -20.0f;
    }

    public void a(int n2) {
        if (this.c == null) {
            this.c = new zx((zw)zy.bz, 1, 0);
        }
        this.c.b(n2);
    }

    public int o() {
        if (this.c == null) {
            this.c = new zx((zw)zy.bz, 1, 0);
        }
        return this.c.i();
    }

    protected void a(auh auh2) {
        if (!this.o.D) {
            aug aug2;
            List<pr> list;
            List list2 = zy.bz.h(this.c);
            if (list2 != null && !list2.isEmpty() && !(list = this.o.a(pr.class, aug2 = this.aR().b(4.0, 2.0, 4.0))).isEmpty()) {
                for (pr pr2 : list) {
                    double d2 = this.h(pr2);
                    if (!(d2 < 16.0)) continue;
                    double d3 = 1.0 - Math.sqrt(d2) / 4.0;
                    if (pr2 == auh2.d) {
                        d3 = 1.0;
                    }
                    for (pf pf2 : list2) {
                        int n2 = pf2.a();
                        if (pe.a[n2].b()) {
                            pe.a[n2].a((pk)((Object)this), (pk)this.n(), pr2, pf2.c(), d3);
                            continue;
                        }
                        int n3 = (int)(d3 * (double)pf2.b() + 0.5);
                        if (n3 <= 20) continue;
                        pr2.c(new pf(n2, n3, pf2.c()));
                    }
                }
            }
            this.o.b(2002, new cj((pk)((Object)this)), this.o());
            this.J();
        }
    }

    public void a(dn dn2) {
        super.a(dn2);
        if (dn2.b("Potion", 10)) {
            this.c = zx.a(dn2.m("Potion"));
        } else {
            this.a(dn2.f("potionValue"));
        }
        if (this.c == null) {
            this.J();
        }
    }

    public void b(dn dn2) {
        super.b(dn2);
        if (this.c != null) {
            dn2.a("Potion", this.c.b(new dn()));
        }
    }
}

