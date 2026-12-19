/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonParseException
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 */
import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import io.netty.buffer.Unpooled;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

public class ayo
extends axu {
    private static final Logger a = LogManager.getLogger();
    private static final jy f = new jy("textures/gui/book.png");
    private final wn g;
    private final zx h;
    private final boolean i;
    private boolean r;
    private boolean s;
    private int t;
    private int u = 192;
    private int v = 192;
    private int w = 1;
    private int x;
    private du y;
    private String z = "";
    private List<eu> A;
    private int B = -1;
    private a C;
    private a D;
    private avs E;
    private avs F;
    private avs G;
    private avs H;

    public ayo(wn wn2, zx zx2, boolean bl22) {
        boolean bl22;
        this.g = wn2;
        this.h = zx2;
        this.i = bl22;
        if (zx2.n()) {
            dn dn2 = zx2.o();
            this.y = dn2.c("pages", 8);
            if (this.y != null) {
                this.y = (du)this.y.b();
                this.w = this.y.c();
                if (this.w < 1) {
                    this.w = 1;
                }
            }
        }
        if (this.y == null && bl22) {
            this.y = new du();
            this.y.a(new ea(""));
            this.w = 1;
        }
    }

    @Override
    public void e() {
        super.e();
        ++this.t;
    }

    @Override
    public void b() {
        this.n.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        if (this.i) {
            this.F = new avs(3, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a("book.signButton", new Object[0]));
            this.n.add(this.F);
            this.E = new avs(0, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a("gui.done", new Object[0]));
            this.n.add(this.E);
            this.G = new avs(5, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a("book.finalizeButton", new Object[0]));
            this.n.add(this.G);
            this.H = new avs(4, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a("gui.cancel", new Object[0]));
            this.n.add(this.H);
        } else {
            this.E = new avs(0, this.l / 2 - 100, 4 + this.v, 200, 20, bnq.a("gui.done", new Object[0]));
            this.n.add(this.E);
        }
        int n2 = (this.l - this.u) / 2;
        cfr_renamed_1 = 2;
        this.C = new a(1, n2 + 120, cfr_renamed_1 + 154, true);
        this.n.add(this.C);
        this.D = new a(2, n2 + 38, cfr_renamed_1 + 154, false);
        this.n.add(this.D);
        this.f();
    }

    @Override
    public void m() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    private void f() {
        this.C.m = !this.s && (this.x < this.w - 1 || this.i);
        this.D.m = !this.s && this.x > 0;
        boolean bl2 = this.E.m = !this.i || !this.s;
        if (this.i) {
            this.F.m = !this.s;
            this.H.m = this.s;
            this.G.m = this.s;
            this.G.l = this.z.trim().length() > 0;
        }
    }

    private void a(boolean bl2) {
        if (!this.i || !this.r) {
            return;
        }
        if (this.y != null) {
            Object object;
            while (this.y.c() > 1 && ((String)(object = this.y.f(this.y.c() - 1))).length() == 0) {
                this.y.a(this.y.c() - 1);
            }
            if (this.h.n()) {
                object = this.h.o();
                ((dn)object).a("pages", this.y);
            } else {
                this.h.a("pages", this.y);
            }
            object = "MC|BEdit";
            if (bl2) {
                object = "MC|BSign";
                this.h.a("author", new ea(this.g.e_()));
                this.h.a("title", new ea(this.z.trim()));
                for (int i2 = 0; i2 < this.y.c(); ++i2) {
                    String string = this.y.f(i2);
                    fa cfr_renamed_0 = new fa(string);
                    string = eu.a.a(cfr_renamed_0);
                    this.y.a(i2, new ea(string));
                }
                this.h.a(zy.bN);
            }
            em em2 = new em(Unpooled.buffer());
            em2.a(this.h);
            this.j.u().a(new im((String)object, em2));
        }
    }

    @Override
    protected void a(avs avs2) {
        if (!avs2.l) {
            return;
        }
        if (avs2.k == 0) {
            this.j.a((axu)null);
            this.a(false);
        } else if (avs2.k == 3 && this.i) {
            this.s = true;
        } else if (avs2.k == 1) {
            if (this.x < this.w - 1) {
                ++this.x;
            } else if (this.i) {
                this.g();
                if (this.x < this.w - 1) {
                    ++this.x;
                }
            }
        } else if (avs2.k == 2) {
            if (this.x > 0) {
                --this.x;
            }
        } else if (avs2.k == 5 && this.s) {
            this.a(true);
            this.j.a((axu)null);
        } else if (avs2.k == 4 && this.s) {
            this.s = false;
        }
        this.f();
    }

    private void g() {
        if (this.y == null || this.y.c() >= 50) {
            return;
        }
        this.y.a(new ea(""));
        ++this.w;
        this.r = true;
    }

    @Override
    protected void a(char c2, int n2) {
        super.a(c2, n2);
        if (!this.i) {
            return;
        }
        if (this.s) {
            this.c(c2, n2);
        } else {
            this.b(c2, n2);
        }
    }

    private void b(char c22, int n2) {
        char c22;
        if (axu.e(n2)) {
            this.b(axu.o());
            return;
        }
        switch (n2) {
            case 14: {
                String string = this.h();
                if (string.length() > 0) {
                    this.a(string.substring(0, string.length() - 1));
                }
                return;
            }
            case 28: 
            case 156: {
                this.b("\n");
                return;
            }
        }
        if (f.a(c22)) {
            this.b(Character.toString(c22));
            return;
        }
    }

    private void c(char c2, int n2) {
        switch (n2) {
            case 14: {
                if (!this.z.isEmpty()) {
                    this.z = this.z.substring(0, this.z.length() - 1);
                    this.f();
                }
                return;
            }
            case 28: 
            case 156: {
                if (!this.z.isEmpty()) {
                    this.a(true);
                    this.j.a((axu)null);
                }
                return;
            }
        }
        if (this.z.length() < 16 && f.a(c2)) {
            this.z = this.z + Character.toString(c2);
            this.f();
            this.r = true;
        }
    }

    private String h() {
        if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
            return this.y.f(this.x);
        }
        return "";
    }

    private void a(String string) {
        if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
            this.y.a(this.x, new ea(string));
            this.r = true;
        }
    }

    private void b(String string) {
        cfr_renamed_1 = this.h();
        cfr_renamed_1 = cfr_renamed_1 + string;
        int n2 = this.q.b(cfr_renamed_1 + "" + (Object)((Object)a.a) + "_", 118);
        if (n2 <= 128 && cfr_renamed_1.length() < 256) {
            this.a(cfr_renamed_1);
        }
    }

    @Override
    public void a(int n22, int n3, float f2) {
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(f);
        int n4 = (this.l - this.u) / 2;
        cfr_renamed_1 = 2;
        this.b(n4, cfr_renamed_1, 0, 0, this.u, this.v);
        if (this.s) {
            String string = this.z;
            if (this.i) {
                string = this.t / 6 % 2 == 0 ? string + "" + (Object)((Object)a.a) + "_" : string + "" + (Object)((Object)a.h) + "_";
            }
            cfr_renamed_1 = bnq.a("book.editTitle", new Object[0]);
            int cfr_renamed_0 = this.q.a(cfr_renamed_1);
            this.q.a(cfr_renamed_1, n4 + 36 + (116 - cfr_renamed_0) / 2, cfr_renamed_1 + 16 + 16, 0);
            int cfr_renamed_2 = this.q.a(string);
            this.q.a(string, n4 + 36 + (116 - cfr_renamed_2) / 2, cfr_renamed_1 + 48, 0);
            cfr_renamed_1 = bnq.a("book.byAuthor", this.g.e_());
            int cfr_renamed_4 = this.q.a(cfr_renamed_1);
            this.q.a((Object)((Object)a.i) + cfr_renamed_1, n4 + 36 + (116 - cfr_renamed_4) / 2, cfr_renamed_1 + 48 + 10, 0);
            cfr_renamed_1 = bnq.a("book.finalizeWarning", new Object[0]);
            this.q.a(cfr_renamed_1, n4 + 36, cfr_renamed_1 + 80, 116, 0);
        } else {
            String string;
            string = bnq.a("book.pageIndicator", this.x + 1, this.w);
            cfr_renamed_1 = "";
            if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
                cfr_renamed_1 = this.y.f(this.x);
            }
            if (this.i) {
                cfr_renamed_1 = this.q.b() ? cfr_renamed_1 + "_" : (this.t / 6 % 2 == 0 ? cfr_renamed_1 + "" + (Object)((Object)a.a) + "_" : cfr_renamed_1 + "" + (Object)((Object)a.h) + "_");
            } else if (this.B != this.x) {
                eu eu2;
                if (abd.b(this.h.o())) {
                    try {
                        eu2 = eu.a.a(cfr_renamed_1);
                        this.A = eu2 != null ? avu.a(eu2, 116, this.q, true, true) : null;
                    }
                    catch (JsonParseException jsonParseException) {
                        this.A = null;
                    }
                } else {
                    eu2 = new fa(a.e.toString() + "* Invalid book tag *");
                    this.A = Lists.newArrayList((Iterable)eu2);
                }
                this.B = this.x;
            }
            int cfr_renamed_5 = this.q.a(string);
            this.q.a(string, n4 - cfr_renamed_5 + this.u - 44, cfr_renamed_1 + 16, 0);
            if (this.A == null) {
                this.q.a(cfr_renamed_1, n4 + 36, cfr_renamed_1 + 16 + 16, 116, 0);
            } else {
                int n22;
                int n5 = Math.min(128 / this.q.a, this.A.size());
                for (cfr_renamed_1 = 0; cfr_renamed_1 < n5; ++cfr_renamed_1) {
                    eu eu3 = this.A.get(cfr_renamed_1);
                    this.q.a(eu3.c(), n4 + 36, cfr_renamed_1 + 16 + 16 + cfr_renamed_1 * this.q.a, 0);
                }
                eu cfr_renamed_6 = this.b(n22, n3);
                if (cfr_renamed_6 != null) {
                    this.a(cfr_renamed_6, n22, n3);
                }
            }
        }
        super.a(n22, n3, f2);
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        if (n4 == 0 && this.a(cfr_renamed_1 = this.b(n2, n3))) {
            return;
        }
        super.a(n2, n3, n4);
    }

    @Override
    protected boolean a(eu eu22) {
        eu eu22;
        et et2 = cfr_renamed_1 = eu22 == null ? null : eu22.b().h();
        if (cfr_renamed_1 == null) {
            return false;
        }
        if (cfr_renamed_1.a() == et.a.f) {
            String string = cfr_renamed_1.b();
            try {
                int n2 = Integer.parseInt(string) - 1;
                if (n2 >= 0 && n2 < this.w && n2 != this.x) {
                    this.x = n2;
                    this.f();
                    return true;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return false;
        }
        boolean cfr_renamed_0 = super.a(eu22);
        if (cfr_renamed_0 && cfr_renamed_1.a() == et.a.c) {
            this.j.a((axu)null);
        }
        return cfr_renamed_0;
    }

    public eu b(int n2, int n3) {
        if (this.A == null) {
            return null;
        }
        cfr_renamed_1 = n2 - (this.l - this.u) / 2 - 36;
        cfr_renamed_1 = n3 - 2 - 16 - 16;
        if (cfr_renamed_1 < 0 || cfr_renamed_1 < 0) {
            return null;
        }
        cfr_renamed_1 = Math.min(128 / this.q.a, this.A.size());
        if (cfr_renamed_1 <= 116 && cfr_renamed_1 < this.j.k.a * cfr_renamed_1 + cfr_renamed_1) {
            cfr_renamed_1 = cfr_renamed_1 / this.j.k.a;
            if (cfr_renamed_1 >= 0 && cfr_renamed_1 < this.A.size()) {
                eu eu2 = this.A.get(cfr_renamed_1);
                int cfr_renamed_0 = 0;
                for (eu eu3 : eu2) {
                    if (!(eu3 instanceof fa) || (cfr_renamed_0 += this.j.k.a(((fa)eu3).g())) <= cfr_renamed_1) continue;
                    return eu3;
                }
            }
            return null;
        }
        return null;
    }

    static class a
    extends avs {
        private final boolean o;

        public a(int n2, int n3, int n4, boolean bl2) {
            super(n2, n3, n4, 23, 13, "");
            this.o = bl2;
        }

        @Override
        public void a(ave ave2, int n2, int n3) {
            if (!this.m) {
                return;
            }
            boolean bl2 = n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            ave2.P().a(f);
            int cfr_renamed_0 = 0;
            int cfr_renamed_2 = 192;
            if (bl2) {
                cfr_renamed_0 += 23;
            }
            if (!this.o) {
                cfr_renamed_2 += 13;
            }
            this.b(this.h, this.i, cfr_renamed_0, cfr_renamed_2, 23, 13);
        }
    }
}

