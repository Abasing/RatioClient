/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.adV;
import net.badlion.a.aev;
import net.badlion.a.aey;

public class aez {
    private final Map<adV, aey> map = new HashMap<adV, aey>();
    private final List<adV> aZE = new ArrayList<adV>();
    private boolean aZF;

    public void eO(boolean bl2) {
        this.map.values().forEach(aey2 -> aey2.eO(bl2));
    }

    public void eP(boolean bl2) {
        this.aZF = bl2;
    }

    public boolean auJ() {
        return this.aZF;
    }

    public aey c(adV adV2) {
        return this.map.computeIfAbsent(adV2, aey::new);
    }

    public void a(int n2, aev aev2) {
        this.map.values().forEach(aey2 -> aey2.a(n2, aev2));
    }

    public void b(int n2, aev aev2) {
        this.map.values().forEach(aey2 -> aey2.b(n2, aev2));
    }

    public void avu() {
        for (aey aey2 : this.map.values()) {
            if (!aey2.avt()) {
                this.aZE.add(aey2.auV());
                continue;
            }
            aey2.avu();
        }
        this.aZE.forEach(adV2 -> this.map.remove(adV2).delete());
        this.aZE.clear();
    }

    public void delete() {
        this.map.values().forEach(aey::delete);
        this.map.clear();
    }
}

