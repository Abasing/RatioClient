/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.eh;
import net.badlion.a.gd;
import net.badlion.a.ge;
import net.badlion.a.gf;
import net.badlion.a.gg;
import net.badlion.a.gh;
import net.badlion.a.gi;

public enum gc {
    MODE_1((Object)((Object)WY.WHITE) + "[" + (Object)((Object)WY.GOLD) + "K" + (Object)((Object)WY.WHITE) + "] V", new gd()),
    MODE_2((Object)((Object)WY.GOLD) + "K" + (Object)((Object)WY.WHITE) + ": V", new ge()),
    MODE_3((Object)((Object)WY.GOLD) + "K" + (Object)((Object)WY.WHITE) + " > V", new gf()),
    MODE_4((Object)((Object)WY.WHITE) + "(" + (Object)((Object)WY.GOLD) + "K" + (Object)((Object)WY.WHITE) + ") V", new gg()),
    MODE_5((Object)((Object)WY.GOLD) + "K" + (Object)((Object)WY.WHITE) + " - V", new gh()),
    MODE_6((Object)((Object)WY.WHITE) + "<" + (Object)((Object)WY.GOLD) + "K" + (Object)((Object)WY.WHITE) + "> V", new gi());

    private final String exampleString;
    private final b consumer;

    private gc(String string2, b b2) {
        this.exampleString = string2;
        this.consumer = b2;
    }

    public String getExampleString() {
        return this.exampleString;
    }

    public String formatString(String string, String string2) {
        return this.consumer.getText(string, string2);
    }

    public int render(String string, String string2, eh eh2, a a2) {
        return this.consumer.render(eh2.jP().getValue() != false ? string : null, string2, eh2, a2);
    }

    public static interface a {
        public int a(String var1, int var2, aCN var3);
    }

    public static interface b {
        public int render(String var1, String var2, eh var3, a var4);

        public String getText(String var1, String var2);
    }
}

