/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asl;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fN;
import net.badlion.a.fT;

public class ask
extends aiP {
    private static final Pattern bWt = Pattern.compile("(\\d+) (\\w+) Essence");
    private static final Pattern bWu = Pattern.compile("^(\\w+) found a (\\w+) Essence");
    private static final Pattern[] bWv = new Pattern[]{Pattern.compile("\\[Bazaar\\] Sold (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins!"), Pattern.compile("\\[Bazaar\\] Sell Offer Setup! (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins\\.")};
    private static final Pattern[] bWw = new Pattern[]{Pattern.compile("\\[Bazaar\\] Bought (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins!"), Pattern.compile("\\[Bazaar\\] Cancelled! Refunded (?<amt>[\\d,]+)x (?<type>\\w+) Essence from cancelling Sell Offer!"), Pattern.compile("\\[Bazaar\\] Claimed (?<amt>[\\d,]+)x (?<type>\\w+) Essence worth [\\d,.]+ coins bought for [\\d,.]+ each!")};
    private int bWx;
    private asl bWy;
    private int bWz;
    private long bWA = 0L;

    public int b(asl asl2) {
        return ais.bhq.aFe().aFh().getOrDefault((Object)asl2, 0);
    }

    @aiG
    private void e(fT fT2) {
        Vg vg2;
        Object object;
        Object object2;
        if (!ais.aCv()) {
            return;
        }
        ais.bhA.iA("Essence").ifPresent(apl2 -> {
            for (Map.Entry<String, String> entry : apl2.entrySet()) {
                try {
                    asl asl2 = asl.fromName(entry.getKey());
                    int n2 = Integer.parseInt(entry.getValue().replace(",", ""));
                    this.b(asl2, n2);
                }
                catch (NumberFormatException numberFormatException) {}
            }
        });
        Wr wr2 = db.minecraft.US();
        if (wr2 != null && wr2.afN() && wr2.afP().ZQ().equals("Your Essence")) {
            object2 = wr2.afP().cJ(10);
            object = wr2.afP().cJ(12);
            vg2 = wr2.afP().cJ(14);
            Vg vg3 = wr2.afP().cJ(16);
            Vg vg4 = wr2.afP().cJ(28);
            Vg vg5 = wr2.afP().cJ(30);
            Vg vg6 = wr2.afP().cJ(32);
            Vg vg7 = wr2.afP().cJ(34);
            this.b(asl.WITHER, this.ac((Vg)object2));
            this.b(asl.SPIDER, this.ac((Vg)object));
            this.b(asl.UNDEAD, this.ac(vg2));
            this.b(asl.DRAGON, this.ac(vg3));
            this.b(asl.GOLD, this.ac(vg4));
            this.b(asl.DIAMOND, this.ac(vg5));
            this.b(asl.ICE, this.ac(vg6));
            this.b(asl.CRIMSON, this.ac(vg7));
        }
        if (wr2 != null && wr2.afN() && wr2.afP().ZQ().endsWith("Essence Shop")) {
            object2 = wr2.afP().ZQ().replace("Essence Shop", "").trim();
            object = asl.fromName((String)object2);
            vg2 = wr2.afP().cJ(4);
            this.b((asl)((Object)object), this.b(vg2, (String)object2));
        }
        if (wr2 != null && wr2.afN() && wr2.afP().ZQ().startsWith("Essence \u279c ")) {
            object2 = wr2.afP().ZQ().replace("Essence \u279c ", "").split(" ")[0];
            object = asl.fromName((String)object2);
            vg2 = wr2.afP().cJ(11);
            this.b((asl)((Object)object), this.b(vg2, (String)object2));
        }
    }

    @aiG
    private void g(eO eO2) {
        String[] stringArray;
        int n2;
        asl asl2;
        Matcher matcher;
        String object;
        String string = WY.getTextWithoutFormattingCodes(eO2.kE().ajo());
        Matcher matcher2 = bWu.matcher(string);
        if (matcher2.matches() && !"You".equals(object = matcher2.group(1))) {
            asl numberFormatException = asl.fromName(matcher2.group(2));
            this.a(numberFormatException, 1);
        }
        for (Pattern pattern : bWv) {
            matcher = pattern.matcher(string);
            if (!matcher.matches()) continue;
            try {
                asl2 = asl.fromName(matcher.group("type"));
                n2 = Integer.parseInt(matcher.group("amt"));
                this.a(asl2, -n2);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        for (Pattern pattern : bWw) {
            matcher = pattern.matcher(string);
            if (!matcher.matches()) continue;
            try {
                asl2 = asl.fromName(matcher.group("type"));
                n2 = Integer.parseInt(matcher.group("amt"));
                this.a(asl2, n2);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (string.equals("You salvaged 1 item for:") || string.startsWith("You salvaged ") && string.endsWith(" items for:")) {
            this.bWA = System.currentTimeMillis();
        }
        if (string.endsWith(" Essence!") && System.currentTimeMillis() - this.bWA < 100L && (stringArray = string.trim().split(" ")).length == 3) {
            try {
                asl asl3 = asl.fromName(stringArray[1]);
                int n3 = Integer.parseInt(stringArray[0].replace("x", ""));
                this.a(asl3, n3);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
    }

    private int b(Vg vg2, String string) {
        if (vg2.isEmpty()) {
            return -1;
        }
        List<String> list = vg2.dB(false);
        for (String string2 : list) {
            String string3 = WY.getTextWithoutFormattingCodes(string2);
            if (!string3.startsWith("Your " + string + " Essence: ")) continue;
            String string4 = string3.split(":")[1].trim().replace(",", "");
            try {
                return Integer.parseInt(string4);
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return -1;
    }

    private int ac(Vg vg2) {
        if (vg2.isEmpty()) {
            return -1;
        }
        List<String> list = vg2.dB(false);
        if (list.size() < 2) {
            return -1;
        }
        String string = WY.getTextWithoutFormattingCodes(list.get(1));
        if (!string.startsWith("You currently own ")) {
            return -1;
        }
        String string2 = string.replace("You currently own ", "").split(" ")[0].replace(",", "");
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    public void jW(String string) {
        Matcher matcher = bWt.matcher(string);
        while (matcher.find()) {
            try {
                int n2 = Integer.parseInt(matcher.group(1));
                asl asl2 = asl.fromName(matcher.group(2));
                if (this.bWy != null && this.bWx == n2 && this.bWy == asl2) {
                    ++this.bWz;
                    if (this.bWz != 3) continue;
                    this.bWy = null;
                    continue;
                }
                this.bWy = asl2;
                this.bWx = n2;
                this.bWz = 1;
                this.a(asl2, n2);
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    private void a(asl asl2, int n2) {
        if (asl2 == null) {
            return;
        }
        Map<asl, Integer> map = ais.bhq.aFe().aFh();
        if (map.containsKey((Object)asl2)) {
            map.put(asl2, map.get((Object)asl2) + n2);
        } else {
            map.put(asl2, n2);
        }
        int n3 = map.get((Object)asl2);
        db.getInstance().getActiveModProfile().passEvent(new fN(asl2, n3, n2));
    }

    private void b(asl asl2, int n2) {
        if (asl2 == null || n2 == -1) {
            return;
        }
        Map<asl, Integer> map = ais.bhq.aFe().aFh();
        Integer n3 = map.get((Object)asl2);
        map.put(asl2, n2);
        if (n3 != null) {
            int n4 = n2 - n3;
            db.getInstance().getActiveModProfile().passEvent(new fN(asl2, n2, n4));
        } else {
            db.getInstance().getActiveModProfile().passEvent(new fN(asl2, n2, 0));
        }
    }
}

