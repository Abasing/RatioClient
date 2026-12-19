/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  acy
 *  ada
 *  adi
 *  adp
 *  adp$a
 *  aku
 *  akv
 *  akz
 *  alg
 *  all
 *  alo
 *  alz
 *  ano
 *  atg
 *  auk
 *  auq$a
 *  auu
 *  awr
 *  awx
 *  awy
 *  axf
 *  ayc
 *  ayg
 *  bdw
 *  bey
 *  bez
 *  bnq
 *  bpc
 *  bpj
 *  bqe
 *  bqf
 *  bqg
 *  bqh
 *  cj
 *  com.google.common.collect.Maps
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.gson.JsonParser
 *  com.mojang.authlib.GameProfile
 *  cy
 *  em
 *  ep
 *  ff
 *  fh
 *  fi
 *  fi$a
 *  fj
 *  fk
 *  fl
 *  fm
 *  fo
 *  fq
 *  fr
 *  fs
 *  ft
 *  fu
 *  fv
 *  fw
 *  fx
 *  fy
 *  ga
 *  gb
 *  gc
 *  gd
 *  ge
 *  gf
 *  gg
 *  gh
 *  gi
 *  gj
 *  gk
 *  gl
 *  gm
 *  gn
 *  go
 *  gp
 *  gq
 *  gr
 *  gs
 *  gt
 *  gv
 *  gw
 *  gx
 *  gy
 *  gy$a
 *  ha
 *  hb
 *  hc
 *  hd
 *  he
 *  hf
 *  hg
 *  hh
 *  hi
 *  hj
 *  hk
 *  hl
 *  hm
 *  hn
 *  ho
 *  hp
 *  hq
 *  hs
 *  hs$a
 *  ht
 *  hu
 *  hv
 *  hv$a
 *  hw
 *  hx
 *  hy
 *  hz
 *  ia
 *  ia$a
 *  ib
 *  ii
 *  im
 *  io
 *  io.netty.buffer.Unpooled
 *  ip$b
 *  iu
 *  iu$a
 *  mq
 *  mr
 *  mw
 *  net.minecraft.realms.DisconnectedRealmsScreen
 *  ns
 *  nx
 *  od
 *  og
 *  ol
 *  oq
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  pf
 *  pm
 *  pp
 *  ps
 *  qb
 *  qc
 *  qd
 *  qf
 *  qj
 *  tp
 *  uf
 *  um
 *  uo
 *  up
 *  uq
 *  uv
 *  ux
 *  uy
 *  va
 *  va$a
 *  vj
 *  vt
 *  wg
 *  wm
 *  wr
 *  wt
 *  wu
 *  ww
 *  wx
 *  wz
 *  xa
 *  xb
 *  xd
 *  xj
 *  yz
 *  zy
 */
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import net.badlion.a.L;
import net.badlion.a.VJ;
import net.badlion.a.Xl;
import net.badlion.a.aBQ;
import net.badlion.a.aCN;
import net.badlion.a.aDj;
import net.badlion.a.aO;
import net.badlion.a.aOE;
import net.badlion.a.aOq;
import net.badlion.a.aPT;
import net.badlion.a.aPY;
import net.badlion.a.aQE;
import net.badlion.a.aQt;
import net.badlion.a.aQu;
import net.badlion.a.aV;
import net.badlion.a.aX;
import net.badlion.a.abS;
import net.badlion.a.afR;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.akc;
import net.badlion.a.asw;
import net.badlion.a.atT;
import net.badlion.a.aza;
import net.badlion.a.cj;
import net.badlion.a.db;
import net.badlion.a.eI;
import net.badlion.a.eL;
import net.badlion.a.fG;
import net.badlion.a.fK;
import net.badlion.a.fR;
import net.badlion.a.fU;
import net.badlion.a.fu;
import net.badlion.a.fy;
import net.badlion.a.pJ;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.W;
import net.badlion.clientcommon.mods.render.da;
import net.minecraft.realms.DisconnectedRealmsScreen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class bcy
implements fj {
    private static final Logger b = LogManager.getLogger();
    private final ek c;
    private final GameProfile d;
    private final axu e;
    private ave f;
    private bdb g;
    private boolean h;
    private final Map<UUID, bdc> i = Maps.newHashMap();
    public int a = 20;
    private boolean j = false;
    private final Random k = new Random();

    public bcy(ave ave2, axu axu2, ek ek2, GameProfile gameProfile) {
        this.f = ave2;
        this.e = axu2;
        this.c = ek2;
        this.d = gameProfile;
    }

    public void b() {
        this.g = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(gt gt2) {
        fh.a((ff)gt2, (ep)this, (od)this.f);
        this.f.c = new bda(this.f, this);
        this.g = new bdb(this, new adp(0L, gt2.c(), false, gt2.b(), gt2.g()), gt2.d(), gt2.e(), this.f.A);
        this.f.t.az = gt2.e();
        this.f.a(this.g);
        this.f.h.am = gt2.d();
        if (this.f.E() && this.f.t.c > 16) {
            this.f.a(new axs(this));
        } else {
            this.f.a((axu)null);
            while (Keyboard.next()) {
            }
            while (Mouse.next()) {
            }
            avb.a();
            this.f.r = false;
        }
        this.f.h.d(gt2.a());
        this.a = gt2.f();
        this.f.h.k(gt2.h());
        this.f.c.a(gt2.c());
        this.f.t.c();
        this.c.a((ff)new im("MC|Brand", new em(Unpooled.buffer()).a("badlion")));
        afR afR2 = db.getInstance().fC();
        Lock lock = afR2.ays();
        lock.lock();
        try {
            ((aO)afR2.ayr()).a(this.f.h, null);
        }
        finally {
            lock.unlock();
        }
    }

    public void a(fk fk2) {
        pk[] pkArray;
        fh.a((ff)fk2, (ep)this, (od)this.f);
        double d2 = (double)fk2.b() / 32.0;
        double d3 = (double)fk2.c() / 32.0;
        double d4 = (double)fk2.d() / 32.0;
        Object object = null;
        if (fk2.j() == 10) {
            object = va.a((adm)this.g, (double)d2, (double)d3, (double)d4, (va.a)va.a.a((int)fk2.k()));
        } else if (fk2.j() == 90) {
            pkArray = this.g.a(fk2.k());
            if (pkArray instanceof wn) {
                object = new ur(this.g, d2, d3, d4, (wn)pkArray);
            }
            fk2.g(0);
        } else if (fk2.j() == 60) {
            object = new wq(this.g, d2, d3, d4);
        } else if (fk2.j() == 61) {
            object = new wx((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 71) {
            object = new uo((adm)this.g, new cj(ns.c((double)d2), ns.c((double)d3), ns.c((double)d4)), cq.b(fk2.k()));
            fk2.g(0);
        } else if (fk2.j() == 77) {
            object = new up((adm)this.g, new cj(ns.c((double)d2), ns.c((double)d3), ns.c((double)d4)));
            fk2.g(0);
        } else if (fk2.j() == 65) {
            object = new xa((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 72) {
            object = new wr((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 76) {
            object = new wt((adm)this.g, d2, d3, d4, (zx)null);
        } else if (fk2.j() == 63) {
            object = new wu((adm)this.g, d2, d3, d4, (double)fk2.e() / 8000.0, (double)fk2.f() / 8000.0, (double)fk2.g() / 8000.0);
            fk2.g(0);
        } else if (fk2.j() == 64) {
            object = new ww((adm)this.g, d2, d3, d4, (double)fk2.e() / 8000.0, (double)fk2.f() / 8000.0, (double)fk2.g() / 8000.0);
            fk2.g(0);
        } else if (fk2.j() == 66) {
            object = new xd((adm)this.g, d2, d3, d4, (double)fk2.e() / 8000.0, (double)fk2.f() / 8000.0, (double)fk2.g() / 8000.0);
            fk2.g(0);
        } else if (fk2.j() == 62) {
            object = new wz((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 73) {
            object = new xc((adm)this.g, d2, d3, d4, fk2.k());
            fk2.g(0);
        } else if (fk2.j() == 75) {
            object = new xb((adm)this.g, d2, d3, d4);
            fk2.g(0);
        } else if (fk2.j() == 1) {
            object = new ux((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 50) {
            object = new vj((adm)this.g, d2, d3, d4, (pr)null);
        } else if (fk2.j() == 78) {
            object = new um((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 51) {
            object = new uf((adm)this.g, d2, d3, d4);
        } else if (fk2.j() == 2) {
            object = new uz(this.g, d2, d3, d4);
        } else if (fk2.j() == 70) {
            object = new uy((adm)this.g, d2, d3, d4, afh.d(fk2.k() & 0xFFFF));
            fk2.g(0);
        }
        if (object != null) {
            ((pk)object).bW = fk2.b();
            ((pk)object).bX = fk2.c();
            ((pk)object).bY = fk2.d();
            ((pk)object).z = (float)(fk2.h() * 360) / 256.0f;
            ((pk)object).y = (float)(fk2.i() * 360) / 256.0f;
            pkArray = ((pk)object).aB();
            if (pkArray != null) {
                int n2 = fk2.a() - ((pk)object).F();
                for (int i2 = 0; i2 < pkArray.length; ++i2) {
                    pkArray[i2].d(pkArray[i2].F() + n2);
                }
            }
            ((pk)object).d(fk2.a());
            this.g.a(fk2.a(), (pk)object);
            if (fk2.k() > 0) {
                pk pk2;
                if (fk2.j() == 60 && (pk2 = this.g.a(fk2.k())) instanceof pr && object instanceof wq) {
                    ((wq)object).c = pk2;
                    if (pk2 instanceof wn) {
                        ((wq)object).customCosmetic = db.getInstance().eY().bsA().K(pk2.aK());
                    }
                }
                ((pk)object).i((double)fk2.e() / 8000.0, (double)fk2.f() / 8000.0, (double)fk2.g() / 8000.0);
            }
        }
    }

    public void a(fl fl2) {
        fh.a((ff)fl2, (ep)this, (od)this.f);
        pp pp2 = new pp((adm)this.g, (double)fl2.b() / 32.0, (double)fl2.c() / 32.0, (double)fl2.d() / 32.0, fl2.e());
        pp2.bW = fl2.b();
        pp2.bX = fl2.c();
        pp2.bY = fl2.d();
        pp2.y = 0.0f;
        pp2.z = 0.0f;
        pp2.d(fl2.a());
        this.g.a(fl2.a(), (pk)pp2);
    }

    public void a(fm fm2) {
        fh.a((ff)fm2, (ep)this, (od)this.f);
        double d2 = (double)fm2.b() / 32.0;
        double d3 = (double)fm2.c() / 32.0;
        double d4 = (double)fm2.d() / 32.0;
        uv uv2 = null;
        if (fm2.e() == 1) {
            uv2 = new uv((adm)this.g, d2, d3, d4);
        }
        if (uv2 != null) {
            uv2.bW = fm2.b();
            uv2.bX = fm2.c();
            uv2.bY = fm2.d();
            uv2.y = 0.0f;
            uv2.z = 0.0f;
            uv2.d(fm2.a());
            this.g.c((pk)uv2);
        }
    }

    public void a(fo fo2) {
        fh.a((ff)fo2, (ep)this, (od)this.f);
        uq uq2 = new uq((adm)this.g, fo2.b(), fo2.c(), fo2.d());
        uq2.d(fo2.a());
        this.g.a(fo2.a(), (pk)uq2);
    }

    public void a(hm hm2) {
        fh.a((ff)hm2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hm2.a());
        if (pk2 != null) {
            pk2.i((double)hm2.b() / 8000.0, (double)hm2.c() / 8000.0, (double)hm2.d() / 8000.0);
        }
    }

    public void a(hk hk2) {
        fh.a((ff)hk2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hk2.b());
        if (pk2 != null && pk2.H() != null && hk2.a() != null) {
            if (pk2 instanceof wn) {
                for (pz.a a2 : hk2.a()) {
                    if (a2.a() != 9 || a2.c() != 0) continue;
                    int n2 = ((wn)pk2).bv();
                    byte by2 = (Byte)a2.b();
                    aDj aDj2 = ((wn)pk2).getCosmeticRenderData();
                    aDj2.bP(n2, by2);
                }
            }
            pk2.H().a(hk2.a());
            L.x(pk2);
        }
    }

    public void a(fp fp2) {
        fh.a((ff)fp2, (ep)this, (od)this.f);
        double d2 = (double)fp2.d() / 32.0;
        double d3 = (double)fp2.e() / 32.0;
        double d4 = (double)fp2.f() / 32.0;
        float f2 = (float)(fp2.g() * 360) / 256.0f;
        float f3 = (float)(fp2.h() * 360) / 256.0f;
        bdc bdc2 = this.a(fp2.c());
        if (bdc2 == null) {
            return;
        }
        bex bex2 = new bex(this.f.f, bdc2.a());
        bex2.bW = fp2.d();
        bex2.p = bex2.P = (double)bex2.bW;
        bex2.bX = fp2.e();
        bex2.q = bex2.Q = (double)bex2.bX;
        bex2.bY = fp2.f();
        bex2.r = bex2.R = (double)bex2.bY;
        int n2 = fp2.i();
        bex2.bi.a[bex2.bi.c] = n2 == 0 ? null : new zx(zw.b(n2), 1, 0);
        bex2.a(d2, d3, d4, f2, f3);
        ais.bhC.a(bex2.getBadlionEntity(), d2, d3, d4);
        bex2.d(fp2.b());
        this.g.a(fp2.b(), (pk)bex2);
        List<pz.a> list = fp2.a();
        if (list != null) {
            bex2.H().a(list);
            L.x(bex2);
        }
    }

    public void a(hz hz2) {
        fh.a((ff)hz2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hz2.a());
        if (pk2 != null) {
            pk2.bW = hz2.b();
            pk2.bX = hz2.c();
            pk2.bY = hz2.d();
            double d2 = (double)pk2.bW / 32.0;
            double d3 = (double)pk2.bX / 32.0;
            double d4 = (double)pk2.bY / 32.0;
            float f2 = (float)(hz2.e() * 360) / 256.0f;
            float f3 = (float)(hz2.f() * 360) / 256.0f;
            if (Math.abs(pk2.s - d2) < 0.03125 && Math.abs(pk2.t - d3) < 0.015625 && Math.abs(pk2.u - d4) < 0.03125) {
                pk2.a(pk2.s, pk2.t, pk2.u, f2, f3, 3, true);
            } else {
                pk2.a(d2, d3, d4, f2, f3, 3, true);
            }
            pk2.C = hz2.g();
            ais.bhC.a(pk2.getBadlionEntity(), d2, d3, d4);
        }
    }

    public void a(hi hi2) {
        fh.a((ff)hi2, (ep)this, (od)this.f);
        if (hi2.a() >= 0 && hi2.a() < wm.i()) {
            this.f.h.bi.c = hi2.a();
        }
    }

    public void a(gv gv2) {
        fh.a((ff)gv2, (ep)this, (od)this.f);
        pk pk2 = gv2.a((adm)this.g);
        if (pk2 != null) {
            pk2.bW += gv2.a();
            pk2.bX += gv2.b();
            pk2.bY += gv2.c();
            double d2 = (double)pk2.bW / 32.0;
            double d3 = (double)pk2.bX / 32.0;
            double d4 = (double)pk2.bY / 32.0;
            float f2 = gv2.f() ? (float)(gv2.d() * 360) / 256.0f : pk2.y;
            float f3 = gv2.f() ? (float)(gv2.e() * 360) / 256.0f : pk2.z;
            pk2.a(d2, d3, d4, f2, f3, 3, false);
            pk2.C = gv2.g();
            ais.bhC.a(pk2.getBadlionEntity(), d2, d3, d4);
        }
    }

    public void a(hf hf2) {
        fh.a((ff)hf2, (ep)this, (od)this.f);
        pk pk2 = hf2.a((adm)this.g);
        if (pk2 != null) {
            float f2 = (float)(hf2.a() * 360) / 256.0f;
            pk2.f(f2);
        }
    }

    public void a(hb hb2) {
        fh.a((ff)hb2, (ep)this, (od)this.f);
        for (int i2 = 0; i2 < hb2.a().length; ++i2) {
            wn wn2;
            int n2 = hb2.a()[i2];
            pk pk2 = this.g.a(n2);
            if (pk2 instanceof wq && ((wq)pk2).customCosmetic != null && (wn2 = this.g.a(pk2, 2.5)) != null) {
                wn2.getCosmeticRenderData().ai(((wq)pk2).customCosmetic);
            }
            this.g.e(n2);
        }
    }

    public void a(fi fi2) {
        fh.a((ff)fi2, (ep)this, (od)this.f);
        bew bew2 = this.f.h;
        double d2 = fi2.a();
        double d3 = fi2.b();
        double d4 = fi2.c();
        float f2 = fi2.d();
        float f3 = fi2.e();
        if (fi2.f().contains(fi.a.a)) {
            d2 += bew2.s;
        } else {
            bew2.v = 0.0;
        }
        if (fi2.f().contains(fi.a.b)) {
            d3 += bew2.t;
        } else {
            bew2.w = 0.0;
        }
        if (fi2.f().contains(fi.a.c)) {
            d4 += bew2.u;
        } else {
            bew2.x = 0.0;
        }
        if (fi2.f().contains(fi.a.e)) {
            f3 += bew2.z;
        }
        if (fi2.f().contains(fi.a.d)) {
            f2 += bew2.y;
        }
        bew2.a(d2, d3, d4, f2, f3);
        this.c.a((ff)new ip.b(bew2.s, bew2.aR().b, bew2.u, bew2.y, bew2.z, false));
        if (!this.h) {
            this.f.h.p = this.f.h.s;
            this.f.h.q = this.f.h.t;
            this.f.h.r = this.f.h.u;
            this.h = true;
            this.f.a((axu)null);
        }
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new fy(bew2.getBadlionEntity()));
        ais.bhC.a(bew2.getBadlionEntity(), d2, d3, d4);
        db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCQ().aZO();
    }

    public void a(fz fz2) {
        fh.a((ff)fz2, (ep)this, (od)this.f);
        for (fz.a a2 : fz2.a()) {
            cj cj2 = a2.a();
            alz alz2 = this.g.p(cj2);
            eL eL2 = new eL(new aQt(cj2), new aQE(alz2), new aQE(a2.c()));
            Wrapper.getInstance().getActiveModProfile().passEvent(eL2);
            this.g.b(a2.a(), a2.c());
        }
    }

    public void a(go go2) {
        fh.a((ff)go2, (ep)this, (od)this.f);
        if (go2.e()) {
            if (go2.d() == 0) {
                this.g.b(go2.b(), go2.c(), false);
                return;
            }
            this.g.b(go2.b(), go2.c(), true);
        }
        this.g.a(go2.b() << 4, 0, go2.c() << 4, (go2.b() << 4) + 15, 256, (go2.c() << 4) + 15);
        amy amy2 = this.g.a(go2.b(), go2.c());
        amy2.a(go2.a(), go2.d(), go2.e());
        this.g.b(go2.b() << 4, 0, go2.c() << 4, (go2.b() << 4) + 15, 256, (go2.c() << 4) + 15);
        if (!go2.e() || !(this.g.t instanceof ano)) {
            amy2.l();
        }
    }

    public void a(fv fv2) {
        fh.a((ff)fv2, (ep)this, (od)this.f);
        alz alz2 = this.g.p(fv2.b());
        cj cj2 = fv2.b();
        eL eL2 = new eL(new aQt(cj2), new aQE(alz2), new aQE(fv2.a()));
        Wrapper.getInstance().getActiveModProfile().passEvent(eL2);
        this.g.b(fv2.b(), fv2.a());
    }

    public void a(gh gh2) {
        this.c.closeChannel((ff<?>)gh2, gh2.a());
    }

    public void a(eu eu2) {
        this.f.a((bdb)null);
        if (this.e != null) {
            if (this.e instanceof awr) {
                this.f.a((axu)new DisconnectedRealmsScreen(((awr)this.e).a(), "disconnect.lost", eu2).getProxy());
            } else {
                this.f.a(new axh(this.e, "disconnect.lost", eu2));
            }
        } else {
            this.f.a(new axh(new aPT(pJ.class), "disconnect.lost", eu2));
        }
    }

    public void a(ff ff2) {
        this.c.a(ff2);
    }

    public void a(hy hy2) {
        fh.a((ff)hy2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hy2.a());
        pr pr2 = (pr)this.g.a(hy2.b());
        if (pr2 == null) {
            pr2 = this.f.h;
        }
        if (pk2 != null) {
            if (pk2 instanceof pp) {
                this.g.a(pk2, "random.orb", 0.2f, ((this.k.nextFloat() - this.k.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            } else {
                this.g.a(pk2, "random.pop", 0.2f, ((this.k.nextFloat() - this.k.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            }
            this.f.j.a((beb)new bdw((adm)this.g, pk2, (pk)pr2, 0.5f));
            this.g.e(hy2.a());
            db.getInstance().getWrapper().getActiveModProfile().passEvent(new fu(new aOq(pk2)));
        }
    }

    public void a(fy fy2) {
        Object object;
        fh.a((ff)fy2, (ep)this, (od)this.f);
        Xl xl2 = ais.bhl.b(new aQu(fy2.a()), fy2.c());
        xl2 = akc.c(xl2, fy2.c());
        if (fy2.c() == 2) {
            object = new eI(xl2);
            db.getInstance().getActiveModProfile().passEvent((Event)object);
            if (((eI)object).ku()) {
                return;
            }
            xl2 = ((eI)object).kt();
        }
        if (xl2 == null) {
            return;
        }
        if (db.getInstance().fC().ayv()) {
            return;
        }
        if (aBQ.lu(fy2.a().c())) {
            return;
        }
        object = ((aQu)xl2).bJH();
        if (fy2.c() == 2) {
            this.f.q.a((eu)object, false);
        } else {
            this.f.q.d().a((eu)object);
        }
    }

    public void a(fq fq2) {
        fh.a((ff)fq2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(fq2.a());
        if (pk2 != null) {
            if (fq2.b() == 0) {
                pr pr2 = (pr)pk2;
                pr2.bw();
            } else if (fq2.b() == 1) {
                pk2.ar();
            } else if (fq2.b() == 2) {
                wn wn2 = (wn)pk2;
                wn2.a(false, false, false);
            } else if (fq2.b() == 4) {
                if (pk2 == ave.A().h && Wrapper.getInstance().getActiveModProfile().getParticles().dontRenderOwnParticles()) {
                    return;
                }
                this.f.j.a(pk2, cy.j);
            } else if (fq2.b() == 5) {
                if (pk2 == ave.A().h && Wrapper.getInstance().getActiveModProfile().getParticles().dontRenderOwnParticles()) {
                    return;
                }
                this.f.j.a(pk2, cy.k);
            }
        }
    }

    public void a(ha ha2) {
        fh.a((ff)ha2, (ep)this, (od)this.f);
        wn wn2 = ha2.a((adm)this.g);
        if (wn2 != null) {
            wn2.a(ha2.a());
        }
    }

    public void a(fn fn2) {
        fh.a((ff)fn2, (ep)this, (od)this.f);
        double d2 = (double)fn2.d() / 32.0;
        double d3 = (double)fn2.e() / 32.0;
        double d4 = (double)fn2.f() / 32.0;
        float f2 = (float)(fn2.j() * 360) / 256.0f;
        float f3 = (float)(fn2.k() * 360) / 256.0f;
        pr pr2 = (pr)pm.a((int)fn2.c(), (adm)this.f.f);
        if (pr2 == null) {
            return;
        }
        pr2.bW = fn2.d();
        pr2.bX = fn2.e();
        pr2.bY = fn2.f();
        pr2.aI = pr2.aK = (float)(fn2.l() * 360) / 256.0f;
        pk[] pkArray = pr2.aB();
        if (pkArray != null) {
            int n2 = fn2.b() - pr2.F();
            for (int i2 = 0; i2 < pkArray.length; ++i2) {
                pkArray[i2].d(pkArray[i2].F() + n2);
            }
        }
        pr2.d(fn2.b());
        pr2.a(d2, d3, d4, f2, f3);
        pr2.v = (float)fn2.g() / 8000.0f;
        pr2.w = (float)fn2.h() / 8000.0f;
        pr2.x = (float)fn2.i() / 8000.0f;
        this.g.a(fn2.b(), (pk)pr2);
        List<pz.a> list = fn2.a();
        if (list != null) {
            pr2.H().a(list);
            L.x(pr2);
        }
    }

    public void a(hu hu2) {
        fh.a((ff)hu2, (ep)this, (od)this.f);
        db.getInstance().getWrapper().getActiveModProfile().getShowTps().bgq();
        abS.s(Math.abs(hu2.b()));
        this.f.f.a(hu2.a());
        this.f.f.b(hu2.b());
    }

    public void a(ht ht2) {
        fh.a((ff)ht2, (ep)this, (od)this.f);
        this.f.h.a(ht2.a(), true);
        this.f.f.P().a(ht2.a());
    }

    public void a(hl hl2) {
        fh.a((ff)hl2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hl2.b());
        pk pk3 = this.g.a(hl2.c());
        if (hl2.a() == 0) {
            boolean bl2 = false;
            if (hl2.b() == this.f.h.F()) {
                pk2 = this.f.h;
                if (pk3 instanceof ux) {
                    ((ux)pk3).a(false);
                }
                bl2 = pk2.m == null && pk3 != null;
            } else if (pk3 instanceof ux) {
                ((ux)pk3).a(true);
            }
            if (pk2 == null) {
                return;
            }
            pk2.a(pk3);
            if (bl2) {
                avh avh2 = this.f.t;
                this.f.q.a(bnq.a((String)"mount.onboard", (Object[])new Object[]{avh.c(avh2.ad.i())}), false);
            }
        } else if (hl2.a() == 1 && pk2 instanceof ps) {
            if (pk3 != null) {
                ((ps)pk2).a(pk3, false);
            } else {
                ((ps)pk2).a(false, false);
            }
        }
    }

    public void a(gi gi2) {
        fh.a((ff)gi2, (ep)this, (od)this.f);
        pk pk2 = gi2.a((adm)this.g);
        if (pk2 != null) {
            if (gi2.a() == 21) {
                this.f.W().a((bpj)new bpc((vt)pk2));
            } else {
                pk2.a(gi2.a());
                if (gi2.a() == 2) {
                    W.af(pk2.getBadlionEntity());
                }
            }
        }
    }

    public void a(hp hp2) {
        fh.a((ff)hp2, (ep)this, (od)this.f);
        this.f.h.n(hp2.a());
        this.f.h.cl().a(hp2.b());
        this.f.h.cl().b(hp2.c());
    }

    public void a(ho ho2) {
        fh.a((ff)ho2, (ep)this, (od)this.f);
        this.f.h.a(ho2.a(), ho2.b(), ho2.c());
    }

    public void a(he he2) {
        fh.a((ff)he2, (ep)this, (od)this.f);
        if (he2.a() != this.f.h.am) {
            this.h = false;
            auo auo2 = this.g.Z();
            this.g = new bdb(this, new adp(0L, he2.c(), false, this.f.f.P().t(), he2.d()), he2.a(), he2.b(), this.f.A);
            this.g.a(auo2);
            this.f.a(this.g);
            this.f.h.am = he2.a();
            if (this.f.E() && this.f.t.c > 16) {
                this.f.a(new axs(this));
            } else {
                this.f.a((axu)null);
                while (Keyboard.next()) {
                }
                while (Mouse.next()) {
                }
                avb.a();
                this.f.r = false;
            }
        }
        this.f.a(he2.a());
        this.f.c.a(he2.c());
    }

    public void a(gk gk2) {
        fh.a((ff)gk2, (ep)this, (od)this.f);
        adi adi2 = new adi((adm)this.f.f, (pk)null, gk2.d(), gk2.e(), gk2.f(), gk2.g(), gk2.h());
        adi2.a(true);
        this.f.h.v += (double)gk2.a();
        this.f.h.w += (double)gk2.b();
        this.f.h.x += (double)gk2.c();
    }

    public void a(gc gc2) {
        Object object;
        if (Wrapper.getInstance() != null && Wrapper.getInstance().getActiveModProfile() != null && Wrapper.getInstance().getActiveModProfile().getChooseMap() != null && Wrapper.getInstance().getActiveModProfile().getCWModToggle().isEnabled() && Wrapper.getInstance().getActiveModProfile().getChooseMap().bhx() != null && (object = Wrapper.getInstance().getActiveModProfile().getChooseMap().bhx()) instanceof aV && gc2.c().e().equals(((atT)object).bhe())) {
            return;
        }
        fh.a((ff)gc2, (ep)this, (od)this.f);
        object = this.f.h;
        if ("minecraft:container".equals(gc2.b())) {
            ((bew)object).a((og)new oq(gc2.c(), gc2.d()));
            ((bew)object).bk.d = gc2.a();
        } else if ("minecraft:villager".equals(gc2.b())) {
            ((bew)object).a((acy)new wg((wn)object, gc2.c()));
            ((bew)object).bk.d = gc2.a();
        } else if ("EntityHorse".equals(gc2.b())) {
            pk pk2 = this.g.a(gc2.e());
            if (pk2 instanceof tp) {
                ((bew)object).a((tp)pk2, (og)new xj(gc2.c(), gc2.d()));
                ((bew)object).bk.d = gc2.a();
            }
        } else if (!gc2.f()) {
            ((bew)object).a((ol)new bey(gc2.b(), gc2.c()));
            ((bew)object).bk.d = gc2.a();
        } else {
            bez bez2 = new bez(gc2.b(), gc2.c(), gc2.d());
            ((bew)object).a((og)bez2);
            ((bew)object).bk.d = gc2.a();
        }
    }

    public void a(gf gf2) {
        fh.a((ff)gf2, (ep)this, (od)this.f);
        Object object = null;
        bew bew2 = this.f.h;
        if (gf2.a() == -1) {
            object = bew2.bi.p();
            bew2.bi.b(gf2.c());
        } else {
            Object object2;
            boolean bl2 = false;
            if (this.f.m instanceof ayu) {
                object2 = (ayu)this.f.m;
                boolean bl3 = bl2 = ((ayu)object2).f() != yz.m.a();
            }
            if (gf2.a() == 0 && gf2.b() >= 36 && gf2.b() < 45) {
                object = object2 = bew2.bj.a(gf2.b()).d();
                if (gf2.c() != null && (object2 == null || ((zx)object2).b < gf2.c().b)) {
                    gf2.c().c = 5;
                }
                bew2.bj.a(gf2.b(), gf2.c());
            } else if (!(gf2.a() != bew2.bk.d || gf2.a() == 0 && bl2)) {
                object2 = bew2.bk.a(gf2.b());
                if (object2 != null) {
                    object = ((yg)object2).d();
                }
                bew2.bk.a(gf2.b(), gf2.c());
            }
        }
        zx zx2 = gf2.c();
        int n2 = gf2.b();
        Wrapper.getInstance().getActiveModProfile().passEvent(new fK(object == null ? aOE.cUp : ((zx)object).getBadlionItemStack(), zx2 == null ? aOE.cUp : zx2.getBadlionItemStack(), n2, gf2.a()));
    }

    public void a(ga ga2) {
        fh.a((ff)ga2, (ep)this, (od)this.f);
        xi xi2 = null;
        bew bew2 = this.f.h;
        if (ga2.a() == 0) {
            xi2 = bew2.bj;
        } else if (ga2.a() == bew2.bk.d) {
            xi2 = bew2.bk;
        }
        if (xi2 != null && !ga2.c()) {
            this.a((ff)new ii(ga2.a(), ga2.b(), true));
        }
    }

    public void a(gd gd2) {
        fh.a((ff)gd2, (ep)this, (od)this.f);
        bew bew2 = this.f.h;
        if (gd2.a() == 0) {
            bew2.bj.a(gd2.b());
        } else if (gd2.a() == bew2.bk.d) {
            bew2.bk.a(gd2.b());
        }
    }

    public void a(gw gw2) {
        fh.a((ff)gw2, (ep)this, (od)this.f);
        akw akw2 = this.g.s(gw2.a());
        if (!(akw2 instanceof aln)) {
            akw2 = new aln();
            akw2.a(this.g);
            akw2.a(gw2.a());
        }
        this.f.h.a((aln)akw2);
    }

    public void a(hw hw2) {
        aln aln2;
        akw akw2;
        fh.a((ff)hw2, (ep)this, (od)this.f);
        if (this.f.f.e(hw2.a()) && (akw2 = this.f.f.s(hw2.a())) instanceof aln && (aln2 = (aln)akw2).b()) {
            System.arraycopy(hw2.b(), 0, aln2.a, 0, 4);
            aln2.p_();
            for (int i2 = 0; i2 < 4; ++i2) {
                aln2.formattedText[i2] = null;
                aln2.unformattedText[i2] = null;
            }
        }
    }

    public void a(ft ft2) {
        fh.a((ff)ft2, (ep)this, (od)this.f);
        if (this.f.f.e(ft2.a())) {
            akw akw2 = this.f.f.s(ft2.a());
            int n2 = ft2.b();
            if (n2 == 1 && akw2 instanceof all || n2 == 2 && akw2 instanceof akz || n2 == 3 && akw2 instanceof akv || n2 == 4 && akw2 instanceof alo || n2 == 5 && akw2 instanceof alg || n2 == 6 && akw2 instanceof aku) {
                akw2.a(ft2.c());
            }
        }
    }

    public void a(ge ge2) {
        fh.a((ff)ge2, (ep)this, (od)this.f);
        bew bew2 = this.f.h;
        if (bew2.bk != null && bew2.bk.d == ge2.a()) {
            bew2.bk.b(ge2.b(), ge2.c());
        }
    }

    public void a(hn hn2) {
        fh.a((ff)hn2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hn2.b());
        if (pk2 != null) {
            pk2.c(hn2.c(), hn2.a());
            ais.bhC.a(pk2.getBadlionEntity(), pk2.s, pk2.t, pk2.u);
        }
    }

    public void a(gb gb2) {
        fh.a((ff)gb2, (ep)this, (od)this.f);
        if (ave.A().m instanceof awv && db.getInstance().getWrapper().getActiveModProfile().getChat().bdH()) {
            return;
        }
        this.f.h.q();
    }

    public void a(fu fu2) {
        fh.a((ff)fu2, (ep)this, (od)this.f);
        this.f.f.c(fu2.a(), fu2.d(), fu2.b(), fu2.c());
    }

    public void a(fs fs2) {
        fh.a((ff)fs2, (ep)this, (od)this.f);
        this.f.f.c(fs2.a(), fs2.b(), fs2.c());
    }

    public void a(gp gp2) {
        fh.a((ff)gp2, (ep)this, (od)this.f);
        for (int i2 = 0; i2 < gp2.a(); ++i2) {
            int n2 = gp2.a(i2);
            int n3 = gp2.b(i2);
            this.g.b(n2, n3, true);
            this.g.a(n2 << 4, 0, n3 << 4, (n2 << 4) + 15, 256, (n3 << 4) + 15);
            amy amy2 = this.g.a(n2, n3);
            amy2.a(gp2.c(i2), gp2.d(i2), true);
            this.g.b(n2 << 4, 0, n3 << 4, (n2 << 4) + 15, 256, (n3 << 4) + 15);
            if (this.g.t instanceof ano) continue;
            amy2.l();
        }
    }

    public void a(gm gm2) {
        fh.a((ff)gm2, (ep)this, (od)this.f);
        bew bew2 = this.f.h;
        int n2 = gm2.a();
        float f2 = gm2.b();
        int n3 = ns.d((float)(f2 + 0.5f));
        if (n2 >= 0 && n2 < gm.a.length && gm.a[n2] != null) {
            ((wn)bew2).b((eu)((Object)new fb(gm.a[n2], new Object[0])));
        }
        if (n2 == 1) {
            this.g.P().b(true);
            this.g.k(0.0f);
        } else if (n2 == 2) {
            this.g.P().b(false);
            this.g.k(1.0f);
        } else if (n2 == 3) {
            this.f.c.a(adp.a.a((int)n3));
        } else if (n2 == 4) {
            this.f.a((axu)new ayc());
        } else if (n2 == 5) {
            avh avh2 = this.f.t;
            if (f2 == 0.0f) {
                this.f.a((axu)new axf());
            } else if (f2 == 101.0f) {
                this.f.q.d().a((eu)((Object)new fb("demo.help.movement", avh.c(avh2.Y.i()), avh.c(avh2.Z.i()), avh.c(avh2.aa.i()), avh.c(avh2.ab.i()))));
            } else if (f2 == 102.0f) {
                this.f.q.d().a((eu)((Object)new fb("demo.help.jump", avh.c(avh2.ac.i()))));
            } else if (f2 == 103.0f) {
                this.f.q.d().a((eu)((Object)new fb("demo.help.inventory", avh.c(avh2.af.i()))));
            }
        } else if (n2 == 6) {
            this.g.a(bew2.s, bew2.t + (double)bew2.aS(), bew2.u, "random.successful_hit", 0.18f, 0.45f, false);
        } else if (n2 == 7) {
            this.g.k(f2);
        } else if (n2 == 8) {
            this.g.i(f2);
        } else if (n2 == 10) {
            this.g.a(cy.P, bew2.s, bew2.t, bew2.u, 0.0, 0.0, 0.0, new int[0]);
            this.g.a(bew2.s, bew2.t, bew2.u, "mob.guardian.curse", 1.0f, 1.0f, false);
        }
    }

    public void a(gu gu2) {
        fh.a((ff)gu2, (ep)this, (od)this.f);
        atg atg2 = aab.a(gu2.a(), this.f.f);
        gu2.a(atg2);
        this.f.o.k().a(atg2);
    }

    public void a(gq gq2) {
        fh.a((ff)gq2, (ep)this, (od)this.f);
        if (gq2.a()) {
            this.f.f.a(gq2.b(), gq2.d(), gq2.c());
        } else {
            this.f.f.b(gq2.b(), gq2.d(), gq2.c());
        }
    }

    public void a(fr fr2) {
        fh.a((ff)fr2, (ep)this, (od)this.f);
        boolean bl2 = false;
        for (Map.Entry entry : fr2.a().entrySet()) {
            mw mw2 = (mw)entry.getKey();
            int n2 = (Integer)entry.getValue();
            if (mw2.d() && n2 > 0) {
                if (this.j && this.f.h.x().a(mw2) == 0) {
                    mq mq2 = (mq)mw2;
                    this.f.p.a(mq2);
                    this.f.Y().a((bqh)new bqe(mq2), 0L);
                    if (mw2 == mr.f) {
                        this.f.t.I = false;
                        this.f.t.b();
                    }
                }
                bl2 = true;
            }
            this.f.h.x().a((wn)this.f.h, mw2, n2);
        }
        if (!this.j && !bl2 && this.f.t.I) {
            this.f.p.b(mr.f);
        }
        this.j = true;
        if (this.f.m instanceof ayg) {
            ((ayg)this.f.m).a();
        }
    }

    public void a(ib ib2) {
        fh.a((ff)ib2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(ib2.b());
        if (pk2 instanceof pr) {
            pf pf2 = new pf((int)ib2.c(), ib2.e(), (int)ib2.d(), false, ib2.f());
            pf2.b(ib2.a());
            ((pr)pk2).c(pf2);
        }
    }

    public void a(gy gy2) {
        pk pk2;
        pr pr2;
        fh.a((ff)gy2, (ep)this, (od)this.f);
        pk pk3 = this.g.a(gy2.c);
        pr pr3 = pr2 = pk3 instanceof pr ? (pr)pk3 : null;
        if (gy2.a == gy.a.b) {
            long l2 = 1000 * gy2.d / 20;
            bqf bqf2 = new bqf((pr)this.f.h, pr2);
            this.f.Y().a((bqh)bqf2, 0L - l2, 0L);
        } else if (gy2.a == gy.a.c && (pk2 = this.g.a(gy2.b)) instanceof wn) {
            bqg bqg2 = new bqg((pr)((wn)pk2), pr2);
            bqg2.a(gy2.e);
            this.f.Y().a((bqh)bqg2, 0L);
        }
    }

    public void a(fw fw2) {
        fh.a((ff)fw2, (ep)this, (od)this.f);
        this.f.f.P().a(fw2.b());
        this.f.f.P().e(fw2.a());
    }

    public void a(hh hh2) {
        fh.a((ff)hh2, (ep)this, (od)this.f);
        pk pk2 = hh2.a((adm)this.g);
        if (pk2 != null) {
            this.f.a(pk2);
        }
    }

    public void a(hg hg2) {
        fh.a((ff)hg2, (ep)this, (od)this.f);
        hg2.a(this.g.af());
    }

    public void a(hv hv2) {
        fh.a((ff)hv2, (ep)this, (od)this.f);
        hv.a a2 = hv2.a();
        String string = null;
        String string2 = null;
        String string3 = hv2.b() != null ? hv2.b().d() : "";
        switch (a2) {
            case a: {
                string = string3;
                break;
            }
            case b: {
                string2 = string3;
                break;
            }
            case e: {
                this.f.q.a("", "", -1, -1, -1);
                this.f.q.a();
                db.getInstance().getWrapper().getActiveModProfile().passEvent(new fU(null, fU.a.RESET));
                return;
            }
        }
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new fU(hv2.b() == null ? null : new aQu(hv2.b()), fU.a.valueOf(a2.name())));
        this.f.q.a(string, string2, hv2.c(), hv2.d(), hv2.e());
    }

    public void a(gl gl2) {
        if (!this.c.c()) {
            this.c.a(gl2.a());
        }
    }

    public void a(hx hx2) {
        this.f.q.h().b(hx2.a().d().length() == 0 ? null : hx2.a());
        this.f.q.h().a(hx2.b().d().length() == 0 ? null : hx2.b());
    }

    public void a(hc hc2) {
        fh.a((ff)hc2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(hc2.a());
        if (pk2 instanceof pr) {
            ((pr)pk2).l(hc2.b());
        }
    }

    public void a(gz gz2) {
        fh.a((ff)gz2, (ep)this, (od)this.f);
        for (gz.b b2 : gz2.a()) {
            if (gz2.b() == gz.a.e) {
                this.i.remove(b2.a().getId());
                continue;
            }
            bdc bdc2 = this.i.get(b2.a().getId());
            if (asw.isOnSkyblock() && b2.d() != null && db.getInstance().getWrapper().getActiveModProfile().getNickHider().y(new aQu(b2.d()))) {
                this.i.remove(b2.a().getId());
                continue;
            }
            if (gz2.b() == gz.a.a) {
                bdc2 = new bdc(b2);
                this.i.put(bdc2.a().getId(), bdc2);
            }
            if (bdc2 == null) continue;
            switch (gz2.b()) {
                case a: {
                    bdc2.a(b2.c());
                    bdc2.a(b2.b());
                    break;
                }
                case b: {
                    bdc2.a(b2.c());
                    break;
                }
                case c: {
                    bdc2.a(b2.b());
                    break;
                }
                case d: {
                    bdc2.a(b2.d());
                }
            }
        }
    }

    public void a(gn gn2) {
        this.a((ff)new io(gn2.a()));
    }

    public void a(gx gx2) {
        fh.a((ff)gx2, (ep)this, (od)this.f);
        bew bew2 = this.f.h;
        bew2.bA.b = gx2.b();
        bew2.bA.d = gx2.d();
        bew2.bA.a = gx2.a();
        bew2.bA.c = gx2.c();
        bew2.bA.a(gx2.e());
        bew2.bA.b(gx2.f());
    }

    public void a(fx fx2) {
        fh.a((ff)fx2, (ep)this, (od)this.f);
        String[] stringArray = fx2.a();
        if (this.f.m instanceof awv) {
            awv awv2 = (awv)this.f.m;
            awv2.a(stringArray);
        }
    }

    public void a(gs gs2) {
        fh.a((ff)gs2, (ep)this, (od)this.f);
        fR fR2 = new fR(gs2.a(), gs2.b(), gs2.c(), gs2.d(), gs2.e(), gs2.f());
        Wrapper.getInstance().getActiveModProfile().passEvent(fR2);
        if (fR2.isCancelled()) {
            return;
        }
        this.f.f.a(gs2.b(), gs2.c(), gs2.d(), gs2.a(), fR2.lR(), gs2.f(), false);
    }

    public void a(hd hd2) {
        final String string = hd2.a();
        final String string2 = hd2.b();
        bde bde2 = this.f.D();
        if (bde2 != null) {
            for (VJ object : db.jf.adq()) {
                if (!bde2.b.equals(object.Vy())) continue;
                bde2.a(bde.a.valueOf(object.ado().name()));
                break;
            }
        }
        if (db.getInstance().fC().B(string, string2)) {
            return;
        }
        if (this.validateResourcePackUrl(string, string2)) {
            if (string.startsWith("level://")) {
                File file = new File(this.f.v, "saves");
                String string3 = string.substring("level://".length());
                final File file2 = new File(file, string3);
                if (file2.isFile()) {
                    this.c.a((ff)new iu(string2, iu.a.d));
                    Futures.addCallback(this.f.R().a(file2), (FutureCallback)new FutureCallback<Object>(){

                        public void onSuccess(Object object) {
                            db.getInstance().fC().b(file2, string2);
                            bcy.this.c.a((ff)new iu(string2, iu.a.a));
                        }

                        public void onFailure(Throwable throwable) {
                            bcy.this.c.a((ff)new iu(string2, iu.a.c));
                        }
                    });
                } else {
                    this.c.a((ff)new iu(string2, iu.a.c));
                }
            } else if (bde2 != null && bde2.b() == bde.a.a) {
                this.c.a((ff)new iu(string2, iu.a.d));
                Futures.addCallback(this.f.R().a(string, string2), (FutureCallback)new FutureCallback<Object>(){

                    public void onSuccess(Object object) {
                        bcy.this.c.a((ff)new iu(string2, iu.a.a));
                    }

                    public void onFailure(Throwable throwable) {
                        bcy.this.c.a((ff)new iu(string2, iu.a.c));
                    }
                });
            } else if (bde2 != null && bde2.b() != bde.a.c) {
                this.c.a((ff)new iu(string2, iu.a.b));
            } else {
                this.f.a(new Runnable(){

                    @Override
                    public void run() {
                        bcy.this.f.a((axu)new awy(new awx(){

                            public void a(boolean bl2, int n2) {
                                bcy.this.f = ave.A();
                                if (bl2) {
                                    if (bcy.this.f.D() != null) {
                                        bcy.this.f.D().a(bde.a.a);
                                    }
                                    bcy.this.c.a((ff)new iu(string2, iu.a.d));
                                    Futures.addCallback(bcy.this.f.R().a(string, string2), (FutureCallback)new FutureCallback<Object>(){

                                        public void onSuccess(Object object) {
                                            bcy.this.c.a((ff)new iu(string2, iu.a.a));
                                        }

                                        public void onFailure(Throwable throwable) {
                                            bcy.this.c.a((ff)new iu(string2, iu.a.c));
                                        }
                                    });
                                } else {
                                    if (bcy.this.f.D() != null) {
                                        bcy.this.f.D().a(bde.a.b);
                                    }
                                    bcy.this.c.a((ff)new iu(string2, iu.a.b));
                                }
                                bdf.b(bcy.this.f.D());
                                bcy.this.f.a((axu)null);
                            }
                        }, bnq.a((String)"multiplayer.texturePrompt.line1", (Object[])new Object[0]), bnq.a((String)"multiplayer.texturePrompt.line2", (Object[])new Object[0]), 0));
                    }
                });
            }
        }
    }

    private boolean validateResourcePackUrl(String string, String string2) {
        try {
            URI uRI = new URI(string);
            String string3 = uRI.getScheme();
            boolean bl2 = "level".equals(string3);
            if (!("http".equals(string3) || "https".equals(string3) || bl2)) {
                throw new URISyntaxException(string, "Wrong protocol");
            }
            if (!bl2 || !string.contains("..") && string.endsWith("/resources.zip")) {
                return true;
            }
            throw new URISyntaxException(string, "Invalid levelstorage resourcepack path");
        }
        catch (URISyntaxException uRISyntaxException) {
            this.c.a((ff)new iu(string2, iu.a.c));
            return false;
        }
    }

    public void a(gj gj2) {
        fh.a((ff)gj2, (ep)this, (od)this.f);
        pk pk2 = gj2.a((adm)this.g);
        if (pk2 != null) {
            pk2.g(gj2.a());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(gg gg2) {
        block36: {
            fh.a((ff)gg2, (ep)this, (od)this.f);
            try {
                if ("MC|TrList".equals(gg2.a())) {
                    em em2 = gg2.b();
                    try {
                        int n2 = em2.readInt();
                        axu axu2 = this.f.m;
                        if (axu2 != null && axu2 instanceof azd && n2 == this.f.h.bk.d) {
                            acy acy2 = ((azd)axu2).a();
                            ada ada2 = ada.b((em)em2);
                            acy2.a(ada2);
                        }
                        break block36;
                    }
                    catch (IOException iOException) {
                        b.error("Couldn't load trade info", (Throwable)iOException);
                    }
                    break block36;
                }
                if ("MC|Brand".equals(gg2.a())) {
                    this.f.h.f(gg2.b().c(Short.MAX_VALUE));
                } else if ("MC|BOpen".equals(gg2.a())) {
                    zx zx2 = this.f.h.bZ();
                    if (zx2 != null && zx2.b() == zy.bN) {
                        this.f.a(new ayo(this.f.h, zx2, false));
                    }
                } else if ("BLC|M".equals(gg2.a()) || "badlion:mods".equals(gg2.a())) {
                    String string = gg2.b().toString(StandardCharsets.UTF_8);
                    db.getInstance().getWrapper().getModProfileManager().fd(string);
                } else if ("BLC|C".equals(gg2.a()) || "badlion:cps".equals(gg2.a())) {
                    db.jE.kE(gg2.b().toString(StandardCharsets.UTF_8));
                } else if ("BLC|T".equals(gg2.a()) || "badlion:timers".equals(gg2.a())) {
                    Wrapper.getInstance().getActiveModProfile().getTimers().kE(gg2.b().toString(StandardCharsets.UTF_8));
                } else if ("badlion:sponsored".equals(gg2.a())) {
                    da.ceL = true;
                } else if ("badlion:modapi".equals(gg2.a())) {
                    String string = new String(gg2.b().array());
                    db.jD.v(new JsonParser().parse(string).getAsJsonObject());
                } else if ("WECUI".equals(gg2.a()) || "worldedit:cui".equals(gg2.a())) {
                    String string = gg2.b().toString(StandardCharsets.UTF_8);
                    Wrapper.getInstance().getActiveModProfile().getWorldEditCUI().kp(string);
                } else if ("REGISTER".equals(gg2.a())) {
                    String[] stringArray;
                    String string = gg2.b().toString(StandardCharsets.UTF_8);
                    for (String string2 : stringArray = string.split("\u0000")) {
                        if (!"WECUI".equals(string2) && !"worldedit:cui".equals(string2)) continue;
                        db.minecraft.k(string2, "v|4");
                    }
                } else if ("badlion:bp".equals(gg2.a())) {
                    String string = new String(gg2.b().a(), StandardCharsets.UTF_8);
                    String[] stringArray = string.split(":");
                    double d2 = Double.parseDouble(stringArray[0]);
                    double d3 = Double.parseDouble(stringArray[1]);
                    double d4 = Double.parseDouble(stringArray[2]);
                    double d5 = Double.parseDouble(stringArray[3]);
                    double d6 = Double.parseDouble(stringArray[4]);
                    double d7 = Double.parseDouble(stringArray[5]);
                    aCN aCN2 = db.getInstance().getWrapper().getActiveModProfile().getParticles().getBloodParticlesColor();
                    ave.A().j.a(new aX(ave.A().f, d2, d3, d4, d5, d6, d7, aCN2));
                } else if ("badlion:vp".equals(gg2.a())) {
                    aza.bnx().boh().a(gg2.b().c(Short.MAX_VALUE), gg2.b().c(Short.MAX_VALUE), gg2.b().readFloat());
                } else if ("badlion:vpr".equals(gg2.a())) {
                    aza.bnx().boh().dI(gg2.b().readFloat());
                } else if (Wrapper.getInstance().getActiveModProfile().getChooseMap() != null && Wrapper.getInstance().getActiveModProfile().getChooseMap().bhx() != null) {
                    Wrapper.getInstance().getActiveModProfile().getChooseMap().bhx().b(gg2.a(), gg2);
                }
            }
            finally {
                gg2.b().release();
            }
        }
    }

    public void a(hq hq2) {
        fh.a((ff)hq2, (ep)this, (od)this.f);
        auo auo2 = this.g.Z();
        if (hq2.c() == 0) {
            auk auk2 = auo2.a(hq2.a(), auu.b);
            auk2.a(hq2.b());
            auk2.a(hq2.d());
        } else {
            auk auk3 = auo2.b(hq2.a());
            if (hq2.c() == 1) {
                auo2.k(auk3);
            } else if (hq2.c() == 2) {
                auk3.a(hq2.b());
                auk3.a(hq2.d());
            }
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new fG(new aPY(auo2)));
    }

    public void a(hs hs2) {
        fh.a((ff)hs2, (ep)this, (od)this.f);
        auo auo2 = this.g.Z();
        auk auk2 = auo2.b(hs2.b());
        if (hs2.d() == hs.a.a) {
            aum aum2 = auo2.c(hs2.a(), auk2);
            aum2.c(hs2.c());
        } else if (hs2.d() == hs.a.b) {
            if (nx.b((String)hs2.b())) {
                auo2.d(hs2.a(), null);
            } else if (auk2 != null) {
                auo2.d(hs2.a(), auk2);
            }
        }
    }

    public void a(hj hj2) {
        fh.a((ff)hj2, (ep)this, (od)this.f);
        auo auo2 = this.g.Z();
        if (hj2.b().length() == 0) {
            auo2.a(hj2.a(), (auk)null);
        } else {
            auk auk2 = auo2.b(hj2.b());
            auo2.a(hj2.a(), auk2);
        }
    }

    public void a(hr hr2) {
        aul aul2;
        Object object;
        fh.a((ff)hr2, (ep)this, (od)this.f);
        auo auo2 = this.g.Z();
        if (hr2.f() == 0) {
            object = auo2.d(hr2.a());
            if (object != null) {
                return;
            }
            aul2 = auo2.e(hr2.a());
        } else {
            aul2 = auo2.d(hr2.a());
        }
        if (aul2 == null) {
            return;
        }
        if (hr2.f() == 0 || hr2.f() == 2) {
            aul2.a(hr2.b());
            aul2.b(hr2.c());
            aul2.c(hr2.d());
            aul2.a(a.a((int)hr2.h()));
            aul2.a(hr2.g());
            object = auq.a.a((String)hr2.i());
            if (object != null) {
                aul2.a((auq.a)object);
            }
        }
        if (hr2.f() == 0 || hr2.f() == 3) {
            for (String string : hr2.e()) {
                auo2.a(string, hr2.a());
            }
        }
        if (hr2.f() == 4) {
            for (String string : hr2.e()) {
                auo2.a(string, aul2);
            }
        }
        if (hr2.f() == 1) {
            auo2.d(aul2);
        }
    }

    public void a(gr gr2) {
        fh.a((ff)gr2, (ep)this, (od)this.f);
        if (gr2.a() == cy.A) {
            aiP.getSkyblockAddons().m7P5Stuff.a(gr2.c(), gr2.d(), gr2.e(), gr2.j(), gr2.i(), gr2.b(), gr2.f(), gr2.g(), gr2.h());
        }
        if (gr2.j() == 0) {
            double d2 = gr2.i() * gr2.f();
            double d3 = gr2.i() * gr2.g();
            double d4 = gr2.i() * gr2.h();
            try {
                this.g.a(gr2.a(), gr2.b(), gr2.c(), gr2.d(), gr2.e(), d2, d3, d4, gr2.k());
            }
            catch (Throwable throwable) {
                b.warn("Could not spawn particle effect " + gr2.a());
            }
        } else {
            for (int i2 = 0; i2 < gr2.j(); ++i2) {
                double d5 = this.k.nextGaussian() * (double)gr2.f();
                double d6 = this.k.nextGaussian() * (double)gr2.g();
                double d7 = this.k.nextGaussian() * (double)gr2.h();
                double d8 = this.k.nextGaussian() * (double)gr2.i();
                double d9 = this.k.nextGaussian() * (double)gr2.i();
                double d10 = this.k.nextGaussian() * (double)gr2.i();
                try {
                    this.g.a(gr2.a(), gr2.b(), gr2.c() + d5, gr2.d() + d6, gr2.e() + d7, d8, d9, d10, gr2.k());
                    continue;
                }
                catch (Throwable throwable) {
                    b.warn("Could not spawn particle effect " + gr2.a());
                    return;
                }
            }
        }
    }

    public void a(ia ia2) {
        fh.a((ff)ia2, (ep)this, (od)this.f);
        pk pk2 = this.g.a(ia2.a());
        if (pk2 != null) {
            if (!(pk2 instanceof pr)) {
                throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + pk2 + ")");
            }
            qf qf2 = ((pr)pk2).by();
            for (ia.a a2 : ia2.b()) {
                qc qc2 = qf2.a(a2.a());
                if (qc2 == null) {
                    qc2 = qf2.b((qb)new qj((qb)null, a2.a(), 0.0, Double.MIN_NORMAL, Double.MAX_VALUE));
                }
                qc2.a(a2.b());
                qc2.d();
                for (qd qd2 : a2.c()) {
                    qc2.b(qd2);
                }
            }
        }
    }

    public ek a() {
        return this.c;
    }

    public Collection<bdc> d() {
        return this.i.values();
    }

    public bdc a(UUID uUID) {
        return this.i.get(uUID);
    }

    public bdc a(String string) {
        for (bdc bdc2 : this.i.values()) {
            if (!bdc2.a().getName().equals(string)) continue;
            return bdc2;
        }
        return null;
    }

    public GameProfile e() {
        return this.d;
    }

    public void executePacket(ff<fj> ff2) {
        if (ff2 instanceof gn || ff2 instanceof hd || ff2 instanceof gl || ff2 instanceof gh) {
            ff2.a((ep)this);
        } else {
            this.f.a(new cj<bcy>(ff2, this));
        }
    }
}

