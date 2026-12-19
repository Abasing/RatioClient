/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;

public class dw {
    private final Map<String, Long> mP = new HashMap<String, Long>();

    public void b(String string, long l2) {
        this.mP.merge(string, l2, Long::sum);
    }

    public void c(String string, long l2) {
        this.mP.merge(string, -l2, Long::sum);
    }

    public Map<String, Long> gw() {
        Runtime runtime = Runtime.getRuntime();
        this.mP.put("heap", runtime.totalMemory() - runtime.freeMemory());
        return this.mP;
    }
}

