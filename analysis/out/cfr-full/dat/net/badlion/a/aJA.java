/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.UW;
import net.badlion.a.Vg;
import net.badlion.a.Vq;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aRe;
import net.badlion.a.aRg;
import net.badlion.a.aRh;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;
import org.jetbrains.annotations.NotNull;

public class aja
implements Vq.a {
    @Override
    public String getCommandName() {
        return "price";
    }

    @Override
    public int abK() {
        return 0;
    }

    @Override
    public String abL() {
        return "/" + this.getCommandName();
    }

    @Override
    public List<String> abM() {
        return Collections.singletonList("worth");
    }

    @Override
    public void i(String[] stringArray) {
        UP uP2 = db.minecraft.UP();
        Vg vg2 = uP2.YD();
        if (vg2.isEmpty()) {
            Xl xl2 = ab.a((Object)((Object)WY.AQUA) + "[BLC] " + (Object)((Object)WY.WHITE) + "You must be holding an item to use this command!", WY.WHITE);
            db.minecraft.UP().f(xl2);
            return;
        }
        aRh aRh2 = ais.bgX.a(vg2.aaN(), new aRe().id(true));
        if (aRh2 == null) {
            Xl xl3 = ab.a((Object)((Object)WY.AQUA) + "[BLC] " + (Object)((Object)WY.WHITE) + "Failed to calculate item's worth!", WY.WHITE);
            db.minecraft.UP().f(xl3);
            return;
        }
        Xl xl4 = ab.a((Object)((Object)WY.AQUA) + "[BLC] " + (Object)((Object)WY.GRAY) + "Price Analysis (Total: $" + (Object)((Object)WY.GOLD) + String.format(Locale.ROOT, "%,.0f", aRh2.ceJ) + (Object)((Object)WY.GRAY) + ")", WY.WHITE);
        db.minecraft.UP().f(xl4);
        int n2 = vg2.getStackSize();
        if (n2 > 1) {
            xl4 = ab.a((Object)((Object)WY.AQUA) + "[BLC] " + (Object)((Object)WY.GRAY) + "Stack Price (Total: $" + (Object)((Object)WY.GOLD) + String.format(Locale.ROOT, "%,.0f", aRh2.ceJ * (double)n2) + (Object)((Object)WY.GRAY) + ")", WY.WHITE);
            db.minecraft.UP().f(xl4);
        }
        ArrayList<aRg> arrayList = new ArrayList<aRg>(aRh2.cZe.keySet());
        EnumMap<aRg, Double> enumMap = new EnumMap<aRg, Double>(aRg.class);
        for (aRg aRg4 : arrayList) {
            double d2 = 0.0;
            for (aRh.a a4 : aRh2.cZe.get((Object)aRg4)) {
                d2 += a4.cZh;
            }
            enumMap.put(aRg4, d2);
        }
        arrayList.sort((aRg2, aRg3) -> {
            double d2 = (Double)enumMap.get(aRg2);
            double d3 = (Double)enumMap.get(aRg3);
            return Double.compare(d3, d2);
        });
        for (aRg aRg4 : arrayList) {
            xl4 = ab.a((Object)((Object)WY.LIGHT_PURPLE) + asA.kg(aRg4.name()) + (Object)((Object)WY.GRAY) + ": $" + (Object)((Object)WY.GOLD) + String.format(Locale.ROOT, "%,.0f", enumMap.get((Object)aRg4)), WY.WHITE);
            List<aRh.a> list = aRh2.cZe.get((Object)aRg4);
            list.sort((a2, a3) -> Double.compare(a3.cZh, a2.cZh));
            StringBuilder stringBuilder = new StringBuilder();
            for (aRh.a a4 : list) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("\n");
                }
                stringBuilder.append((Object)WY.WHITE);
                stringBuilder.append(asA.kg(a4.cZg));
                stringBuilder.append((Object)WY.GRAY);
                if (a4.count != 1) {
                    stringBuilder.append(" x");
                    stringBuilder.append(a4.count);
                }
                stringBuilder.append(": $");
                stringBuilder.append((Object)WY.GOLD);
                stringBuilder.append(String.format(Locale.ROOT, "%,.0f", a4.cZh));
            }
            xl4.c(xl4.ajw().c(UW.a.SHOW_TEXT, ab.mp(stringBuilder.toString())));
            db.minecraft.UP().f(xl4);
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        return asw.isOnSkyblock();
    }
}

