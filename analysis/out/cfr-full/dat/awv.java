/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  auh$a
 *  cj
 *  com.google.common.collect.Lists
 *  ff
 *  id
 *  ns
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.aBZ;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.iE;
import net.badlion.a.nc;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.I;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class awv
extends axu {
    private static final Logger f = LogManager.getLogger();
    private String g = "";
    private int h = -1;
    private boolean i;
    private boolean r;
    private int s;
    private List<String> t = Lists.newArrayList();
    public avw a;
    private String u = "";

    public awv() {
    }

    public awv(String string) {
        this.u = string;
    }

    @Override
    public void b() {
        Keyboard.enableRepeatEvents((boolean)true);
        this.h = this.j.q.d().c().size();
        this.a = new avw(0, this.q, 4, this.m - 12, this.l - 37, 12);
        this.a.f(db.getInstance().getActiveModProfile().getChat().bdI());
        this.a.a(false);
        this.a.b(true);
        this.a.a(this.u);
        this.a.d(false);
    }

    @Override
    public void m() {
        Keyboard.enableRepeatEvents((boolean)false);
        this.j.q.d().d();
    }

    @Override
    public void e() {
        this.a.a();
    }

    @Override
    protected void a(char c2, int n2) {
        this.r = false;
        if (n2 == 15) {
            this.a();
        } else {
            this.i = false;
        }
        if (n2 == 1) {
            this.j.a((axu)null);
            yQ.bc(false);
        } else if (n2 != 28 && n2 != 156) {
            if (n2 == 200) {
                this.b(-1);
            } else if (n2 == 208) {
                this.b(1);
            } else if (n2 == 201) {
                this.j.q.d().b(this.j.q.d().i() - 1);
            } else if (n2 == 209) {
                this.j.q.d().b(-this.j.q.d().i() + 1);
            } else {
                this.a.a(c2, n2);
            }
        } else {
            String string = this.a.b().trim();
            if (string.length() > 0) {
                this.f(string);
            }
            this.j.a((axu)null);
            yQ.bc(false);
        }
    }

    @Override
    public void k() {
        super.k();
        int n2 = Mouse.getEventDWheel();
        if (n2 != 0) {
            if (n2 > 1) {
                n2 = 1;
            }
            if (n2 < -1) {
                n2 = -1;
            }
            if (!awv.r()) {
                n2 *= 7;
            }
            this.j.q.d().b(n2);
        }
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        if (n4 == 0) {
            eu eu2 = this.j.q.d().a(Mouse.getX(), Mouse.getY());
            if (this.a(eu2)) {
                return;
            }
            if (n2 > this.l - 29 && n2 < this.l - 17 && n3 > this.m - 14 && n3 < this.m - 2) {
                db.minecraft.k(db.jd.abP().acM());
                db.jF.b(aBZ.BLC);
                db.getInstance().fI().k(iE.class);
            }
            if (n2 > this.l - 14 && n2 < this.l - 2 && n3 > this.m - 14 && n3 < this.m - 2) {
                db.minecraft.k(db.jd.abP().acM());
                yM yM2 = db.getInstance().fI().k(nc.rb());
                if (yM2 != null) {
                    ((nc)yM2).d(db.getInstance().getWrapper().getActiveModProfile().getChat());
                }
            }
        }
        this.a.a(n2, n3, n4);
        super.a(n2, n3, n4);
    }

    @Override
    protected void a(String string, boolean bl2) {
        if (bl2) {
            this.a.a(string);
        } else {
            this.a.b(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a() {
        if (this.i) {
            this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
            if (this.s >= this.t.size()) {
                this.s = 0;
            }
        } else {
            int n2 = this.a.a(-1, this.a.i(), false);
            this.t.clear();
            this.s = 0;
            String string = this.a.b().substring(n2).toLowerCase();
            String string2 = this.a.b().substring(0, this.a.i());
            this.a(string2, string);
            if (this.t.isEmpty()) {
                return;
            }
            this.i = true;
            this.a.b(n2 - this.a.i());
        }
        if (this.t.size() > 1) {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string2 : this.t) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(string2);
            }
            try {
                I.cam = true;
                this.j.q.d().a((eu)((Object)new fa(stringBuilder.toString())), 1);
            }
            finally {
                I.cam = false;
            }
        }
        this.a.b(this.t.get(this.s++));
    }

    private void a(String string, String string2) {
        if (string.length() >= 1) {
            List<String> list = db.minecraft.Vl().dT(string);
            if (!list.isEmpty()) {
                this.r = true;
                this.a(list.toArray(new String[0]));
                return;
            }
            cj cj2 = null;
            if (this.j.s != null && this.j.s.a == auh.a.b) {
                cj2 = this.j.s.a();
            }
            this.j.h.a.a((ff)new id(string, cj2));
            this.r = true;
        }
    }

    public void b(int n2) {
        int n3 = this.h + n2;
        int n4 = this.j.q.d().c().size();
        if ((n3 = ns.a((int)n3, (int)0, (int)n4)) != this.h) {
            if (n3 == n4) {
                this.h = n4;
                this.a.a(this.g);
            } else {
                if (this.h == n4) {
                    this.g = this.a.b();
                }
                this.a.a(this.j.q.d().c().get(n3));
                this.h = n3;
            }
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2;
        awv.a(2, this.m - 14, this.l - 32, this.m - 2, Integer.MIN_VALUE);
        this.a.g();
        eu eu2 = this.j.q.d().a(Mouse.getX(), Mouse.getY());
        if (eu2 != null && eu2.b().i() != null) {
            this.a(eu2, n2, n3);
        }
        awv.a(this.l - 29, this.m - 14, this.l - 17, this.m - 2, Integer.MIN_VALUE);
        db.jl.c(gP.ys);
        boolean bl3 = bl2 = n2 > this.l - 29 && n2 < this.l - 17 && n3 > this.m - 14 && n3 < this.m - 2;
        if (bl2) {
            db.iW.color(0.17f, 0.68f, 0.86f, 1.0f);
        } else {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        awv.a(this.l - 27, this.m - 12, 0.0f, 0.0f, 8, 8, 8.0f, 8.0f);
        if (db.jF.MK()) {
            gI.b((float)(this.l - 27 + 8), (float)(this.m - 16), 4.0f, 4.0f, 2.0f, new aCN(-65536));
        }
        awv.a(this.l - 14, this.m - 14, this.l - 2, this.m - 2, Integer.MIN_VALUE);
        db.jl.c(gP.vv);
        boolean bl4 = bl2 = n2 > this.l - 14 && n2 < this.l - 2 && n3 > this.m - 14 && n3 < this.m - 2;
        if (bl2) {
            db.iW.color(0.17f, 0.68f, 0.86f, 1.0f);
        } else {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        awv.a(this.l - 12, this.m - 12, 0.0f, 0.0f, 8, 8, 8.0f, 8.0f);
        super.a(n2, n3, f2);
    }

    public void a(String[] stringArray) {
        stringArray = net.badlion.clientcommon.hooks.m.a(stringArray, this.a.b());
        if (this.r) {
            this.i = false;
            this.t.clear();
            for (String string : stringArray) {
                if (string.length() <= 0) continue;
                this.t.add(string);
            }
            String string = this.a.b().substring(this.a.a(-1, this.a.i(), false));
            String string2 = StringUtils.getCommonPrefix((String[])stringArray);
            if (string2.length() > 0 && !string.equalsIgnoreCase(string2)) {
                this.a.b(this.a.a(-1, this.a.i(), false) - this.a.i());
                this.a.b(string2);
            } else if (this.t.size() > 0) {
                this.i = true;
                this.a();
                this.s = 0;
            }
        }
    }

    @Override
    public boolean d() {
        return false;
    }
}

