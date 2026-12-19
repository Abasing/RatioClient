/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 */
import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;

public class avo
extends avp {
    private static final jy f = new jy("textures/misc/vignette.png");
    private static final jy g = new jy("textures/gui/widgets.png");
    private static final jy h = new jy("textures/misc/pumpkinblur.png");
    private final Random i = new Random();
    private final ave j;
    private final bjh k;
    private final avt l;
    private final awk m;
    private int n;
    private String o = "";
    private int p;
    private boolean q;
    public float a = 1.0f;
    private int r;
    private zx s;
    private final avv t;
    private final awm u;
    private final awh v;
    private int w;
    private String x = "";
    private String y = "";
    private int z;
    private int A;
    private int B;
    private int C = 0;
    private int D = 0;
    private long E = 0L;
    private long F = 0L;

    public avo(ave ave2) {
        this.j = ave2;
        this.k = ave2.ag();
        this.t = new avv(ave2);
        this.u = new awm(ave2);
        this.l = new avt(ave2);
        this.m = new awk(ave2);
        this.v = new awh(ave2, this);
        this.a();
    }

    public void a() {
        this.z = 10;
        this.A = 70;
        this.B = 20;
    }

    public void a(float f2) {
        float cfr_renamed_5;
        avr avr2 = new avr(this.j);
        int cfr_renamed_0 = avr2.a();
        int cfr_renamed_2 = avr2.b();
        this.j.o.j();
        bfl.l();
        if (ave.w()) {
            this.a(this.j.h.c(f2), avr2);
        } else {
            bfl.a(770, 771, 1, 0);
        }
        zx cfr_renamed_4 = this.j.h.bi.e(3);
        if (this.j.t.aB == 0 && cfr_renamed_4 != null && cfr_renamed_4.b() == zw.a(afi.aU)) {
            this.e(avr2);
        }
        if (!this.j.h.a(pe.k) && (cfr_renamed_1 = this.j.h.bI + (this.j.h.bH - this.j.h.bI) * f2) > 0.0f) {
            this.b(cfr_renamed_1, avr2);
        }
        if (this.j.c.a()) {
            this.u.a(avr2, f2);
        } else {
            this.a(avr2, f2);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(d);
        bfl.l();
        if (this.b()) {
            bfl.a(775, 769, 1, 0);
            bfl.d();
            this.b(cfr_renamed_0 / 2 - 7, cfr_renamed_2 / 2 - 7, 0, 0, 16, 16);
        }
        bfl.a(770, 771, 1, 0);
        this.j.A.a("bossHealth");
        this.j();
        this.j.A.b();
        if (this.j.c.b()) {
            this.d(avr2);
        }
        bfl.k();
        if (this.j.h.cg() > 0) {
            this.j.A.a("sleep");
            bfl.i();
            bfl.c();
            int n2 = this.j.h.cg();
            cfr_renamed_5 = (float)n2 / 100.0f;
            if (cfr_renamed_5 > 1.0f) {
                cfr_renamed_5 = 1.0f - (float)(n2 - 100) / 10.0f;
            }
            cfr_renamed_6 = (int)(220.0f * cfr_renamed_5) << 24 | 0x101020;
            avo.a(0, 0, cfr_renamed_0, cfr_renamed_2, cfr_renamed_6);
            bfl.d();
            bfl.j();
            this.j.A.b();
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        cfr_renamed_1 = cfr_renamed_0 / 2 - 91;
        if (this.j.h.y()) {
            this.a(avr2, cfr_renamed_1);
        } else if (this.j.c.f()) {
            this.b(avr2, cfr_renamed_1);
        }
        if (this.j.t.D && !this.j.c.a()) {
            this.a(avr2);
        } else if (this.j.h.v()) {
            this.u.a(avr2);
        }
        if (this.j.t()) {
            this.b(avr2);
        }
        if (this.j.t.aC) {
            this.t.a(avr2);
        }
        if (this.p > 0) {
            this.j.A.a("overlayMessage");
            cfr_renamed_5 = (float)this.p - f2;
            cfr_renamed_6 = (int)(cfr_renamed_5 * 255.0f / 20.0f);
            if (cfr_renamed_6 > 255) {
                cfr_renamed_6 = 255;
            }
            if (cfr_renamed_6 > 8) {
                bfl.E();
                bfl.b(cfr_renamed_0 / 2, cfr_renamed_2 - 68, 0.0f);
                bfl.l();
                bfl.a(770, 771, 1, 0);
                cfr_renamed_1 = 0xFFFFFF;
                if (this.q) {
                    cfr_renamed_1 = ns.c(cfr_renamed_5 / 50.0f, 0.7f, 0.6f) & 0xFFFFFF;
                }
                this.f().a(this.o, -this.f().a(this.o) / 2, -4, cfr_renamed_1 + (cfr_renamed_6 << 24 & 0xFF000000));
                bfl.k();
                bfl.F();
            }
            this.j.A.b();
        }
        if (this.w > 0) {
            int cfr_renamed_6;
            this.j.A.a("titleAndSubtitle");
            cfr_renamed_5 = (float)this.w - f2;
            cfr_renamed_6 = 255;
            if (this.w > this.B + this.A) {
                float f3 = (float)(this.z + this.A + this.B) - cfr_renamed_5;
                cfr_renamed_6 = (int)(f3 * 255.0f / (float)this.z);
            }
            if (this.w <= this.B) {
                cfr_renamed_1 = cfr_renamed_5;
                cfr_renamed_6 = (int)(cfr_renamed_1 * 255.0f / (float)this.B);
            }
            if ((cfr_renamed_6 = ns.a(cfr_renamed_6, 0, 255)) > 8) {
                bfl.E();
                bfl.b(cfr_renamed_0 / 2, cfr_renamed_2 / 2, 0.0f);
                bfl.l();
                bfl.a(770, 771, 1, 0);
                bfl.E();
                bfl.a(4.0f, 4.0f, 4.0f);
                int cfr_renamed_7 = cfr_renamed_6 << 24 & 0xFF000000;
                this.f().a(this.x, (float)(-this.f().a(this.x) / 2), -10.0f, 0xFFFFFF | cfr_renamed_7, true);
                bfl.F();
                bfl.E();
                bfl.a(2.0f, 2.0f, 2.0f);
                this.f().a(this.y, (float)(-this.f().a(this.y) / 2), 5.0f, 0xFFFFFF | cfr_renamed_7, true);
                bfl.F();
                bfl.k();
                bfl.F();
            }
            this.j.A.b();
        }
        auo auo2 = this.j.f.Z();
        auk cfr_renamed_8 = null;
        aul cfr_renamed_9 = auo2.h(this.j.h.e_());
        if (cfr_renamed_9 != null && (cfr_renamed_1 = cfr_renamed_9.l().b()) >= 0) {
            cfr_renamed_8 = auo2.a(3 + cfr_renamed_1);
        }
        auk auk2 = cfr_renamed_10 = cfr_renamed_8 != null ? cfr_renamed_8 : auo2.a(1);
        if (cfr_renamed_10 != null) {
            this.a(cfr_renamed_10, avr2);
        }
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.c();
        bfl.E();
        bfl.b(0.0f, cfr_renamed_2 - 48, 0.0f);
        this.j.A.a("chat");
        this.l.a(this.n);
        this.j.A.b();
        bfl.F();
        auk cfr_renamed_10 = auo2.a(0);
        if (this.j.t.al.d() && (!this.j.E() || this.j.h.a.d().size() > 1 || cfr_renamed_10 != null)) {
            this.v.a(true);
            this.v.a(cfr_renamed_0, auo2, cfr_renamed_10);
        } else {
            this.v.a(false);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.f();
        bfl.d();
    }

    protected void a(avr avr2, float f2) {
        if (!(this.j.ac() instanceof wn)) {
            return;
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(g);
        wn wn2 = (wn)this.j.ac();
        int cfr_renamed_0 = avr2.a() / 2;
        float cfr_renamed_2 = this.e;
        this.e = -90.0f;
        this.b(cfr_renamed_0 - 91, avr2.b() - 22, 0, 0, 182, 22);
        this.b(cfr_renamed_0 - 91 - 1 + wn2.bi.c * 20, avr2.b() - 22 - 1, 0, 22, 24, 22);
        this.e = cfr_renamed_2;
        bfl.B();
        bfl.l();
        bfl.a(770, 771, 1, 0);
        avc.c();
        for (int i2 = 0; i2 < 9; ++i2) {
            cfr_renamed_1 = avr2.a() / 2 - 90 + i2 * 20 + 2;
            cfr_renamed_1 = avr2.b() - 16 - 3;
            this.a(i2, cfr_renamed_1, cfr_renamed_1, f2, wn2);
        }
        avc.a();
        bfl.C();
        bfl.k();
    }

    public void a(avr avr2, int n2) {
        this.j.A.a("jumpBar");
        this.j.P().a(avp.d);
        float f2 = this.j.h.z();
        int cfr_renamed_0 = 182;
        int cfr_renamed_2 = (int)(f2 * (float)(cfr_renamed_0 + 1));
        int cfr_renamed_4 = avr2.b() - 32 + 3;
        this.b(n2, cfr_renamed_4, 0, 84, cfr_renamed_0, 5);
        if (cfr_renamed_2 > 0) {
            this.b(n2, cfr_renamed_4, 0, 89, cfr_renamed_2, 5);
        }
        this.j.A.b();
    }

    public void b(avr avr2, int n2) {
        this.j.A.a("expBar");
        this.j.P().a(avp.d);
        cfr_renamed_1 = this.j.h.ck();
        if (cfr_renamed_1 > 0) {
            cfr_renamed_1 = 182;
            cfr_renamed_1 = (int)(this.j.h.bD * (float)(cfr_renamed_1 + 1));
            cfr_renamed_0 = avr2.b() - 32 + 3;
            this.b(n2, cfr_renamed_0, 0, 64, cfr_renamed_1, 5);
            if (cfr_renamed_1 > 0) {
                this.b(n2, cfr_renamed_0, 0, 69, cfr_renamed_1, 5);
            }
        }
        this.j.A.b();
        if (this.j.h.bB > 0) {
            this.j.A.a("expLevel");
            cfr_renamed_1 = 8453920;
            String string = "" + this.j.h.bB;
            int cfr_renamed_0 = (avr2.a() - this.f().a(string)) / 2;
            int cfr_renamed_2 = avr2.b() - 31 - 4;
            boolean cfr_renamed_4 = false;
            this.f().a(string, cfr_renamed_0 + 1, cfr_renamed_2, 0);
            this.f().a(string, cfr_renamed_0 - 1, cfr_renamed_2, 0);
            this.f().a(string, cfr_renamed_0, cfr_renamed_2 + 1, 0);
            this.f().a(string, cfr_renamed_0, cfr_renamed_2 - 1, 0);
            this.f().a(string, cfr_renamed_0, cfr_renamed_2, cfr_renamed_1);
            this.j.A.b();
        }
    }

    public void a(avr avr2) {
        this.j.A.a("selectedItemName");
        if (this.r > 0 && this.s != null) {
            int n2;
            String string = this.s.q();
            if (this.s.s()) {
                string = (Object)((Object)a.u) + string;
            }
            int cfr_renamed_0 = (avr2.a() - this.f().a(string)) / 2;
            int cfr_renamed_2 = avr2.b() - 59;
            if (!this.j.c.b()) {
                cfr_renamed_2 += 14;
            }
            if ((n2 = (int)((float)this.r * 256.0f / 10.0f)) > 255) {
                n2 = 255;
            }
            if (n2 > 0) {
                bfl.E();
                bfl.l();
                bfl.a(770, 771, 1, 0);
                this.f().a(string, (float)cfr_renamed_0, (float)cfr_renamed_2, 0xFFFFFF + (n2 << 24));
                bfl.k();
                bfl.F();
            }
        }
        this.j.A.b();
    }

    public void b(avr avr2) {
        this.j.A.a("demo");
        String string = "";
        string = this.j.f.K() >= 120500L ? bnq.a("demo.demoExpired", new Object[0]) : bnq.a("demo.remainingTime", nx.a((int)(120500L - this.j.f.K())));
        int cfr_renamed_0 = this.f().a(string);
        this.f().a(string, (float)(avr2.a() - cfr_renamed_0 - 10), 5.0f, 0xFFFFFF);
        this.j.A.b();
    }

    protected boolean b() {
        if (this.j.t.aC && !this.j.h.cq() && !this.j.t.w) {
            return false;
        }
        if (this.j.c.a()) {
            cj cj2;
            if (this.j.i != null) {
                return true;
            }
            return this.j.s != null && this.j.s.a == auh.a.b && this.j.f.s(cj2 = this.j.s.a()) instanceof og;
        }
        return true;
    }

    public void c(avr avr2) {
        this.m.a(avr2.a() - 10, 10);
    }

    private void a(auk auk2, avr avr2) {
        auo auo2 = auk2.a();
        ArrayList cfr_renamed_0 = auo2.i(auk2);
        ArrayList cfr_renamed_2 = Lists.newArrayList((Iterable)Iterables.filter(cfr_renamed_0, (Predicate)new Predicate<aum>(){

            public boolean a(aum aum2) {
                return aum2.e() != null && !aum2.e().startsWith("#");
            }

            public /* synthetic */ boolean apply(Object object) {
                return this.a((aum)object);
            }
        }));
        cfr_renamed_0 = cfr_renamed_2.size() > 15 ? Lists.newArrayList((Iterable)Iterables.skip((Iterable)cfr_renamed_2, (int)(cfr_renamed_0.size() - 15))) : cfr_renamed_2;
        int cfr_renamed_4 = this.f().a(auk2.d());
        for (aum aum2 : cfr_renamed_0) {
            aul aul2 = auo2.h(aum2.e());
            String cfr_renamed_5 = aul.a(aul2, aum2.e()) + ": " + (Object)((Object)a.m) + aum2.c();
            cfr_renamed_4 = Math.max(cfr_renamed_4, this.f().a(cfr_renamed_5));
        }
        int n2 = cfr_renamed_0.size() * this.f().a;
        cfr_renamed_1 = avr2.b() / 2 + n2 / 3;
        cfr_renamed_1 = 3;
        cfr_renamed_1 = avr2.a() - cfr_renamed_4 - cfr_renamed_1;
        cfr_renamed_1 = 0;
        for (aum aum3 : cfr_renamed_0) {
            aul aul3 = auo2.h(aum3.e());
            String cfr_renamed_6 = aul.a(aul3, aum3.e());
            String cfr_renamed_7 = (Object)((Object)a.m) + "" + aum3.c();
            int cfr_renamed_8 = cfr_renamed_1;
            int cfr_renamed_9 = cfr_renamed_1 - ++cfr_renamed_1 * this.f().a;
            int cfr_renamed_10 = avr2.a() - cfr_renamed_1 + 2;
            avo.a(cfr_renamed_8 - 2, cfr_renamed_9, cfr_renamed_10, cfr_renamed_9 + this.f().a, 0x50000000);
            this.f().a(cfr_renamed_6, cfr_renamed_8, cfr_renamed_9, 0x20FFFFFF);
            this.f().a(cfr_renamed_7, cfr_renamed_10 - this.f().a(cfr_renamed_7), cfr_renamed_9, 0x20FFFFFF);
            if (cfr_renamed_1 != cfr_renamed_0.size()) continue;
            String cfr_renamed_11 = auk2.d();
            avo.a(cfr_renamed_8 - 2, cfr_renamed_9 - this.f().a - 1, cfr_renamed_10, cfr_renamed_9 - 1, 0x60000000);
            avo.a(cfr_renamed_8 - 2, cfr_renamed_9 - 1, cfr_renamed_10, cfr_renamed_9, 0x50000000);
            this.f().a(cfr_renamed_11, cfr_renamed_8 + cfr_renamed_4 / 2 - this.f().a(cfr_renamed_11) / 2, cfr_renamed_9 - this.f().a, 0x20FFFFFF);
        }
    }

    private void d(avr avr2) {
        int cfr_renamed_26;
        int cfr_renamed_25;
        int n2;
        if (!(this.j.ac() instanceof wn)) {
            return;
        }
        wn wn2 = (wn)this.j.ac();
        int cfr_renamed_0 = ns.f(wn2.bn());
        boolean bl2 = cfr_renamed_1 = this.F > (long)this.n && (this.F - (long)this.n) / 3L % 2L == 1L;
        if (cfr_renamed_0 < this.C && wn2.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 20;
        } else if (cfr_renamed_0 > this.C && wn2.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 10;
        }
        if (ave.J() - this.E > 1000L) {
            this.C = cfr_renamed_0;
            this.D = cfr_renamed_0;
            this.E = ave.J();
        }
        this.C = cfr_renamed_0;
        int cfr_renamed_2 = this.D;
        this.i.setSeed(this.n * 312871);
        boolean cfr_renamed_4 = false;
        xg cfr_renamed_5 = wn2.cl();
        int cfr_renamed_6 = cfr_renamed_5.a();
        int cfr_renamed_7 = cfr_renamed_5.b();
        qc cfr_renamed_8 = wn2.a(vy.a);
        int cfr_renamed_9 = avr2.a() / 2 - 91;
        int cfr_renamed_10 = avr2.a() / 2 + 91;
        int cfr_renamed_11 = avr2.b() - 39;
        float cfr_renamed_12 = (float)cfr_renamed_8.e();
        float cfr_renamed_3 = wn2.bN();
        int cfr_renamed_13 = ns.f((cfr_renamed_12 + cfr_renamed_3) / 2.0f / 10.0f);
        int cfr_renamed_14 = Math.max(10 - (cfr_renamed_13 - 2), 3);
        int cfr_renamed_15 = cfr_renamed_11 - (cfr_renamed_13 - 1) * cfr_renamed_14 - 10;
        float cfr_renamed_21 = cfr_renamed_3;
        int cfr_renamed_22 = wn2.br();
        int cfr_renamed_23 = -1;
        if (wn2.a(pe.l)) {
            cfr_renamed_23 = this.n % ns.f(cfr_renamed_12 + 5.0f);
        }
        this.j.A.a("armor");
        for (n2 = 0; n2 < 10; ++n2) {
            if (cfr_renamed_22 <= 0) continue;
            i2 = cfr_renamed_9 + n2 * 8;
            if (n2 * 2 + 1 < cfr_renamed_22) {
                this.b(i2, cfr_renamed_15, 34, 9, 9, 9);
            }
            if (n2 * 2 + 1 == cfr_renamed_22) {
                this.b(i2, cfr_renamed_15, 25, 9, 9, 9);
            }
            if (n2 * 2 + 1 <= cfr_renamed_22) continue;
            this.b(i2, cfr_renamed_15, 16, 9, 9, 9);
        }
        this.j.A.c("health");
        for (n2 = ns.f((cfr_renamed_12 + cfr_renamed_3) / 2.0f) - 1; n2 >= 0; --n2) {
            i2 = 16;
            if (wn2.a(pe.u)) {
                i2 += 36;
            } else if (wn2.a(pe.v)) {
                i2 += 72;
            }
            cfr_renamed_25 = 0;
            if (cfr_renamed_1) {
                cfr_renamed_25 = 1;
            }
            cfr_renamed_1 = ns.f((float)(n2 + 1) / 10.0f) - 1;
            cfr_renamed_26 = cfr_renamed_9 + n2 % 10 * 8;
            cfr_renamed_27 = cfr_renamed_11 - cfr_renamed_1 * cfr_renamed_14;
            if (cfr_renamed_0 <= 4) {
                cfr_renamed_27 += this.i.nextInt(2);
            }
            if (n2 == cfr_renamed_23) {
                cfr_renamed_27 -= 2;
            }
            cfr_renamed_28 = 0;
            if (wn2.o.P().t()) {
                cfr_renamed_28 = 5;
            }
            this.b(cfr_renamed_26, cfr_renamed_27, 16 + cfr_renamed_25 * 9, 9 * cfr_renamed_28, 9, 9);
            if (cfr_renamed_1) {
                if (n2 * 2 + 1 < cfr_renamed_2) {
                    this.b(cfr_renamed_26, cfr_renamed_27, i2 + 54, 9 * cfr_renamed_28, 9, 9);
                }
                if (n2 * 2 + 1 == cfr_renamed_2) {
                    this.b(cfr_renamed_26, cfr_renamed_27, i2 + 63, 9 * cfr_renamed_28, 9, 9);
                }
            }
            if (cfr_renamed_21 > 0.0f) {
                if (cfr_renamed_21 == cfr_renamed_3 && cfr_renamed_3 % 2.0f == 1.0f) {
                    this.b(cfr_renamed_26, cfr_renamed_27, i2 + 153, 9 * cfr_renamed_28, 9, 9);
                } else {
                    this.b(cfr_renamed_26, cfr_renamed_27, i2 + 144, 9 * cfr_renamed_28, 9, 9);
                }
                cfr_renamed_21 -= 2.0f;
                continue;
            }
            if (n2 * 2 + 1 < cfr_renamed_0) {
                this.b(cfr_renamed_26, cfr_renamed_27, i2 + 36, 9 * cfr_renamed_28, 9, 9);
            }
            if (n2 * 2 + 1 != cfr_renamed_0) continue;
            this.b(cfr_renamed_26, cfr_renamed_27, i2 + 45, 9 * cfr_renamed_28, 9, 9);
        }
        pk cfr_renamed_24 = wn2.m;
        if (cfr_renamed_24 == null) {
            this.j.A.c("food");
            for (int i2 = 0; i2 < 10; ++i2) {
                cfr_renamed_25 = cfr_renamed_11;
                cfr_renamed_1 = 16;
                cfr_renamed_26 = 0;
                if (wn2.a(pe.s)) {
                    cfr_renamed_1 += 36;
                    cfr_renamed_26 = 13;
                }
                if (wn2.cl().e() <= 0.0f && this.n % (cfr_renamed_6 * 3 + 1) == 0) {
                    cfr_renamed_25 += this.i.nextInt(3) - 1;
                }
                if (cfr_renamed_4) {
                    cfr_renamed_26 = 1;
                }
                cfr_renamed_27 = cfr_renamed_10 - i2 * 8 - 9;
                this.b(cfr_renamed_27, cfr_renamed_25, 16 + cfr_renamed_26 * 9, 27, 9, 9);
                if (cfr_renamed_4) {
                    if (i2 * 2 + 1 < cfr_renamed_7) {
                        this.b(cfr_renamed_27, cfr_renamed_25, cfr_renamed_1 + 54, 27, 9, 9);
                    }
                    if (i2 * 2 + 1 == cfr_renamed_7) {
                        this.b(cfr_renamed_27, cfr_renamed_25, cfr_renamed_1 + 63, 27, 9, 9);
                    }
                }
                if (i2 * 2 + 1 < cfr_renamed_6) {
                    this.b(cfr_renamed_27, cfr_renamed_25, cfr_renamed_1 + 36, 27, 9, 9);
                }
                if (i2 * 2 + 1 != cfr_renamed_6) continue;
                this.b(cfr_renamed_27, cfr_renamed_25, cfr_renamed_1 + 45, 27, 9, 9);
            }
        } else if (cfr_renamed_24 instanceof pr) {
            this.j.A.c("mountHealth");
            pr pr2 = (pr)cfr_renamed_24;
            cfr_renamed_25 = (int)Math.ceil(pr2.bn());
            float cfr_renamed_17 = pr2.bu();
            cfr_renamed_26 = (int)(cfr_renamed_17 + 0.5f) / 2;
            if (cfr_renamed_26 > 30) {
                cfr_renamed_26 = 30;
            }
            int cfr_renamed_27 = cfr_renamed_11;
            int cfr_renamed_28 = 0;
            while (cfr_renamed_26 > 0) {
                int n3 = Math.min(cfr_renamed_26, 10);
                cfr_renamed_26 -= n3;
                for (cfr_renamed_1 = 0; cfr_renamed_1 < n3; ++cfr_renamed_1) {
                    cfr_renamed_1 = 52;
                    cfr_renamed_1 = 0;
                    if (cfr_renamed_4) {
                        cfr_renamed_1 = 1;
                    }
                    cfr_renamed_1 = cfr_renamed_10 - cfr_renamed_1 * 8 - 9;
                    this.b(cfr_renamed_1, cfr_renamed_27, cfr_renamed_1 + cfr_renamed_1 * 9, 9, 9, 9);
                    if (cfr_renamed_1 * 2 + 1 + cfr_renamed_28 < cfr_renamed_25) {
                        this.b(cfr_renamed_1, cfr_renamed_27, cfr_renamed_1 + 36, 9, 9, 9);
                    }
                    if (cfr_renamed_1 * 2 + 1 + cfr_renamed_28 != cfr_renamed_25) continue;
                    this.b(cfr_renamed_1, cfr_renamed_27, cfr_renamed_1 + 45, 9, 9, 9);
                }
                cfr_renamed_27 -= 10;
                cfr_renamed_28 += 20;
            }
        }
        this.j.A.c("air");
        if (wn2.a(arm.h)) {
            int n4 = this.j.h.az();
            cfr_renamed_25 = ns.f((double)(n4 - 2) * 10.0 / 300.0);
            cfr_renamed_1 = ns.f((double)n4 * 10.0 / 300.0) - cfr_renamed_25;
            for (cfr_renamed_26 = 0; cfr_renamed_26 < cfr_renamed_25 + cfr_renamed_1; ++cfr_renamed_26) {
                if (cfr_renamed_26 < cfr_renamed_25) {
                    this.b(cfr_renamed_10 - cfr_renamed_26 * 8 - 9, cfr_renamed_15, 16, 18, 9, 9);
                    continue;
                }
                this.b(cfr_renamed_10 - cfr_renamed_26 * 8 - 9, cfr_renamed_15, 25, 18, 9, 9);
            }
        }
        this.j.A.b();
    }

    private void j() {
        if (bfc.c == null || bfc.b <= 0) {
            return;
        }
        --bfc.b;
        avn avn2 = this.j.k;
        avr cfr_renamed_0 = new avr(this.j);
        int cfr_renamed_2 = cfr_renamed_0.a();
        int cfr_renamed_4 = 182;
        int cfr_renamed_5 = cfr_renamed_2 / 2 - cfr_renamed_4 / 2;
        int cfr_renamed_6 = (int)(bfc.a * (float)(cfr_renamed_4 + 1));
        int cfr_renamed_7 = 12;
        this.b(cfr_renamed_5, cfr_renamed_7, 0, 74, cfr_renamed_4, 5);
        this.b(cfr_renamed_5, cfr_renamed_7, 0, 74, cfr_renamed_4, 5);
        if (cfr_renamed_6 > 0) {
            this.b(cfr_renamed_5, cfr_renamed_7, 0, 79, cfr_renamed_6, 5);
        }
        String cfr_renamed_8 = bfc.c;
        this.f().a(cfr_renamed_8, (float)(cfr_renamed_2 / 2 - this.f().a(cfr_renamed_8) / 2), (float)(cfr_renamed_7 - 10), 0xFFFFFF);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(d);
    }

    private void e(avr avr2) {
        bfl.i();
        bfl.a(false);
        bfl.a(770, 771, 1, 0);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.c();
        this.j.P().a(h);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        cfr_renamed_0.a(7, bms.g);
        cfr_renamed_0.b(0.0, (double)avr2.b(), -90.0).a(0.0, 1.0).d();
        cfr_renamed_0.b((double)avr2.a(), (double)avr2.b(), -90.0).a(1.0, 1.0).d();
        cfr_renamed_0.b((double)avr2.a(), 0.0, -90.0).a(1.0, 0.0).d();
        cfr_renamed_0.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
        bfx2.b();
        bfl.a(true);
        bfl.j();
        bfl.d();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(float f22, avr avr2) {
        float f22 = 1.0f - f22;
        f22 = ns.a(f22, 0.0f, 1.0f);
        ams cfr_renamed_0 = this.j.f.af();
        cfr_renamed_1 = (float)cfr_renamed_0.a(this.j.h);
        double cfr_renamed_2 = Math.min(cfr_renamed_0.o() * (double)cfr_renamed_0.p() * 1000.0, Math.abs(cfr_renamed_0.j() - cfr_renamed_0.h()));
        double cfr_renamed_4 = Math.max((double)cfr_renamed_0.q(), cfr_renamed_2);
        cfr_renamed_1 = (double)cfr_renamed_1 < cfr_renamed_4 ? 1.0f - (float)((double)cfr_renamed_1 / cfr_renamed_4) : 0.0f;
        this.a = (float)((double)this.a + (double)(f22 - this.a) * 0.01);
        bfl.i();
        bfl.a(false);
        bfl.a(0, 769, 1, 0);
        if (cfr_renamed_1 > 0.0f) {
            bfl.c(0.0f, cfr_renamed_1, cfr_renamed_1, 1.0f);
        } else {
            bfl.c(this.a, this.a, this.a, 1.0f);
        }
        this.j.P().a(f);
        bfx cfr_renamed_5 = bfx.a();
        bfd cfr_renamed_6 = cfr_renamed_5.c();
        cfr_renamed_6.a(7, bms.g);
        cfr_renamed_6.b(0.0, (double)avr2.b(), -90.0).a(0.0, 1.0).d();
        cfr_renamed_6.b((double)avr2.a(), (double)avr2.b(), -90.0).a(1.0, 1.0).d();
        cfr_renamed_6.b((double)avr2.a(), 0.0, -90.0).a(1.0, 0.0).d();
        cfr_renamed_6.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
        cfr_renamed_5.b();
        bfl.a(true);
        bfl.j();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.a(770, 771, 1, 0);
    }

    private void b(float f22, avr avr2) {
        float f22;
        if (f22 < 1.0f) {
            f22 *= f22;
            f22 *= f22;
            f22 = f22 * 0.8f + 0.2f;
        }
        bfl.c();
        bfl.i();
        bfl.a(false);
        bfl.a(770, 771, 1, 0);
        bfl.c(1.0f, 1.0f, 1.0f, f22);
        this.j.P().a(bmh.g);
        bmi cfr_renamed_0 = this.j.ae().a().a(afi.aY.Q());
        cfr_renamed_1 = cfr_renamed_0.e();
        cfr_renamed_1 = cfr_renamed_0.g();
        cfr_renamed_1 = cfr_renamed_0.f();
        cfr_renamed_1 = cfr_renamed_0.h();
        bfx cfr_renamed_2 = bfx.a();
        bfd cfr_renamed_4 = cfr_renamed_2.c();
        cfr_renamed_4.a(7, bms.g);
        cfr_renamed_4.b(0.0, (double)avr2.b(), -90.0).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_4.b((double)avr2.a(), (double)avr2.b(), -90.0).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_4.b((double)avr2.a(), 0.0, -90.0).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_4.b(0.0, 0.0, -90.0).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_2.b();
        bfl.a(true);
        bfl.j();
        bfl.d();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(int n2, int n3, int n4, float f2, wn wn2) {
        zx zx2 = wn2.bi.a[n2];
        if (zx2 == null) {
            return;
        }
        float cfr_renamed_0 = (float)zx2.c - f2;
        if (cfr_renamed_0 > 0.0f) {
            bfl.E();
            float f3 = 1.0f + cfr_renamed_0 / 5.0f;
            bfl.b(n3 + 8, n4 + 12, 0.0f);
            bfl.a(1.0f / f3, (f3 + 1.0f) / 2.0f, 1.0f);
            bfl.b(-(n3 + 8), -(n4 + 12), 0.0f);
        }
        this.k.b(zx2, n3, n4);
        if (cfr_renamed_0 > 0.0f) {
            bfl.F();
        }
        this.k.a(this.j.k, zx2, n3, n4);
    }

    public void c() {
        if (this.p > 0) {
            --this.p;
        }
        if (this.w > 0) {
            --this.w;
            if (this.w <= 0) {
                this.x = "";
                this.y = "";
            }
        }
        ++this.n;
        this.m.a();
        if (this.j.h != null) {
            zx zx2 = this.j.h.bi.h();
            if (zx2 == null) {
                this.r = 0;
            } else if (this.s == null || zx2.b() != this.s.b() || !zx.a(zx2, this.s) || !zx2.e() && zx2.i() != this.s.i()) {
                this.r = 40;
            } else if (this.r > 0) {
                --this.r;
            }
            this.s = zx2;
        }
    }

    public void a(String string) {
        this.a(bnq.a("record.nowPlaying", string), true);
    }

    public void a(String string, boolean bl2) {
        this.o = string;
        this.p = 60;
        this.q = bl2;
    }

    public void a(String string, String string2, int n2, int n3, int n4) {
        if (string == null && string2 == null && n2 < 0 && n3 < 0 && n4 < 0) {
            this.x = "";
            this.y = "";
            this.w = 0;
            return;
        }
        if (string != null) {
            this.x = string;
            this.w = this.z + this.A + this.B;
            return;
        }
        if (string2 != null) {
            this.y = string2;
            return;
        }
        if (n2 >= 0) {
            this.z = n2;
        }
        if (n3 >= 0) {
            this.A = n3;
        }
        if (n4 >= 0) {
            this.B = n4;
        }
        if (this.w > 0) {
            this.w = this.z + this.A + this.B;
        }
    }

    public void a(eu eu2, boolean bl2) {
        this.a(eu2.c(), bl2);
    }

    public avt d() {
        return this.l;
    }

    public int e() {
        return this.n;
    }

    public avn f() {
        return this.j.k;
    }

    public awm g() {
        return this.u;
    }

    public awh h() {
        return this.v;
    }

    public void i() {
        this.v.a();
    }
}

