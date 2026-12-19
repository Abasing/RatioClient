/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  awg$b
 *  bms
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  f
 *  ns
 */
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.badlion.a.KN;
import net.badlion.a.db;
import net.badlion.a.yQ;

public class avw
extends avp {
    private final int g;
    private final avn h;
    public int a;
    public int f;
    public int i;
    public int j;
    public String k = "";
    public int l = 32;
    public int m;
    private boolean n = true;
    private boolean o = true;
    private boolean p;
    private boolean q = true;
    public int r;
    public int s;
    public int t;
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
        if (this.y.apply((Object)string)) {
            this.k = string.length() > this.l ? string.substring(0, this.l) : string;
            this.f();
        }
    }

    public String b() {
        return this.k;
    }

    public String c() {
        int n2 = this.s < this.t ? this.s : this.t;
        int n3 = this.s < this.t ? this.t : this.s;
        return this.k.substring(n2, n3);
    }

    public void a(Predicate<String> predicate) {
        this.y = predicate;
    }

    public void b(String string) {
        String string2 = "";
        String string3 = f.a((String)string);
        int n2 = this.s < this.t ? this.s : this.t;
        int n3 = this.s < this.t ? this.t : this.s;
        int n4 = this.l - this.k.length() - (n2 - n3);
        int n5 = 0;
        if (this.k.length() > 0) {
            string2 = string2 + this.k.substring(0, n2);
        }
        if (n4 < string3.length()) {
            string2 = string2 + string3.substring(0, n4);
            n5 = n4;
        } else {
            string2 = string2 + string3;
            n5 = string3.length();
        }
        if (this.k.length() > 0 && n3 < this.k.length()) {
            string2 = string2 + this.k.substring(n3);
        }
        if (this.y.apply((Object)string2)) {
            this.k = string2;
            this.d(n2 - this.t + n5);
            if (this.x != null) {
                this.x.a(this.g, this.k);
            }
        }
    }

    public void a(int n2) {
        if (this.k.length() != 0) {
            if (this.t != this.s) {
                this.b("");
            } else {
                this.b(this.c(n2) - this.s);
            }
        }
    }

    public void b(int n2) {
        if (this.k.length() != 0) {
            if (this.t != this.s) {
                this.b("");
            } else {
                boolean bl2 = n2 < 0;
                int n3 = bl2 ? this.s + n2 : this.s;
                int n4 = bl2 ? this.s : this.s + n2;
                String string = "";
                if (n3 >= 0) {
                    string = this.k.substring(0, n3);
                }
                if (n4 < this.k.length()) {
                    string = string + this.k.substring(n4);
                }
                if (this.y.apply((Object)string)) {
                    this.k = string;
                    if (bl2) {
                        this.d(n2);
                    }
                    if (this.x != null) {
                        this.x.a(this.g, this.k);
                    }
                }
            }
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
        boolean bl3 = n2 < 0;
        int n5 = Math.abs(n2);
        for (int i2 = 0; i2 < n5; ++i2) {
            if (!bl3) {
                int n6 = this.k.length();
                if ((n4 = this.k.indexOf(32, n4)) == -1) {
                    n4 = n6;
                    continue;
                }
                while (bl2 && n4 < n6 && this.k.charAt(n4) == ' ') {
                    ++n4;
                }
                continue;
            }
            while (bl2 && n4 > 0 && this.k.charAt(n4 - 1) == ' ') {
                --n4;
            }
            while (n4 > 0 && this.k.charAt(n4 - 1) != ' ') {
                --n4;
            }
        }
        return n4;
    }

    public void d(int n2) {
        this.e(this.t + n2);
    }

    public void e(int n2) {
        this.s = n2;
        int n3 = this.k.length();
        this.s = ns.a((int)this.s, (int)0, (int)n3);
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
            case 199: {
                if (axu.r()) {
                    this.i(0);
                } else {
                    this.e();
                }
                return true;
            }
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
            case 207: {
                if (axu.r()) {
                    this.i(this.k.length());
                } else {
                    this.f();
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
        }
        if (f.a((char)c2)) {
            if (this.q) {
                this.b(Character.toString(c2));
            }
            return true;
        }
        return false;
    }

    public void a(int n2, int n3, int n4) {
        boolean bl2 = n2 >= this.a && n2 < this.a + this.i && n3 >= this.f && n3 < this.f + this.j;
        boolean bl3 = this.p;
        if (this.o) {
            this.b(bl2);
        }
        if (this.p && bl2 && n4 == 0) {
            int n5 = n2 - this.a;
            if (this.n) {
                n5 -= 4;
            }
            String string = this.h.a(this.k.substring(this.r), this.p());
            this.e(this.h.a(string, n5).length() + this.r);
        }
    }

    public void g() {
        if (this.r()) {
            KN kN2;
            int n2;
            if (this.j()) {
                avw.a(this.a - 1, this.f - 1, this.a + this.i + 1, this.f + this.j + 1, -6250336);
                avw.a(this.a, this.f, this.a + this.i, this.f + this.j, -16777216);
            }
            int n3 = this.q ? this.u : this.v;
            int n4 = this.s - this.r;
            int n5 = this.t - this.r;
            String string = this.h.a(this.k.substring(this.r), this.p());
            boolean bl2 = n4 >= 0 && n4 <= string.length();
            boolean bl3 = this.p && this.m / 6 % 2 == 0 && bl2;
            int n6 = this.n ? this.a + 4 : this.a;
            int n7 = n2 = this.n ? this.f + (this.j - 8) / 2 : this.f;
            if (n5 > string.length()) {
                n5 = string.length();
            }
            if ((kN2 = db.customFontManager).isEnabled()) {
                float f2 = n6;
                if (string.length() > 0) {
                    String string2 = bl2 ? string.substring(0, n4) : string;
                    f2 = kN2.a(f2, (float)n2, string2, n3);
                }
                boolean bl4 = this.s < this.k.length() || this.k.length() >= this.h();
                float f3 = f2;
                if (!bl2) {
                    f3 = n4 > 0 ? (float)(n6 + this.i) : (float)n6;
                } else if (bl4) {
                    f2 += 1.0f;
                }
                if (string.length() > 0 && bl2 && n4 < string.length()) {
                    kN2.a(f2, (float)n2, string.substring(n4), n3);
                }
                if (bl3) {
                    if (bl4) {
                        avp.a((int)f3, n2 - 1, (int)f3 + 1, n2 + 1 + this.h.a, -3092272);
                    } else {
                        kN2.a(f3, (float)n2, "_", n3);
                    }
                }
                if (n5 != n4) {
                    int n8 = n6 + kN2.getMCStringWidth(string.substring(0, n5));
                    this.c((int)f3, n2 - 1, n8 - 1, n2 + 1 + this.h.a);
                }
            } else {
                int n9 = n6;
                if (string.length() > 0) {
                    String string3 = bl2 ? string.substring(0, n4) : string;
                    n9 = this.h.a(string3, (float)n6, (float)n2, n3);
                }
                boolean bl5 = this.s < this.k.length() || this.k.length() >= this.h();
                int n10 = n9;
                if (!bl2) {
                    n10 = n4 > 0 ? n6 + this.i : n6;
                } else if (bl5) {
                    n10 = n9 - 1;
                    --n9;
                }
                if (string.length() > 0 && bl2 && n4 < string.length()) {
                    n9 = this.h.a(string.substring(n4), (float)n9, (float)n2, n3);
                }
                if (bl3) {
                    if (bl5) {
                        avp.a(n10, n2 - 1, n10 + 1, n2 + 1 + this.h.a, -3092272);
                    } else {
                        this.h.a("_", (float)n10, (float)n2, n3);
                    }
                }
                if (n5 != n4) {
                    int n11 = n6 + this.h.a(string.substring(0, n5));
                    this.c(n10, n2 - 1, n11 - 1, n2 + 1 + this.h.a);
                }
            }
        }
    }

    private void c(int n2, int n3, int n4, int n5) {
        int n6;
        if (n2 < n4) {
            n6 = n2;
            n2 = n4;
            n4 = n6;
        }
        if (n3 < n5) {
            n6 = n3;
            n3 = n5;
            n5 = n6;
        }
        if (n4 > this.a + this.i) {
            n4 = this.a + this.i;
        }
        if (n2 > this.a + this.i) {
            n2 = this.a + this.i;
        }
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfl.c(0.0f, 0.0f, 255.0f, 255.0f);
        bfl.x();
        bfl.u();
        bfl.f(5387);
        bfd2.a(7, bms.e);
        bfd2.b((double)n2, (double)n5, 0.0).d();
        bfd2.b((double)n4, (double)n5, 0.0).d();
        bfd2.b((double)n4, (double)n3, 0.0).d();
        bfd2.b((double)n2, (double)n3, 0.0).d();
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
        boolean bl3 = this.p;
        this.p = bl2;
        if (this.p) {
            yQ.bc(true);
        } else if (bl3) {
            yQ.bc(false);
        }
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
        int n3 = this.k.length();
        if (n2 > n3) {
            n2 = n3;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        this.t = n2;
        if (this.h != null) {
            if (this.r > n3) {
                this.r = n3;
            }
            int n4 = this.p();
            String string = this.h.a(this.k.substring(this.r), n4);
            int n5 = string.length() + this.r;
            if (n2 == this.r) {
                this.r -= this.h.a(this.k, n4, true).length();
            }
            if (n2 > n5) {
                this.r += n2 - n5;
            } else if (n2 <= this.r) {
                this.r -= this.r - n2;
            }
            this.r = ns.a((int)this.r, (int)0, (int)n3);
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

