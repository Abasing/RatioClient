/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.At;
import net.badlion.a.Ay;
import net.badlion.a.II;
import net.badlion.a.Jg;
import net.badlion.a.Ji;
import net.badlion.a.Jj;
import net.badlion.a.Jm;
import net.badlion.a.Jn;
import net.badlion.a.Ks;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.aCN;
import net.badlion.a.aza;
import net.badlion.a.gH;
import net.badlion.a.gM;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.zu;

public class yx {
    public static final int Td = 149;
    public static final int Te = 210;
    public static final int Tf = 33;
    public static final int Tg = 52;
    public static final int Th = 26;
    public static final int Ti = 39;
    public static final int Tj = 12;
    public static final int Tk = 4;
    public static final aCN Tl = new aCN(-14826497);
    public static final aCN Tm = new aCN(-11944737);
    public static final aCN Tn = new aCN(-2342848);
    public static final aCN To = new aCN(-39065);
    public static final aCN Tp = new aCN(-8355712);
    public static final Jj Tq = new Jj(aCN.csq, new aCN(-1437248171), Jj.a.DEFAULT, new Jg(false));
    public static final Jn Tr = new Jn(aCN.afV, Tp, Tl, Tm, aCN.csq, Tl, aCN.csq, aCN.csq);
    public static final int Ts = 54;

    public static AC<?> a(gN gN2, boolean bl2, At.a a2) {
        return yx.a(gN2, bl2, 23, 32, a2);
    }

    public static AC<?> a(gN gN2, boolean bl2, int n2, int n3, At.a a2) {
        Object t2 = ((AC)((AC)((AC)((AC)new AC(gN2).bT("voice-rounded-element-style")).f(a2)).oc()).p(39.0f, 39.0f)).S(n2, n3);
        if (bl2) {
            ((gM)t2).P(12.0f);
        } else {
            ((gM)t2).R(12.0f);
        }
        return (AC)((gH)t2).nx();
    }

    public static Ay<?> a(String string, int n2, At.a a2) {
        AO aO2 = (AO)((AO)((AO)((AO)((AO)((AO)new AO(string).a(new Ji(4.0f))).a(new Jg(2.0f, Tp))).a(aCN.csq)).p(n2, 33.0f)).b(Ks.a.CENTER)).f(a2);
        aO2.Ce().a(new Jm(aCN.afV, MT.ROBOTO_REGULAR, 16));
        aO2.Ce().O(6.0f);
        return (Ay)aO2.nx();
    }

    public static zu<?>[] f(Runnable runnable) {
        aza aza2 = aza.bnA();
        return new zu[]{yx.a(aza2.bnh() ? gP.wg : gP.wf, false, () -> {
            aza2.bnj();
            runnable.run();
        }).y(new II(LC.b("Toggle Mute", new Object[0]), new String[0])), yx.a(aza2.bni() ? gP.wi : gP.wh, false, () -> {
            aza2.bnk();
            runnable.run();
        }).y(new II(LC.b("Toggle Deafen", new Object[0]), new String[0]))};
    }
}

