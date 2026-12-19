/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afg
 *  afi
 *  alz
 *  amo
 *  bba
 *  bbb
 *  bbh
 *  bbp
 *  bbq
 *  bbu
 *  bbw
 *  bcf
 *  bcm
 *  bcn
 *  bia
 *  bii
 *  bij
 *  bik
 *  bil
 *  bim
 *  bin
 *  bio
 *  bip
 *  biq
 *  bir
 *  bit
 *  bix
 *  biy
 *  bja
 *  bjb
 *  bjc
 *  bjd
 *  bji
 *  bjj
 *  bjk
 *  bjm
 *  bjn
 *  bjp
 *  bjq
 *  bjr
 *  bjs
 *  bjt
 *  bju
 *  bjv
 *  bjw
 *  bjy
 *  bjz
 *  bka
 *  bkb
 *  bkd
 *  bke
 *  bkf
 *  bkg
 *  bkh
 *  bki
 *  bkj
 *  bkk
 *  bkl
 *  c
 *  cj
 *  com.google.common.collect.Maps
 *  e
 *  pp
 *  tk
 *  tn
 *  to
 *  tp
 *  tr
 *  ts
 *  tt
 *  tu
 *  tv
 *  tw
 *  tx
 *  ty
 *  ua
 *  uf
 *  ug
 *  uk
 *  um
 *  uo
 *  up
 *  uq
 *  uv
 *  ux
 *  uy
 *  va
 *  vh
 *  vi
 *  vj
 *  vl
 *  vm
 *  vn
 *  vp
 *  vr
 *  vs
 *  vt
 *  vu
 *  vw
 *  vz
 *  wa
 *  wb
 *  wc
 *  wd
 *  we
 *  wi
 *  wr
 *  wt
 *  wu
 *  ww
 *  wx
 *  wz
 *  xa
 *  xb
 *  xd
 *  zy
 */
import com.google.common.collect.Maps;
import java.util.Map;
import net.badlion.a.R;
import net.badlion.a.db;
import net.badlion.client.mods.render.Hitboxes;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.by;

public class biu {
    private Map<Class<? extends pk>, biv<? extends pk>> k = Maps.newHashMap();
    private Map<String, bln> l = Maps.newHashMap();
    private bln m;
    private avn n;
    public double o;
    public double p;
    public double q;
    public bmj a;
    public adm b;
    public pk c;
    public pk d;
    public float e;
    public float f;
    public avh g;
    public double h;
    public double i;
    public double j;
    public boolean r = false;
    private boolean s = true;
    public boolean t = false;

