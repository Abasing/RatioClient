/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.aBN;

@aBN
public class adk {
    private final Matcher matcher;

    public adk(Pattern pattern, String string) {
        this.matcher = pattern.matcher(string);
    }

    public boolean matches() {
        return this.matcher.matches();
    }

    public int getInt(String string) {
        try {
            return Integer.parseInt(this.getString(string));
        }
        catch (NumberFormatException numberFormatException) {
            throw new IllegalArgumentException("Group " + string + " is not of type int.");
        }
    }

    public String getString(String string) {
        return this.matcher.group(string);
    }
}

