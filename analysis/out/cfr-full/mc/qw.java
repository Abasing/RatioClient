/*
 * Decompiled with CFR 0.152.
 */
public class qw
extends rd {
    private final ps a;
    private final float b;
    private float c;
    private boolean d;
    private int e;
    private int f;

    public qw(ps ps2, float f2) {
        this.a = ps2;
        this.b = f2;
        this.a(7);
    }

    @Override
    public void c() {
        this.c = 0.0f;
    }

    @Override
    public void d() {
        this.d = false;
        this.c = 0.0f;
    }

    @Override
    public boolean a() {
        return this.a.ai() && this.a.l != null && this.a.l instanceof wn && (this.d || this.a.bW());
    }

    @Override
    public void e() {
        wn wn2 = (wn)this.a.l;
        py cfr_renamed_0 = (py)this.a;
        float cfr_renamed_2 = ns.g(wn2.y - this.a.y) * 0.5f;
        if (cfr_renamed_2 > 5.0f) {
            cfr_renamed_2 = 5.0f;
        }
        if (cfr_renamed_2 < -5.0f) {
            cfr_renamed_2 = -5.0f;
        }
        this.a.y = ns.g(this.a.y + cfr_renamed_2);
        if (this.c < this.b) {
            this.c += (this.b - this.c) * 0.01f;
        }
        if (this.c > this.b) {
            this.c = this.b;
        }
        int cfr_renamed_4 = ns.c(this.a.s);
        int cfr_renamed_5 = ns.c(this.a.t);
        int cfr_renamed_6 = ns.c(this.a.u);
        float cfr_renamed_7 = this.c;
        if (this.d) {
            if (this.e++ > this.f) {
                this.d = false;
            }
            cfr_renamed_7 += cfr_renamed_7 * 1.15f * ns.a((float)this.e / (float)this.f * (float)Math.PI);
        }
        float cfr_renamed_8 = 0.91f;
        if (this.a.C) {
            cfr_renamed_8 = this.a.o.p((cj)new cj((int)ns.d((float)((float)cfr_renamed_4)), (int)(ns.d((float)((float)cfr_renamed_5)) - 1), (int)ns.d((float)((float)cfr_renamed_6)))).c().L * 0.91f;
        }
        float cfr_renamed_9 = 0.16277136f / (cfr_renamed_8 * cfr_renamed_8 * cfr_renamed_8);
        float cfr_renamed_10 = ns.a(cfr_renamed_0.y * (float)Math.PI / 180.0f);
        float cfr_renamed_11 = ns.b(cfr_renamed_0.y * (float)Math.PI / 180.0f);
        float cfr_renamed_12 = cfr_renamed_0.bI() * cfr_renamed_9;
        float cfr_renamed_3 = Math.max(cfr_renamed_7, 1.0f);
        cfr_renamed_3 = cfr_renamed_12 / cfr_renamed_3;
        float cfr_renamed_13 = cfr_renamed_7 * cfr_renamed_3;
        float cfr_renamed_14 = -(cfr_renamed_13 * cfr_renamed_10);
        float cfr_renamed_15 = cfr_renamed_13 * cfr_renamed_11;
        if (ns.e(cfr_renamed_14) > ns.e(cfr_renamed_15)) {
            if (cfr_renamed_14 < 0.0f) {
                cfr_renamed_14 -= this.a.J / 2.0f;
            }
            if (cfr_renamed_14 > 0.0f) {
                cfr_renamed_14 += this.a.J / 2.0f;
            }
            cfr_renamed_15 = 0.0f;
        } else {
            cfr_renamed_14 = 0.0f;
            if (cfr_renamed_15 < 0.0f) {
                cfr_renamed_15 -= this.a.J / 2.0f;
            }
            if (cfr_renamed_15 > 0.0f) {
                cfr_renamed_15 += this.a.J / 2.0f;
            }
        }
        int cfr_renamed_21 = ns.c(this.a.s + (double)cfr_renamed_14);
        int cfr_renamed_22 = ns.c(this.a.u + (double)cfr_renamed_15);
        int cfr_renamed_23 = ns.d(this.a.J + 1.0f);
        int cfr_renamed_24 = ns.d(this.a.K + wn2.K + 1.0f);
        int cfr_renamed_25 = ns.d(this.a.J + 1.0f);
        if (cfr_renamed_4 != cfr_renamed_21 || cfr_renamed_6 != cfr_renamed_22) {
            Object object = this.a.o.p(new cj(cfr_renamed_4, cfr_renamed_5, cfr_renamed_6)).c();
            boolean bl2 = cfr_renamed_1 = !this.a((afh)object) && (((afh)object).t() != arm.a || !this.a(this.a.o.p(new cj(cfr_renamed_4, cfr_renamed_5 - 1, cfr_renamed_6)).c()));
            if (cfr_renamed_1 && 0 == ata.a(this.a.o, this.a, cfr_renamed_21, cfr_renamed_5, cfr_renamed_22, cfr_renamed_23, cfr_renamed_24, cfr_renamed_25, false, false, true) && 1 == ata.a(this.a.o, this.a, cfr_renamed_4, cfr_renamed_5 + 1, cfr_renamed_6, cfr_renamed_23, cfr_renamed_24, cfr_renamed_25, false, false, true) && 1 == ata.a(this.a.o, this.a, cfr_renamed_21, cfr_renamed_5 + 1, cfr_renamed_22, cfr_renamed_23, cfr_renamed_24, cfr_renamed_25, false, false, true)) {
                cfr_renamed_0.r().a();
            }
        }
        if (!wn2.bA.d && this.c >= this.b * 0.5f && this.a.bc().nextFloat() < 0.006f && !this.d && (object = wn2.bA()) != null && ((zx)object).b() == zy.bY) {
            ((zx)object).a(1, (pr)wn2);
            if (((zx)object).b == 0) {
                zx zx2 = new zx(zy.aR);
                zx2.d(((zx)object).o());
                wn2.bi.a[wn2.bi.c] = zx2;
            }
        }
        this.a.g(0.0f, cfr_renamed_7);
    }

    private boolean a(afh afh2) {
        return afh2 instanceof aju || afh2 instanceof ahh;
    }

    public boolean f() {
        return this.d;
    }

    public void g() {
        this.d = true;
        this.e = 0;
        this.f = this.a.bc().nextInt(841) + 140;
    }

    public boolean h() {
        return !this.f() && this.c > this.b * 0.3f;
    }
}

