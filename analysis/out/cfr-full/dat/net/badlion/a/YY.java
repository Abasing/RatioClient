/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.II;
import net.badlion.a.JV;
import net.badlion.a.Kc;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.azC;
import net.badlion.a.aza;
import net.badlion.a.gP;
import net.badlion.a.yC;
import net.badlion.a.yw;
import net.badlion.a.yx;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;

public class yy
extends Ay<yy> {
    private final azC roomData;

    public yy(int n2, int n3, azC azC2) {
        this.roomData = azC2;
        this.a(new JV(zw.b.ROW, zw.c.FLEX_START));
        this.s(n2, n3);
        this.O(10.0f);
        this.bT("voice-rounded-element-style");
        this.a(new Kc[]{Kc.MOUSE_DOUBLE_CLICK});
        this.y((zu<?>)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_START))).s((float)n2 / 2.0f, n3)).d((zu)((Ah)((Ah)new Ah(azC2.aLL()).bT("voice-text-content-style")).R(16.0f)).O(12.0f), this.a(azC2)));
        this.y((zu<?>)((zt)((zt)new zt().a(new JV(zw.b.ROW, zw.c.FLEX_END))).s((float)n2 / 2.0f, n3)).d(!azC2.boC() ? null : (zu)((Ae)((Ae)((Ae)new Ae(gP.wl).a(yx.Tn)).p(18.0f, 21.0f)).P(8.0f)).O(12.0f), (zu)((Ah)((Ah)((Ah)new Ah(azC2.boD() + "/" + azC2.boE()).bT("voice-text-content-dim-style")).P(2.0f)).O(12.0f)).Q(0.0f), (zu)((Ae)((Ae)new Ae(gP.yR).p(22.0f, 25.0f)).P(16.0f)).O(12.0f)));
        this.y(new II(LC.b("Double Click to Join", new Object[0]), new String[0]));
        this.nx();
    }

    private zu<?> a(azC azC2) {
        if (azC2.boG()) {
            return (zu)((Ae)((Ae)new Ae(gP.zG).p(21.0f, 21.0f)).R(8.0f)).O(14.0f);
        }
        if (azC2.boF()) {
            return (zu)((Ae)((Ae)new Ae(gP.zF).p(21.0f, 21.0f)).R(8.0f)).O(15.0f);
        }
        return null;
    }

    @Override
    public boolean n(int n2, int n3, int n4) {
        if (yC.TA.aGZ()) {
            new yw(this.roomData).zg();
        } else {
            aza.bnA().a(aHH.a.WARNING, LC.b("Please wait a bit before doing this again!", new Object[0]));
        }
        return true;
    }
}

