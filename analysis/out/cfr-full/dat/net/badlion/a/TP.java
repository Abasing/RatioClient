/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.PP;
import net.badlion.a.Qa;
import net.badlion.a.Qd;
import net.badlion.a.TN;
import net.badlion.a.Uh;
import net.badlion.a.Up;
import net.badlion.a.Wr;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;

class TP {
    private Wr aKt;

    TP(Wr wr2, TN tN2, boolean bl3) {
        Uh uh2 = PP.aGA;
        PP pP2 = db.jd.abS().Tn().dw(uh2.translate("selectWorld.create", new Object[0]));
        pP2.a(uh2.translate("selectWorld.enterSeed", new Object[0]), -6250336, new Qa(-100, 38).TC());
        pP2.a(new Qa(0, 50).TC().Tz(), PP.a.aGI, tN2::dD, tN2.Un());
        pP2.a(() -> uh2.translate("selectWorld.seedInfo", new Object[0]), -6250336, true, new Qa(-100, 75).TC());
        ((Qd)pP2.b(new Qa(-PP.a.aGH.width / 2 - 5, 140).Tz().TC(), PP.a.aGH, new Boolean[]{Boolean.TRUE, Boolean.FALSE}, bl2 -> this.a(uh2, "selectWorld.bonusItems", uh2.translate("options." + (bl2 != false ? "on" : "off"), new Object[0])), tN2::du).Tp()).s(tN2.Ul());
        Qd qd2 = (Qd)pP2.a(uh2.translate("selectWorld.customizeType", new Object[0]), new Qa(PP.a.aGH.width / 2 + 5, 90 + PP.a.aGH.height + 1).Tz().TC(), PP.a.aGH, string -> tN2.e(this.aKt)).Tp();
        qd2.setDisabled(!tN2.Uq());
        Qd qd3 = (Qd)pP2.b(new Qa(PP.a.aGH.width / 2 + 5, 90).Tz().TC(), PP.a.aGH, tN2.Ur(), string -> this.a(uh2, "selectWorld.mapType", (String)string), string -> {
            tN2.dE((String)string);
            qd2.setDisabled(!tN2.Uq());
        }).Tp();
        qd3.s(tN2.Uo());
        String string2 = uh2.translate("generator.minecraft.amplified.info", new Object[0]);
        qd3.b(Up.t(() -> tN2.Up() ? string2 : null));
        ((Qd)pP2.b(new Qa(-PP.a.aGH.width / 2 - 5, 90).Tz().TC(), PP.a.aGH, new Boolean[]{Boolean.TRUE, Boolean.FALSE}, bl2 -> this.a(uh2, "selectWorld.mapFeatures", uh2.translate("options." + (bl2 != false ? "on" : "off"), new Object[0])), tN2::dv).Tp()).s(tN2.Um());
        pP2.a(() -> uh2.translate("selectWorld.mapFeatures.info", new Object[0]), -6250336, true, new Qa(-PP.a.aGH.width, 112).TC());
        pP2.a(uh2.translate("selectWorld.experiments", new Object[0]), new Qa(-PP.a.aGH.width / 2 - 5, 175).Tz().TC(), PP.a.aGH, string -> tN2.h(this.aKt));
        pP2.a(uh2.translate("selectWorld.create", new Object[0]), new Qa(-PP.a.aGH.width / 2 - 5, -28).Tz().TC().TG(), PP.a.aGH, string -> tN2.finish()).Tp().setDisabled(bl3);
        pP2.a(uh2.translate("gui.done", new Object[0]), new Qa(PP.a.aGH.width / 2 + 5, 175).Tz().TC(), PP.a.aGH, string -> db.minecraft.k(wr2));
        pP2.a(uh2.translate("gui.cancel", new Object[0]), new Qa(PP.a.aGH.width / 2 + 5, -28).Tz().TC().TG(), PP.a.aGH, string -> tN2.Us());
        this.aKt = pP2.Tq().dd();
        db.minecraft.k(this.aKt);
    }

    private String a(@NotNull Uh uh2, String string, String string2) {
        return uh2.c(uh2.translate(string, new Object[0]), string2);
    }
}

