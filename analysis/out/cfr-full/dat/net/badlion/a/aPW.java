/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ajU;
import net.badlion.a.ajW;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.l;

public class apw
extends ajU {
    public apw() {
        super("SkyblockAddonsDefenceTextBar", ajW.TEXT);
        this.defaultBox.setPosition(l.BOTTOM_RIGHT, 0.4087f, 0.7345f);
    }

    @Override
    protected boolean f(ais ais2) {
        return ais2.showDefenceText.isTrue() && !asw.isInTheRift();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDefenceText.setValue(false);
        super.setDisabled();
    }

    @Override
    protected String aHI() {
        return String.valueOf(ais.bhe.aEz());
    }

    @Override
    protected WY g(ais ais2) {
        return ais2.defenceTextBarColor;
    }

    @Override
    public String aDP() {
        return LC.b("Defence Number", new Object[0]);
    }
}

