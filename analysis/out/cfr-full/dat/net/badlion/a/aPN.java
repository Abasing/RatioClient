/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.apm;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bZ;

public class apn {
    private static final Pattern bFu = Pattern.compile("(?:(?<potion>[a-zA-Z ]+ (?:I[XV]|V?I{0,3}) )|(?<powerup>[a-zA-Z ]+ ))(?<timer>\\d{0,2}:?\\d{1,2}:\\d{2})");
    private static final Pattern bFv = Pattern.compile("You have (?<effectCount>[0-9]+) active effects\\. Use \"/effects\" to see them!");
    private List<apm> bFw = new ArrayList<apm>();
    private List<apm> bFx = new ArrayList<apm>();
    private int bFy;
    private static final List<apm> bFz = Arrays.asList(new apm("\u00a7r\u00a7ePotion Effect II", "12:34"), new apm("\u00a7r\u00a7aEnchanting XP Boost III", "1:23:45"));
    private static final List<apm> bFA = Collections.singletonList(new apm("\u00a7r\u00a7bHoming Snowballs", "1:39"));

    public void N(String string, String string2) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.hideNightVisionFromTimers.isTrue() && string.startsWith("\u00a7r\u00a75Night Vision")) {
            return;
        }
        this.a(new apm(string, string2), this.bFw);
    }

    public void O(String string, String string2) {
        this.a(new apm(string, string2), this.bFx);
    }

    private void a(apm apm2, List<apm> list) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.replaceRomanNumerals.isTrue()) {
            apm2.iH(bZ.parseString(apm2.aSM()));
        }
        list.add(apm2);
    }

    public void aSP() {
        this.bFw.clear();
        this.bFx.clear();
        Xl xl2 = db.minecraft.UT().afv().afB();
        StringBuilder stringBuilder = new StringBuilder();
        if (xl2 != null) {
            for (Xl object2 : xl2.ajr()) {
                stringBuilder.append(object2.ajq());
            }
        }
        String string = stringBuilder.toString();
        String string2 = WY.getTextWithoutFormattingCodes(string);
        Matcher matcher = bFu.matcher(string2);
        while (matcher.find()) {
            String string3 = matcher.group("potion");
            if (string3 != null) {
                this.N(string3, matcher.group("timer"));
                continue;
            }
            string3 = matcher.group("powerup");
            if (string3 == null) continue;
            this.O(string3, matcher.group("timer"));
        }
        boolean bl2 = false;
        matcher = bFv.matcher(string2);
        while (!bl2 && matcher.find()) {
            try {
                this.bFy = Integer.parseInt(matcher.group("effectCount"));
                bl2 = true;
            }
            catch (NumberFormatException numberFormatException) {
                this.bFy = 0;
            }
        }
        if (!bl2) {
            this.bFy = 0;
        }
        Collections.sort(this.bFw);
        Collections.sort(this.bFx);
    }

    public List<apm> aSQ() {
        return this.bFw;
    }

    public List<apm> aSR() {
        return this.bFx;
    }

    public static List<apm> aSS() {
        return bFz;
    }

    public static List<apm> aST() {
        return bFA;
    }

    public boolean aSU() {
        return !db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDj().fO(false).isEmpty();
    }

    public int aSV() {
        return this.bFy;
    }
}

