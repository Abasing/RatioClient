/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.cb;

public class da
extends Ys {
    public static boolean ceL = false;
    private static WJ ceM = db.jd.dY("blc/textures/mod/credits/sponsored_icon.png");

    public da() {
        super(LC.cW("SponsoredByBLC"), "", false, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.registerEvent(a.RENDER_GAME);
        this.registerEvent(a.SERVER_DISCONNECT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && ceL) {
            float f2 = cb.bCT();
            db.iW.aes();
            db.iW.y(1.0 / (double)f2, 1.0 / (double)f2, 1.0);
            db.jl.a(ceM);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            int n2 = 125;
            int n3 = 111;
            db.iY.b(Math.max(0, db.minecraft.UH() - n2 - 6), Math.max(0, db.minecraft.UI() - n3 + 4), 112.0f, 0.0f, n2, n3, n2 + 112, n3);
            db.iW.aet();
        }
        if (event instanceof fI) {
            ceL = false;
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        return false;
    }

    @Override
    public void setEnabled(boolean bl2) {
    }
}

