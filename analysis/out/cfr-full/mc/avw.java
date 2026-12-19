/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;

public class avw
extends avp {
    private final int g;
    private final avn h;
    public int a;
    public int f;
    private final int i;
    private final int j;
    private String k = "";
    private int l = 32;
    private int m;
    private boolean n = true;
    private boolean o = true;
    private boolean p;
    private boolean q = true;
    private int r;
    private int s;
    private int t;
    private int u = 0xE0E0E0;
    private int v = 0x707070;
    private boolean w = true;
    private awg.b x;
    private Predicate<String> y = Predicates.alwaysTrue();

    public avw(int n2, avn avn2, int n3, int n4, int n5, int n6) {
        this.g = n2;
        this.h = avn2;
        this.a = n3;
        this.f = n4;
        this.i = n5;
        this.j = n6;
    }

    public void a(awg.b b2) {
        this.x = b2;
    }

    public void a() {
        ++this.m;
    }

    public void a(String string) {
        if (!this.y.apply((Object)string)) {
            return;
        }
        this.k = string.length() > this.l ? string.substring(0, this.l) : string;
        this.f();
    }

    public String b() {
        return this.k;
    }

    public String c() {
        int n2 = this.s < this.t ? this.s : this.t;
        cfr_renamed_1 = this.s < this.t ? this.t : this.s;
        return this.k.substring(n2, cfr_renamed_1);
    }

    public void a(Predicate<String> predicate) {
        this.y = predicate;
    }

    public void b(String string) {
        int cfr_renamed_0;
        int n2;
        String string2;
        string2 = "";
        cfr_renamed_1 = f.a(string);
        int n3 = this.s < this.t ? this.s : this.t;
        cfr_renamed_1 = this.s < this.t ? this.t : this.s;
        n2 = this.l - this.k.length() - (n3 - cfr_renamed_1);
        cfr_renamed_0 = 0;
        if (this.k.length() > 0) {
            string2 = string2 + this.k.substring(0, n3);
        }
        if (n2 < cfr_renamed_1.length()) {
            string2 = string2 + cfr_renamed_1.substring(0, n2);
            cfr_renamed_0 = n2;
        } else {
            string2 = string2 + cfr_renamed_1;
            cfr_renamed_0 = cfr_renamed_1.length();
        }
        if (this.k.length() > 0 && cfr_renamed_1 < this.k.length()) {
            string2 = string2 + this.k.substring(cfr_renamed_1);
        }
        if (!this.y.apply((Object)string2)) {
            return;
        }
        this.k = string2;
        this.d(n3 - this.t + cfr_renamed_0);
        if (this.x != null) {
            this.x.a(this.g, this.k);
        }
    }

    public void a(int n2) {
        if (this.k.length() == 0) {
            return;
        }
        if (this.t != this.s) {
            this.b("");
            return;
        }
        this.b(this.c(n2) - this.s);
    }

    public void b(int n2) {
        if (this.k.length() == 0) {
            return;
        }
        if (this.t != this.s) {
            this.b("");
            return;
        }
        boolean bl2 = n2 < 0;
        int cfr_renamed_0 = bl2 ? this.s + n2 : this.s;
        int cfr_renamed_2 = bl2 ? this.s : this.s + n2;
        String cfr_renamed_4 = "";
        if (cfr_renamed_0 >= 0) {
            cfr_renamed_4 = this.k.substring(0, cfr_renamed_0);
        }
        if (cfr_renamed_2 < this.k.length()) {
            cfr_renamed_4 = cfr_renamed_4 + this.k.substring(cfr_renamed_2);
        }
        if (!this.y.apply((Object)cfr_renamed_4)) {
            return;
        }
        this.k = cfr_renamed_4;
        if (bl2) {
            this.d(n2);
        }
        if (this.x != null) {
            this.x.a(this.g, this.k);
        }
    }

    public int d() {
        return this.g;
    }

    public int c(int n2) {
        return this.a(n2, this.i());
    }

    public int a(int n2, int n3) {
        return this.a(n2, n3, true);
    }

    public int a(int n2, int n3, boolean bl2) {
        int n4 = n3;
        boolean cfr_renamed_0 = n2 < 0;
        cfr_renamed_1 = Math.abs(n2);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
            if (cfr_renamed_0) {
                while (bl2 && n4 > 0 && this.k.charAt(n4 - 1) == ' ') {
                    --n4;
                }
                while (n4 > 0 && this.k.charAt(n4 - 1) != ' ') {
                    --n4;
                }
                continue;
            }
            cfr_renamed_1 = this.k.length();
            if ((n4 = this.k.indexOf(32, n4)) == -1) {
                n4 = cfr_renamed_1;
                continue;
            }
            while (bl2 && n4 < cfr_renamed_1 && this.k.charAt(n4) == ' ') {
                ++n4;
            }
        }
        return n4;
    }

    public void d(int n2) {
        this.e(this.t + n2);
    }

    public void e(int n2) {
        this.s = n2;
        cfr_renamed_1 = this.k.length();
        this.s = ns.a(this.s, 0, cfr_renamed_1);
        this.i(this.s);
    }

    public void e() {
        this.e(0);
    }

    public void f() {
        this.e(this.k.length());
    }

    public boolean a(char c2, int n2) {
        if (!this.p) {
            return false;
        }
        if (axu.g(n2)) {
            this.f();
            this.i(0);
            return true;
        }
        if (axu.f(n2)) {
            axu.e(this.c());
            return true;
        }
        if (axu.e(n2)) {
            if (this.q) {
                this.b(axu.o());
            }
            return true;
        }
        if (axu.d(n2)) {
            axu.e(this.c());
            if (this.q) {
                this.b("");
            }
            return true;
        }
        switch (n2) {
            case 203: {
                if (axu.r()) {
                    if (axu.q()) {
                        this.i(this.a(-1, this.o()));
                    } else {
                        this.i(this.o() - 1);
                    }
                } else if (axu.q()) {
                    this.e(this.c(-1));
                } else {
                    this.d(-1);
                }
                return true;
            }
            case 205: {
                if (axu.r()) {
                    if (axu.q()) {
                        this.i(this.a(1, this.o()));
                    } else {
                        this.i(this.o() + 1);
                    }
                } else if (axu.q()) {
                    this.e(this.c(1));
                } else {
                    this.d(1);
                }
                return true;
            }
            case 14: {
                if (axu.q()) {
                    if (this.q) {
                        this.a(-1);
                    }
                } else if (this.q) {
                    this.b(-1);
                }
                return true;
            }
            case 211: {
                if (axu.q()) {
                    if (this.q) {
                        this.a(1);
                    }
                } else if (this.q) {
                    this.b(1);
                }
                return true;
            }
            case 199: {
                if (axu.r()) {
                    this.i(0);
                } else {
                    this.e();
                }
                return true;
            }
            case 207: {
                if (axu.r()) {
                    this.i(this.k.length());
                } else {
                    this.f();
                }
                return true;
            }
        }
        if (f.a(c2)) {
            if (this.q) {
                this.b(Character.toString(c2));
            }
            return true;
        }
        return false;
    }

    public void a(int n2, int n3, int n4) {
        boolean bl2 = cfr_renamed_1 = n2 >= this.a && n2 < this.a + this.i && n3 >= this.f && n3 < this.f + this.j;
        if (this.o) {
            this.b(cfr_renamed_1);
        }
        if (this.p && cfr_renamed_1 && n4 == 0) {
            cfr_renamed_1 = n2 - this.a;
            if (this.n) {
                cfr_renamed_1 -= 4;
            }
            String string = this.h.a(this.k.substring(this.r), this.p());
            this.e(this.h.a(string, cfr_renamed_1).length() + this.r);
        }
    }

    public void g() {
        int cfr_renamed_5;
        if (!this.r()) {
            return;
        }
        if (this.j()) {
            avw.a(this.a - 1, this.f - 1, this.a + this.i + 1, this.f + this.j + 1, -6250336);
            avw.a(this.a, this.f, this.a + this.i, this.f + this.j, -16777216);
        }
        int n2 = this.q ? this.u : this.v;
        cfr_renamed_1 = this.s - this.r;
        cfr_renamed_1 = this.t - this.r;
        String cfr_renamed_0 = this.h.a(this.k.substring(this.r), this.p());
        boolean cfr_renamed_2 = cfr_renamed_1 >= 0 && cfr_renamed_1 <= cfr_renamed_0.length();
        boolean cfr_renamed_4 = this.p && this.m / 6 % 2 == 0 && cfr_renamed_2;
        cfr_renamed_1 = this.n ? this.a + 4 : this.a;
        cfr_renamed_1 = this.n ? this.f + (this.j - 8) / 2 : this.f;
        cfr_renamed_5 = cfr_renamed_1;
        if (cfr_renamed_1 > cfr_renamed_0.length()) {
            cfr_renamed_1 = cfr_renamed_0.length();
        }
        if (cfr_renamed_0.length() > 0) {
            String string = cfr_renamed_2 ? cfr_renamed_0.substring(0, cfr_renamed_1) : cfr_renamed_0;
            cfr_renamed_5 = this.h.a(string, (float)cfr_renamed_5, (float)cfr_renamed_1, n2);
        }
        boolean bl2 = this.s < this.k.length() || this.k.length() >= this.h();
        int cfr_renamed_6 = cfr_renamed_5;
        if (!cfr_renamed_2) {
            cfr_renamed_6 = cfr_renamed_1 > 0 ? cfr_renamed_1 + this.i : cfr_renamed_1;
        } else if (bl2) {
            --cfr_renamed_6;
            --cfr_renamed_5;
        }
        if (cfr_renamed_0.length() > 0 && cfr_renamed_2 && cfr_renamed_1 < cfr_renamed_0.length()) {
            cfr_renamed_5 = this.h.a(cfr_renamed_0.substring(cfr_renamed_1), (float)cfr_renamed_5, (float)cfr_renamed_1, n2);
        }
        if (cfr_renamed_4) {
            if (bl2) {
                avp.a(cfr_renamed_6, cfr_renamed_1 - 1, cfr_renamed_6 + 1, cfr_renamed_1 + 1 + this.h.a, -3092272);
            } else {
                this.h.a("_", (float)cfr_renamed_6, (float)cfr_renamed_1, n2);
            }
        }
        if (cfr_renamed_1 != cfr_renamed_1) {
            int n3 = cfr_renamed_1 + this.h.a(cfr_renamed_0.substring(0, cfr_renamed_1));
            this.c(cfr_renamed_6, cfr_renamed_1 - 1, n3 - 1, cfr_renamed_1 + 1 + this.h.a);
        }
    }

    private void c(int n2, int n3, int n4, int n5) {
        if (n2 < n4) {
            cfr_renamed_1 = n2;
            n2 = n4;
            n4 = cfr_renamed_1;
        }
        if (n3 < n5) {
            cfr_renamed_1 = n3;
            n3 = n5;
            n5 = cfr_renamed_1;
        }
        if (n4 > this.a + this.i) {
            n4 = this.a + this.i;
        }
        if (n2 > this.a + this.i) {
            n2 = this.a + this.i;
        }
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        bfl.c(0.0f, 0.0f, 255.0f, 255.0f);
        bfl.x();
        bfl.u();
        bfl.f(5387);
        cfr_renamed_0.a(7, bms.e);
        cfr_renamed_0.b((double)n2, (double)n5, 0.0).d();
        cfr_renamed_0.b((double)n4, (double)n5, 0.0).d();
        cfr_renamed_0.b((double)n4, (double)n3, 0.0).d();
        cfr_renamed_0.b((double)n2, (double)n3, 0.0).d();
        bfx2.b();
        bfl.v();
        bfl.w();
    }

    public void f(int n2) {
        this.l = n2;
        if (this.k.length() > n2) {
            this.k = this.k.substring(0, n2);
        }
    }

    public int h() {
        return this.l;
    }

    public int i() {
        return this.s;
    }

    public boolean j() {
        return this.n;
    }

    public void a(boolean bl2) {
        this.n = bl2;
    }

    public void g(int n2) {
        this.u = n2;
    }

    public void h(int n2) {
        this.v = n2;
    }

    public void b(boolean bl2) {
        if (bl2 && !this.p) {
            this.m = 0;
        }
        this.p = bl2;
    }

    public boolean m() {
        return this.p;
    }

    public void c(boolean bl2) {
        this.q = bl2;
    }

    public int o() {
        return this.t;
    }

    public int p() {
        return this.j() ? this.i - 8 : this.i;
    }

    public void i(int n2) {
        cfr_renamed_1 = this.k.length();
        if (n2 > cfr_renamed_1) {
            n2 = cfr_renamed_1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        this.t = n2;
        if (this.h != null) {
            if (this.r > cfr_renamed_1) {
                this.r = cfr_renamed_1;
            }
            cfr_renamed_1 = this.p();
            String string = this.h.a(this.k.substring(this.r), cfr_renamed_1);
            int cfr_renamed_0 = string.length() + this.r;
            if (n2 == this.r) {
                this.r -= this.h.a(this.k, cfr_renamed_1, true).length();
            }
            if (n2 > cfr_renamed_0) {
                this.r += n2 - cfr_renamed_0;
            } else if (n2 <= this.r) {
                this.r -= this.r - n2;
            }
            this.r = ns.a(this.r, 0, cfr_renamed_1);
        }
    }

    public void d(boolean bl2) {
        this.o = bl2;
    }

    public boolean r() {
        return this.w;
    }

    public void e(boolean bl2) {
        this.w = bl2;
    }
}

