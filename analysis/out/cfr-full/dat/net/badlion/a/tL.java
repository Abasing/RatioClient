/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.tM;
import net.badlion.a.tN;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.misc.replay.effects.impl.Shake;
import net.badlion.clientcommon.mods.misc.replay.effects.impl.Zoom;

public class tL
extends tN {
    public tL() {
        this.p(this.wH());
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    protected zu<?> wH() {
        Ab ab2 = (Ab)new Ab().bT("replay-effects-menu-center-container");
        Shake shake = new Shake(0L, 500L);
        Zoom zoom = new Zoom(0L, 500L);
        ab2.d(shake.getSettings(false));
        ab2.d(zoom.getSettings(false));
        return ((zt)new zt().bT("replay-effects-menu-container")).d(new zu[]{new Aa(LC.b("Effects", new Object[0]), new zu[0]).d(new tM(this)), ab2});
    }
}

