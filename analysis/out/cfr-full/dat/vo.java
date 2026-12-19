/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  alz
 *  arm
 *  cj
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Sets
 *  cy
 *  lf
 *  ns
 *  ow
 *  ox
 *  oy
 *  ps
 *  py
 *  qc
 *  qd
 *  ra
 *  rd
 *  ri
 *  rl
 *  ry
 *  rz
 *  sm
 *  sp
 *  vp
 *  vv
 *  vy
 *  zy
 */
import com.google.common.base.Predicate;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.eU;
import net.badlion.client.Wrapper;

public class vo
extends vv {
    private static final UUID a = UUID.fromString("020E0DFB-87AE-4653-9556-831010E291A0");
    private static final qd b = new qd(a, "Attacking speed boost", (double)0.15f, 0).a(false);
    private static final Set<afh> c = Sets.newIdentityHashSet();
    private boolean bm;

    public vo(adm adm2) {
        super(adm2);
        this.a(0.6f, 2.9f);
        this.S = 1.0f;
        this.i.a(0, (rd)new ra((ps)this));
        this.i.a(2, (rd)new rl((py)this, 1.0, false));
        this.i.a(7, (rd)new rz((py)this, 1.0));
        this.i.a(8, (rd)new ri((ps)this, wn.class, 8.0f));
        this.i.a(8, (rd)new ry((ps)this));
        this.i.a(10, (rd)new a(this));
        this.i.a(11, (rd)new c(this));
        this.bi.a(1, (rd)new sm((py)this, false, new Class[0]));
        this.bi.a(2, (rd)new b(this));
        this.bi.a(3, (rd)new sp((py)this, vp.class, 10, true, false, (Predicate)new Predicate<vp>(){

            public boolean a(vp vp2) {
                return vp2.n();
            }

            public /* synthetic */ boolean apply(Object object) {
                return this.a((vp)object);
            }
        }));
    }

    protected void aX() {
        super.aX();
        this.a(vy.a).a(40.0);
        this.a(vy.d).a((double)0.3f);
        this.a(vy.e).a(7.0);
        this.a(vy.b).a(64.0);
    }

    protected void h() {
        super.h();
        this.ac.a(16, new Short(0));
        this.ac.a(17, new Byte(0));
        this.ac.a(18, new Byte(0));
    }

    public void b(dn dn2) {
        super.b(dn2);
        alz alz2 = this.cm();
        dn2.a("carried", (short)afh.a(alz2.c()));
        dn2.a("carriedData", (short)alz2.c().c(alz2));
    }

    public void a(dn dn2) {
        super.a(dn2);
        alz alz2 = dn2.b("carried", 8) ? afh.b(dn2.j("carried")).a(dn2.e("carriedData") & 0xFFFF) : afh.c(dn2.e("carried")).a(dn2.e("carriedData") & 0xFFFF);
        this.a(alz2);
    }

    private boolean c(wn wn2) {
        zx zx2 = wn2.bi.b[3];
        if (zx2 != null && zx2.b() == zw.a(afi.aU)) {
            return false;
        }
        aui aui2 = wn2.d(1.0f).a();
        aui aui3 = new aui(this.s - wn2.s, this.aR().b + (double)(this.K / 2.0f) - (wn2.t + (double)wn2.aS()), this.u - wn2.u);
        double d2 = aui3.b();
        double d3 = aui2.b(aui3 = aui3.a());
        return d3 > 1.0 - 0.025 / d2 ? wn2.t((pk)((Object)this)) : false;
    }

    public float aS() {
        return 2.55f;
    }

    public void m() {
        if (this.o.D) {
            for (int i2 = 0; i2 < 2; ++i2) {
                this.o.a(cy.y, this.s + (this.V.nextDouble() - 0.5) * (double)this.J, this.t + this.V.nextDouble() * (double)this.K - 0.25, this.u + (this.V.nextDouble() - 0.5) * (double)this.J, (this.V.nextDouble() - 0.5) * 2.0, -this.V.nextDouble(), (this.V.nextDouble() - 0.5) * 2.0, new int[0]);
            }
        }
        this.aY = false;
        super.m();
    }

    protected void E() {
        float f2;
        if (this.U()) {
            this.a(ow.f, 1.0f);
        }
        if (this.co() && !this.bm && this.V.nextInt(100) == 0) {
            this.a(false);
        }
        if (this.o.w() && (f2 = this.c(1.0f)) > 0.5f && this.o.i(new cj((pk)((Object)this))) && this.V.nextFloat() * 30.0f < (f2 - 0.4f) * 2.0f) {
            this.d(null);
            this.a(false);
            this.bm = false;
            this.n();
        }
        super.E();
    }

    protected boolean n() {
        double d2 = this.s + (this.V.nextDouble() - 0.5) * 64.0;
        double d3 = this.t + (double)(this.V.nextInt(64) - 32);
        double d4 = this.u + (this.V.nextDouble() - 0.5) * 64.0;
        return this.k(d2, d3, d4);
    }

    protected boolean b(pk pk2) {
        aui aui2 = new aui(this.s - pk2.s, this.aR().b + (double)(this.K / 2.0f) - pk2.t + (double)pk2.aS(), this.u - pk2.u);
        aui2 = aui2.a();
        double d2 = 16.0;
        double d3 = this.s + (this.V.nextDouble() - 0.5) * 8.0 - aui2.a * d2;
        double d4 = this.t + (double)(this.V.nextInt(16) - 8) - aui2.b * d2;
        double d5 = this.u + (this.V.nextDouble() - 0.5) * 8.0 - aui2.c * d2;
        return this.k(d3, d4, d5);
    }

    protected boolean k(double d2, double d3, double d4) {
        int n2;
        eU eU2 = new eU();
        Wrapper.getInstance().getActiveModProfile().passEvent(eU2);
        if (eU2.isCancelled()) {
            return true;
        }
        double d5 = this.s;
        double d6 = this.t;
        double d7 = this.u;
        this.s = d2;
        this.t = d3;
        this.u = d4;
        boolean bl2 = false;
        cj cj2 = new cj(this.s, this.t, this.u);
        if (this.o.e(cj2)) {
            n2 = 0;
            while (n2 == 0 && cj2.o() > 0) {
                cj cj3 = cj2.b();
                afh afh2 = this.o.p(cj3).c();
                if (afh2.t().c()) {
                    n2 = 1;
                    continue;
                }
                this.t -= 1.0;
                cj2 = cj3;
            }
            if (n2 != 0) {
                super.a(this.s, this.t, this.u);
                if (this.o.a((pk)((Object)this), this.aR()).isEmpty() && !this.o.d(this.aR())) {
                    bl2 = true;
                }
            }
        }
        if (!bl2) {
            this.b(d5, d6, d7);
            return false;
        }
        n2 = 128;
        for (int i2 = 0; i2 < n2; ++i2) {
            double d8 = (double)i2 / ((double)n2 - 1.0);
            float f2 = (this.V.nextFloat() - 0.5f) * 0.2f;
            float f3 = (this.V.nextFloat() - 0.5f) * 0.2f;
            float f4 = (this.V.nextFloat() - 0.5f) * 0.2f;
            double d9 = d5 + (this.s - d5) * d8 + (this.V.nextDouble() - 0.5) * (double)this.J * 2.0;
            double d10 = d6 + (this.t - d6) * d8 + this.V.nextDouble() * (double)this.K;
            double d11 = d7 + (this.u - d7) * d8 + (this.V.nextDouble() - 0.5) * (double)this.J * 2.0;
            this.o.a(cy.y, d9, d10, d11, (double)f2, (double)f3, (double)f4, new int[0]);
        }
        this.o.a(d5, d6, d7, "mob.endermen.portal", 1.0f, 1.0f);
        this.a("mob.endermen.portal", 1.0f, 1.0f);
        return true;
    }

    protected String z() {
        return this.co() ? "mob.endermen.scream" : "mob.endermen.idle";
    }

    protected String bo() {
        return "mob.endermen.hit";
    }

    protected String bp() {
        return "mob.endermen.death";
    }

    protected zw A() {
        return zy.bu;
    }

    protected void b(boolean bl2, int n2) {
        zw zw2 = this.A();
        if (zw2 != null) {
            int n3 = this.V.nextInt(2 + n2);
            for (int i2 = 0; i2 < n3; ++i2) {
                this.a(zw2, 1);
            }
        }
    }

    public void a(alz alz2) {
        this.ac.b(16, (short)(afh.f(alz2) & 0xFFFF));
    }

    public alz cm() {
        return afh.d(this.ac.b(16) & 0xFFFF);
    }

    public boolean a(ow ow2, float f2) {
        if (this.b(ow2)) {
            return false;
        }
        if (ow2.j() == null || !(ow2.j() instanceof vp)) {
            if (!this.o.D) {
                this.a(true);
            }
            if (ow2 instanceof ox && ow2.j() instanceof wn) {
                if (ow2.j() instanceof lf && ((lf)ow2.j()).c.d()) {
                    this.a(false);
                } else {
                    this.bm = true;
                }
            }
            if (ow2 instanceof oy) {
                this.bm = false;
                for (int i2 = 0; i2 < 64; ++i2) {
                    if (!this.n()) continue;
                    return true;
                }
                return false;
            }
        }
        boolean bl2 = super.a(ow2, f2);
        if (ow2.e() && this.V.nextInt(10) != 0) {
            this.n();
        }
        return bl2;
    }

    public boolean co() {
        return this.ac.a(18) > 0;
    }

    public void a(boolean bl2) {
        this.ac.b(18, (byte)(bl2 ? 1 : 0));
    }

    static {
        c.add((afh)afi.c);
        c.add(afi.d);
        c.add((afh)afi.m);
        c.add(afi.n);
        c.add((afh)afi.N);
        c.add((afh)afi.O);
        c.add((afh)afi.P);
        c.add((afh)afi.Q);
        c.add(afi.W);
        c.add((afh)afi.aK);
        c.add(afi.aL);
        c.add(afi.aU);
        c.add(afi.bk);
        c.add((afh)afi.bw);
    }

    static class c
    extends rd {
        private vo a;

        public c(vo vo2) {
            this.a = vo2;
        }

        public boolean a() {
            return !this.a.o.Q().b("mobGriefing") ? false : (this.a.cm().c().t() != arm.a ? false : this.a.bc().nextInt(20) == 0);
        }

        public void e() {
            Random random = this.a.bc();
            adm adm2 = this.a.o;
            int n2 = ns.c((double)(this.a.s - 2.0 + random.nextDouble() * 4.0));
            int n3 = ns.c((double)(this.a.t + random.nextDouble() * 3.0));
            int n4 = ns.c((double)(this.a.u - 2.0 + random.nextDouble() * 4.0));
            cj cj2 = new cj(n2, n3, n4);
            alz alz2 = adm2.p(cj2);
            afh afh2 = alz2.c();
            if (c.contains(afh2)) {
                this.a.a(alz2);
                adm2.a(cj2, afi.a.Q());
            }
        }
    }

    static class a
    extends rd {
        private vo a;

        public a(vo vo2) {
            this.a = vo2;
        }

        public boolean a() {
            return !this.a.o.Q().b("mobGriefing") ? false : (this.a.cm().c().t() == arm.a ? false : this.a.bc().nextInt(2000) == 0);
        }

        public void e() {
            Random random = this.a.bc();
            adm adm2 = this.a.o;
            int n2 = ns.c((double)(this.a.s - 1.0 + random.nextDouble() * 2.0));
            int n3 = ns.c((double)(this.a.t + random.nextDouble() * 2.0));
            int n4 = ns.c((double)(this.a.u - 1.0 + random.nextDouble() * 2.0));
            cj cj2 = new cj(n2, n3, n4);
            afh afh2 = adm2.p(cj2).c();
            afh afh3 = adm2.p(cj2.b()).c();
            if (this.a(adm2, cj2, this.a.cm().c(), afh2, afh3)) {
                adm2.a(cj2, this.a.cm(), 3);
                this.a.a(afi.a.Q());
            }
        }

        private boolean a(adm adm2, cj cj2, afh afh2, afh afh3, afh afh4) {
            return !afh2.d(adm2, cj2) ? false : (afh3.t() != arm.a ? false : (afh4.t() == arm.a ? false : afh4.d()));
        }
    }

    static class b
    extends sp {
        private wn g;
        private int h;
        private int i;
        private vo j;

        public b(vo vo2) {
            super((py)vo2, wn.class, true);
            this.j = vo2;
        }

        public boolean a() {
            double d2 = this.f();
            Predicate predicate = this.e.o.a(wn.class, this.e.aR().b(d2, 4.0, d2), this.c);
            Collections.sort(predicate, this.b);
            if (predicate.isEmpty()) {
                return false;
            }
            this.g = (wn)predicate.get(0);
            return true;
        }

        public void c() {
            this.h = 5;
            this.i = 0;
        }

        public void d() {
            this.g = null;
            this.j.a(false);
            qc qc2 = this.j.a(vy.d);
            qc2.c(b);
            super.d();
        }

        public boolean b() {
            if (this.g != null) {
                if (!this.j.c(this.g)) {
                    return false;
                }
                this.j.bm = true;
                this.j.a(this.g, 10.0f, 10.0f);
                return true;
            }
            return super.b();
        }

        public void e() {
            if (this.g != null) {
                if (--this.h <= 0) {
                    this.d = this.g;
                    this.g = null;
                    super.c();
                    this.j.a("mob.endermen.stare", 1.0f, 1.0f);
                    this.j.a(true);
                    qc qc2 = this.j.a(vy.d);
                    qc2.b(b);
                }
            } else {
                if (this.d != null) {
                    if (this.d instanceof wn && this.j.c((wn)this.d)) {
                        if (this.d.h((pk)((Object)this.j)) < 16.0) {
                            this.j.n();
                        }
                        this.i = 0;
                    } else if (this.d.h((pk)((Object)this.j)) > 256.0 && this.i++ >= 30 && this.j.b(this.d)) {
                        this.i = 0;
                    }
                }
                super.e();
            }
        }
    }
}

