/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aay
 *  adp$a
 *  alz
 *  arm
 *  auh
 *  bpf
 *  bpj
 *  cj
 *  ff
 *  fs
 *  gq
 *  ij
 *  ik
 *  in
 *  in$a
 *  ir
 *  ir$a
 *  iv
 *  iw
 *  ja
 *  jy
 *  nb
 *  tp
 *  xy
 *  yo
 */
import net.badlion.a.VI;
import net.badlion.a.Yj;
import net.badlion.a.aN;
import net.badlion.a.aOI;
import net.badlion.a.aPq;
import net.badlion.a.aQ;
import net.badlion.a.aQD;
import net.badlion.a.aQG;
import net.badlion.a.aQt;
import net.badlion.a.ahV;
import net.badlion.a.ais;
import net.badlion.a.aki;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eM;
import net.badlion.a.fk;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.ck;

public class bda {
    private final ave a;
    private final bcy b;
    private cj c = new cj(-1, -1, -1);
    private zx d;
    private float e;
    private float f;
    private int g;
    private boolean h;
    private adp.a i = adp.a.b;
    private int j;
    private afh block;
    public final VI badlionController = new aPq(this);

    public bda(ave ave2, bcy bcy2) {
        this.a = ave2;
        this.b = bcy2;
    }

    public static void a(ave ave2, bda bda2, cj cj2, cq cq2) {
        if (!ave2.f.a(ave2.h, cj2, cq2)) {
            bda2.a(cj2, cq2);
        }
    }

    public void a(wn wn2) {
        this.i.a(wn2.bA);
    }

    public boolean a() {
        return this.i == adp.a.e;
    }

    public void a(adp.a a2) {
        this.i = a2;
        this.i.a(this.a.h.bA);
    }

    public void b(wn wn2) {
        wn2.y = -180.0f;
    }

    public boolean b() {
        return this.i.e();
    }

    public boolean a(cj cj2, cq cq2) {
        zx zx2;
        Object object;
        Object object2;
        if (this.i.c()) {
            if (this.i == adp.a.e) {
                return false;
            }
            if (!this.a.h.cn()) {
                object2 = this.a.f.p(cj2).c();
                object = this.a.h.bZ();
                if (object == null) {
                    return false;
                }
                if (!((zx)object).c((afh)object2)) {
                    return false;
                }
            }
        }
        if (this.i.d() && this.a.h.bA() != null && this.a.h.bA().b() instanceof aay) {
            return false;
        }
        object2 = this.a.f;
        object = ((adm)object2).p(cj2);
        afh afh2 = object.c();
        if (afh2.t() == arm.a) {
            return false;
        }
        if (db.getInstance().fC().isRecording()) {
            gq gq2 = new gq(2001, cj2, afh.a(afh2), false);
            db.getInstance().fC().d(new aN((ff)gq2));
        }
        ais.bhd.a(new aQt(cj2), new aQD(this.block));
        ((adm)object2).b(2001, cj2, afh.f((alz)object));
        boolean bl2 = ((adm)object2).g(cj2);
        if (bl2) {
            afh2.d((adm)object2, cj2, (alz)object);
        }
        this.c = new cj(this.c.n(), -1, this.c.p());
        if (!this.i.d() && (zx2 = this.a.h.bZ()) != null) {
            zx2.a((adm)object2, afh2, cj2, this.a.h);
            if (zx2.b == 0) {
                this.a.h.ca();
            }
        }
        return bl2;
    }

