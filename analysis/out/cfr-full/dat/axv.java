/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  adp
 *  adp$a
 *  ato
 *  atp
 *  atq
 *  atr
 *  ats
 *  awx
 *  awy
 *  axb
 *  axj
 *  axt
 *  bnq
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.db;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axv
extends axu
implements awx {
    private static final Logger g = LogManager.getLogger();
    private final DateFormat h = new SimpleDateFormat();
    protected axu a;
    protected String f = "Select world";
    private boolean i;
    private int r;
    private List<ats> s;
    private a t;
    private String u;
    private String v;
    private String[] w = new String[4];
    private boolean x;
    private avs y;
    private avs z;
    private avs A;
    private avs B;

    public axv(axu axu2) {
        this.a = axu2;
    }

    @Override
    public void b() {
        this.f = bnq.a((String)"selectWorld.title", (Object[])new Object[0]);
        try {
            this.f();
        }
        catch (atq atq2) {
            g.error("Couldn't load level list", (Throwable)atq2);
            this.j.a((axu)new axj("Unable to load worlds", atq2.getMessage()));
            return;
        }
        this.u = bnq.a((String)"selectWorld.world", (Object[])new Object[0]);
        this.v = bnq.a((String)"selectWorld.conversion", (Object[])new Object[0]);
        this.w[adp.a.b.a()] = bnq.a((String)"gameMode.survival", (Object[])new Object[0]);
        this.w[adp.a.c.a()] = bnq.a((String)"gameMode.creative", (Object[])new Object[0]);
        this.w[adp.a.d.a()] = bnq.a((String)"gameMode.adventure", (Object[])new Object[0]);
        this.w[adp.a.e.a()] = bnq.a((String)"gameMode.spectator", (Object[])new Object[0]);
        this.t = new a(this.j);
        this.t.d(4, 5);
        this.a();
    }

    @Override
    public void l() {
        super.l();
    }

    @Override
    public void k() {
        super.k();
        this.t.p();
    }

    private void f() {
        atr atr2 = this.j.f();
        this.s = atr2.b();
        Collections.sort(this.s);
        this.r = -1;
    }

    protected String b(int n2) {
        return this.s.get(n2).a();
    }

    protected String h(int n2) {
        String string = this.s.get(n2).b();
        if (StringUtils.isEmpty((CharSequence)string)) {
            string = bnq.a((String)"selectWorld.world", (Object[])new Object[0]) + " " + (n2 + 1);
        }
        return string;
    }

    public void a() {
        this.z = new avs(1, this.l / 2 - 154, this.m - 52, 150, 20, bnq.a((String)"selectWorld.select", (Object[])new Object[0]));
        this.n.add(this.z);
        this.n.add(new avs(3, this.l / 2 + 4, this.m - 52, 150, 20, bnq.a((String)"selectWorld.create", (Object[])new Object[0])));
        this.A = new avs(6, this.l / 2 - 154, this.m - 28, 72, 20, bnq.a((String)"selectWorld.rename", (Object[])new Object[0]));
        this.n.add(this.A);
        this.y = new avs(2, this.l / 2 - 76, this.m - 28, 72, 20, bnq.a((String)"selectWorld.delete", (Object[])new Object[0]));
        this.n.add(this.y);
        this.B = new avs(7, this.l / 2 + 4, this.m - 28, 72, 20, bnq.a((String)"selectWorld.recreate", (Object[])new Object[0]));
        this.n.add(this.B);
        this.n.add(new avs(0, this.l / 2 + 82, this.m - 28, 72, 20, bnq.a((String)"gui.cancel", (Object[])new Object[0])));
        this.z.l = false;
        this.y.l = false;
        this.A.l = false;
        this.B.l = false;
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l) {
            if (avs2.k == 2) {
                String string = this.h(this.r);
                if (string != null) {
                    this.x = true;
                    awy awy2 = axv.a(this, string, this.r);
                    this.j.a((axu)awy2);
                }
            } else if (avs2.k == 1) {
                this.i(this.r);
            } else if (avs2.k == 3) {
                db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Create New World").Qr());
                this.j.a((axu)new axb((axu)this));
            } else if (avs2.k == 6) {
                this.j.a((axu)new axt((axu)this, this.b(this.r)));
            } else if (avs2.k == 0) {
                this.j.a(this.a);
            } else if (avs2.k == 7) {
                axb axb2 = new axb((axu)this);
                atp atp2 = this.j.f().a(this.b(this.r), false);
                ato ato2 = atp2.d();
                atp2.a();
                axb2.a(ato2);
                this.j.a((axu)axb2);
            } else {
                this.t.a(avs2);
            }
        }
    }

    public void i(int n2) {
        this.j.a((axu)null);
        if (!this.i) {
            String string;
            this.i = true;
            String string2 = this.b(n2);
            if (string2 == null) {
                string2 = "World" + n2;
            }
            if ((string = this.h(n2)) == null) {
                string = "World" + n2;
            }
            if (this.j.f().f(string2)) {
                this.j.a(string2, string, (adp)null);
            }
        }
    }

    @Override
    public void a(boolean bl2, int n2) {
        if (this.x) {
            this.x = false;
            if (bl2) {
                atr atr2 = this.j.f();
                atr2.d();
                atr2.e(this.b(n2));
                try {
                    this.f();
                }
                catch (atq atq2) {
                    g.error("Couldn't load level list", (Throwable)atq2);
                }
            }
            this.j.a(this);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        this.t.a(n2, n3, f2);
        this.a(this.q, this.f, this.l / 2, 20, 0xFFFFFF);
        super.a(n2, n3, f2);
    }

    public static awy a(awx awx2, String string, int n2) {
        String string2 = bnq.a((String)"selectWorld.deleteQuestion", (Object[])new Object[0]);
        String string3 = "'" + string + "' " + bnq.a((String)"selectWorld.deleteWarning", (Object[])new Object[0]);
        String string4 = bnq.a((String)"selectWorld.deleteButton", (Object[])new Object[0]);
        String string5 = bnq.a((String)"gui.cancel", (Object[])new Object[0]);
        awy awy2 = new awy(awx2, string2, string3, string4, string5, n2);
        return awy2;
    }

    class a
    extends awi {
        public a(ave ave2) {
            super(ave2, axv.this.l, axv.this.m, 32, axv.this.m - 64, 36);
        }

        @Override
        protected int b() {
            return axv.this.s.size();
        }

        @Override
        protected void a(int n2, boolean bl2, int n3, int n4) {
            boolean bl3;
            axv.this.r = n2;
            ((axv)axv.this).z.l = bl3 = axv.this.r >= 0 && axv.this.r < this.b();
            ((axv)axv.this).y.l = bl3;
            ((axv)axv.this).A.l = bl3;
            ((axv)axv.this).B.l = bl3;
            if (bl2 && bl3) {
                axv.this.i(n2);
            }
        }

        @Override
        protected boolean a(int n2) {
            return n2 == axv.this.r;
        }

        @Override
        protected int k() {
            return axv.this.s.size() * 36;
        }

        @Override
        protected void a() {
            axv.this.c();
        }

        @Override
        protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
            ats ats2 = (ats)axv.this.s.get(n2);
            String string = ats2.b();
            if (StringUtils.isEmpty((CharSequence)string)) {
                string = axv.this.u + " " + (n2 + 1);
            }
            String string2 = ats2.a();
            string2 = string2 + " (" + axv.this.h.format(new Date(ats2.e()));
            string2 = string2 + ")";
            String string3 = "";
            if (ats2.d()) {
                string3 = axv.this.v + " " + string3;
            } else {
                string3 = axv.this.w[ats2.f().a()];
                if (ats2.g()) {
                    string3 = a.e + bnq.a((String)"gameMode.hardcore", (Object[])new Object[0]) + a.v;
                }
                if (ats2.h()) {
                    string3 = string3 + ", " + bnq.a((String)"selectWorld.cheats", (Object[])new Object[0]);
                }
            }
            axv.this.c(axv.this.q, string, n3 + 2, n4 + 1, 0xFFFFFF);
            axv.this.c(axv.this.q, string2, n3 + 2, n4 + 12, 0x808080);
            axv.this.c(axv.this.q, string3, n3 + 2, n4 + 12 + 10, 0x808080);
        }
    }
}

