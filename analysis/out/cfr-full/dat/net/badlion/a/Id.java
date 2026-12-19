/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.Optional;
import net.badlion.a.AJ;
import net.badlion.a.AM;
import net.badlion.a.AO;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.BW;
import net.badlion.a.Ie;
import net.badlion.a.Kb;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Np;
import net.badlion.a.VL;
import net.badlion.a.WJ;
import net.badlion.a.aAn;
import net.badlion.a.aAo;
import net.badlion.a.aCU;
import net.badlion.a.aHH;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qk;
import net.badlion.a.xa;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Id
extends AM<Id> {
    protected final aAn akf;
    protected final BW BO;
    protected final BW akg;
    protected final xa akh;
    protected final At.a aki = () -> {
        boolean bl2 = this.akf.isFavorite();
        this.akf.bpb().setValue(!bl2);
        if (bl2) {
            this.akh.a(this.akf, false);
        }
    };
    protected final At.a akj = () -> {
        qk qk2 = new qk(xa.RK, LC.b("Are you sure you want to remove this Skin", new Object[0]), LC.b("Yes", new Object[0]), LC.b("No", new Object[0]), new Ie(this));
        db.getInstance().fI().a((yM)qk2, true);
    };
    protected final At.a akk = () -> {
        aAo aAo2 = db.getInstance().fb();
        Runnable runnable = () -> {
            aAn aAn2 = this.akf;
            if (aAo2.c(aAn2)) {
                BufferedImage bufferedImage = aAn2.getImage();
                WJ wJ2 = aAn2.blv();
                this.akg.ce(aAn2.bpa().name());
                this.akg.h(wJ2);
                aAo2.a(bufferedImage, wJ2, aAn2.bpa());
                VL vL2 = db.minecraft.lT();
                db.getInstance().fo().a(vL2.getPlayerUUID(), wJ2, aAn2.bpa() == aAn.a.classic ? "default" : "slim");
                aAo2.a(LC.b("Successfully updated skin to {0}", aAn2.getName()), aHH.a.SUCCESS);
                db.jp.b(() -> {
                    xa xa2 = this.akh;
                    xa2.a(aAn2);
                    xa2.yg().BN();
                    xa2.ya();
                }, 0L);
            } else {
                aAo2.a(LC.b("Failed to update skin to {0}", aAn2.getName()), aHH.a.ERROR);
            }
        };
        Optional<aCU> optional = db.getInstance().eY().bsd().stream().filter(aCU2 -> aCU2.brv() == aNH.HD_SKIN).findFirst();
        if (optional.isPresent()) {
            db.getInstance().fI().a((yM)new qk(LC.b("HD Skin", new Object[0]), LC.b("You currently have an HD skin active.{0}It needs to be disabled before you can use another skin.{0}Disable it?", "\n"), LC.b("Yes, disable", new Object[0]), LC.b("No, cancel", new Object[0]), bl2 -> {
                if (bl2.booleanValue()) {
                    db.getInstance().eY().N((aCU)optional.get());
                    db.jp.l(runnable);
                }
            }), true);
        } else {
            db.jp.l(runnable);
        }
    };
    protected final At.a akl;
    protected zt akm;

    public Id(BW bW2, aAn aAn2, xa xa2) {
        this.akg = bW2;
        this.akf = aAn2;
        this.akh = xa2;
        this.akl = this.akh::ye;
        WJ wJ2 = aAn2.blv();
        this.BO = (BW)this.a(aAn2.bpa()).bT("cosmetics-menu-cosmetic-image");
        if (wJ2 != null) {
            this.BO.h(wJ2);
        }
        this.Gf();
        this.f(() -> {
            if (xa2 != null) {
                xa2.yc().ca(aAn2.getName());
                Id id2 = xa2.yd();
                if (id2 != null) {
                    id2.bU("skin-element-active-outline");
                }
                xa2.a(this);
            }
            this.akg.ce(aAn2.bpa().name());
            this.akg.h(wJ2);
        });
    }

    protected void Gf() {
        ((Id)this.bT("skin-element-skin-container")).od();
        zu[] zuArray = new zu[3];
        zuArray[0] = ((zt)new zt().bT("skin-element-title-container")).d(new zu[]{new Ah(this.akf.getName()).bT("skin-element-title"), ((AJ)new AJ(gP.vG, gP.vG, true, this.akj).bx(true)).bT("skin-element-cross-icon")});
        zuArray[1] = ((zt)new zt().bT("skin-element-skin-preview-container")).d(this.BO);
        this.akm = (zt)((zt)new zt().bT("skin-element-bottom-row")).d(new zu[]{new zt().bT("cosmetics-menu-cosmetic-color-picker-fake"), ((AO)new AO(LC.b("Use", new Object[0])).f(() -> {
            db.getInstance().fn().a(No.CLIENT_SKIN_MENU_USE_CLICKED, new Np().Qr());
            this.akk.onClick();
        })).bT("skin-element-skin-btn"), ((AJ)new AJ(gP.vy, gP.vx, this.akf.isFavorite(), this.aki).bT("skin-element-favorite-icon")).bx(true)});
        zuArray[2] = this.akm;
        this.d(zuArray);
    }

    protected BW a(aAn.a a2) {
        Kb kb2 = db.getInstance().fu().hy();
        float f2 = 1.0f;
        switch (kb2) {
            case SMALL: {
                f2 = -0.1f;
                break;
            }
            case NORMAL: {
                f2 = 25.0f;
                break;
            }
            case LARGE: {
                f2 = 1.5f;
                break;
            }
            case EXTRA_LARGE: {
                f2 = 0.5f;
            }
        }
        boolean bl2 = db.eX();
        return (BW)(bl2 ? new BW(f2, true, kb2 == Kb.SMALL) : new BW(f2, false, kb2 == Kb.SMALL)).ce(a2.name()).bQ(false).bP(true).ay(315.0f).bT("cosmetics-menu-player-preview");
    }

    public void Gi() {
        if (this.akm != null) {
            this.akm.bj(true);
        }
    }
}

