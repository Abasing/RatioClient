/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.JV;
import net.badlion.a.LC;
import net.badlion.a.aza;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yJ;
import net.badlion.a.yM;
import net.badlion.a.yv;
import net.badlion.a.yx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;

public class yL
extends yv {
    public yL() {
        int n2 = 355;
        int n3 = 157;
        Ab ab2 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(zw.b.COLUMN, zw.c.FLEX_START))).h(355.0f, 157.0f, 355.0f, 157.0f)).nx()).d(new zu[]{((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).s(355.0f, 0.0f)).v(8.0f, 8.0f)).Q(20.0f)).d((zu)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.SPACE_BETWEEN))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Change Pin", new Object[0])).bT("voice-rounded-element-style")).f(() -> db.getInstance().fI().a((yM)new yJ(LC.b("OK", new Object[0]), string -> {
            aza.bny().ll((String)string);
            this.close();
        }), true))).p(149.0f, 33.0f)).b(yx.Tm)).a(yx.Tl)).nx(), (zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Remove Pin", new Object[0])).bT("voice-rounded-element-style")).f(() -> {
            aza.bny().ll(null);
            this.close();
        })).p(149.0f, 33.0f)).b(yx.Tm)).a(yx.Tl)).nx())});
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

