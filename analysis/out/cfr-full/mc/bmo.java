/*
 * Decompiled with CFR 0.152.
 */
public class bmo
extends bmi {
    private double j;
    private double k;

    public bmo(String string) {
        super(string);
    }

    @Override
    public void j() {
        double d2;
        if (this.a.isEmpty()) {
            return;
        }
        ave ave2 = ave.A();
        double cfr_renamed_0 = 0.0;
        if (ave2.f != null && ave2.h != null) {
            cfr_renamed_0 = ave2.f.c(1.0f);
            if (!ave2.f.t.d()) {
                cfr_renamed_0 = Math.random();
            }
        }
        for (d2 = cfr_renamed_0 - this.j; d2 < -0.5; d2 += 1.0) {
        }
        while (d2 >= 0.5) {
            d2 -= 1.0;
        }
        d2 = ns.a(d2, -1.0, 1.0);
        this.k += d2 * 0.1;
        this.k *= 0.8;
        this.j += this.k;
        int cfr_renamed_2 = (int)((this.j + 1.0) * (double)this.a.size()) % this.a.size();
        while (cfr_renamed_2 < 0) {
            cfr_renamed_2 = (cfr_renamed_2 + this.a.size()) % this.a.size();
        }
        if (cfr_renamed_2 != this.h) {
            this.h = cfr_renamed_2;
            bml.a((int[][])this.a.get(this.h), this.f, this.g, this.d, this.e, false, false);
        }
    }
}

