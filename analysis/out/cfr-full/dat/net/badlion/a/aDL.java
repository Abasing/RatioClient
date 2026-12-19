/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.badlion.a.aBN;
import net.badlion.a.acz;
import net.badlion.a.adF;
import net.badlion.a.adh;
import net.badlion.a.adi;
import net.badlion.a.adj;
import net.badlion.a.adk;
import net.badlion.a.adm;
import net.badlion.a.adn;

@aBN
public class adl
extends adj {
    private final transient Map<String, adm> statsMessageCache = new ConcurrentHashMap<String, adm>();
    private adn statsType;
    private List<adh> hoverMessages;

    public adl() {
    }

    public adl(Pattern pattern, acz acz2, adn adn2) {
        super(pattern, acz2);
        this.statsType = adn2;
    }

    public adm fA(String string) {
        if (this.statsMessageCache.containsKey(string)) {
            return this.statsMessageCache.get(string);
        }
        adm adm2 = new adm(this.pattern, string, this.statsType);
        this.statsMessageCache.put(string, adm2);
        return adm2;
    }

    public void a(String string, adF adF2) {
        if (string == null || this.hoverMessages == null) {
            return;
        }
        String[] stringArray = string.split("\n");
        ArrayList<String> arrayList = new ArrayList<String>(stringArray.length);
        for (String object : stringArray) {
            arrayList.add(object.trim());
        }
        for (String string2 : arrayList) {
            for (adh adh2 : this.hoverMessages) {
                adi adi2 = adh2.fy(string2);
                if (!adi2.matches()) continue;
                adi2.c(adF2);
            }
        }
    }

    @Override
    public /* synthetic */ adk fz(String string) {
        return this.fA(string);
    }
}

