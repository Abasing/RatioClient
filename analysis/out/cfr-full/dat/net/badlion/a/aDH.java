/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.badlion.a.aBN;
import net.badlion.a.adi;
import net.badlion.a.adj;
import net.badlion.a.adk;
import net.badlion.a.adn;

@aBN
public class adh
extends adj {
    private final transient Map<String, adi> hoverMessageCache = new ConcurrentHashMap<String, adi>();
    private adn statsType;

    public adh() {
    }

    public adh(Pattern pattern, adn adn2) {
        super(pattern);
        this.statsType = adn2;
    }

    public adi fy(String string) {
        if (this.hoverMessageCache.containsKey(string)) {
            return this.hoverMessageCache.get(string);
        }
        adi adi2 = new adi(this.pattern, string, this.statsType);
        this.hoverMessageCache.put(string, adi2);
        return adi2;
    }

    @Override
    public /* synthetic */ adk fz(String string) {
        return this.fy(string);
    }
}

