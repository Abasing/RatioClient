/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.badlion.a.aBN;
import net.badlion.a.acz;
import net.badlion.a.adk;

@aBN
public class adj {
    private final transient Map<String, adk> messageCache = new ConcurrentHashMap<String, adk>();
    protected Pattern pattern;
    private acz hideFor;

    public adj() {
    }

    public adj(Pattern pattern) {
        this(pattern, acz.HIDDEN);
    }

    public adj(Pattern pattern, acz acz2) {
        this.pattern = pattern;
        this.hideFor = acz2;
    }

    public Pattern getPattern() {
        return this.pattern;
    }

    public adk fz(String string) {
        if (this.messageCache.containsKey(string)) {
            return this.messageCache.get(string);
        }
        adk adk2 = new adk(this.pattern, string);
        this.messageCache.put(string, adk2);
        return adk2;
    }

    public boolean c(acz acz2) {
        return this.hideFor.compareTo(acz2) <= 0;
    }
}

