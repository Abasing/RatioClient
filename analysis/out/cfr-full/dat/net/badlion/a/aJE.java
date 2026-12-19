/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UW;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.alH;
import net.badlion.a.amb;
import net.badlion.a.amh;
import net.badlion.a.amq;
import net.badlion.a.amr;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class aje {
    public static Xl a(amb amb2, String string, WY wY2) {
        String string2 = (Object)((Object)WY.RED) + LC.b("NO", new Object[0]);
        String string3 = (Object)((Object)WY.GREEN) + LC.b("YES", new Object[0]);
        return ab.a(amb2.aMm(), wY2).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Room Id: {0}", (Object)((Object)WY.YELLOW) + string) + "\n" + LC.b("Route Name: {0}", (Object)((Object)WY.YELLOW) + amb2.aMm()) + "\n" + LC.b("AOTE needed: {0}", amb2.aMl().aMS() ? string3 : string2) + "\n" + LC.b("Etherwarp needed: {0}", amb2.aMl().aMR() ? string3 : string2) + "\n" + LC.b("Pickaxe needed: {0}", amb2.aMl().aML().getFullDisplayString()) + "\n" + LC.b("Pearls Needed: {0}", amb2.aMl().aMT() ? string3 : string2)));
    }

    public static Xl a(String string, alH alH2) {
        Xl xl2 = ab.mp("");
        if (string == null) {
            xl2.s(ab.a("null", WY.GRAY));
            return xl2;
        }
        boolean bl2 = true;
        for (String string2 : string.split(";")) {
            if (!bl2) {
                xl2.s(ab.a(";", WY.GRAY));
            }
            bl2 = false;
            amr amr2 = amr.hO(string2);
            if (amr2 == null) {
                xl2.s(ab.a(string2, WY.RED));
                continue;
            }
            Optional<amh> optional = amr2.a(ais.biq);
            if (optional.isPresent()) {
                xl2.s(aje.a(optional.get().aMW(), alH2.aLM(), WY.AQUA));
            } else {
                xl2.s(ab.a(amr2.aNe(), WY.RED).b(UW.a.SHOW_TEXT, ab.mp(LC.b("Unable to find route!", new Object[0]))));
            }
            xl2.s(ab.a(":", WY.WHITE));
            xl2.s(ab.a(String.valueOf(amr2.aNf()), WY.YELLOW));
        }
        return xl2;
    }

    public static Xl a(amq.a a2) {
        String string = a2.text;
        if (string.length() > 50) {
            string = string.substring(0, 47) + (Object)((Object)WY.GRAY) + "...";
        }
        return ab.mr(string).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Name: {0}", a2.text) + "\n" + LC.b("X: {0}", Math.round(a2.pos.x)) + "\n" + LC.b("Y: {0}", Math.round(a2.pos.y)) + "\n" + LC.b("Z: {0}", Math.round(a2.pos.z))));
    }

    public static String gw(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl2 = true;
        for (String string2 : string.split(";")) {
            amr amr2;
            if (!bl2) {
                stringBuilder.append(";");
            }
            bl2 = false;
            if (!string2.contains(":")) {
                string2 = string2 + ":0";
            }
            UP uP2 = db.minecraft.UP();
            String string3 = uP2.getName() + "-" + string2;
            amr amr3 = amr.hO(string2);
            if (amr3 != null && !amr3.a(ais.biq).isPresent() && (amr2 = amr.hO(string3)) != null && amr2.a(ais.biq).isPresent()) {
                string2 = string3;
            }
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }
}

