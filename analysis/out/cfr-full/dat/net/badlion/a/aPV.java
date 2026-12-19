/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ajU;
import net.badlion.a.ajW;
import net.badlion.a.db;
import net.badlion.a.l;

public class apv
extends ajU {
    public apv() {
        super("SkyblockAddonsDefencePercentageBar", ajW.TEXT);
        this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.4087f, 0.6755f);
    }

    @Override
    protected boolean f(ais ais2) {
        return ais2.showDefencePercentage.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDefencePercentage.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHI() {
        double d2 = ais.bhe.aEz();
        double d3 = d2 / 100.0 / (d2 / 100.0 + 1.0) * 100.0;
        BigDecimal bigDecimal = new BigDecimal(d3).setScale(1, RoundingMode.HALF_UP);
        return bigDecimal + "%";
    }

    @Override
    protected WY g(ais ais2) {
        return ais2.defencePercentageBarColor;
    }

    @Override
    public String aDP() {
        return LC.b("Defence Percentage", new Object[0]);
    }
}

