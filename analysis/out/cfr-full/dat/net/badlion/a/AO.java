/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adp$a
 *  auk
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonObject
 *  em
 *  ff
 *  fi
 *  fk
 *  fl
 *  fo
 *  gg
 *  gj
 *  gp
 *  gt
 *  gx
 *  ha
 *  hd
 *  hf
 *  hg
 *  hg$a
 *  hi
 *  hj
 *  hk
 *  hl
 *  hn
 *  hq
 *  hs
 *  ht
 *  ib
 *  io.netty.buffer.Unpooled
 *  lf
 *  ns
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.logging.log4j.LogManager
 *  pf
 *  pi
 *  pp
 *  ps
 *  uf
 *  um
 *  uo
 *  up
 *  uq
 *  ux
 *  uy
 *  va
 *  vj
 *  wr
 *  ws
 *  wt
 *  ww
 *  wx
 *  wz
 *  xa
 *  xb
 *  xd
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import net.badlion.a.aN;
import net.badlion.a.aNH;
import net.badlion.a.aP;
import net.badlion.a.afQ;
import net.badlion.a.db;
import net.badlion.a.o;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.g;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.logging.log4j.LogManager;

public class aO
extends afQ {
    private ek networkManager;
    private zx fe;
    private zx ff;
    private zx fg;
    private zx fh;
    private zx fi;
    private adm fj;

    public aO(aP aP2) {
        super(aP2);
    }

    @Override
    public void dE() {
        Object object2;
        ht ht2;
        if (this.networkManager == null || !this.networkManager.g() || !(this.networkManager.i() instanceof bcy)) {
            return;
        }
        bew bew2 = ave.A().h;
        bda bda2 = ave.A().c;
        bdb bdb2 = ave.A().f;
        bcy bcy2 = (bcy)this.networkManager.i();
        gt gt2 = new gt(bew2.F(), bda2.l(), bdb2.P().t(), bew2.am, ave.A().t.az, bcy2.a, bdb2.G(), bew2.cq());
        this.b((ff)gt2);
        String string = bew2.w();
        if (string != null) {
            ht2 = new gg("MC|Brand", new em(Unpooled.buffer()).a(string));
            this.b((ff)ht2);
        }
        ht2 = new ht(bdb2.M());
        this.b((ff)ht2);
        gx gx2 = new gx(bew2.bA);
        this.b((ff)gx2);
        hi hi2 = new hi(bew2.bi.c);
        this.b((ff)hi2);
        hg hg2 = new hg(bdb2.af(), hg.a.d);
        this.b((ff)hg2);
        this.dG();
        fi fi2 = new fi(bew2.s, bew2.t, bew2.u, bew2.y, bew2.z, Collections.emptySet());
        this.b((ff)fi2);
        LinkedList<ff> linkedList = new LinkedList<ff>();
        this.dF();
        this.fj = bew2.e();
        this.a(bew2, linkedList);
        this.b(linkedList);
        this.ayh();
        for (Object object2 : linkedList) {
            this.b((ff)object2);
        }
        auo auo2 = bdb2.Z();
        this.b(auo2);
        object2 = ave.A().R().e();
        if (object2 instanceof bnc) {
            File file = ((bnc)object2).a;
            try {
                byte[] byArray = Files.readAllBytes(file.toPath());
                String string2 = DigestUtils.shaHex((byte[])byArray);
                this.b((ff)new hd("~~replay~~", string2));
                this.jC.a(byArray, string2);
            }
            catch (Exception exception) {
                afQ.LOGGER.error("Could not save resource pack", (Throwable)exception);
            }
        }
    }

    public void dF() {
        if (ave.A().u() == null) {
            return;
        }
        gz gz2 = new gz(gz.a.a, new lf[0]);
        Collection<bdc> collection = ave.A().u().d();
        for (bdc object : collection) {
            gz2.b.add(new gz.b(object.a(), object.c(), object.b(), object.k()));
        }
        for (pk pk2 : ave.A().f.f) {
            if (!(pk2 instanceof bex)) continue;
            bex bex2 = (bex)pk2;
            gz2.b.add(new gz.b(bex2.cd(), 0, adp.a.d, pk2.f_()));
        }
        this.b(gz2);
    }

    public void b(auo auo2) {
        HashSet hashSet = Sets.newHashSet();
        for (aul aul2 : auo2.g()) {
            this.b(new hr(aul2, 0));
        }
        for (int i2 = 0; i2 < 19; ++i2) {
            aul aul2;
            aul2 = auo2.a(i2);
            if (aul2 == null || hashSet.contains((Object)aul2)) continue;
            for (ff ff2 : this.a(auo2, (auk)aul2)) {
                this.b(ff2);
            }
            hashSet.add(aul2);
        }
    }

    private List<ff> a(auo auo2, auk auk2) {
        ArrayList arrayList = Lists.newArrayList();
        arrayList.add(new hq(auk2, 0));
        for (int i2 = 0; i2 < 19; ++i2) {
            if (auo2.a(i2) != auk2) continue;
            arrayList.add(new hj(i2, auk2));
        }
        for (aum aum2 : auo2.i(auk2)) {
            arrayList.add(new hs(aum2));
        }
        return arrayList;
    }

    public void dG() {
        List<amy> list = ave.A().f.b.d;
        if (!list.isEmpty()) {
            gp gp2 = new gp(list);
            this.b((ff)gp2);
            for (amy amy2 : list) {
                for (akw akw2 : amy2.r().values()) {
                    ff ff2 = akw2.y_();
                    if (ff2 == null) continue;
                    this.b(ff2);
                }
            }
        }
    }

    public void b(List<ff> list) {
        List list2 = ave.A().f.f;
        for (pk pk2 : list2) {
            int n2;
            Emote emote;
            o o2;
            if (pk2 instanceof wn && (o2 = ((wn)pk2).controller).cB() && (emote = o2.co) != null && (n2 = db.getInstance().fk().ac(emote.id)) != -1) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("infinite", Boolean.valueOf(o2.cn.pw));
                db.getInstance().fC().ayk().a(new g(pk2.aK(), aNH.EMOTE, n2).r(jsonObject).f(Float.valueOf(o2.cn.pt)));
            }
            if (pk2 instanceof bew) continue;
            LogManager.getLogger().info("Saving entity packets: " + pk2.getClass().getName());
            this.a(pk2, list);
        }
    }

    public void a(wn wn2, List<ff> list) {
        if (!this.jC.isRecording()) {
            return;
        }
        this.a((pk)wn2, list);
    }

    public void b(ff ff2) {
        db.getInstance().fC().d(new aN(ff2));
    }

    public void a(ek ek2) {
        this.networkManager = ek2;
    }

    private void a(pk pk2, List<ff> list) {
        wn wn2;
        Object object;
        int n2;
        dn dn2;
        ff ff2 = this.y(pk2);
        this.b(ff2);
        if (!pk2.H().d()) {
            this.b((ff)new hk(pk2.F(), pk2.H(), true));
        }
        if ((dn2 = pk2.aV()) != null) {
            this.b((ff)new gj(pk2.F(), dn2));
        }
        if (!(ff2 instanceof fn)) {
            // empty if block
        }
        if (pk2.m != null) {
            if (list != null) {
                list.add((ff)new hl(0, pk2, pk2.m));
            } else {
                this.b((ff)new hl(0, pk2, pk2.m));
            }
        }
        if (pk2 instanceof ps && ((ps)pk2).cd() != null) {
            if (list != null) {
                list.add((ff)new hl(1, pk2, ((ps)pk2).cd()));
            } else {
                this.b((ff)new hl(1, pk2, ((ps)pk2).cd()));
            }
        }
        if (pk2 instanceof pr) {
            for (n2 = 0; n2 < 5; ++n2) {
                object = ((pr)pk2).p(n2);
                if (object == null) continue;
                this.b((ff)new hn(pk2.F(), n2, (zx)object));
            }
        }
        if (pk2 instanceof wn && (wn2 = (wn)pk2).bJ()) {
            this.b((ff)new ha(wn2, new cj(pk2)));
        }
        if (pk2 instanceof pr) {
            pr pr2 = (pr)pk2;
            for (pf pf2 : pr2.bl()) {
                this.b((ff)new ib(pk2.F(), pf2));
            }
        }
        if (pk2 instanceof wn) {
            n2 = ns.d((float)(pk2.y * 256.0f / 360.0f));
            object = new hf(pk2, (byte)n2);
            this.b((ff)object);
        }
    }

    public ff y(pk pk2) {
        if (pk2.I) {
            LogManager.getLogger().warn("Fetching addPacket for removed entity");
        }
        if (pk2 instanceof uz) {
            return new fk(pk2, 2, 1);
        }
        if (pk2 instanceof wn) {
            return new fp((wn)pk2);
        }
        if (pk2 instanceof va) {
            va va2 = (va)pk2;
            return new fk(pk2, 10, va2.s().a());
        }
        if (pk2 instanceof ux) {
            return new fk(pk2, 1);
        }
        if (pk2 instanceof pi) {
            return new fn((pr)pk2);
        }
        if (pk2 instanceof ur) {
            wn wn2 = ((ur)pk2).b;
            return new fk(pk2, 90, wn2 != null ? wn2.F() : pk2.F());
        }
        if (pk2 instanceof wq) {
            pk pk3 = ((wq)pk2).c;
            return new fk(pk2, 60, pk3 != null ? pk3.F() : pk2.F());
        }
        if (pk2 instanceof wx) {
            return new fk(pk2, 61);
        }
        if (pk2 instanceof xc) {
            return new fk(pk2, 73, ((xc)((Object)pk2)).o());
        }
        if (pk2 instanceof xb) {
            return new fk(pk2, 75);
        }
        if (pk2 instanceof xa) {
            return new fk(pk2, 65);
        }
        if (pk2 instanceof wr) {
            return new fk(pk2, 72);
        }
        if (pk2 instanceof wt) {
            return new fk(pk2, 76);
        }
        if (pk2 instanceof ws) {
            ws ws2 = (ws)pk2;
            fk fk2 = null;
            int n2 = 63;
            if (pk2 instanceof ww) {
                n2 = 64;
            } else if (pk2 instanceof xd) {
                n2 = 66;
            }
            fk2 = ws2.a != null ? new fk(pk2, n2, ((ws)pk2).a.F()) : new fk(pk2, n2, 0);
            fk2.d((int)(ws2.b * 8000.0));
            fk2.e((int)(ws2.c * 8000.0));
            fk2.f((int)(ws2.d * 8000.0));
            return fk2;
        }
        if (pk2 instanceof wz) {
            return new fk(pk2, 62);
        }
        if (pk2 instanceof vj) {
            return new fk(pk2, 50);
        }
        if (pk2 instanceof uf) {
            return new fk(pk2, 51);
        }
        if (pk2 instanceof uy) {
            uy uy2 = (uy)pk2;
            return new fk(pk2, 70, afh.f(uy2.l()));
        }
        if (pk2 instanceof um) {
            return new fk(pk2, 78);
        }
        if (pk2 instanceof uq) {
            return new fo((uq)pk2);
        }
        if (pk2 instanceof uo) {
            uo uo2 = (uo)pk2;
            fk fk3 = new fk(pk2, 71, uo2.b.b());
            cj cj2 = uo2.n();
            fk3.a(ns.d((float)(cj2.n() * 32)));
            fk3.b(ns.d((float)(cj2.o() * 32)));
            fk3.c(ns.d((float)(cj2.p() * 32)));
            return fk3;
        }
        if (pk2 instanceof up) {
            up up2 = (up)pk2;
            fk fk4 = new fk(pk2, 77);
            cj cj3 = up2.n();
            fk4.a(ns.d((float)(cj3.n() * 32)));
            fk4.b(ns.d((float)(cj3.o() * 32)));
            fk4.c(ns.d((float)(cj3.p() * 32)));
            return fk4;
        }
        if (pk2 instanceof pp) {
            return new fl((pp)pk2);
        }
        throw new IllegalArgumentException("Don't know how to add " + pk2.getClass() + "!");
    }

    @Override
    public void tick() {
        bew bew2 = ave.A().h;
        if (bew2 == null) {
            return;
        }
        Lock lock = this.jC.ays();
        lock.lock();
        try {
            if (bew2.e() != this.fj) {
                this.fj = bew2.e();
                this.a(bew2, null);
            }
            if (bew2.bi.h() != this.fe) {
                this.fe = bew2.bi.h();
                this.b((ff)new hn(bew2.F(), 0, this.fe));
            }
            if (bew2.bi.b[0] != this.ff) {
                this.ff = bew2.bi.b[0];
                this.b((ff)new hn(bew2.F(), 1, this.ff));
            }
            if (bew2.bi.b[1] != this.fg) {
                this.fg = bew2.bi.b[1];
                this.b((ff)new hn(bew2.F(), 2, this.fg));
            }
            if (bew2.bi.b[2] != this.fh) {
                this.fh = bew2.bi.b[2];
                this.b((ff)new hn(bew2.F(), 3, this.fh));
            }
            if (bew2.bi.b[3] != this.fi) {
                this.fi = bew2.bi.b[3];
                this.b((ff)new hn(bew2.F(), 4, this.fi));
            }
        }
        finally {
            lock.unlock();
        }
    }
}

