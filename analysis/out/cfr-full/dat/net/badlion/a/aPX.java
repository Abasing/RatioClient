/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ajU;
import net.badlion.a.ajW;
import net.badlion.a.db;
import net.badlion.a.l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;

public class apx
extends ajU {
    private transient int bMa;
    private transient int max;

    public apx() {
        super("Drill Fuel Bar", ajW.BAR);
        this.defaultBox.setPosition(l.MIDDLE_RIGHT, 0.4087f, 0.8112f);
    }

    @Override
    protected boolean f(ais ais2) {
        return ais2.aDb().isEnabled() && ais2.aDb().aXW() == DwarvenMinesScoreboard.DrillDisplayMode.MOVEABLE_BAR;
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.aDb().b(DwarvenMinesScoreboard.DrillDisplayMode.PROGRESS_BAR);
        super.setDisabled();
    }

    @Override
    protected float getValue() {
        return (float)this.bMa / (float)this.max;
    }

    @Override
    protected WY g(ais ais2) {
        return WY.DARK_GREEN;
    }

    public void gx(int n2) {
        this.bMa = n2;
    }

    public void gy(int n2) {
        this.max = n2;
    }

    @Override
    public String aDP() {
        return LC.b("Drill Fuel Display", new Object[0]);
    }
}

