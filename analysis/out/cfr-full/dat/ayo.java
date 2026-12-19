/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  abd
 *  bnq
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonParseException
 *  du
 *  ea
 *  eb
 *  em
 *  et
 *  et$a
 *  f
 *  ff
 *  im
 *  io.netty.buffer.Unpooled
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  zy
 */
import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import io.netty.buffer.Unpooled;
import java.util.List;
import net.badlion.a.WY;
import net.badlion.a.aQu;
import net.badlion.a.aaW;
import net.badlion.a.afn;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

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
    public int x;
    public du y;
    private String z = "";
    private List<eu> A;
    private int B = -1;
    private a C;
    private a D;
    private avs E;
    private avs F;
    private avs G;
    private avs H;

    public ayo(wn wn2, zx zx2, boolean bl2) {
        this.g = wn2;
        this.h = zx2;
        this.i = bl2;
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
        if (this.y == null && bl2) {
            this.y = new du();
            this.y.a((eb)new ea(""));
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
            this.F = new avs(3, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a((String)"book.signButton", (Object[])new Object[0]));
            this.n.add(this.F);
            this.E = new avs(0, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a((String)"gui.done", (Object[])new Object[0]));
            this.n.add(this.E);
            this.G = new avs(5, this.l / 2 - 100, 4 + this.v, 98, 20, bnq.a((String)"book.finalizeButton", (Object[])new Object[0]));
            this.n.add(this.G);
            this.H = new avs(4, this.l / 2 + 2, 4 + this.v, 98, 20, bnq.a((String)"gui.cancel", (Object[])new Object[0]));
            this.n.add(this.H);
        } else {
            this.E = new avs(0, this.l / 2 - 100, 4 + this.v, 200, 20, bnq.a((String)"gui.done", (Object[])new Object[0]));
            this.n.add(this.E);
        }
        int n2 = (this.l - this.u) / 2;
        int n3 = 2;
        this.C = new a(1, n2 + 120, n3 + 154, true);
        this.n.add(this.C);
        this.D = new a(2, n2 + 38, n3 + 154, false);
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
        if (this.i && this.r && this.y != null) {
            Object object;
            while (this.y.c() > 1 && ((String)(object = this.y.f(this.y.c() - 1))).length() == 0) {
                this.y.a(this.y.c() - 1);
            }
            if (this.h.n()) {
                object = this.h.o();
                ((dn)((Object)object)).a("pages", (eb)this.y);
            } else {
                this.h.a("pages", (eb)this.y);
            }
            object = "MC|BEdit";
            if (bl2) {
                object = "MC|BSign";
                this.h.a("author", (eb)new ea(this.g.e_()));
                this.h.a("title", (eb)new ea(this.z.trim()));
                for (int i2 = 0; i2 < this.y.c(); ++i2) {
                    String string = this.y.f(i2);
                    fa fa2 = new fa(string);
                    string = eu.a.a((eu)((Object)fa2));
                    this.y.a(i2, (eb)new ea(string));
                }
                this.h.a(zy.bN);
            }
            em em2 = new em(Unpooled.buffer());
            em2.a(this.h);
            this.j.u().a((ff)new im((String)object, em2));
        }
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l) {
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
    }

    private void g() {
        if (this.y != null && this.y.c() < 50) {
            this.y.a((eb)new ea(""));
            ++this.w;
            this.r = true;
        }
    }

    @Override
    protected void a(char c2, int n2) {
        super.a(c2, n2);
        if (this.i) {
            if (this.s) {
                this.c(c2, n2);
            } else {
                this.b(c2, n2);
            }
        }
    }

    private void b(char c2, int n2) {
        if (axu.e(n2)) {
            this.b(axu.o());
        } else {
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
            if (f.a((char)c2)) {
                this.b(Character.toString(c2));
            }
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
        if (this.z.length() < 16 && f.a((char)c2)) {
            this.z = this.z + Character.toString(c2);
            this.f();
            this.r = true;
        }
    }

    private String h() {
        return this.y != null && this.x >= 0 && this.x < this.y.c() ? this.y.f(this.x) : "";
    }

    private void a(String string) {
        if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
            this.y.a(this.x, (eb)new ea(string));
            this.r = true;
        }
    }

    private void b(String string) {
        String string2 = this.h();
        String string3 = string2 + string;
        int n2 = this.q.b(string3 + "" + (Object)((Object)WY.BLACK) + "_", 118);
        if (n2 <= 128 && string3.length() < 256) {
            this.a(string3);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.MISC_INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(f);
        int n4 = (this.l - this.u) / 2;
        int n5 = 2;
        this.b(n4, n5, 0, 0, this.u, this.v);
        if (this.s) {
            String string = this.z;
            if (this.i) {
                string = this.t / 6 % 2 == 0 ? string + "" + (Object)((Object)WY.BLACK) + "_" : string + "" + (Object)((Object)WY.GRAY) + "_";
            }
            String string2 = bnq.a((String)"book.editTitle", (Object[])new Object[0]);
            int n6 = this.q.a(string2);
            this.q.a(string2, n4 + 36 + (116 - n6) / 2, n5 + 16 + 16, 0);
            int n7 = this.q.a(string);
            this.q.a(string, n4 + 36 + (116 - n7) / 2, n5 + 48, 0);
            String string3 = bnq.a((String)"book.byAuthor", (Object[])new Object[]{this.g.e_()});
            int n8 = this.q.a(string3);
            this.q.a((Object)((Object)WY.DARK_GRAY) + string3, n4 + 36 + (116 - n8) / 2, n5 + 48 + 10, 0);
            String string4 = bnq.a((String)"book.finalizeWarning", (Object[])new Object[0]);
            this.q.a(string4, n4 + 36, n5 + 80, 116, 0);
        } else {
            Object object;
            String string = bnq.a((String)"book.pageIndicator", (Object[])new Object[]{this.x + 1, this.w});
            String string5 = "";
            if (this.y != null && this.x >= 0 && this.x < this.y.c()) {
                string5 = this.y.f(this.x);
            }
            if (this.i) {
                string5 = this.q.b() ? string5 + "_" : (this.t / 6 % 2 == 0 ? string5 + "" + (Object)((Object)WY.BLACK) + "_" : string5 + "" + (Object)((Object)WY.GRAY) + "_");
            } else if (this.B != this.x) {
                Object object2;
                if (abd.b((dn)this.h.o())) {
                    try {
                        aQu aQu2;
                        object2 = eu.a.a(string5);
                        afn afn2 = db.getInstance().getWrapper().getActiveModProfile().getNickHider();
                        if (afn2.isEnabled() && (object = afn2.x(aQu2 = new aQu((eu)object2))) != null) {
                            String string6 = ((Pair)object).getA();
                            eu eu2 = (eu)((Pair)object).getB().ajt();
                            fa fa2 = (fa)((Object)eu2);
                            fa2.b = fa2.b.replace(string6, "HIDDEN");
                            fa2.b().a(null);
                        }
                        this.A = object2 != null ? avu.a(object2, 116, this.q, true, true) : null;
                    }
                    catch (JsonParseException jsonParseException) {
                        this.A = null;
                    }
                } else {
                    object2 = new fa(WY.DARK_RED.toString() + "* Invalid book tag *");
                    this.A = Lists.newArrayList((Iterable)object2);
                }
                this.B = this.x;
            }
            int n9 = this.q.a(string);
            this.q.a(string, n4 - n9 + this.u - 44, n5 + 16, 0);
            if (this.A == null) {
                this.q.a(string5, n4 + 36, n5 + 16 + 16, 116, 0);
            } else {
                int n10 = Math.min(128 / this.q.a, this.A.size());
                for (int i2 = 0; i2 < n10; ++i2) {
                    object = this.A.get(i2);
                    this.q.a(object.c(), n4 + 36, n5 + 16 + 16 + i2 * this.q.a, 0);
                }
                eu eu3 = this.b(n2, n3);
                if (eu3 != null) {
                    this.a(eu3, n2, n3);
                }
            }
        }
        super.a(n2, n3, f2);
        aaW.eG(bl2);
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        eu eu2;
        if (n4 == 0 && this.a(eu2 = this.b(n2, n3))) {
            return;
        }
        super.a(n2, n3, n4);
    }

    @Override
    protected boolean a(eu eu2) {
        et et2;
        et et3 = et2 = eu2 == null ? null : eu2.b().h();
        if (et2 == null) {
            return false;
        }
        if (et2.a() == et.a.f) {
            String string = et2.b();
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
        boolean bl2 = super.a(eu2);
        if (bl2 && et2.a() == et.a.c) {
            this.j.a((axu)null);
        }
        return bl2;
    }

    public eu b(int n2, int n3) {
        if (this.A == null) {
            return null;
        }
        int n4 = n2 - (this.l - this.u) / 2 - 36;
        int n5 = n3 - 2 - 16 - 16;
        if (n4 >= 0 && n5 >= 0) {
            int n6 = Math.min(128 / this.q.a, this.A.size());
            if (n4 <= 116 && n5 < this.j.k.a * n6 + n6) {
                int n7 = n5 / this.j.k.a;
                if (n7 >= 0 && n7 < this.A.size()) {
                    eu eu2 = this.A.get(n7);
                    int n8 = 0;
                    for (eu eu3 : eu2) {
                        if (!(eu3 instanceof fa) || (n8 += this.j.k.a(((fa)((Object)eu3)).g())) <= n4) continue;
                        return eu3;
                    }
                }
                return null;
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
            if (this.m) {
                boolean bl2 = n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                ave2.P().a(f);
                int n4 = 0;
                int n5 = 192;
                if (bl2) {
                    n4 += 23;
                }
                if (!this.o) {
                    n5 += 13;
                }
                this.b(this.h, this.i, n4, n5, 23, 13);
            }
        }
    }
}

