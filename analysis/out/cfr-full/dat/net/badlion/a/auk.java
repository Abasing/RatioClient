/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.YQ;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auD;
import net.badlion.a.auv;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class auk
extends auv<a> {
    @aBP
    protected MutableBoolean showLevelStats = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFinalKillStats = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFinalKillStatsSession = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showBedStats = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showBedStatsSession = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showBedsRatio = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFKDRatio = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFKDRationSession = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showBedsRatioSession = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showLevelsGained = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showExperiencedGained = new MutableBoolean(true);
    private final transient String chg = LC.cW("Show Level Info");
    private final transient String chh = LC.cW("Show Final Kill Stats");
    private final transient String chi = LC.cW("Show FKDR");
    private final transient String chj = LC.cW("Show Bed Stats");
    private final transient String chk = LC.cW("Show B/L Ratio");
    private final transient String chl = LC.cW("Show Levels Gained");
    private final transient String chm = LC.cW("Show Experience Gained");

    public auk() {
        super("Bedwars");
        this.lastGameMode = a.GENERAL;
    }

    @Override
    public String[] biq() {
        String[] stringArray = new String[b.values().length];
        for (b b2 : b.values()) {
            stringArray[b2.ordinal()] = b2.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[a.values().length];
        for (a a2 : a.values()) {
            stringArray[a2.ordinal()] = a2.gameModeName;
        }
        return stringArray;
    }

    @Override
    public void a(auD auD2, boolean bl2, aCN aCN2) {
        int n2 = auD2.c(b.BEDSLOST);
        float f2 = auD2.d(b.BEDSBROKEN) / (float)n2;
        if (Float.isInfinite(f2)) {
            f2 = auD2.d(b.BEDSBROKEN);
        }
        int n3 = auD2.c(b.FINALDEATHS);
        float f3 = auD2.d(b.FINALKILLS) / (float)n3;
        if (Float.isInfinite(f3)) {
            f3 = auD2.d(b.FINALKILLS);
        }
        String string = b.EXPERIENCE.fieldName;
        this.chT.b(auD2, bl2, aCN2);
        if (this.showFinalKillStats.getValue().booleanValue() && !bl2 || bl2 && this.showFinalKillStatsSession.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(auD2.c(b.FINALKILLS), f3, LC.b("Final Kills", new Object[0]) + ": ", " FK/D: ", this.chT.cq("F"), "", aCN2, (boolean)(bl2 ? this.showFKDRationSession.getValue() : this.showFKDRatio.getValue()));
        }
        if (this.showBedStats.getValue().booleanValue() && !bl2 || bl2 && this.showBedStatsSession.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(auD2.c(b.BEDSBROKEN), f2, LC.b("Beds Broken", new Object[0]) + ": ", " B/L: ", aCN2, (boolean)(bl2 ? this.showBedsRatioSession.getValue() : this.showBedsRatio.getValue()));
        }
        if (this.showLevelStats.getValue().booleanValue() && !bl2) {
            this.acc += 12;
            if (this.chT.chD.has(string)) {
                Pair<Integer, Double> pair = this.hj(this.chT.chD.get(string).getAsInt());
                this.chT.a((int)pair.getA(), (float)pair.getB().doubleValue(), LC.b("Level", new Object[0]) + ": ", LC.b("Progress", new Object[0]) + ": ", 26, "%", aCN2, true);
            }
        }
        if (bl2 && this.chU.has(string) && this.chT.chD.has(string)) {
            int n4;
            String string2;
            int n5 = this.chU.get(string).getAsInt();
            int n6 = this.chT.chD.get(string).getAsInt();
            Pair<Integer, Double> pair = this.hj(n5);
            Pair<Integer, Double> pair2 = this.hj(n6);
            int n7 = pair2.getA() - pair.getA();
            int n8 = n6 - n5;
            if (this.showLevelsGained.getValue().booleanValue()) {
                this.acc += 12;
                string2 = LC.b("Levels Gained", new Object[0]);
                this.chT.a(2.0f, string2 + ": ", aCN2);
                n4 = this.chT.cq(string2 + ": ");
                this.chT.a((float)(n4 + 2), String.valueOf(n7), this.chT.numberColorText);
            }
            if (this.showExperiencedGained.getValue().booleanValue()) {
                this.acc += 12;
                string2 = LC.b("Experience Gained", new Object[0]);
                this.chT.a(2.0f, string2 + ": ", aCN2);
                n4 = this.chT.cq(string2 + ": ");
                this.chT.a((float)(n4 + 2), String.valueOf(n8), this.chT.numberColorText);
            }
        }
    }

    @Override
    public void ahU() {
        this.showLevelStats.setValue(true);
        this.showFinalKillStats.setValue(true);
        this.showFKDRatio.setValue(true);
        this.showBedStats.setValue(true);
        this.showBedsRatio.setValue(true);
        this.showLevelsGained.setValue(true);
        this.showExperiencedGained.setValue(true);
        this.showBedStatsSession.setValue(true);
        this.showFinalKillStatsSession.setValue(true);
        this.showBedsRatioSession.setValue(true);
        this.showFKDRationSession.setValue(true);
        this.lastGameMode = a.GENERAL;
    }

    @Override
    public void b(YQ yQ2) {
        yQ2.a(new Zh(LC.translate(this.chg, new Object[0]), this.showLevelStats), new Zh(LC.translate(this.chh, new Object[0]), this.showFinalKillStats, this.chT.chy));
        if (this.showFinalKillStats.getValue().booleanValue()) {
            yQ2.a((YN<?, ?>)new Zh(LC.translate(this.chi, new Object[0]), this.showFKDRatio));
        }
        yQ2.a((YN<?, ?>)new Zh(LC.translate(this.chj, new Object[0]), this.showBedStats, this.chT.chy));
        if (this.showBedStats.getValue().booleanValue()) {
            yQ2.a((YN<?, ?>)new Zh(LC.translate(this.chk, new Object[0]), this.showBedsRatio));
        }
    }

    @Override
    public void c(YQ yQ2) {
        yQ2.a(new YN[]{new Zh(LC.translate(this.chh, new Object[0]), this.showFinalKillStatsSession, this.chT.chy)});
        if (this.showFinalKillStatsSession.getValue().booleanValue()) {
            yQ2.a((YN<?, ?>)new Zh(LC.translate(this.chi, new Object[0]), this.showFKDRationSession));
        }
        yQ2.a((YN<?, ?>)new Zh(LC.translate(this.chj, new Object[0]), this.showBedStatsSession, this.chT.chy));
        if (this.showBedStats.getValue().booleanValue()) {
            yQ2.a((YN<?, ?>)new Zh(LC.translate(this.chk, new Object[0]), this.showBedsRatioSession));
        }
        yQ2.a(new Zh(LC.translate(this.chl, new Object[0]), this.showLevelsGained), new Zh(LC.translate(this.chm, new Object[0]), this.showExperiencedGained));
    }

    @Override
    public void kQ(String string) {
        if ((string = string.toLowerCase(Locale.ROOT)).contains("eight_one")) {
            this.lastGameMode = a.SOLO;
        } else if (string.contains("eight_two")) {
            this.lastGameMode = a.DOUBLES;
        } else if (string.contains("four_three")) {
            this.lastGameMode = a.TRIPLES;
        } else if (string.contains("four_four")) {
            this.lastGameMode = a.QUADS;
        }
    }

    @Override
    public String getPrefix() {
        return ((a)this.lastGameMode).gameModeName;
    }

    @Override
    public String a(a a2) {
        String string = LC.b("General", new Object[0]);
        switch (a2) {
            case SOLO: {
                return LC.b("Solo", new Object[0]);
            }
            case DOUBLES: {
                return LC.b("Doubles", new Object[0]);
            }
            case TRIPLES: {
                return "3v3v3v3";
            }
            case QUADS: {
                return "4v4v4v4";
            }
        }
        return string;
    }

    @Override
    public boolean hh(int n2) {
        return n2 != b.EXPERIENCE.ordinal();
    }

    private double hi(int n2) {
        if (n2 == 0) {
            return 0.0;
        }
        double d2 = this.av(n2);
        if (d2 > 4.0) {
            return 5000.0;
        }
        switch ((int)d2) {
            case 1: {
                return 500.0;
            }
            case 2: {
                return 1000.0;
            }
            case 3: {
                return 2000.0;
            }
            case 4: {
                return 3500.0;
            }
        }
        return 5000.0;
    }

    private double av(double d2) {
        if (d2 > 1000.0) {
            return d2 - 1000.0;
        }
        return d2 % 100.0;
    }

    protected Pair<Integer, Double> hj(int n2) {
        double d2;
        int n3 = (int)Math.floor((float)n2 / 487000.0f);
        int n4 = n3 * 100;
        double d3 = n2 - n3 * 487000;
        for (int i2 = 1; i2 <= 4 && !(d3 < (d2 = this.hi(i2))); d3 -= d2, ++i2) {
            ++n4;
        }
        return new Pair<Integer, Double>(n4 + (int)Math.floor(d3 / 5000.0), d3 % 5000.0 / 50.0);
    }

    static enum a {
        GENERAL(""),
        SOLO("eight_one_"),
        DOUBLES("eight_two_"),
        TRIPLES("four_three_"),
        QUADS("four_four_");

        public String gameModeName;

        private a(String string2) {
            this.gameModeName = string2;
        }
    }

    static enum b {
        KILLS("kills_bedwars"),
        DEATHS("deaths_bedwars"),
        WINS("wins_bedwars"),
        LOSSES("losses_bedwars"),
        COINS("coins"),
        WINSTREAK("winstreak"),
        EXPERIENCE("Experience"),
        BEDSBROKEN("beds_broken_bedwars"),
        BEDSLOST("beds_lost_bedwars"),
        FINALKILLS("final_kills_bedwars"),
        FINALDEATHS("final_deaths_bedwars");

        public transient String fieldName;

        private b(String string2) {
            this.fieldName = string2;
        }
    }
}

