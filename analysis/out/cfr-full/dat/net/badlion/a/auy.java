/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.YQ;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auD;
import net.badlion.a.auv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class auy
extends auv<a> {
    @aBP
    protected MutableBoolean showFinalKillStats = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFinalKillStatsSession = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFKDRatio = new MutableBoolean(true);
    @aBP
    protected MutableBoolean showFKDRationSession = new MutableBoolean(true);
    private final transient String chh = LC.cW("Show Final Kill Stats");
    private final transient String chi = LC.cW("Show FKDR");

    public auy() {
        super("Walls3");
        this.lastGameMode = a.GENERAL;
    }

    @Override
    public String[] biq() {
        b[] bArray = b.values();
        String[] stringArray = new String[bArray.length];
        for (int i2 = 0; i2 < bArray.length; ++i2) {
            stringArray[i2] = bArray[i2].fieldName;
        }
        return stringArray;
    }

    @Override
    public String[] bir() {
        a[] aArray = a.values();
        String[] stringArray = new String[aArray.length];
        for (int i2 = 0; i2 < aArray.length; ++i2) {
            stringArray[i2] = aArray[i2].name;
        }
        return stringArray;
    }

    @Override
    public void a(auD auD2, boolean bl2, aCN aCN2) {
        this.chT.a(auD2, bl2, aCN2, false, true, true);
        if (bl2 ? this.showFinalKillStatsSession.booleanValue() : this.showFinalKillStats.booleanValue()) {
            int n2 = auD2.c(b.FINAL_DEATHS);
            int n3 = auD2.c(b.FINAL_KILLS);
            float f2 = (float)n3 / (float)n2;
            if (Float.isInfinite(f2)) {
                f2 = n3;
            }
            this.acc += 12;
            this.chT.a(auD2.c(b.FINAL_KILLS), f2, LC.b("Final Kills", new Object[0]) + ": ", " FK/D: ", this.chT.cq("F"), "", aCN2, (boolean)(bl2 ? this.showFKDRationSession.getValue() : this.showFKDRatio.getValue()));
        }
    }

    @Override
    public void ahU() {
        this.showFinalKillStats.setValue(true);
        this.showFinalKillStatsSession.setValue(true);
        this.showFKDRatio.setValue(true);
        this.showFKDRationSession.setValue(true);
        this.lastGameMode = a.GENERAL;
    }

    @Override
    public void b(YQ yQ2) {
        yQ2.a(new YN[]{new Zh(LC.translate(this.chh, new Object[0]), this.showFinalKillStats, this.chT.chy)});
        if (this.showFinalKillStats.getValue().booleanValue()) {
            yQ2.a(new YN[]{new Zh(LC.translate(this.chi, new Object[0]), this.showFKDRatio, this.chT.chy)});
        }
    }

    @Override
    public void c(YQ yQ2) {
    }

    @Override
    public void kQ(String string) {
        switch (string) {
            case "face_off": {
                this.lastGameMode = a.FACEOFF;
                break;
            }
            case "standard": {
                this.lastGameMode = a.STANDARD;
                break;
            }
            case "challenge": {
                this.lastGameMode = a.CHALLENGE;
            }
        }
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public String getSuffix() {
        return ((a)this.lastGameMode).name;
    }

    @Override
    public String a(a a2) {
        switch (a2) {
            case FACEOFF: {
                return LC.b("Face Off", new Object[0]);
            }
            case STANDARD: {
                return LC.b("Standard", new Object[0]);
            }
            case CHALLENGE: {
                return LC.b("Challenge", new Object[0]);
            }
        }
        return LC.b("General", new Object[0]);
    }

    @Override
    public boolean hh(int n2) {
        return n2 <= a.GENERAL.ordinal();
    }

    static enum a {
        FACEOFF("_face_off"),
        STANDARD("_standard"),
        CHALLENGE("_challenge"),
        GENERAL("");

        final String name;

        private a(String string2) {
            this.name = string2;
        }
    }

    static enum b {
        KILLS("kills"),
        DEATHS("deaths"),
        WINS("wins"),
        LOSSES("losses"),
        COINS("coins"),
        FINAL_KILLS("final_kills"),
        FINAL_DEATHS("final_deaths");

        final String fieldName;

        private b(String string2) {
            this.fieldName = string2;
        }
    }
}

