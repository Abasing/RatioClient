/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;
import net.badlion.a.aBN;
import net.badlion.a.adF;
import net.badlion.a.adk;
import net.badlion.a.adn;

@aBN
public class adm
extends adk {
    private final adn statsType;

    public adm(Pattern pattern, String string, adn adn2) {
        super(pattern, string);
        this.statsType = adn2;
    }

    public void c(adF adF2) {
        this.statsType.getConsumer().accept(adF2, this);
    }
}

