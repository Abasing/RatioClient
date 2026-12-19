/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class rc
extends rd {
    tm a;
    tm b;
    double c;
    private int d;

    public rc(tm tm2, double d2) {
        this.a = tm2;
        this.c = d2;
    }

    @Override
    public boolean a() {
        if (this.a.l() >= 0) {
            return false;
        }
        List<?> list = this.a.o.a(this.a.getClass(), this.a.aR().b(8.0, 4.0, 8.0));
        tm cfr_renamed_0 = null;
        double cfr_renamed_2 = Double.MAX_VALUE;
        for (tm tm2 : list) {
            if (tm2.l() < 0 || (cfr_renamed_1 = this.a.h(tm2)) > cfr_renamed_2) continue;
            cfr_renamed_2 = cfr_renamed_1;
            cfr_renamed_0 = tm2;
        }
        if (cfr_renamed_0 == null) {
            return false;
        }
        if (cfr_renamed_2 < 9.0) {
            return false;
        }
        this.b = cfr_renamed_0;
        return true;
    }

    @Override
    public boolean b() {
        if (this.a.l() >= 0) {
            return false;
        }
        if (!this.b.ai()) {
            return false;
        }
        double d2 = this.a.h(this.b);
        return !(d2 < 9.0) && !(d2 > 256.0);
    }

    @Override
    public void c() {
        this.d = 0;
    }

    @Override
    public void d() {
        this.b = null;
    }

    @Override
    public void e() {
        if (--this.d > 0) {
            return;
        }
        this.d = 10;
        this.a.s().a(this.b, this.c);
    }
}

