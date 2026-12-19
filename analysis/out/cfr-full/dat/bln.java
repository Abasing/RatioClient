/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aba
 *  auk
 *  bia
 *  bkt
 *  bkx
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  wo
 */
import net.badlion.a.LC;
import net.badlion.a.LH;
import net.badlion.a.Wr;
import net.badlion.a.aDh;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aPJ;
import net.badlion.a.abL;
import net.badlion.a.afR;
import net.badlion.a.agf;
import net.badlion.a.ap;
import net.badlion.a.db;
import net.badlion.a.fF;
import net.badlion.a.o;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.a;
import net.badlion.clientcommon.util.aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bln
extends bjl<bet> {
    private static final Logger LOGGER = LogManager.getLogger(bln.class);
    private static boolean sentNotification = false;
    public boolean a;

    public bln(biu biu2) {
        this(biu2, false);
    }

    public bln(biu biu2, boolean bl2) {
        super(biu2, new bbr(0.0f, bl2), 0.5f);
        this.a = bl2;
        this.a(new aPJ(this));
        this.a(new bkx((bjl)this));
        this.a(new bky(this));
        this.a(new bko(this));
        this.a(new bkt(this));
        this.a(new bkp(this));
        this.a(new bks(this.g().e));
    }

    public bbr g() {
        return (bbr)super.b();
    }

    @Override
    public void a(bet bet2, double d2, double d3, double d4, float f2, float f3) {
        boolean bl2 = aF.cFR;
        if (!bl2 && bet2.controller.a(bet2, this, d2, d3, d4, f3, this.canRenderName(bet2))) {
            return;
        }
        if (!bl2) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new fF(bet2.getBadlionEntity(), d2, d3, d4));
            ap.d(bet2, f3);
            if (!this.i) {
                db.getInstance().getWrapper().getActiveModProfile().getLevelHead().a(bet2.getBadlionEntity(), f3);
            }
        }
        double d5 = bet2.P + (bet2.s - bet2.P) * (double)f3;
        double d6 = bet2.Q + (bet2.t - bet2.Q) * (double)f3;
        double d7 = bet2.R + (bet2.u - bet2.R) * (double)f3;
        db.getInstance().getWrapper().getActiveModProfile().getTeamMarker().a(bet2.aK(), d5, d6, d7);
        if (!bet2.cc() || this.b.c == bet2) {
            double d8 = d3;
            if (bet2.av() && !(bet2 instanceof bew)) {
                d8 = d3 - 0.125;
            }
            this.d(bet2);
            if (!aF.cFR) {
                bfl.l();
                bfl.a(770, 771, 1, 0);
            }
            int n2 = aF.cFW.cBs;
            LH.f(bet2.aK());
            super.a(bet2, d2, d8, d4, f2, f3);
            this.preventStackPositionCrash(n2);
            if (!aF.cFR) {
                bfl.k();
            }
            LH.f(null);
        }
    }

    private void preventStackPositionCrash(int n2) {
        if (n2 != aF.cFW.cBs) {
            while (n2 < aF.cFW.cBs) {
                aF.glPopMatrix();
            }
            if (!sentNotification) {
                LOGGER.error("GLManager Stack Position is not correct {} {} manually popping, Hypixel Data: {}", (Object)n2, (Object)aF.cFW.cBs, (Object)db.iS.bEb());
                sentNotification = true;
                db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Advanced FPS Boost", new Object[0])).lN(LC.b("An error occurred rendering with Advanced FPS Boost, please submit a bug report!", new Object[0])).aC(10000L).byS());
            }
        }
    }

    private void d(bet bet2) {
        bbr bbr2 = this.g();
        if (bet2.v()) {
            bbr2.a(false);
            bbr2.e.j = true;
            bbr2.f.j = true;
        } else {
            zx zx2 = bet2.bi.h();
            bbr2.a(true);
            bbr2.f.j = bet2.a(wo.g);
            bbr2.v.j = bet2.a(wo.b);
            bbr2.c.j = bet2.a(wo.e);
            bbr2.d.j = bet2.a(wo.f);
            bbr2.a.j = bet2.a(wo.c);
            bbr2.b.j = bet2.a(wo.d);
            bbr2.l = 0;
            bbr2.o = false;
            bbr2.n = bet2.av();
            if (zx2 == null) {
                bbr2.m = 0;
            } else {
                bbr2.m = 1;
                if (bet2.bR() > 0) {
                    aba aba2 = zx2.m();
                    if (aba2 == aba.d) {
                        bbr2.m = 3;
                    } else if (aba2 == aba.e) {
                        bbr2.o = true;
                    }
                }
            }
        }
        if (o.cl == null) {
            aPJ.a(bbr2, false);
        }
    }

    public boolean canRenderName(bet bet2, boolean bl2) {
        if ((db.getInstance().getWrapper().getActiveModProfile().getNameTags().awE() || bl2) && bet2 == ave.A().h && !bet2.f(bet2)) {
            Wr wr2 = db.minecraft.US();
            return wr2 == null || !wr2.afJ().isInventoryType();
        }
        return super.a(bet2);
    }

    public boolean canRenderName(bet bet2) {
        return this.canRenderName(bet2, false);
    }

    @Override
    protected jy a(bet bet2) {
        return bet2.i();
    }

    @Override
    public void C_() {
        bfl.b(0.0f, 0.1875f, 0.0f);
    }

    @Override
    protected void a(bet bet2, float f2) {
        float f3 = 0.9375f;
        bfl.a(f3, f3, f3);
    }

    @Override
    protected void a(bet bet2, double d2, double d3, double d4, String string, float f2, double d5) {
        auo auo2;
        auk auk2;
        if (!agf.shouldRenderNameTags()) {
            return;
        }
        if (d5 < 100.0 && (auk2 = (auo2 = bet2.cp()).a(2)) != null) {
            aum aum2 = auo2.c(bet2.e_(), auk2);
            db.kG.cfr_renamed_0(true);
            this.a(bet2, aum2.c() + " " + auk2.d(), d2, d3, d4, 64);
            db.kG.cfr_renamed_0(false);
            d3 += (double)((float)this.c().a * 1.15f * f2);
        }
        super.a(bet2, d2, d3, d4, string, f2, d5);
    }

    public void b(bet bet2) {
        float f2 = 1.0f;
        bfl.c(f2, f2, f2);
        bbr bbr2 = this.g();
        this.d(bet2);
        if (!aF.cFR) {
            bfl.l();
        }
        bbr2.p = 0.0f;
        bbr2.n = false;
        bbr2.q = false;
        bbr2.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, bet2);
        bbr2.a();
        bfl.k();
        if (abL.g(bet2.getBadlionEntity())) {
            aPJ.a(bbr2, true);
            db.getInstance().fc().b(this.a, 655360, 0);
        }
        net.badlion.clientcommon.hooks.a.a(bet2.getBadlionEntity(), aDh.a.RIGHT);
    }

    public void c(bet bet2) {
        float f2 = 1.0f;
        bfl.c(f2, f2, f2);
        bbr bbr2 = this.g();
        this.d(bet2);
        if (!aF.cFR) {
            bfl.l();
        }
        bbr2.n = false;
        bbr2.p = 0.0f;
        bbr2.a(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f, bet2);
        bbr2.b();
        bfl.k();
        if (abL.g(bet2.getBadlionEntity())) {
            aPJ.a(bbr2, true);
            db.getInstance().fc().c(this.a, 655360, 0);
        }
        net.badlion.clientcommon.hooks.a.a(bet2.getBadlionEntity(), aDh.a.LEFT);
    }

    @Override
    protected void a(bet bet2, double d2, double d3, double d4) {
        if (bet2.ai() && bet2.bJ()) {
            super.a(bet2, d2 + (double)bet2.by, d3 + (double)bet2.bZ, d4 + (double)bet2.bz);
        } else {
            super.a(bet2, d2, d3, d4);
        }
    }

    @Override
    protected void a(bet bet2, float f2, float f3, float f4) {
        if (bet2.ai() && bet2.bJ()) {
            bfl.b(bet2.ce(), 0.0f, 1.0f, 0.0f);
            bfl.b(this.b(bet2), 0.0f, 0.0f, 1.0f);
            bfl.b(270.0f, 0.0f, 1.0f, 0.0f);
        } else {
            super.a(bet2, f2, f3, f4);
        }
    }

    public boolean shouldRender(bet bet2, bia bia2, double d2, double d3, double d4) {
        afR afR2 = db.getInstance().fC();
        if (afR2.ayv() && afR2.wr().w(bet2.aK())) {
            return false;
        }
        return super.a(bet2, bia2, d2, d3, d4);
    }

    @Override
    public /* synthetic */ boolean a(pr pr2) {
        return this.canRenderName((bet)pr2);
    }

    @Override
    public /* synthetic */ bbo b() {
        return this.g();
    }

    @Override
    public /* synthetic */ boolean b(pk pk2) {
        return this.canRenderName((bet)pk2);
    }

    @Override
    public /* synthetic */ boolean a(pk pk2, bia bia2, double d2, double d3, double d4) {
        return this.shouldRender((bet)pk2, bia2, d2, d3, d4);
    }
}

