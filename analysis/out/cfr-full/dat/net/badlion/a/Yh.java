/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.JV;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yv;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;

public class yH
extends yv {
    public yH(String string) {
        int n2 = 355;
        int n3 = 157;
        Ab ab2 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(zw.b.COLUMN, zw.c.SPACE_BETWEEN))).s(355.0f, 157.0f)).nx()).d(new zu[]{((zt)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).K(1.0f)).N(38.0f)).v(8.0f, 8.0f)).Bb()).y((zu<?>)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))), ((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.CENTER))).K(1.0f)).r(0.0f, 157.0f)).Bb()).y((zu)((Ah)((Ah)((Ah)((Ah)new Ah(string).bT("voice-text-content-style")).N(true)).a(Ah.a.HALF, Ah.a.ZERO)).R(66.0f)).P(66.0f)), (zu)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).K(1.0f)).N(38.0f)});
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