    public biu(bmj bmj2, bjh bjh2) {
        this.a = bmj2;
        this.k.put(vm.class, (biv<? extends pk>)new bil(this));
        this.k.put(wc.class, (biv<? extends pk>)new bka(this));
        this.k.put(tt.class, (biv<? extends pk>)new bjs(this, (bbo)new bbq(), 0.7f));
        this.k.put(tv.class, (biv<? extends pk>)new bjv(this, (bbo)new bbw(), 0.7f));
        this.k.put(to.class, (biv<? extends pk>)new bin(this, (bbo)new bbb(), 0.7f));
        this.k.put(tr.class, (biv<? extends pk>)new bjp(this, (bbo)new bbb(), 0.7f));
        this.k.put(ua.class, (biv<? extends pk>)new bkl(this, (bbo)new bcm(), 0.5f));
        this.k.put(tn.class, (biv<? extends pk>)new bim(this, (bbo)new bba(), 0.3f));
        this.k.put(ts.class, (biv<? extends pk>)new bjq(this, (bbo)new bbp(), 0.4f));
        this.k.put(tu.class, (biv<? extends pk>)new bju(this, (bbo)new bbu(), 0.3f));
        this.k.put(vz.class, (biv<? extends pk>)new bjw(this));
        this.k.put(vp.class, (biv<? extends pk>)new bit(this));
        this.k.put(vn.class, (biv<? extends pk>)new bio(this));
        this.k.put(vo.class, (biv<? extends pk>)((Object)new bis(this)));
        this.k.put(tw.class, (biv<? extends pk>)new bjz(this));
        this.k.put(wa.class, (biv<? extends pk>)((Object)new bjx(this)));
        this.k.put(wd.class, (biv<? extends pk>)new bki(this));
        this.k.put(vl.class, (biv<? extends pk>)new bij(this));
        this.k.put(vw.class, (biv<? extends pk>)new bjt(this));
        this.k.put(we.class, (biv<? extends pk>)((Object)new bkm(this)));
        this.k.put(wb.class, (biv<? extends pk>)new bjy(this, (bbo)new bcc(16), 0.25f));
        this.k.put(vu.class, (biv<? extends pk>)new bji(this));
        this.k.put(vs.class, (biv<? extends pk>)new bjb(this, (bbo)new bcn(), 0.5f, 6.0f));
        this.k.put(vr.class, (biv<? extends pk>)new bja(this));
        this.k.put(tx.class, (biv<? extends pk>)new bkb(this, (bbo)new bcf(), 0.7f));
        this.k.put(wi.class, (biv<? extends pk>)new bkh(this));
        this.k.put(ty.class, (biv<? extends pk>)new bkg(this));
        this.k.put(tk.class, (biv<? extends pk>)new bii(this));
        this.k.put(vt.class, (biv<? extends pk>)new bjc(this));
        this.k.put(ug.class, (biv<? extends pk>)new bir(this));
        this.k.put(uf.class, (biv<? extends pk>)new biq(this));
        this.k.put(uk.class, (biv<? extends pk>)new bkj(this));
        this.k.put(pk.class, (biv<? extends pk>)new bip(this));
        this.k.put(uq.class, (biv<? extends pk>)new bjr(this));
        this.k.put(uo.class, new bjg(this, bjh2));
        this.k.put(up.class, (biv<? extends pk>)new bjj(this));
        this.k.put(wq.class, new bih(this));
        this.k.put(wx.class, new bkc(this, zy.aD, bjh2));
        this.k.put(xa.class, new bkc(this, zy.bu, bjh2));
        this.k.put(wr.class, new bkc(this, zy.bH, bjh2));
        this.k.put(wz.class, new bkc(this, zy.aP, bjh2));
        this.k.put(xc.class, (biv<? extends pk>)new bkd(this, bjh2));
        this.k.put(xb.class, new bkc(this, zy.bK, bjh2));
        this.k.put(wt.class, new bkc(this, zy.cb, bjh2));
        this.k.put(wu.class, (biv<? extends pk>)new biy(this, 2.0f));
        this.k.put(ww.class, (biv<? extends pk>)new biy(this, 0.5f));
        this.k.put(xd.class, (biv<? extends pk>)new bkk(this));
        this.k.put(uz.class, new bjf(this, bjh2));
        this.k.put(pp.class, new biw(this));
        this.k.put(vj.class, (biv<? extends pk>)new bkf(this));
        this.k.put(uy.class, (biv<? extends pk>)new bix(this));
        this.k.put(um.class, new big(this));
        this.k.put(vi.class, (biv<? extends pk>)new bke(this));
        this.k.put(vh.class, (biv<? extends pk>)new bjn(this));
        this.k.put(va.class, (biv<? extends pk>)new bjm(this));
        this.k.put(ux.class, (biv<? extends pk>)new bik(this));
        this.k.put(ur.class, new biz(this));
        this.k.put(tp.class, (biv<? extends pk>)new bjd(this, new bbh(), 0.75f));
        this.k.put(uv.class, (biv<? extends pk>)new bjk(this));
        this.m = new bln(this);
        this.l.put("default", this.m);
        this.l.put("slim", new bln(this, true));
    }

    public void a(double d2, double d3, double d4) {
        this.o = d2;
        this.p = d3;
        this.q = d4;
    }

    public <T extends pk> biv<T> a(Class<? extends pk> clazz) {
        biv<pk> biv2 = this.k.get(clazz);
        if (biv2 == null && clazz != pk.class) {
            biv2 = this.a(clazz.getSuperclass());
            this.k.put(clazz, biv2);
        }
        return biv2;
    }

    public <T extends pk> biv<T> a(pk pk2) {
        if (pk2 instanceof bet) {
            String string = ((bet)pk2).l();
            bln bln2 = this.l.get(string);
            return bln2 != null ? bln2 : this.m;
        }
        return this.a(pk2.getClass());
    }

    public void a(adm adm2, avn avn2, pk pk2, pk pk3, avh avh2, float f2) {
        this.b = adm2;
        this.g = avh2;
        this.c = pk2;
        this.d = pk3;
        this.n = avn2;
        if (pk2 instanceof pr && ((pr)pk2).bJ()) {
            alz alz2 = adm2.p(new cj(pk2));
            afh afh2 = alz2.c();
            if (afh2 == afi.C) {
                int n2 = ((cq)((Object)alz2.b((amo)afg.O))).b();
                this.e = n2 * 90 + 180;
                this.f = 0.0f;
            }
        } else {
            this.e = pk2.A + (pk2.y - pk2.A) * f2;
            this.f = pk2.B + (pk2.z - pk2.B) * f2;
        }
        if (avh2.aB == 2) {
            this.e += 180.0f;
        }
        this.h = pk2.P + (pk2.s - pk2.P) * (double)f2;
        this.i = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        this.j = pk2.R + (pk2.u - pk2.R) * (double)f2;
    }

    public void a(float f2) {
        this.e = f2;
    }

    public boolean a() {
        return this.s;
    }

