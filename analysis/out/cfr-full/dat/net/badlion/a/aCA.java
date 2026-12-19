/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.WJ;
import net.badlion.a.db;

public enum aCa {
    KAPPA(":kappa:", "blc/textures/emotes/kappa.png", 40, 40),
    GAPPLE(":gapple:", "blc/textures/emotes/gapple.png", 40, 40),
    GG(":gg:", "blc/textures/emotes/gg.png", 40, 40),
    HYPE(":hype:", "blc/textures/emotes/hype.png", 40, 40),
    LION_HAPPY(":lionhappy:", "blc/textures/emotes/lionhappy.png", 40, 40),
    LION_JOY(":lionjoy:", "blc/textures/emotes/lionjoy.png", 40, 40),
    LION_LOL(":lionlol:", "blc/textures/emotes/lionlol.png", 40, 40),
    LION_SAD(":lionsad:", "blc/textures/emotes/lionsad.png", 40, 40),
    LION_TEAR(":liontear:", "blc/textures/emotes/liontear.png", 40, 40),
    POTION(":potion:", "blc/textures/emotes/potion.png", 40, 40),
    SWORD(":sword:", "blc/textures/emotes/sword.png", 40, 40);

    private WJ resourceLocation;
    private String syntax;
    private int height;
    private int width;
    private static Map<String, aCa> syntaxMapping;
    private static Pattern pattern;

    private aCa(String string2, String string3, int n3, int n4) {
        this.syntax = string2;
        this.resourceLocation = db.jd.dY(string3);
        this.height = n3;
        this.width = n4;
    }

    public WJ getResourceLocation() {
        return this.resourceLocation;
    }

    public String getSyntax() {
        return this.syntax;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public static aCa getBySyntax(String string) {
        return syntaxMapping.get(string);
    }

    public static aCa getFromWord(String string) {
        Matcher matcher = pattern.matcher(string);
        if (matcher.find()) {
            return syntaxMapping.get(matcher.group());
        }
        return null;
    }

    static {
        syntaxMapping = new HashMap<String, aCa>();
        pattern = Pattern.compile(":[a-zA-Z0-9_-]+:");
        for (aCa aCa2 : aCa.values()) {
            syntaxMapping.put(aCa2.syntax, aCa2);
        }
    }
}

