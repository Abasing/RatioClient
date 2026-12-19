/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  wo
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.MC;
import net.badlion.a.Mx;
import net.badlion.a.Wa;
import net.badlion.a.aBP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aCZ;
import net.badlion.a.aEH;
import net.badlion.a.aNH;
import net.badlion.a.aPE;
import net.badlion.a.aPk;
import net.badlion.a.db;
import net.badlion.a.o;
import net.badlion.clientcommon.util.aF;

public class ap {
    @aBP
    public static void initCapes(bbr bbr2) {
        aPE aPE2 = new aPE(bbr2);
        aCX aCX2 = db.getInstance().eY();
        aCX2.bss().a(aPE2);
        aCX2.bst().b(aPE2);
        aCX2.bsz().c(aPE2);
    }

    @aBP
    public static void renderCosmetic(bln bln2, bet bet2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        ap.renderCosmetic(bln2, bet2, f2, f3, f4, f5, f6, f7, f8, new aPE(bln2.g()));
    }

    @aBP
    public static void renderCosmetic(bln bln2, bet bet2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Wa wa2) {
        Object object;
        List<aCU> list;
        boolean bl2;
        boolean bl3 = bl2 = bet2.a() && !bet2.ax() && bet2.a(wo.a) && bet2.k() != null;
        if (bet2.ax()) {
            return;
        }
        if (bet2.controller.cB() && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue()) {
            return;
        }
        boolean bl4 = false;
        List<aCU> list2 = list = bet2.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(bet2.aK());
        if (list != null && !list.isEmpty()) {
            object = ap.a(bet2, bl2);
            ap.a((aCZ)object, bet2, f4);
            ((aCZ)object).a(wa2, bet2.p, bet2.q, bet2.r, f4);
            bl4 = db.getInstance().eY().a(list, (aCZ)object, wa2);
        }
        if (!bl4 && bl2) {
            object = null;
            if (Mx.Ok().Og()) {
                object = Mx.Ok().Oh().Ph();
            }
            if (object == null || !((MC)object).OC() || ((MC)object).OL() == -1) {
                jy jy2 = bet2.k();
                ((aPk)db.minecraft.UM()).bJm().a(jy2);
                aCZ aCZ2 = ap.a(bet2, bl2);
                ap.a(aCZ2, bet2, f4);
                db.getInstance().eY().bss().a(aCZ2, wa2, null);
            }
        }
    }

    public static aCZ a(bet bet2, boolean bl2) {
        aCZ aCZ2 = bet2.cosmeticRenderData;
        if (aCZ2 == null) {
            bet2.cosmeticRenderData = aCZ2 = new aCZ(bet2.getBadlionEntity());
        }
        jy jy2 = bet2.i();
        boolean bl3 = bet2.av();
        boolean bl4 = bet2.q(0) != null;
        boolean bl5 = bet2.q(1) != null;
        boolean bl6 = bet2.q(2) != null;
        boolean bl7 = bet2.q(3) != null;
        boolean bl8 = bet2.l().equals("slim");
        boolean bl9 = bet2.controller.cB() && !bet2.equals(o.cl);
        aCZ2.a(jy2.a(), bl3, bl4, bl5, bl6, bl7, bl8, bl2, false, bl9);
        return aCZ2.g(bet2.s, bet2.t, bet2.u, bet2.p, bet2.q, bet2.r);
    }

    public static void a(aCZ aCZ2, bet bet2, float f2) {
        if (aCZ2.hQ(bet2.W)) {
            return;
        }
        double d2 = bet2.bq + (bet2.bt - bet2.bq) * (double)f2 - (bet2.p + (bet2.s - bet2.p) * (double)f2);
        double d3 = bet2.br + (bet2.bu - bet2.br) * (double)f2 - (bet2.q + (bet2.t - bet2.q) * (double)f2);
        double d4 = bet2.bs + (bet2.bv - bet2.bs) * (double)f2 - (bet2.r + (bet2.u - bet2.r) * (double)f2);
        float f3 = bet2.aJ + (bet2.aI - bet2.aJ) * f2;
        float f4 = bet2.bn + (bet2.bo - bet2.bn) * f2;
        double d5 = bet2.L + (bet2.M - bet2.L) * f2;
        float f5 = bet2.aL + (bet2.aK - bet2.aL) * f2;
        float f6 = bet2.B + (bet2.z - bet2.B) * f2;
        aCZ2.a(d2, d3, d4, f3, f4, d5, bet2.v, bet2.w, bet2.x, bet2.aJ, bet2.aI, f5, f6);
    }

    public static void b(wn wn2, float f2) {
        if (wn2.I) {
            return;
        }
        if (aEH.a(wn2.aK(), false, true) == 0) {
            return;
        }
        if (!db.getInstance().eY().v(wn2.getBadlionEntity())) {
            return;
        }
        if (wn2 == ave.A().h && db.minecraft.getGameSettings().ahf() == 0) {
            return;
        }
        ap.c(wn2, f2);
    }

    public static void c(wn wn2, float f2) {
        List<aCU> list = wn2.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(wn2.aK());
        pk pk2 = ave.A().af().c;
        if (pk2 == null) {
            if (ave.A().h == null) {
                return;
            }
            pk2 = ave.A().h;
        }
        if (wn2.h(pk2) > 4096.0) {
            return;
        }
        if (aEH.w(wn2.getBadlionEntity())) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            aCU aCU2 = null;
            boolean bl2 = db.getInstance().eY().a(aNH.INSIDER_NAMETAG_ICON, wn2.aK());
            for (aCU aCU3 : list) {
                if (aCU3.Tw()) continue;
                switch (aCU3.brv()) {
                    case INSIDER_NAMETAG_ICON: {
                        aCU2 = aCU3;
                        break;
                    }
                    case BLC_NAMETAG_ICON: {
                        if (aCU2 != null) break;
                        aCU2 = aCU3;
                        break;
                    }
                    case SUPPORTER_PASS_ICON: {
                        if (bl2 || !db.getInstance().eY().Q(aCU3)) break;
                        int n2 = wn2.b(1.0f);
                        if (wn2.at()) {
                            n2 = 0xF000F0;
                        }
                        db.getInstance().eY().bsJ().a(wn2.getBadlionEntity(), f2, aCU3, n2);
                    }
                }
            }
            if (aCU2 != null) {
                if (bl2 && aCU2.brv() == aNH.INSIDER_NAMETAG_ICON) {
                    aCU2 = aCX.csD;
                }
                if (!db.kG.a(null)) {
                    if (db.getInstance().eY().Q(aCU2)) {
                        int n3 = wn2.b(1.0f);
                        if (wn2.at()) {
                            n3 = 0xF000F0;
                        }
                        db.getInstance().eY().bsJ().a(wn2.getBadlionEntity(), f2, aCU2, n3);
                    }
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
        }
    }

    public static void d(wn wn2, float f2) {
        List<aCU> list = wn2.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(wn2.aK());
        pk pk2 = ave.A().af().c;
        if (pk2 == null) {
            if (ave.A().h == null) {
                return;
            }
            pk2 = ave.A().h;
        }
        if (wn2.ax() || wn2.h(pk2) > 4096.0) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            for (aCU aCU2 : list) {
                if (aCU2.Tw() || aCU2.brv() != aNH.INSIDER_NAMETAG_MESSAGE) continue;
                db.getInstance().eY().bsI().a(wn2.getBadlionEntity(), f2, aCU2, aF.cGd.y << 16 | aF.cGd.x);
                break;
            }
        }
    }
}

