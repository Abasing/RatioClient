/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.YQ;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auD;
import net.badlion.a.auv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aup
extends auv<a> {
    @aBP
    private final MutableBoolean showArrowsFired = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showDamageTaken = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showGamesPlayed = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showDeaths = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showDamageGiven = new MutableBoolean(true);

    public aup() {
        super("HungerGames");
        this.lastGameMode = a.SOLO;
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
        return new String[]{a.SOLO.apiSuffix, a.TEAMS.apiSuffix};
    }

    @Override
    public void a(auD auD2, boolean bl2, aCN aCN2) {
        boolean bl3;
        aCN2 = bl2 ? this.chT.sessionLabelColor : this.chT.generalLabelColor;
        boolean bl4 = bl3 = this.chT.showKillStats.getValue() != false && !bl2 || this.chT.showKillStatsSession.getValue() != false && bl2 || this.chT.showWinStats.getValue() != false;
        if (bl3) {
            this.chT.a(bl2, aCN2);
            if (this.chT.showKillStats.getValue().booleanValue() && !bl2 || this.chT.showKillStatsSession.getValue().booleanValue() && bl2) {
                this.acc += 12;
                this.chT.a(2, LC.b("Kills", new Object[0]) + ": ", aCN2, "" + auD2.c(b.KILLS));
            }
            if (this.chT.showWinStats.getValue().booleanValue()) {
                this.acc += 12;
                this.chT.a(2, LC.b("Wins", new Object[0]) + ": ", aCN2, "" + auD2.c(b.WINS));
            }
            this.acc += 12;
        }
        this.chT.a(2.0f, bl2 ? LC.b("Session Stats", new Object[0]) : "General Stats", aCN2);
        if (this.showDeaths.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Deaths", new Object[0]) + ": ", aCN2, "" + auD2.c(b.DEATHS));
        }
        if (!bl2 && this.chT.showCoins.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Total Coins", new Object[0]) + ": ", aCN2, "" + auD2.c(b.COINS));
        }
        if (this.showArrowsFired.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Arrows Fired", new Object[0]) + ": ", aCN2, "" + auD2.c(b.ARROWS_FIRED));
        }
        if (this.showDamageTaken.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Damage Taken", new Object[0]) + ": ", aCN2, "" + auD2.c(b.DAMAGE_TAKEN));
        }
        if (this.showDamageGiven.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Damage Given", new Object[0]) + ": ", aCN2, "" + auD2.c(b.DAMAGE_GIVEN));
        }
        if (this.showGamesPlayed.getValue().booleanValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Games Played", new Object[0]) + ": ", aCN2, "" + auD2.c(b.GAMES_PLAYED));
        }
    }

    @Override
    public void ahU() {
        this.showArrowsFired.setValue(true);
        this.showDamageTaken.setValue(true);
        this.showGamesPlayed.setValue(true);
        this.showDeaths.setValue(true);
        this.lastGameMode = a.SOLO;
    }

    @Override
    public void b(YQ yQ2) {
        yQ2.a(new Zh(LC.b("Show Arrows Fired", new Object[0]), this.showArrowsFired), new Zh(LC.b("Show Damage Taken", new Object[0]), this.showDamageTaken), new Zh(LC.b("Show Games Played", new Object[0]), this.showGamesPlayed), new Zh(LC.b("Show Deaths", new Object[0]), this.showDeaths));
    }

    @Override
    public void c(YQ yQ2) {
    }

    @Override
    public void kQ(String string) {
        if (string.equals("solo_normal")) {
            this.lastGameMode = a.SOLO;
        } else if (string.equals("teams_normal")) {
            this.lastGameMode = a.TEAMS;
        }
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String getSuffix() {
        return ((a)this.lastGameMode).apiSuffix;
    }

    @Override
    public boolean hh(int n2) {
        return n2 == 0 || n2 == 2;
    }

    @Override
    public String a(a a2) {
        if (a2 == a.TEAMS) {
            return LC.b("Teams", new Object[0]);
        }
        return LC.b("Solo", new Object[0]);
    }

    static enum a {
        SOLO("_solo_normal"),
        TEAMS("_teams_normal");

        String apiSuffix;

        private a(String string2) {
            this.apiSuffix = string2;
        }
    }

    static enum b {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        COINS("coins"),
        ARROWS_FIRED("arrows_fired"),
        DAMAGE_TAKEN("damage_taken"),
        GAMES_PLAYED("games_played"),
        DAMAGE_GIVEN("damage");

        public String fieldName;

        private b(String string2) {
            this.fieldName = string2;
        }
    }
}

