/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Yc;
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
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f;
import net.badlion.clientcommon.util.W;

public class e
extends ait {
    private static final int bMS = 202;
    private static final int bMT = 202;
    private static final int bMU = 621;
    private static final int bMV = 621;
    private transient ais bGf;

    public e() {
        super("Crystal Hollows Map", "", true, new Yv[0]);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 302.0f, 302.0f, 1920, 1080));
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.bGf = this.getActiveModProfile().getSkyblockAddons();
        this.setDynamicallyEnabled();
        super.init();
    }

    @Override
    public boolean isEnabled() {
        asw asw2 = asw.getCurrentLocation();
        return this.bGf.isEnabled() && this.bGf.showCrystalHollowsMap.isTrue() && asw2 != null && asw2.isCrystalHollows();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showCrystalHollowsMap.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Crystal Hollows Map", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        float f2;
        float f3;
        if (!(event instanceof fC) || !this.isEnabled()) {
            return;
        }
        if (db.minecraft.getGameSettings().agU().ahW()) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Yc yc2 = uP2.kA();
        if (yc2 == null) {
            return;
        }
        boolean bl2 = db.getInstance().fD().isOpen();
        if (bl2) {
            f3 = 0.5f;
            f2 = 0.5f;
        } else {
            f3 = (float)uP2.lO();
            f2 = (float)uP2.lQ();
            f3 = (f3 - 202.0f) / 621.0f;
            f2 = (f2 - 202.0f) / 621.0f;
        }
        this.aDY();
        db.iW.adZ();
        int n2 = 302;
        f3 *= (float)n2;
        f2 *= (float)n2;
        if (db.jl.c(gP.xU)) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            gI.b(0.0f, 0.0f, 0.0f, 0.0f, (float)n2, (float)n2);
        }
        if (this.bGf.showCrystalHollowsWaypoints.isTrue() && this.bGf.showCrystalHollowsWaypointOnMap.isTrue() && this.bGf.aDg() != null) {
            for (f.a a2 : this.bGf.aDg().aXO()) {
                if (a2.aXR() == null || a2.aXR().isEmpty() || !db.jl.lZ(a2.aXR())) continue;
                float f4 = a2.getX();
                float f5 = a2.getZ();
                f4 = (f4 - 202.0f) / 621.0f;
                f5 = (f5 - 202.0f) / 621.0f;
                db.iW.aes();
                db.iW.s(f4 *= (float)n2, f5 *= (float)n2, 0.0f);
                gI.b(-10.5f, -10.5f, 0.0f, 0.0f, 25.0f, 25.0f);
                db.iW.aet();
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        if (db.jl.c(gP.xT)) {
            W.a(this.bGf.dwarvenMinesMapColor.Ay());
            db.iW.aes();
            db.iW.s(f3, f2, 0.0f);
            db.iW.A(db.minecraft.Vj().WG() + 180.0f, 0.0f, 0.0f, 1.0f);
            gI.b(-7.5f, -10.5f, 0.0f, 0.0f, 15.0f, 21.0f);
            db.iW.aet();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        db.iW.aea();
        this.aDZ();
        super.onEvent(event);
    }
}

