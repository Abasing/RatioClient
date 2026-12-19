/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  avc
 *  com.google.common.collect.Sets
 *  jy
 *  ns
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  wm
 *  xy
 */
import com.google.common.collect.Sets;
import java.util.Set;
import net.badlion.a.Ni;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.aCN;
import net.badlion.a.aOE;
import net.badlion.a.aPH;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.aqI;
import net.badlion.a.arp;
import net.badlion.a.asE;
import net.badlion.a.aso;
import net.badlion.a.asv;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fb;
import net.badlion.a.fd;
import net.badlion.a.fe;
import net.badlion.a.ff;
import net.badlion.a.fn;
import net.badlion.a.gI;
import net.badlion.a.nW;
import net.badlion.a.nX;
import net.badlion.a.nz;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.ck;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public abstract class ayl
extends axu {
    protected static final jy a = new jy("textures/gui/container/inventory.png");
    protected int f = 176;
    protected int g = 166;
    public xi h;
    public int i;
    public int r;
    public yg u;
    private yg v;
    private boolean w;
    private zx x;
    private int y;
    private int z;
    private yg A;
    private long B;
    private zx C;
    private yg D;
    private long E;
    protected final Set<yg> s = Sets.newHashSet();
    protected boolean t;
    private int F;
    private int G;
    private boolean H;
    private int I;
    private long J;
    private yg K;
    private int L;
    private boolean M;
    private zx N;
    private float oldMouseX;
    private float oldMouseY;
    private avw searchBox;

    public ayl(xi xi2) {
        this.h = xi2;
        this.H = true;
    }

    @Override
    public void b() {
        super.b();
        this.j.h.bk = this.h;
        this.i = (this.l - this.f) / 2;
        this.r = (this.m - this.g) / 2;
        fd fd2 = new fd();
        Wrapper.getInstance().getActiveModProfile().passEvent(fd2);
        this.searchBox = new avw(42069, this.q, this.l / 2 - 60, this.m - 20, 120, 12);
        this.searchBox.a(asv.baP());
        this.searchBox.e(asv.baR());
    }

    @Override
    public void a(int n2, int n3, float f2) {
        int n4;
        int n5;
        Object object;
        Object object2;
        if (db.getInstance().fI().p(nX.class) && asw.isOnSkyblock()) {
            return;
        }
        aaW.c c2 = null;
        boolean bl2 = false;
        if (this instanceof ayn || this instanceof ayp || this instanceof ayz || this instanceof ayv || this instanceof aza) {
            c2 = aaW.c.MISC_INVENTORY;
        } else if (this instanceof ays) {
            c2 = aaW.c.CRAFTING_TABLE;
        }
        if (c2 != null && (bl2 = aaW.a(c2))) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        this.c();
        int n6 = this.i;
        int n7 = this.r;
        this.a(f2, n2, n3);
        bfl.C();
        avc.a();
        bfl.f();
        bfl.i();
        super.a(n2, n3, f2);
        aF.glPushMatrix();
        aF.glTranslatef(n6, n7, 0.0f);
        avc.c();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.B();
        this.u = null;
        int n8 = 240;
        int n9 = 240;
        ais.bhk.fn(-1);
        if (!ais.bhk.aEZ()) {
            ais.bhk.a((Vk)null);
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl3 = ais2.partyFinderInfo.booleanValue();
        boolean bl4 = ais2.partyShowPlayers.booleanValue();
        bqs.a(bqs.r, (float)n8 / 1.0f, (float)n9 / 1.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i2 = 0; i2 < this.h.c.size(); ++i2) {
            object2 = this.h.c.get(i2);
            asE.b(((yg)object2).f, ((yg)object2).g, ((yg)object2).d() != null ? ((yg)object2).d().getBadlionItemStack() : null);
            aso.a(((yg)object2).f, ((yg)object2).g, ((yg)object2).d() != null ? ((yg)object2).getBadlionSlot() : null);
            ais.bhk.b(i2, ais2);
            net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a(((yg)object2).f, ((yg)object2).g, ((yg)object2).d() != null ? ((yg)object2).d().getBadlionItemStack() : null);
            ais.bii.a(i2, ((yg)object2).f, ((yg)object2).g, ((yg)object2).d() != null ? ((yg)object2).d().getBadlionItemStack() : null);
            asv.a(this.searchBox.b(), ((yg)object2).d() != null ? ((yg)object2).d().getBadlionItemStack() : null, ((yg)object2).f, ((yg)object2).g);
            aqI.a a2 = ais.bhP.gE(i2);
            if (a2 != null) {
                if (bl3) {
                    if (a2.aXg()) {
                        gI.a((float)((yg)object2).f, (float)((yg)object2).g, 16.0f, 16.0f, new aCN(0x6000FF00));
                    } else {
                        gI.a((float)((yg)object2).f, (float)((yg)object2).g, 16.0f, 16.0f, new aCN(0x60FF0000));
                    }
                }
                if (bl4 && ((yg)object2).e()) {
                    ((yg)object2).d().b = a2.aXh();
                    aPH.cVK = true;
                }
            }
            if (((yg)object2).d() == null || !ais2.aCM().gL(((yg)object2).a) || !((yg)object2).d().getBadlionItemStack().aaY()) {
                this.a((yg)object2);
            }
            aPH.cVK = false;
            ais.bhp.b(((yg)object2).d.f_().c(), ((yg)object2).a, ((yg)object2).f, ((yg)object2).g, ((yg)object2).e());
            xi xi2 = this.j.h.bk;
            object = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (((ais)object).aCD() && asw.isOnSkyblock()) {
                n5 = ((yg)object2).e + xi2.getBadlionContainer().ZU();
                if (((ais)object).aDA().contains(n5) && (n5 >= 9 || xi2 instanceof xy && n5 >= 5)) {
                    bfl.f();
                    bfl.i();
                    bfl.c(1.0f, 1.0f, 1.0f, 0.5f);
                    bfl.l();
                    db.minecraft.UM().q(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r.blm);
                    db.iY.c(((yg)object2).f, ((yg)object2).g, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
                    bfl.e();
                    bfl.j();
                }
            }
            if (this.a((yg)object2, n2, n3) && ((yg)object2).b()) {
                boolean bl5;
                this.u = object2;
                bfl.f();
                bfl.i();
                n5 = ((yg)object2).f;
                n4 = ((yg)object2).g;
                bfl.a(true, true, true, false);
                int n10 = this.u.e + xi2.getBadlionContainer().ZU();
                ais.bhk.fn(n10);
                ais.bhk.a(((yg)object2).getBadlionSlot());
                boolean bl6 = ((ais)object).aCD() && ((ais)object).aDA().contains(n10);
                boolean bl7 = bl5 = ais.bhk.aEZ() && ((ais)object).aCF();
                if (this.u != null && (bl6 || bl5) && asw.isOnSkyblock() && (n10 >= 9 || xi2 instanceof xy && n10 >= 5)) {
                    int n11 = 0x7FFF5555;
                    if (!bl6) {
                        boolean bl8;
                        boolean bl9 = ais.bhk.aFa() != -1;
                        boolean bl10 = bl8 = ais.bhk.a(n10, (ais)object) != null;
                        n11 = bl9 && !bl8 && this.u.e() && ais.bhk.aFa() != n10 ? 884861781 : (bl8 ? 0x7FFF5555 : -2130706433);
                    }
                    this.a(n5, n4, n5 + 16, n4 + 16, n11, n11);
                } else {
                    this.a(n5, n4, n5 + 16, n4 + 16, -2130706433, -2130706433);
                }
                db.jK.bA(this.u.e);
                bfl.a(true, true, true, true);
                bfl.e();
                bfl.j();
                fn fn2 = new fn(((yg)object2).e, n2, n3, ((yg)object2).d() == null ? aOE.cUp : ((yg)object2).d().getBadlionItemStack());
                Wrapper.getInstance().getActiveModProfile().passEvent(fn2);
            }
            this.oldMouseX = n2;
            this.oldMouseY = n3;
        }
        avc.a();
        this.b(n2, n3);
        avc.c();
        wm wm2 = this.j.h.bi;
        Object object3 = object2 = this.x == null ? wm2.p() : this.x;
        if (object2 != null) {
            int n12 = 8;
            int n13 = this.x == null ? 8 : 16;
            object = null;
            if (this.x != null && this.w) {
                object2 = ((zx)object2).k();
                ((zx)object2).b = ns.f((float)((float)((zx)object2).b / 2.0f));
            } else if (this.t && this.s.size() > 1) {
                object2 = ((zx)object2).k();
                ((zx)object2).b = this.I;
                if (((zx)object2).b == 0) {
                    object = "" + a.o + "0";
                }
            }
            this.a((zx)object2, n2 - n6 - n12, n3 - n7 - n13, (String)object);
        }
        if (this.C != null) {
            float f3 = (float)(ave.J() - this.B) / 100.0f;
            if (f3 >= 1.0f) {
                f3 = 1.0f;
                this.C = null;
            }
            int n14 = this.A.f - this.y;
            int n15 = this.A.g - this.z;
            n5 = this.y + (int)((float)n14 * f3);
            n4 = this.z + (int)((float)n15 * f3);
            this.a(this.C, n5, n4, null);
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new ff());
        aF.glPopMatrix();
        Wrapper.getInstance().getActiveModProfile().passEvent(new fe());
        boolean bl11 = aaW.aUy != null && aaW.e(aaW.aUy);
        aaW.c c3 = aaW.aUy;
        if (bl11) {
            aaW.eG(true);
        }
        avc.a();
        db.jo.a(Ni.b.CONTAINER);
        db.jn.b(bk.b.CONTAINER);
        if (bl11) {
            aaW.a(c3);
        }
        this.searchBox.g();
        db.iW.adZ();
        if (wm2.p() == null && this.u != null && this.u.e()) {
            zx zx2 = this.u.d();
            this.a(zx2, n2, n3);
        }
        bfl.e();
        bfl.j();
        avc.b();
        ais.bhc.aEl();
        aaW.eG(bl2);
    }

    private void a(zx zx2, int n2, int n3, String string) {
        bfl.b(0.0f, 0.0f, 32.0f);
        this.e = 200.0f;
        this.k.a = 200.0f;
        this.k.b(zx2, n2, n3);
        this.k.a(this.q, zx2, n2, n3 - (this.x == null ? 0 : 8), string);
        this.e = 0.0f;
        this.k.a = 0.0f;
    }

    protected void b(int n2, int n3) {
    }

    protected abstract void a(float var1, int var2, int var3);

    private void a(yg yg2) {
        String string;
        int n2 = yg2.f;
        int n3 = yg2.g;
        zx zx2 = yg2.d();
        boolean bl2 = false;
        boolean bl3 = yg2 == this.v && this.x != null && !this.w;
        zx zx3 = this.j.h.bi.p();
        String string2 = null;
        if (yg2 == this.v && this.x != null && this.w && zx2 != null) {
            zx2 = zx2.k();
            zx2.b /= 2;
        } else if (this.t && this.s.contains(yg2) && zx3 != null) {
            if (this.s.size() == 1) {
                return;
            }
            if (xi.a(yg2, zx3, true) && this.h.b(yg2)) {
                zx2 = zx3.k();
                bl2 = true;
                xi.a(this.s, this.F, zx2, yg2.d() == null ? 0 : yg2.d().b);
                if (zx2.b > zx2.c()) {
                    string2 = a.o + "" + zx2.c();
                    zx2.b = zx2.c();
                }
                if (zx2.b > yg2.b(zx2)) {
                    string2 = a.o + "" + yg2.b(zx2);
                    zx2.b = yg2.b(zx2);
                }
            } else {
                this.s.remove(yg2);
                this.a();
            }
        }
        this.e = 100.0f;
        this.k.a = 100.0f;
        if (zx2 == null && (string = yg2.c()) != null) {
            bmi bmi2 = this.j.T().a(string);
            bfl.f();
            this.j.P().a(bmh.g);
            this.a(n2, n3, bmi2, 16, 16);
            bfl.e();
            bl3 = true;
        }
        if (!bl3) {
            if (bl2) {
                ayl.a(n2, n3, n2 + 16, n3 + 16, -2130706433);
            }
            bfl.j();
            this.k.b(zx2, n2, n3);
            ais.bhj.a(yg2.d.f_().c(), n2, n3, yg2.e, zx2 == null ? null : zx2.getBadlionItemStack());
            this.k.a(this.q, zx2, n2, n3, string2);
        }
        this.k.a = 0.0f;
        this.e = 0.0f;
    }

    private void a() {
        zx zx2 = this.j.h.bi.p();
        if (zx2 != null && this.t) {
            this.I = zx2.b;
            for (yg yg2 : this.s) {
                zx zx3 = zx2.k();
                int n2 = yg2.d() == null ? 0 : yg2.d().b;
                xi.a(this.s, this.F, zx3, n2);
                if (zx3.b > zx3.c()) {
                    zx3.b = zx3.c();
                }
                if (zx3.b > yg2.b(zx3)) {
                    zx3.b = yg2.b(zx3);
                }
                this.I -= zx3.b - n2;
            }
        }
    }

    public yg c(int n2, int n3) {
        for (int i2 = 0; i2 < this.h.c.size(); ++i2) {
            yg yg2 = this.h.c.get(i2);
            if (!this.a(yg2, n2, n3)) continue;
            return yg2;
        }
        return null;
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        if (db.getInstance().fI().p(nX.class) && asw.isOnSkyblock()) {
            return;
        }
        boolean bl2 = n4 == this.j.t.aj.i() + 100;
        yg yg2 = this.c(n2, n3);
        long l2 = ave.J();
        this.M = this.K == yg2 && l2 - this.J < 250L && this.L == n4;
        this.H = false;
        if (n4 == 0 || n4 == 1 || bl2) {
            int n5 = this.i;
            int n6 = this.r;
            boolean bl3 = n2 < n5 || n3 < n6 || n2 >= n5 + this.f || n3 >= n6 + this.g;
            int n7 = -1;
            if (yg2 != null) {
                n7 = yg2.e;
            }
            if (bl3) {
                n7 = -999;
            }
            if (this.j.t.A && bl3 && this.j.h.bi.p() == null) {
                this.j.a((axu)null);
                return;
            }
            if (n7 != -1) {
                if (this.j.t.A) {
                    if (yg2 != null && yg2.e()) {
                        this.v = yg2;
                        this.x = null;
                        this.w = n4 == 1;
                    } else {
                        this.v = null;
                    }
                } else if (!this.t) {
                    if (this.j.h.bi.p() == null) {
                        if (n4 == this.j.t.aj.i() + 100) {
                            this.a(yg2, n7, n4, 3);
                        } else {
                            boolean bl4 = n7 != -999 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
                            int n8 = 0;
                            if (bl4) {
                                this.N = yg2 != null && yg2.e() ? yg2.d() : null;
                                n8 = 1;
                            } else if (n7 == -999) {
                                n8 = 4;
                            }
                            if (n8 == 0 && n4 == 0 && arp.c(yg2.getBadlionSlot())) {
                                this.a(yg2, n7, n4, 3);
                            } else {
                                this.a(yg2, n7, n4, n8);
                            }
                        }
                        this.H = true;
                    } else {
                        this.t = true;
                        this.G = n4;
                        this.s.clear();
                        if (n4 == 0) {
                            this.F = 0;
                        } else if (n4 == 1) {
                            this.F = 1;
                        } else if (n4 == this.j.t.aj.i() + 100) {
                            this.F = 2;
                        }
                    }
                }
            }
        }
        this.K = yg2;
        this.J = l2;
        this.L = n4;
        this.b(n4 - 100);
        this.searchBox.a(n2, n3, n4);
        if (this.searchBox.r()) {
            Keyboard.enableRepeatEvents((boolean)this.searchBox.m());
        }
    }

    @Override
    protected void a(int n2, int n3, int n4, long l2) {
        yg yg2 = this.c(n2, n3);
        zx zx2 = this.j.h.bi.p();
        if (this.v != null && this.j.t.A) {
            if (n4 == 0 || n4 == 1) {
                if (this.x == null) {
                    if (yg2 != this.v && this.v.d() != null) {
                        this.x = this.v.d().k();
                    }
                } else if (this.x.b > 1 && yg2 != null && xi.a(yg2, this.x, false)) {
                    long l3 = ave.J();
                    if (this.D == yg2) {
                        if (l3 - this.E > 500L) {
                            this.a(this.v, this.v.e, 0, 0);
                            this.a(yg2, yg2.e, 1, 0);
                            this.a(this.v, this.v.e, 0, 0);
                            this.E = l3 + 750L;
                            --this.x.b;
                        }
                    } else {
                        this.D = yg2;
                        this.E = l3;
                    }
                }
            }
        } else if (this.t && yg2 != null && zx2 != null && zx2.b > this.s.size() && xi.a(yg2, zx2, true) && yg2.a(zx2) && this.h.b(yg2)) {
            this.s.add(yg2);
            this.a();
        }
    }

    @Override
    protected void b(int n2, int n3, int n4) {
        yg yg2 = this.c(n2, n3);
        int n5 = this.i;
        int n6 = this.r;
        boolean bl2 = n2 < n5 || n3 < n6 || n2 >= n5 + this.f || n3 >= n6 + this.g;
        int n7 = -1;
        if (yg2 != null) {
            n7 = yg2.e;
        }
        if (bl2) {
            n7 = -999;
        }
        if (this.M && yg2 != null && n4 == 0 && this.h.a((zx)null, yg2)) {
            if (ayl.r()) {
                if (yg2 != null && yg2.d != null && this.N != null) {
                    for (yg yg3 : this.h.c) {
                        if (yg3 == null || !yg3.a(this.j.h) || !yg3.e() || yg3.d != yg2.d || !xi.a(yg3, this.N, true)) continue;
                        this.a(yg3, yg3.e, n4, 1);
                    }
                }
            } else {
                this.a(yg2, n7, n4, 6);
            }
            this.M = false;
            this.J = 0L;
        } else {
            if (this.t && this.G != n4) {
                this.t = false;
                this.s.clear();
                this.H = true;
                return;
            }
            if (this.H) {
                this.H = false;
                return;
            }
            if (this.v != null && this.j.t.A) {
                if (n4 == 0 || n4 == 1) {
                    if (this.x == null && yg2 != this.v) {
                        this.x = this.v.d();
                    }
                    boolean bl3 = xi.a(yg2, this.x, false);
                    if (n7 != -1 && this.x != null && bl3) {
                        this.a(this.v, this.v.e, n4, 0);
                        this.a(yg2, n7, 0, 0);
                        if (this.j.h.bi.p() != null) {
                            this.a(this.v, this.v.e, n4, 0);
                            this.y = n2 - n5;
                            this.z = n3 - n6;
                            this.A = this.v;
                            this.C = this.x;
                            this.B = ave.J();
                        } else {
                            this.C = null;
                        }
                    } else if (this.x != null) {
                        this.y = n2 - n5;
                        this.z = n3 - n6;
                        this.A = this.v;
                        this.C = this.x;
                        this.B = ave.J();
                    }
                    this.x = null;
                    this.v = null;
                }
            } else if (this.t && !this.s.isEmpty()) {
                this.a((yg)null, -999, xi.d(0, this.F), 5);
                for (yg yg4 : this.s) {
                    this.a(yg4, yg4.e, xi.d(1, this.F), 5);
                }
                this.a((yg)null, -999, xi.d(2, this.F), 5);
            } else if (this.j.h.bi.p() != null) {
                if (n4 == this.j.t.aj.i() + 100) {
                    this.a(yg2, n7, n4, 3);
                } else {
                    boolean bl4;
                    boolean bl5 = bl4 = n7 != -999 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
                    if (bl4) {
                        this.N = yg2 != null && yg2.e() ? yg2.d() : null;
                    }
                    this.a(yg2, n7, n4, bl4 ? 1 : 0);
                }
            }
        }
        if (this.j.h.bi.p() == null) {
            this.J = 0L;
        }
        this.t = false;
    }

    private boolean a(yg yg2, int n2, int n3) {
        return this.c(yg2.f, yg2.g, 16, 16, n2, n3);
    }

    protected boolean c(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = this.i;
        int n9 = this.r;
        return (n6 -= n8) >= n2 - 1 && n6 < n2 + n4 + 1 && (n7 -= n9) >= n3 - 1 && n7 < n3 + n5 + 1;
    }

    protected void a(yg yg2, int n2, int n3, int n4) {
        zx zx2 = this.j.h.bi.p();
        if (ais.bhi.a(zx2 == null ? null : zx2.getBadlionItemStack(), this.i, this.r, this.oldMouseX, this.oldMouseY, this.f, this.g)) {
            return;
        }
        if (yg2 != null) {
            n2 = yg2.e;
            r r2 = ais.bhk;
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (r2.aEZ() && ais2.aCF()) {
                r2.a(ais2);
                return;
            }
        }
        this.j.c.a(this.h.d, n2, n3, n4, this.j.h);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void a(char c2, int n2) {
        if (db.getInstance().fI().p(nX.class) && asw.isOnSkyblock()) {
            return;
        }
        nW nW2 = db.getInstance().fI().r(nW.class);
        nz nz2 = db.getInstance().fI().r(nz.class);
        if (nz2 != null && nz2.rr()) {
            return;
        }
        if (nW2 != null && nW2.rr()) {
            return;
        }
        if (this.searchBox.a(c2, n2)) {
            return;
        }
        if (n2 == 1 || n2 == this.j.t.af.i()) {
            this.j.h.n();
            return;
        }
        if (asw.isOnSkyblock()) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (ais2.isEnabled()) {
                ais.biu.gv(n2);
            }
            if (ais2.aCD() && n2 != 1 && n2 != this.j.t.ae.i()) {
                int n3;
                int n4 = ais.bhk.aFb();
                if (this.j.h.bi.p() == null && this.u != null) {
                    for (n3 = 0; n3 < 9; ++n3) {
                        if (n2 != this.j.t.aw[n3].i()) continue;
                        n4 = n3 + 36;
                    }
                }
                if (n4 >= 9 || this.j.h.bk instanceof xy && n4 >= 5) {
                    n3 = ais2.aCG().aa(n2) ? 1 : 0;
                    if (ais2.aDA().contains(n4)) {
                        if (n3 == 0) {
                            db.minecraft.a(ck.BASS, 0.5f);
                            return;
                        }
                        db.minecraft.a(ck.XP_ORB, 1.0f);
                        ais2.aDA().remove(n4);
                        db.getInstance().getWrapper().getModProfileManager().aoe();
                    } else if (n3 != 0) {
                        db.minecraft.a(ck.XP_ORB, 0.1f);
                        ais2.aDA().add(n4);
                        db.getInstance().getWrapper().getModProfileManager().aoe();
                    }
                }
            }
            if (this.j.t.ah.i() == n2 && ais2.aCC()) {
                Vg vg2 = aOE.cUp;
                if (this.u != null && this.u.e()) {
                    vg2 = this.u.d().getBadlionItemStack();
                }
                if (ais.bhi.F(vg2)) {
                    return;
                }
            }
        }
        this.b(n2);
        if (this.u == null) return;
        if (!this.u.e()) return;
        if (n2 == this.j.t.aj.i()) {
            this.a(this.u, this.u.e, 0, 3);
            return;
        }
        if (n2 != this.j.t.ah.i()) return;
        this.a(this.u, this.u.e, ayl.q() ? 1 : 0, 4);
    }

    protected boolean b(int n2) {
        if (!ais.bia.aVP()) {
            return false;
        }
        if (this.j.h.bi.p() == null && this.u != null) {
            for (int i2 = 0; i2 < 9; ++i2) {
                ais ais2;
                if (n2 != this.j.t.aw[i2].i()) continue;
                if (asw.isOnSkyblock() && !(this instanceof ayu) && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).aCD() && ais2.aDA().contains(i2 + 36)) {
                    db.minecraft.a(ck.BASS, 0.5f);
                    return false;
                }
                this.a(this.u, this.u.e, i2, 2);
                db.jK.bz(0);
                return true;
            }
        }
        return false;
    }

    @Override
    public void m() {
        if (this.j.h != null) {
            this.h.b(this.j.h);
        }
        fb fb2 = new fb();
        Wrapper.getInstance().getActiveModProfile().passEvent(fb2);
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public void e() {
        super.e();
        if (!this.j.h.ai() || this.j.h.I) {
            this.j.h.n();
        }
    }

    @Override
    public void setHoveredSlot(int n2) {
        this.u = this.h.a(n2);
    }
}

