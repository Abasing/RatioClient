/*
 * Decompiled with CFR 0.152.
 */
public abstract class ka
extends cn {
    @Override
    public zx b(ck ck2, zx zx2) {
        adm adm2 = ck2.i();
        cz cfr_renamed_0 = agg.a(ck2);
        cq cfr_renamed_2 = agg.b(ck2.f());
        wv cfr_renamed_4 = this.a(adm2, cfr_renamed_0);
        cfr_renamed_4.c(cfr_renamed_2.g(), (float)cfr_renamed_2.h() + 0.1f, cfr_renamed_2.i(), this.b(), this.a());
        adm2.d((pk)((Object)cfr_renamed_4));
        zx2.a(1);
        return zx2;
    }

    @Override
    protected void a(ck ck2) {
        ck2.i().b(1002, ck2.d(), 0);
    }

    protected abstract wv a(adm var1, cz var2);

    protected float a() {
        return 6.0f;
    }

    protected float b() {
        return 1.1f;
    }
}

