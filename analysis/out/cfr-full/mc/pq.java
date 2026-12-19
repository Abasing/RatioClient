/*
 * Decompiled with CFR 0.152.
 */
public abstract class pq
extends ps {
    public pq(adm adm2) {
        super(adm2);
    }

    @Override
    public void e(float f2, float f3) {
    }

    @Override
    protected void a(double d2, boolean bl2, afh afh2, cj cj2) {
    }

    @Override
    public void g(float f2, float f3) {
        if (this.V()) {
            this.a(f2, f3, 0.02f);
            this.d(this.v, this.w, this.x);
            this.v *= (double)0.8f;
            this.w *= (double)0.8f;
            this.x *= (double)0.8f;
        } else if (this.ab()) {
            this.a(f2, f3, 0.02f);
            this.d(this.v, this.w, this.x);
            this.v *= 0.5;
            this.w *= 0.5;
            this.x *= 0.5;
        } else {
            cfr_renamed_1 = 0.91f;
            if (this.C) {
                cfr_renamed_1 = this.o.p((cj)new cj((int)ns.c((double)this.s), (int)(ns.c((double)this.aR().b) - 1), (int)ns.c((double)this.u))).c().L * 0.91f;
            }
            cfr_renamed_1 = 0.16277136f / (cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1);
            this.a(f2, f3, this.C ? 0.1f * cfr_renamed_1 : 0.02f);
            cfr_renamed_1 = 0.91f;
            if (this.C) {
                cfr_renamed_1 = this.o.p((cj)new cj((int)ns.c((double)this.s), (int)(ns.c((double)this.aR().b) - 1), (int)ns.c((double)this.u))).c().L * 0.91f;
            }
            this.d(this.v, this.w, this.x);
            this.v *= (double)cfr_renamed_1;
            this.w *= (double)cfr_renamed_1;
            this.x *= (double)cfr_renamed_1;
        }
        this.aA = this.aB;
        double d2 = this.s - this.p;
        cfr_renamed_1 = this.u - this.r;
        float cfr_renamed_0 = ns.a(d2 * d2 + cfr_renamed_1 * cfr_renamed_1) * 4.0f;
        if (cfr_renamed_0 > 1.0f) {
            cfr_renamed_0 = 1.0f;
        }
        this.aB += (cfr_renamed_0 - this.aB) * 0.4f;
        this.aC += this.aB;
    }

    @Override
    public boolean k_() {
        return false;
    }
}

