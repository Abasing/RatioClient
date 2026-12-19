/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aoz;

@aBN
public class FishingData {
    private final Map<Event, a> detailedFishingData = new HashMap<Event, a>();
    private double lastSessionXpGain = 0.0;

    public a a(Event event) {
        a a2 = this.detailedFishingData.get((Object)event);
        if (a2 == null) {
            a2 = new a(event);
            this.detailedFishingData.put(event, a2);
        }
        return a2;
    }

    public double aNV() {
        return this.lastSessionXpGain;
    }

    public void P(double d2) {
        if (d2 > 0.0) {
            this.lastSessionXpGain = d2;
        }
    }

    @aBN
    public static class a {
        private final Event type;
        private final Map<String, Integer> seaCreaturesCaught = new HashMap<String, Integer>();
        private int creaturesCaught = 0;
        private int fishingMilestones = 0;
        private int goodCatches = 0;
        private int greatCatches = 0;
        private long timeSinceLastBoss = 0L;
        private int creaturesSinceLastBoss = 0;

        public a(Event event) {
            this.type = event;
        }

        public int aNW() {
            return this.creaturesCaught;
        }

        public void fD(int n2) {
            this.creaturesCaught = n2;
            ++this.creaturesSinceLastBoss;
        }

        public int aNX() {
            return this.fishingMilestones;
        }

        public void fE(int n2) {
            this.fishingMilestones = n2;
        }

        public int aNY() {
            return this.goodCatches;
        }

        public void fF(int n2) {
            this.goodCatches = n2;
        }

        public int aNZ() {
            return this.greatCatches;
        }

        public void fG(int n2) {
            this.greatCatches = n2;
        }

        public Integer a(aoz aoz2) {
            Integer n2 = this.seaCreaturesCaught.get(aoz2.getName());
            if (n2 == null) {
                n2 = 0;
                this.seaCreaturesCaught.put(aoz2.getName(), n2);
            }
            return n2;
        }

        public void b(aoz aoz2) {
            Integer n2 = this.seaCreaturesCaught.get(aoz2.getName());
            if (n2 == null) {
                this.seaCreaturesCaught.put(aoz2.getName(), 1);
                return;
            }
            this.seaCreaturesCaught.put(aoz2.getName(), this.seaCreaturesCaught.get(aoz2.getName()) + 1);
        }

        public long aOa() {
            return this.timeSinceLastBoss;
        }

        public void Q(long l2) {
            this.timeSinceLastBoss = l2;
        }

        public int aOb() {
            return this.creaturesSinceLastBoss;
        }

        public void fH(int n2) {
            this.creaturesSinceLastBoss = n2;
        }
    }

    @aBP
    public static enum Event {
        NORMAL(LC.cW("Normal"), WY.AQUA),
        OASIS(LC.cW("Oasis"), WY.AQUA),
        FESTIVAL(LC.cW("Festival"), WY.GOLD),
        SPOOKY(LC.cW("Spooky"), WY.DARK_GRAY),
        WINTER(LC.cW("Winter"), WY.AQUA),
        CRYSTAL_HOLLOWS(LC.cW("Crystal Hollows"), WY.RED),
        CRIMSON_ISLE(LC.cW("Crimson Isle"), WY.RED);

        private final String name;
        private final WY color;
        private final List<aoz> seaCreatures = new ArrayList<aoz>();

        private Event(String string2, WY wY2) {
            this.name = string2;
            this.color = wY2;
        }

        public final String getName() {
            return LC.translate(this.name, new Object[0]);
        }

        public WY getColor() {
            return this.color;
        }

        public List<aoz> getSeaCreatures() {
            return this.seaCreatures;
        }
    }
}

