/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.Ck;
import net.badlion.a.Fe;
import net.badlion.a.Fl;
import net.badlion.a.LC;
import net.badlion.a.aNH;
import net.badlion.a.dP;
import net.badlion.a.db;
import net.badlion.a.ks;
import net.badlion.a.kt;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public abstract class kr
extends yM {
    private final Ck CI;
    private final dP Cy;
    protected final Ay<?> CL;
    protected final Ay<?> CM;

    public kr(boolean bl2, aNH aNH2) {
        String string;
        this.aM(true);
        this.zy().bf(false);
        switch (aNH2) {
            case EMOTE: {
                string = LC.b("Emote", new Object[0]);
                this.Cy = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
                break;
            }
            case SPRAY: {
                string = LC.b("Spray", new Object[0]);
                this.Cy = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid CosmeticMenuType");
            }
        }
        this.Cy.validate();
        this.CI = (Ck)new Ck(bl2, this.Cy, 0, new ks(this)).bT("abstract-cosmetic-wheel-wheel");
        zu[] zuArray = new zu[3];
        zuArray[0] = ((zt)new zt().bT("abstract-cosmetic-wheel-logo-container")).d(new zu[]{new Fl("abstract-cosmetic-wheel").bT("abstract-cosmetic-wheel-logo")});
        zu[] zuArray2 = new zu[2];
        this.CM = (Ay)((Ay)new Ay().bT("abstract-cosmetic-wheel-menu-button")).d(new zu[]{new Ah(LC.b("Menu", new Object[0])).bT("abstract-cosmetic-wheel-menu-text"), new Fe(this.Cy.iR(), string).bT("abstract-cosmetic-wheel-menu-keybind")});
        zuArray2[0] = this.CM;
        this.CL = (Ay)((Ay)new Ay().bT("abstract-cosmetic-wheel-menu-button")).d(new zu[]{new Ah(LC.b("Wheel", new Object[0])).bT("abstract-cosmetic-wheel-menu-text"), new Fe(this.Cy.iQ(), string).bT("abstract-cosmetic-wheel-menu-keybind")});
        zuArray2[1] = this.CL;
        zuArray[1] = ((zt)new zt().bT("abstract-cosmetic-wheel-keybinds-container")).d(zuArray2);
        zuArray[2] = this.CI.CO().bT("abstract-cosmetic-wheel-navigation");
        ((zu)this.CI.CQ().bT("abstract-cosmetic-wheel-center")).d(zuArray);
        this.CI.m(new kt(this));
        this.p(this.CI);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.qA();
        this.qB();
        this.a(new yX(zc.CENTER, 100L));
    }

    @Override
    protected void open() {
        super.open();
        if (this.Cy != null) {
            this.Cy.validate();
        }
    }

    @Override
    public boolean a(char c2, int n2, boolean bl2, boolean bl3) {
        boolean bl4 = super.a(c2, n2, bl2, bl3);
        if (!bl4 && bl2) {
            for (int i2 = 0; i2 < 6; ++i2) {
                if (!this.Cy.R(i2).aa(n2)) continue;
                this.am(this.CI.aN(i2));
                db.getInstance().fI().zW();
                bl4 = true;
                break;
            }
        }
        return bl4;
    }

    protected abstract void qA();

    protected abstract void qB();

    public abstract String aH(String var1);

    public abstract void am(int var1);
}

