/*
 * Decompiled with CFR 0.152.
 */
public class bmp
extends bmi {
    public double j;
    public double k;
    public static String l;

    public bmp(String string) {
        super(string);
        l = string;
    }

    @Override
    public void j() {
        ave ave2 = ave.A();
        if (ave2.f != null && ave2.h != null) {
            this.a(ave2.f, ave2.h.s, ave2.h.u, ave2.h.y, false, false);
        } else {
            this.a(null, 0.0, 0.0, 0.0, true, false);
        }
    }

    public void a(adm adm2, double d2, double d3, double d4, boolean bl2, boolean bl3) {
        if (this.a.isEmpty()) {
            return;
        }
        double cfr_renamed_4 = 0.0;
        if (adm2 != null && !bl2) {
            cj cj2 = adm2.M();
            double cfr_renamed_0 = (double)cj2.n() - d2;
            double cfr_renamed_2 = (double)cj2.p() - d3;
            cfr_renamed_4 = -(((d4 %= 360.0) - 90.0) * Math.PI / 180.0 - Math.atan2(cfr_renamed_2, cfr_renamed_0));
            if (!adm2.t.d()) {
                cfr_renamed_4 = Math.random() * 3.1415927410125732 * 2.0;
            }
        }
        if (bl3) {
            this.j = cfr_renamed_4;
        } else {
            double d5;
            for (d5 = cfr_renamed_4 - this.j; d5 < -Math.PI; d5 += Math.PI * 2) {
            }
            while (d5 >= Math.PI) {
                d5 -= Math.PI * 2;
            }
            d5 = ns.a(d5, -1.0, 1.0);
            this.k += d5 * 0.1;
            this.k *= 0.8;
            this.j += this.k;
        }
        int n2 = (int)((this.j / (Math.PI * 2) + 1.0) * (double)this.a.size()) % this.a.size();
        while (n2 < 0) {
            n2 = (n2 + this.a.size()) % this.a.size();
        }
        if (n2 != this.h) {
            this.h = n2;
            bml.a((int[][])this.a.get(this.h), this.f, this.g, this.d, this.e, false, false);
        }
    }
}

