/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.Xl;
import net.badlion.a.aKy;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.anU;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fP;

public class asj
extends aiP {
    private static final Pattern bWq = Pattern.compile(" {2}([+-][\\d,]+) ((?:\\w+ )+)\\((?:\\w+ )+Sack\\)");
    private final transient Map<String, Map<String, Integer>> bWr = new HashMap<String, Map<String, Integer>>();
    @aiG
    private final ajZ.a bWs = new ajZ.a().b(Pattern.compile("\\[Sacks\\] (?:\\+([\\d,]+) items?|(-[\\d,]+) items?|\\+([\\d,]+) items?, (-[\\d,]+) items?)\\. \\(Last \\d+s\\.\\)")).aHW().a((aka2, matcher) -> {
        HashSet<String> hashSet = new HashSet<String>();
        for (Xl xl2 : aka2.qE.ajr()) {
            String[] stringArray;
            if (xl2.ajw().ajL() == null || !xl2.ajw().ajL().ZM() || !xl2.getString().contains("item")) continue;
            Xl xl3 = xl2.ajw().ajL().ZP();
            for (String string : stringArray = xl3.ajp().split("\n")) {
                int n2;
                Matcher matcher2 = bWq.matcher(string);
                if (!matcher2.matches()) continue;
                try {
                    n2 = Integer.parseInt(matcher2.group(1).replace("+", "").replace(",", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
                String string2 = matcher2.group(2).trim();
                String string3 = ais.bhx.aGb().get(string2);
                if (string3 == null || (n2 > 0 ? !hashSet.add("+" + string3) : !hashSet.add("-" + string3))) continue;
                this.A(string3, n2);
            }
        }
    });

    public asj() {
        ais.bgW.a("sack-tracker", anU2 -> {
            for (anU.a a2 : anU2.allProfiles) {
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, aKy> entry : new aKy((JsonElement)a2.thePlayer).mN("inventory").mN("sacks_counts").asMap().entrySet()) {
                    entry.getValue().bEt().ifPresent(n2 -> hashMap.put(entry.getKey(), n2));
                }
                this.bWr.put(a2.cuteName, hashMap);
            }
        });
    }

    private void A(String string2, int n2) {
        this.baD().compute(string2, (string, n3) -> n3 == null ? n2 : n3 + n2);
        db.getInstance().getActiveModProfile().passEvent(new fP(string2, n2));
    }

    public Map<String, Integer> baD() {
        return this.bWr.computeIfAbsent(asw.getProfileName(), string -> new HashMap());
    }

    public int jU(String string) {
        return this.baD().getOrDefault(string, 0);
    }
}

