/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EL;
import net.badlion.a.JV;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aza;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yv;
import net.badlion.a.yx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.util.cx;

public class yJ
extends yv {
    public yJ(String string2, cx<String> cx2) {
        int n2 = 355;
        int n3 = 157;
        cx<String> cx3 = string -> {
            if (string == null) {
                return;
            }
            if ((string = string.trim()).trim().length() < 6) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Room security pin must be at least 6 characters long!", new Object[0]));
                return;
            }
            if (string.trim().length() > 16) {
                aza.bnA().a(aHH.a.ERROR, LC.b("Room security pin must be under 16 characters long!", new Object[0]));
                return;
            }
            cx2.update((String)string);
            this.close();
        };
        EL eL2 = (EL)((EL)new EL((cx<String>)null, cx3).p(217.0f, 33.0f)).nx();
        Ab ab2 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(zw.b.COLUMN, zw.c.FLEX_START))).h(355.0f, 157.0f, 355.0f, 157.0f)).nx()).d(new zu[]{((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).s(355.0f, 0.0f)).v(8.0f, 8.0f)).Q(12.0f)).d((zu)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()), ((zt)((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.SPACE_BETWEEN))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).Q(16.0f)).d(new zu[]{new Ah(LC.b("Enter Pin", new Object[0])).bT("voice-text-content-style"), eL2}), ((zt)((zt)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.CENTER))).s(355.0f, 0.0f)).Z(21.0f)).X(21.0f)).d((zu)((AO)((AO)((AO)((AO)((AO)new AO(string2).bT("voice-rounded-element-style")).f(() -> cx3.update(eL2.Ej().DU()))).p(149.0f, 33.0f)).b(yx.Tm)).a(yx.Tl)).nx())});
        this.p(ab2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