    public boolean b(cj cj2, cq cq2) {
        afh afh2;
        if (ahV.aBS()) {
            return false;
        }
        if (ais.bhd.ac(cj2.n(), cj2.o(), cj2.p())) {
            return false;
        }
        if (this.i.c()) {
            if (this.i == adp.a.e) {
                return false;
            }
            if (!this.a.h.cn()) {
                afh2 = this.a.f.p(cj2).c();
                zx zx2 = this.a.h.bZ();
                if (zx2 == null) {
                    return false;
                }
                if (!zx2.c(afh2)) {
                    return false;
                }
            }
        }
        if (!this.a.f.af().a(cj2)) {
            return false;
        }
        if (this.i.d()) {
            this.b.a((ff)new ir(ir.a.a, cj2, cq2));
            bda.a(this.a, this, cj2, cq2);
            this.g = 5;
        } else if (!this.h || !this.a(cj2)) {
            boolean bl2;
            if (this.h) {
                this.b.a((ff)new ir(ir.a.b, this.c, cq2));
            }
            this.b.a((ff)new ir(ir.a.a, cj2, cq2));
            afh2 = this.a.f.p(cj2).c();
            boolean bl3 = bl2 = afh2.t() != arm.a;
            if (bl2) {
                this.block = afh2;
            }
            if (bl2 && this.e == 0.0f) {
                afh2.a((adm)this.a.f, cj2, this.a.h);
            }
            if (bl2 && afh2.a(this.a.h, this.a.h.o, cj2) >= 1.0f) {
                this.a(cj2, cq2);
            } else {
                this.h = true;
                this.c = cj2;
                this.d = this.a.h.bA();
                this.e = 0.0f;
                this.f = 0.0f;
                this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0f) - 1);
            }
        }
        return true;
    }

    public void c() {
        if (this.h) {
            this.b.a((ff)new ir(ir.a.b, this.c, cq.a));
            this.h = false;
            this.e = 0.0f;
            this.a.f.c(this.a.h.F(), this.c, -1);
        }
    }

    public boolean c(cj cj2, cq cq2) {
        if (ahV.aBS()) {
            return false;
        }
        this.n();
        if (this.g > 0) {
            --this.g;
            return true;
        }
        if (this.i.d() && this.a.f.af().a(cj2)) {
            this.g = 5;
            this.b.a((ff)new ir(ir.a.a, cj2, cq2));
            bda.a(this.a, this, cj2, cq2);
            return true;
        }
        if (this.a(cj2)) {
            afh afh2 = this.a.f.p(cj2).c();
            if (afh2.t() == arm.a) {
                this.h = false;
                return false;
            }
            this.e += afh2.a(this.a.h, this.a.h.o, cj2);
            if (this.f % 4.0f == 0.0f) {
                this.a.W().a((bpj)new bpf(new jy(afh2.H.c()), (afh2.H.d() + 1.0f) / 8.0f, afh2.H.e() * 0.5f, (float)cj2.n() + 0.5f, (float)cj2.o() + 0.5f, (float)cj2.p() + 0.5f));
            }
            this.f += 1.0f;
            if (this.e >= 1.0f) {
                this.h = false;
                this.b.a((ff)new ir(ir.a.c, cj2, cq2));
                this.a(cj2, cq2);
                this.e = 0.0f;
                this.f = 0.0f;
                this.g = 5;
            }
            if (db.getInstance().fC().isRecording()) {
                db.getInstance().fC().d(new aN((ff)new fs(this.a.h.F(), this.c, (int)(this.e * 10.0f) - 1)));
            }
            this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0f) - 1);
            return true;
        }
        return this.b(cj2, cq2);
    }

    public float d() {
        return this.i.d() ? 5.0f : 4.5f;
    }

    public void e() {
        this.n();
        if (this.b.a().g()) {
            this.b.a().a();
        } else {
            this.b.a().l();
        }
    }

    private boolean a(cj cj2) {
        boolean bl2;
        zx zx2 = this.a.h.bA();
        boolean bl3 = bl2 = this.d == null && zx2 == null;
        if (this.d != null && zx2 != null) {
            bl2 = zx2.b() == this.d.b() && zx.a(zx2, this.d) && (zx2.e() || zx2.i() == this.d.i());
        }
        return cj2.equals((Object)this.c) && bl2;
    }

    private void n() {
        if (this.a.h == null) {
            return;
        }
        int n2 = this.a.h.bi.c;
        if (n2 != this.j) {
            this.j = n2;
            this.b.a((ff)new iv(this.j));
        }
    }

    public boolean a(bew bew2, bdb bdb2, zx zx2, cj cj2, cq cq2, aui aui2) {
        if (ais.bhd.t(new aQt(cj2))) {
            return false;
        }
        this.n();
        float f2 = (float)(aui2.a - (double)cj2.n());
        float f3 = (float)(aui2.b - (double)cj2.o());
        float f4 = (float)(aui2.c - (double)cj2.p());
        boolean bl2 = false;
        if (!this.a.f.af().a(cj2)) {
            return false;
        }
        if (db.getInstance().fC().ayv()) {
            return false;
        }
        if (this.i != adp.a.e) {
            alz alz2 = bdb2.p(cj2);
            if ((!bew2.av() || bew2.bA() == null) && alz2.c().a((adm)bdb2, cj2, alz2, bew2, cq2, f2, f3, f4)) {
                bl2 = true;
            }
            if (!bl2 && zx2 != null && zx2.b() instanceof yo) {
                yo yo2 = (yo)zx2.b();
                if (!yo2.a((adm)bdb2, cj2, cq2, (wn)bew2, zx2)) {
                    return false;
                }
                eM eM2 = new eM(new aQG(bdb2), new aQt(cj2), new aOI((zw)yo2), cq2.a());
                db.getInstance().getWrapper().getActiveModProfile().passEvent(eM2);
            }
        }
        this.b.a((ff)new ja(cj2, cq2.a(), bew2.bi.h(), f2, f3, f4));
        if (!bl2 && this.i != adp.a.e) {
            if (zx2 == null) {
                return false;
            }
            if (this.i.d()) {
                int n2 = zx2.i();
                int n3 = zx2.b;
                boolean bl3 = zx2.a(bew2, bdb2, cj2, cq2, f2, f3, f4);
                zx2.b(n2);
                zx2.b = n3;
                return bl3;
            }
            return zx2.a(bew2, bdb2, cj2, cq2, f2, f3, f4);
        }
        return true;
    }

    public boolean a(wn wn2, adm adm2, zx zx2) {
        if (ais.bhd.aEV()) {
            return false;
        }
        if (this.i == adp.a.e) {
            return false;
        }
        this.n();
        this.b.a((ff)new ja(wn2.bi.h()));
        int n2 = zx2.b;
        zx zx3 = zx2.a(adm2, wn2);
        if (zx3 != zx2 || zx3 != null && zx3.b != n2) {
            wn2.bi.a[wn2.bi.c] = zx3;
            if (zx3.b == 0) {
                wn2.bi.a[wn2.bi.c] = null;
            }
            return true;
        }
        return false;
    }

    public bew a(adm adm2, nb nb2) {
        if (db.getInstance().fC().ayv()) {
            return new aQ(this.a, adm2, this.b, nb2);
        }
        return new bew(this.a, adm2, this.b, nb2);
    }

    public void a(wn wn2, pk pk2) {
        this.n();
        this.b.a((ff)new in(pk2, in.a.b));
        if (this.i != adp.a.e) {
            wn2.f(pk2);
        }
    }

    public boolean b(wn wn2, pk pk2) {
        this.n();
        this.b.a((ff)new in(pk2, in.a.a));
        return this.i != adp.a.e && wn2.u(pk2);
    }

    public boolean a(wn wn2, pk pk2, auh auh2) {
        this.n();
        aui aui2 = new aui(auh2.c.a - pk2.s, auh2.c.b - pk2.t, auh2.c.c - pk2.u);
        this.b.a((ff)new in(pk2, aui2));
        return this.i != adp.a.e && pk2.a(wn2, aui2);
    }

    public zx a(int n2, int n3, int n4, int n5, wn wn2) {
        yg yg2;
        Object object;
        Object object2;
        yg yg3;
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (asw.isOnSkyblock() && ais2.enableExperimentationSolver.getValue().booleanValue()) {
            ais2.aCM().gK(n3);
        }
        if (aki.bqW) {
            aki.bqW = false;
            return null;
        }
        if (asw.isOnSkyblock() && n4 == 2) {
            ais.bhJ.gd(n4);
        }
        int n6 = n3 + wn2.bk.getBadlionContainer().ZU();
        yg yg4 = wn2.bk.a(n3);
        yg yg5 = null;
        if (n5 == Yj.SWAP.ordinal() && yg4 != null) {
            yg5 = wn2.bk.a(fk.a(wn2.bk.getBadlionContainer(), n2 == 0) + n4);
        }
        fk fk2 = new fk(Yj.fromMinecraftIndex(n5), yg4 != null ? yg4.getBadlionSlot() : null, yg5 != null ? yg5.getBadlionSlot() : null);
        Wrapper.getInstance().getActiveModProfile().passEvent(fk2);
        if (fk2.isCancelled()) {
            return null;
        }
        if (asw.isInDungeon() && ais2.enableTerminalSolver.getValue().booleanValue()) {
            ais2.aCK().gt(n3);
        }
        if (ais2.aCD() && asw.isOnSkyblock() && ais2.aDA().contains(n6) && (n6 >= 9 || wn2.bk instanceof xy && n6 >= 5)) {
            db.minecraft.a(ck.BASS, 0.5f);
            return null;
        }
        try {
            yg3 = wn2.bk.a(n3);
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            yg3 = null;
        }
        if (yg3 != null && ais2.isEnabled() && ais2.craftingPatterns.isTrue() && asw.isOnSkyblock()) {
            object2 = yg3.d();
            if (ais.bhp.a(wn2.bk.getBadlionContainer(), object2 == null ? null : ((zx)object2).getBadlionItemStack(), yg3.d.equals(this.a.h.bi), yg3.a, n5 == 1)) {
                return null;
            }
        }
        if (asw.isOnSkyblock() && yg3 != null && n5 == Yj.QUICK_MOVE.ordinal() && ais2.aCF() && (object2 = wn2.bk) instanceof xy && (object = ais.bhk.a(n3, ais2)) != null && (yg2 = wn2.bk.a((Integer)object)) != null && (yg3.e() || yg2.e())) {
            boolean bl2 = n3 - 36 < 0;
            n4 = (!bl2 ? n3 : (Integer)object) - 36;
            n3 = !bl2 ? (Integer)object : n3;
            n5 = Yj.SWAP.ordinal();
        }
        if (ais.biu.gw(n5)) {
            return null;
        }
        short s2 = wn2.bk.a(wn2.bi);
        object = wn2.bk.a(n3, n4, n5, wn2);
        this.b.a((ff)new ik(n2, n3, n4, n5, (zx)object, s2));
        return object;
    }

    public void a(int n2, int n3) {
        this.b.a((ff)new ij(n2, n3));
    }

    public void a(zx zx2, int n2) {
        if (this.i.d()) {
            this.b.a((ff)new iw(n2, zx2));
        }
    }

    public void a(zx zx2) {
        if (this.i.d() && zx2 != null) {
            this.b.a((ff)new iw(-1, zx2));
        }
    }

    public void c(wn wn2) {
        this.n();
        this.b.a((ff)new ir(ir.a.f, cj.a, cq.a));
        wn2.bU();
    }

    public boolean f() {
        return this.i.e();
    }

    public boolean g() {
        return !this.i.d();
    }

    public boolean h() {
        return this.i.d();
    }

    public boolean i() {
        return this.i.d();
    }

    public boolean j() {
        return this.a.h.au() && this.a.h.m instanceof tp;
    }

    public boolean k() {
        return this.i == adp.a.e;
    }

    public adp.a l() {
        return this.i;
    }

    public boolean m() {
        return this.h;
    }
}