    public void a(boolean bl2) {
        this.s = bl2;
    }

    public void b(boolean bl2) {
        this.t = bl2;
    }

    public boolean b() {
        return this.t;
    }

    public boolean a(pk pk2, float f2) {
        return this.a(pk2, f2, false);
    }

    public boolean a(pk pk2, bia bia2, double d2, double d3, double d4) {
        return R.shouldRenderEntity(this, pk2, bia2, d2, d3, d4);
    }

    public boolean a(pk pk2, float f2, boolean bl2) {
        if (pk2.W == 0) {
            pk2.P = pk2.s;
            pk2.Q = pk2.t;
            pk2.R = pk2.u;
        }
        if (by.ak(pk2.getBadlionEntity())) {
            return true;
        }
        double d2 = pk2.P + (pk2.s - pk2.P) * (double)f2;
        double d3 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        double d4 = pk2.R + (pk2.u - pk2.R) * (double)f2;
        float f3 = pk2.A + (pk2.y - pk2.A) * f2;
        boolean bl3 = !pk2.ax();
        boolean bl4 = !bl3 && !pk2.f(ave.A().h);
        boolean bl5 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isFalse() || bl3 || bl4;
        bl5 = true;
        if (pk2 instanceof um && !bl3 && db.kG.a(null)) {
            bl5 = false;
            for (zx zx2 : pk2.as()) {
                if (zx2 == null) continue;
                bl5 = true;
                break;
            }
        }
        int n2 = pk2.b(f2);
        if (pk2.at()) {
            n2 = 0xF000F0;
        }
        int n3 = n2 % 65536;
        int n4 = n2 / 65536;
        if (bl5) {
            bqs.a(bqs.r, (float)n3 / 1.0f, (float)n4 / 1.0f);
        }
        aF.cGd.x = n3;
        aF.cGd.y = n4;
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        return this.a(pk2, d2 - this.o, d3 - this.p, d4 - this.q, f3, f2, bl2);
    }

    public void b(pk pk2, float f2) {
        double d2 = pk2.P + (pk2.s - pk2.P) * (double)f2;
        double d3 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        double d4 = pk2.R + (pk2.u - pk2.R) * (double)f2;
        biv<pk> biv2 = this.a(pk2);
        if (biv2 != null && this.a != null) {
            int n2 = pk2.b(f2);
            int n3 = n2 % 65536;
            int n4 = n2 / 65536;
            bqs.a(bqs.r, (float)n3 / 1.0f, (float)n4 / 1.0f);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            biv2.a(pk2, d2 - this.o, d3 - this.p, d4 - this.q);
        }
    }

    public boolean a(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        return this.a(pk2, d2, d3, d4, f2, f3, false);
    }

    public boolean a(pk pk2, double d2, double d3, double d4, float f2, float f3, boolean bl2) {
        biv<pk> biv2 = null;
        try {
            biv2 = this.a(pk2);
            if (biv2 != null && this.a != null) {
                try {
                    if (biv2 instanceof bjl) {
                        ((bjl)biv2).a(this.r);
                    }
                    biv2.a(pk2, d2, d3, d4, f2, f3);
                }
                catch (Throwable throwable) {
                    throw new e(b.a(throwable, "Rendering entity in world"));
                }
                if (aF.cFR) {
                    return true;
                }
                try {
                    if (!this.r) {
                        biv2.b(pk2, d2, d3, d4, f2, f3);
                    }
                }
                catch (Throwable throwable) {
                    throw new e(b.a(throwable, "Post-rendering entity in world"));
                }
                if (this.t && !pk2.ax() && !bl2) {
                    try {
                        this.b(pk2, d2, d3, d4, f2, f3);
                    }
                    catch (Throwable throwable) {
                        throw new e(b.a(throwable, "Rendering entity hitbox in world"));
                    }
                }
            } else if (this.a != null) {
                return false;
            }
            return true;
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Rendering entity in world");
            c c2 = b2.a("Entity being rendered");
            pk2.a(c2);
            c c3 = b2.a("Renderer details");
            c3.a("Assigned renderer", biv2);
            c3.a("Location", (Object)c.a((double)d2, (double)d3, (double)d4));
            c3.a("Rotation", (Object)Float.valueOf(f2));
            c3.a("Delta", (Object)Float.valueOf(f3));
            throw new e(b2);
        }
    }

    private void b(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        Hitboxes.renderHitbox(pk2, d2, d3, d4, f2, f3);
    }

    public void a(adm adm2) {
        this.b = adm2;
    }

    public double b(double d2, double d3, double d4) {
        double d5 = d2 - this.h;
        double d6 = d3 - this.i;
        double d7 = d4 - this.j;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    public avn c() {
        return this.n;
    }

    public void c(boolean bl2) {
        this.r = bl2;
    }
}

