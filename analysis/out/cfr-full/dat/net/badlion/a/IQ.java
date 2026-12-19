/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Gp;
import net.badlion.a.aHH;
import net.badlion.a.dE;
import net.badlion.a.dS;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.zp;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class iq
extends yM {
    private final zt Bc;
    private final zt Bd;
    private final List<Gp> Be = new ArrayList<Gp>();
    private zp Bf;
    private boolean Bg;
    private boolean Bh;
    private dS Bi;

    public iq() {
        this.aI(false);
        this.aG(false);
        this.aH(false);
        this.aP(true);
        this.Bi = db.getInstance().fu().hF();
        zu[] zuArray = new zu[1];
        this.Bd = (zt)((zt)new zt().bT("notification-menu-column")).l(this.Be);
        zuArray[0] = this.Bd;
        this.Bc = (zt)((zt)new zt().bT("notification-menu")).d(zuArray);
        this.p(this.Bc);
        if (this.Bi == dS.BOTTOM_LEFT || this.Bi == dS.BOTTOM_RIGHT) {
            this.Bd.bT("notification-menu-bottom");
        }
        if (this.Bi == dS.TOP_RIGHT || this.Bi == dS.BOTTOM_RIGHT) {
            this.Bd.bT("notification-menu-right");
        }
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void I(int n2, int n3) {
        super.I(n2, n3);
        if (this.Bf != null) {
            this.Bf.ao(db.minecraft.UH() - 100);
        }
    }

    @Override
    public void tick() {
        dE dE2 = db.getInstance().fu();
        boolean bl2 = false;
        boolean bl3 = dE2.hH().booleanValue();
        boolean bl4 = dE2.hG().booleanValue();
        dS dS2 = dE2.hF();
        if (bl4 != this.Bh || bl3 != this.Bg) {
            for (zu zu2 : this.Be) {
                zu2.bU("notification-element-rounded");
                zu2.bU("notification-element-outline");
                zu2.bU("notification-element-outline-squared");
                if (bl4) {
                    zu2.bT("notification-element-rounded");
                }
                if (bl3) {
                    if (bl4) {
                        zu2.bT("notification-element-outline");
                    } else {
                        zu2.bT("notification-element-outline-squared");
                    }
                }
                zu2.nx();
            }
            this.Bh = bl4;
            this.Bg = bl3;
            bl2 = true;
        }
        if (dS2 != this.Bi) {
            if (dS2 == dS.BOTTOM_LEFT || dS2 == dS.BOTTOM_RIGHT) {
                if (!this.Bd.getClasses().contains("notification-menu-bottom")) {
                    this.Bd.bT("notification-menu-bottom");
                }
            } else {
                this.Bd.bU("notification-menu-bottom");
            }
            if (dS2 == dS.TOP_RIGHT || dS2 == dS.BOTTOM_RIGHT) {
                if (!this.Bd.getClasses().contains("notification-menu-right")) {
                    this.Bd.bT("notification-menu-right");
                }
            } else {
                this.Bd.bU("notification-menu-right");
            }
            this.Bi = dS2;
            bl2 = true;
        }
        if (bl2) {
            this.Bc.Bl();
        }
        super.tick();
    }

    public void a(aHH aHH2) {
        Gp gp2 = this.b(aHH2);
        if (this.Bh) {
            gp2.bT("notification-element-rounded");
        }
        if (this.Bg) {
            if (this.Bh) {
                gp2.bT("notification-element-outline");
            } else {
                gp2.bT("notification-element-outline-squared");
            }
        }
        this.Be.add(gp2);
        this.Bd.y(gp2);
        gp2.k(this);
        this.Bd.Bl();
    }

    public void a(Gp gp2) {
        this.Bd.x(gp2);
        gp2.rE();
        this.Be.remove(gp2);
        this.Bd.Bl();
    }

    protected Gp b(aHH aHH2) {
        if (db.eX()) {
            return new Gp("lite", aHH2);
        }
        return new Gp(aHH2);
    }
}

