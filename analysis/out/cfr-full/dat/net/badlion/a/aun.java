/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.YQ;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auD;
import net.badlion.a.aum;
import net.badlion.a.auv;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aun
extends auv<b> {
    @aBP
    private final MutableBoolean showBowStats = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showBowAccuracy = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showMeleeStats = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showMeleeAccuracy = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showBridgeGoals = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showAverageGoalPerGame = new MutableBoolean(true);
    @aBP
    private final MutableBoolean renderTotalShots = new MutableBoolean(true);
    @aBP
    private final MutableBoolean renderTotalMelee = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showRankInfo = new MutableBoolean(true);

    public aun() {
        super("Duels");
        this.lastGameMode = b.UHCDEATHMATCH;
    }

    @Override
    public String[] biq() {
        String[] stringArray = new String[a.values().length];
        for (a a2 : a.values()) {
            stringArray[a2.ordinal()] = a2.fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bir() {
        String[] stringArray = new String[b.values().length];
        for (b b2 : b.values()) {
            stringArray[b2.ordinal()] = b2.fieldName;
        }
        return stringArray;
    }

    @Override
    public void a(auD auD2, boolean bl2, aCN aCN2) {
        float f2;
        int n2;
        int n3;
        if (this.lastGameMode == b.BOWSPLEEF) {
            this.chT.a(auD2, bl2, aCN2, true, false, true);
        } else {
            this.chT.a(auD2, bl2, aCN2, false);
        }
        if (((b)this.lastGameMode).tracksBow) {
            n3 = auD2.c(a.BOWHITS);
            n2 = auD2.c(a.BOWSHOTS) - n3;
            if (this.showBowStats.getValue().booleanValue()) {
                this.acc += 12;
                this.chT.a(n3, n2, LC.b("Bow Hits", new Object[0]) + ": ", LC.b("Bow Misses", new Object[0]) + ": ", aCN2, (boolean)this.renderTotalShots.getValue());
            }
            if (this.showBowAccuracy.getValue().booleanValue()) {
                this.acc += 12;
                f2 = (float)n3 / (float)(n3 + n2);
                this.chT.a(2, LC.b("Bow Accuracy", new Object[0]) + ": ", aCN2, this.chT.dx(f2 * 100.0f) + "%");
            }
        }
        if (((b)this.lastGameMode).tracksMelee) {
            n3 = auD2.c(a.MELEEHITS);
            n2 = auD2.c(a.MELEESWINGS) - n3;
            if (this.showMeleeStats.getValue().booleanValue()) {
                this.acc += 12;
                this.chT.a(n3, n2, LC.b("Melee Hits", new Object[0]) + ": ", LC.b("Melee Misses", new Object[0]) + ": ", aCN2, (boolean)this.renderTotalMelee.getValue());
            }
            if (this.showMeleeAccuracy.getValue().booleanValue()) {
                this.acc += 12;
                f2 = (float)n3 / (float)(n3 + n2);
                this.chT.a(2, LC.b("Melee Accuracy", new Object[0]) + ": ", aCN2, this.chT.dx(f2 * 100.0f) + "%");
            }
        }
        if (this.lastGameMode == b.BRIDGE) {
            n3 = auD2.c(a.GOALS);
            if (this.showBridgeGoals.getValue().booleanValue()) {
                this.acc += 12;
                this.chT.a(2, LC.b("Bridge Goals", new Object[0]) + ": ", aCN2, "" + n3);
            }
            if (this.showAverageGoalPerGame.getValue().booleanValue()) {
                this.acc += 12;
                n2 = auD2.c(aum.WINS) + auD2.c(aum.LOSSES);
                f2 = (float)n3 / (float)n2;
                this.chT.a(2, LC.b("Average Goals Per game", new Object[0]) + ": ", aCN2, this.chT.dx(f2));
            }
        }
        if (this.lastGameMode != b.GENERAL && this.showRankInfo.getValue().booleanValue() && !bl2) {
            Pair<String, Double> pair = this.hk(auD2.c(aum.WINS));
            this.acc += 12;
            float f3 = this.chT.a(2.0f, LC.b("Current Rank:", new Object[0]) + " ", aCN2);
            f3 += this.chT.a(2.0f + f3, pair.getA(), this.chT.numberColorText);
            this.chT.width = Math.max((int)f3, this.chT.width);
            this.acc += 12;
            f3 = this.chT.a(2.0f, LC.b("Rank Progress:", new Object[0]) + " ", aCN2);
            f3 += this.chT.a(2.0f + f3, this.chT.dx((float)(pair.getB() * 100.0)) + "%", this.chT.numberColorText);
            this.chT.width = Math.max((int)f3, this.chT.width);
        }
    }

    @Override
    public void ahU() {
        this.showBowStats.setValue(true);
        this.showBowAccuracy.setValue(true);
        this.showMeleeStats.setValue(true);
        this.showMeleeAccuracy.setValue(true);
        this.showBridgeGoals.setValue(true);
        this.showAverageGoalPerGame.setValue(true);
        this.renderTotalShots.setValue(true);
        this.renderTotalMelee.setValue(true);
        this.showRankInfo.setValue(true);
        this.lastGameMode = b.UHCDEATHMATCH;
    }

    @Override
    public void b(YQ yQ2) {
        yQ2.a(new Zh(LC.b("Show Bow Stats", new Object[0]), this.showBowStats), new Zh(LC.b("Show Bow Accuracy", new Object[0]), this.showBowAccuracy), new Zh(LC.b("Show Bow Misses", new Object[0]), this.renderTotalShots), new Zh(LC.b("Show Melee Stats", new Object[0]), this.showMeleeStats), new Zh(LC.b("Show Melee Accuracy", new Object[0]), this.showMeleeAccuracy), new Zh(LC.b("Show Melee Misses", new Object[0]), this.renderTotalMelee), new Zh(LC.b("Show Bridge Goals", new Object[0]), this.showBridgeGoals), new Zh(LC.b("Show Rank Info", new Object[0]), this.showRankInfo));
    }

    @Override
    public void c(YQ yQ2) {
    }

    @Override
    public void kQ(String string) {
        string = string.toLowerCase(Locale.ROOT);
        for (b b2 : b.values()) {
            String string2;
            if (b2 == b.GENERAL || !string.contains(string2 = b2.fieldName.substring(0, b2.fieldName.length() - 1))) continue;
            this.lastGameMode = b2;
            break;
        }
    }

    @Override
    public String getPrefix() {
        return ((b)this.lastGameMode).fieldName;
    }

    @Override
    public String a(b b2) {
        String string = LC.b("Duels", new Object[0]);
        switch (b2) {
            case BOW: {
                return LC.b("Bow Duels", new Object[0]);
            }
            case CLASSIC: {
                return LC.b("Classic", new Object[0]);
            }
            case OPDUELS: {
                return LC.b("OP Duels", new Object[0]);
            }
            case OPDOUBLES: {
                return LC.b("OP Doubles", new Object[0]);
            }
            case NODEBUFF: {
                return LC.b("No Debuff", new Object[0]);
            }
            case BLITZ: {
                return LC.b("Blitz", new Object[0]);
            }
            case BOWSPLEEF: {
                return LC.b("Bow Spleef", new Object[0]);
            }
            case BRIDGE: {
                return LC.b("Bridge", new Object[0]);
            }
            case COMBO: {
                return LC.b("Combo", new Object[0]);
            }
            case MEGAWALLS: {
                return LC.b("Mega Walls", new Object[0]);
            }
            case SKYWARS: {
                return LC.b("Skywars", new Object[0]);
            }
            case SUMO: {
                return LC.b("Sumo", new Object[0]);
            }
            case UHC: {
                return LC.b("UHC", new Object[0]);
            }
            case UHCDEATHMATCH: {
                return LC.b("UHC Deathmatch", new Object[0]);
            }
        }
        return string;
    }

    public Pair<String, Double> hk(int n2) {
        double d2;
        String string = "";
        int[] nArray = new int[]{50, 100, 250, 500, 1000, 2000, 5000, 10000};
        int n3 = -1;
        for (int i2 = nArray.length - 1; i2 > -1; --i2) {
            int n4 = nArray[i2];
            if (n2 < n4) continue;
            n3 = i2;
            switch (i2) {
                case 7: {
                    string = string + LC.b("Godlike", new Object[0]);
                    break;
                }
                case 6: {
                    string = string + LC.b("Grandmaster", new Object[0]);
                    break;
                }
                case 5: {
                    string = string + LC.b("Legend", new Object[0]);
                    break;
                }
                case 4: {
                    string = string + LC.b("Master", new Object[0]);
                    break;
                }
                case 3: {
                    string = string + LC.b("Diamond", new Object[0]);
                    break;
                }
                case 2: {
                    string = string + LC.b("Gold", new Object[0]);
                    break;
                }
                case 1: {
                    string = string + LC.b("Iron", new Object[0]);
                    break;
                }
                case 0: {
                    string = string + LC.b("Rookie", new Object[0]);
                }
            }
            break;
        }
        int[] nArray2 = new int[]{10, 30, 50, 100, 200, 600, 1000, 2000};
        String[] stringArray = new String[]{"II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
        if (n3 != -1) {
            int n5 = nArray2[n3];
            int n6 = n2 - nArray[n3];
            d2 = (double)(n6 % n5) / (double)n5;
            int n7 = n6 / n5 - 1;
            if (n7 >= 0) {
                string = string + " " + stringArray[n7];
            }
        } else {
            string = string + LC.b("Unranked", new Object[0]);
            d2 = (double)n2 / 50.0;
        }
        return Pair.of(string, d2);
    }

    @Override
    public boolean hh(int n2) {
        if (n2 == a.BOWHITS.ordinal() || n2 == a.BOWSHOTS.ordinal()) {
            return ((b)this.lastGameMode).tracksBow;
        }
        if (n2 == a.MELEEHITS.ordinal() || n2 == a.MELEESWINGS.ordinal()) {
            return ((b)this.lastGameMode).tracksMelee;
        }
        return n2 <= a.LOSSES.ordinal() || n2 == a.WINSTREAK.ordinal();
    }

    static enum b {
        GENERAL("", true, false),
        BOW("bow_duel_", true, false),
        CLASSIC("classic_duel_", true, true),
        OPDUELS("op_duel_", false, true),
        OPDOUBLES("op_doubles_", false, true),
        NODEBUFF("potion_duel_", false, true),
        BLITZ("blitz_duel_", false, true),
        COMBO("combo_duel_", false, true),
        SUMO("sumo_duel_", false, true),
        UHC("uhc_duel_", true, true),
        SKYWARS("sw_duel_", false, true),
        MEGAWALLS("mw_duel_", true, true),
        BOWSPLEEF("bowspleef_duel_", false, false),
        BRIDGE("bridge_duel_", true, true),
        UHCDEATHMATCH("uhc_meetup_", true, true);

        String fieldName;
        boolean tracksBow;
        boolean tracksMelee;

        private b(String string2, boolean bl2, boolean bl3) {
            this.fieldName = string2;
            this.tracksBow = bl2;
            this.tracksMelee = bl3;
        }
    }

    static enum a {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        LOSSES("losses"),
        COINS("coins"),
        WINSTREAK("current_winstreak"),
        BOWHITS("bow_hits"),
        BOWSHOTS("bow_shots"),
        MELEEHITS("melee_hits"),
        MELEESWINGS("melee_swings"),
        GOALS("goals");

        public String fieldName;

        private a(String string2) {
            this.fieldName = string2;
        }
    }
}

