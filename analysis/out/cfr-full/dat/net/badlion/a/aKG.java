/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.akB;
import net.badlion.a.akH;
import net.badlion.a.akI;
import net.badlion.a.ast;

@aBN
public class akG {
    private int witherDoorsOpened = 0;
    private int bloodRoomsOpened = 0;
    private int deaths = 0;
    private int puzzleFails = 0;
    private final Map<akB, a> floorData = new HashMap<akB, a>();
    private Map<akI, akH> timers = new HashMap<akI, akH>();

    public int aJn() {
        return this.witherDoorsOpened;
    }

    public void aJG() {
        ++this.witherDoorsOpened;
    }

    public int aJH() {
        return this.bloodRoomsOpened;
    }

    public void aJI() {
        ++this.bloodRoomsOpened;
    }

    public int aJJ() {
        return this.deaths;
    }

    public void aJK() {
        ++this.deaths;
    }

    public int aJo() {
        return this.puzzleFails;
    }

    public void aJL() {
        ++this.puzzleFails;
    }

    public a a(akB akB2) {
        a a2 = this.floorData.get((Object)akB2);
        if (a2 == null) {
            a2 = new a();
            this.floorData.put(akB2, a2);
        }
        return a2;
    }

    public akH c(akI akI2) {
        akH akH2;
        if (this.timers == null) {
            this.timers = new HashMap<akI, akH>();
        }
        if ((akH2 = this.timers.get((Object)akI2)) == null) {
            akH2 = new akH();
            this.timers.put(akI2, akH2);
        }
        return akH2;
    }

    @aBN
    public static class a {
        private final Map<ast, Integer> dropCount = new HashMap<ast, Integer>();
        private double coinsSpent;
        private long timeSpent;

        public double aJr() {
            return this.coinsSpent;
        }

        public void I(double d2) {
            this.coinsSpent = d2;
        }

        public long aJM() {
            return this.timeSpent;
        }

        public void K(long l2) {
            this.timeSpent = l2;
        }

        public int a(ast ast2) {
            Integer n2 = this.dropCount.get((Object)ast2);
            if (n2 == null) {
                n2 = 0;
                this.dropCount.put(ast2, n2);
            }
            return n2;
        }

        public void b(ast ast2) {
            Integer n2 = this.dropCount.get((Object)ast2);
            if (n2 == null) {
                this.dropCount.put(ast2, 1);
            } else {
                this.dropCount.put(ast2, n2 + 1);
            }
        }
    }
}

