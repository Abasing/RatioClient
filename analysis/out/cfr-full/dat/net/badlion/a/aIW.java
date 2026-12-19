/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Xl;
import net.badlion.a.aBN;

@aBN
public class aiw {
    public boolean success = false;
    public b data = new b();

    public static class a {
        public List<Xl> lore = null;
        public float width = 0.0f;
    }

    @aBN
    public static class c {
        public String name = "";
        public String lore = "";
        public List<Double> tiers = new ArrayList<Double>();
        public double progress = 0.0;
        public boolean unlocked = false;
        public transient a cached = new a();
    }

    @aBN
    public static class b {
        public int id = 0;
        public boolean isBingoActive = false;
        public int points = 0;
        public List<c> goals = new ArrayList<c>();
    }
}

