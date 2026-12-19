/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.apo;
import net.badlion.a.asF;

public enum app {
    RUBY("Ruby", "\u2764", WY.RED),
    AMETHYST("Amethyst", "\u2748", WY.DARK_PURPLE),
    JADE("Jade", "\u2618", WY.GREEN),
    SAPPHIRE("Sapphire", "\u270e", WY.AQUA),
    AMBER("Amber", "\u2e15", WY.GOLD),
    TOPAZ("Topaz", "\u2727", WY.YELLOW),
    JASPER("Jasper", "\u2741", WY.LIGHT_PURPLE),
    OPAL("Opal", "\u2742", WY.WHITE),
    ONYX("Onyx", "\u2623", WY.BLACK),
    CITRINE("Citrine", "\u2618", WY.DARK_RED),
    PERIDOT("Peridot", "\u2618", WY.DARK_GREEN),
    AQUAMARINE("Aquamarine", "\u03b1", WY.DARK_AQUA);

    private final String name;
    private final String character;
    private final WY color;

    private app(String string2, String string3, WY wY2) {
        this.name = string2;
        this.character = string3;
        this.color = wY2;
    }

    public String getName() {
        return this.name;
    }

    public String getCharacter() {
        return this.character;
    }

    public WY getColor() {
        return this.color;
    }

    public static double getGemstoneStats(app app2, apo apo2, asF asF2) {
        if (asF2 == null) {
            return -1.0;
        }
        Map<apo, Map<app, List<String>>> map = ais.bhM.aPg();
        if (map == null || map.isEmpty()) {
            return -1.0;
        }
        Map<app, List<String>> map2 = map.get((Object)apo2);
        if (map2 == null || map.isEmpty()) {
            return -1.0;
        }
        List<String> list = map2.get((Object)app2);
        String string = null;
        if (list != null) {
            for (String string2 : list) {
                if (!string2.startsWith(asF2.name())) continue;
                string = string2.split(":")[1];
            }
        }
        if (string == null) {
            return -1.0;
        }
        try {
            return Double.parseDouble(string);
        }
        catch (NumberFormatException numberFormatException) {
            return -1.0;
        }
    }
}

