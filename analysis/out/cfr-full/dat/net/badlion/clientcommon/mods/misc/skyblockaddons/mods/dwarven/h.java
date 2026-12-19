/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.XG;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.W;

public class h
extends ait {
    private static final int bMS = -237;
    private static final int bMT = -168;
    private static final int bMU = 236;
    private static final int bMV = 286;

    public h() {
        super("DwarvenMinesMap", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 402.0f, 402.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        UP uP2;
        if (event instanceof fC && this.isEnabled() && !db.minecraft.getGameSettings().agU().ahW() && (uP2 = db.minecraft.UP()) != null) {
            float f2;
            float f3;
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = db.getInstance().fD().isOpen();
            if (bl2) {
                f3 = 0.5f;
                f2 = 0.5f;
            } else {
                f3 = (float)uP2.lO();
                f2 = (float)uP2.lQ();
                f3 = XG.v(f3, -237.0f, 236.0f);
                f2 = XG.v(f2, -168.0f, 286.0f);
                f3 = (f3 - -237.0f) / 473.0f;
                f2 = (f2 - -168.0f) / 454.0f;
            }
            this.aDY();
            db.iW.adZ();
            int n2 = 402;
            f3 *= (float)n2;
            f2 *= (float)n2;
            if (db.jl.c(gP.xS)) {
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                gI.b(0.0f, 0.0f, 0.0f, 0.0f, (float)n2, (float)n2);
            }
            if (db.jl.c(gP.xT)) {
                W.a(ais2.dwarvenMinesMapColor.Ay());
                db.iW.aes();
                db.iW.s(f3, f2, 0.0f);
                db.iW.A(db.minecraft.Vj().WG() + 180.0f, 0.0f, 0.0f, 1.0f);
                gI.b(-7.5f, -10.5f, 0.0f, 0.0f, 15.0f, 21.0f);
                db.iW.aet();
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            db.iW.aea();
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showDwarvenMinesMap.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isDwarvenMines() && !asw.getCurrentLocation().isCrystalHollows();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDwarvenMinesMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Dwarven Mines Map", new Object[0]);
    }
}

