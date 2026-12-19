/*
 * Decompiled with CFR 0.152.
 */
public class oy
extends ox {
    private pk r;

    public oy(String string, pk pk2, pk pk3) {
        super(string, pk2);
        this.r = pk3;
    }

    @Override
    public pk i() {
        return this.q;
    }

    @Override
    public pk j() {
        return this.r;
    }

    @Override
    public eu b(pr pr2) {
        eu eu2 = this.r == null ? this.q.f_() : this.r.f_();
        zx cfr_renamed_0 = this.r instanceof pr ? ((pr)this.r).bA() : null;
        String cfr_renamed_2 = "death.attack." + this.p;
        String cfr_renamed_4 = cfr_renamed_2 + ".item";
        if (cfr_renamed_0 != null && cfr_renamed_0.s() && di.c(cfr_renamed_4)) {
            return new fb(cfr_renamed_4, pr2.f_(), eu2, cfr_renamed_0.C());
        }
        return new fb(cfr_renamed_2, pr2.f_(), eu2);
    }
}

