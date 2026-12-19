/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.Vu;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ajW;
import net.badlion.a.apH;
import net.badlion.a.db;
import net.badlion.a.l;

public class apy
extends apH {
    public apy() {
        super("SkyblockAddonsHealthBar", ajW.BAR);
        this.defaultBox.setPosition(l.BOTTOM_CENTER, 0.4087f, 0.8112f);
    }

    @Override
    protected boolean f(ais ais2) {
        return ais2.showHealthBar.isTrue() && super.f(ais2);
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showHealthBar.setValue(false);
        super.setDisabled();
    }

    @Override
    protected float getValue() {
        int n2 = ais.bhe.aEw();
        int n3 = ais.bhe.aEy();
        int n4 = ais.bhe.aEx();
        float f2 = (float)(n2 + n3) / (float)n4;
        return Math.min(1.0f, f2);
    }

    @Override
    protected float aHH() {
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().changeBarColorForAbsorption.isTrue()) {
            float f2 = (float)ais.bhe.aEy() / (float)ais.bhe.aEx();
            return Math.min(1.0f, f2);
        }
        return 0.0f;
    }

    @Override
    protected WY g(ais ais2) {
        UP uP2 = db.minecraft.UP();
        if (ais2.changeBarColorForPotions.isTrue()) {
            Vu vu2 = db.minecraft.Ve();
            if (uP2.a(vu2.acn())) {
                return WY.DARK_GREEN;
            }
            if (uP2.a(vu2.aco())) {
                return WY.DARK_GRAY;
            }
        }
        return ais2.healthBarColor;
    }

    @Override
    protected WY h(ais ais2) {
        return WY.GOLD;
    }
}

