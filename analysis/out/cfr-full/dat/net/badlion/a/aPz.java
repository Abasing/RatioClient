/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ajW;
import net.badlion.a.apH;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.l;

public class apz
extends apH {
    public apz() {
        super("SkyblockAddonsHealthTextBar", ajW.TEXT);
        this.defaultBox.setPosition(l.BOTTOM_CENTER, 0.9133f, 0.7345f);
    }

    @Override
    protected boolean f(ais ais2) {
        return ais2.showHealthText.isTrue() && super.f(ais2);
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showHealthText.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHI() {
        UP uP2 = db.minecraft.UP();
        if (asw.isInTheRift()) {
            return (int)uP2.Xs() + "/" + (int)uP2.YB();
        }
        int n2 = ais.bhe.aEw() + ais.bhe.aEy();
        return n2 + "/" + ais.bhe.aEx();
    }

    @Override
    protected WY g(ais ais2) {
        return ais2.healthTextBarColor;
    }

    @Override
    public String aDP() {
        return LC.b("Health Number", new Object[0]);
    }
}

