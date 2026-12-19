/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.WQ;
import net.badlion.a.WY;

public enum afg {
    S(WQ.aNa + WQ.aNl + "S", WQ.aNa + WQ.aNl + "T1"),
    A_PLUS(WQ.aNf + "A" + WQ.aNa + "+", WQ.aNf + "HT" + WQ.aNa + "2"),
    A(WQ.aNf + "A", WQ.aNf + "LT2"),
    A_MINUS(WQ.aNf + "A" + WQ.aMX + "-", WQ.aNf + "HT" + WQ.aMX + "3"),
    B_PLUS(WQ.aMX + "B" + WQ.aNf + "+", WQ.aMX + "LT3"),
    B_MINUS(WQ.aMX + "B" + WQ.aMW + "-", WQ.aMX + "HT" + WQ.aMW + "4"),
    C_PLUS(WQ.aMW + "C" + WQ.aMX + "+", WQ.aMW + "LT4"),
    C_MINUS(WQ.aMW + "C" + WQ.aNb + "-", WQ.aMW + "HT" + WQ.aNb + "5"),
    D_PLUS(WQ.aNb + "D" + WQ.aMW + "+", WQ.aNb + "LT" + WQ.aNb + "5"),
    D_MINUS(WQ.aNb + "D" + WQ.aNg + "-", WQ.aNb + "HT" + WQ.aNg + "6"),
    F(WQ.aNg + "F", WQ.aNg + "LT6");

    private static final Map<String, afg> VALUES;
    private final String skillTierDisplay;
    private final String mcTiersDisplay;

    private afg(String string2, String string3) {
        this.skillTierDisplay = string2;
        this.mcTiersDisplay = string3;
    }

    public String getSkillTierDisplay() {
        return this.skillTierDisplay;
    }

    public String getMcTiersDisplay() {
        return this.mcTiersDisplay;
    }

    public static afg fromString(String string) {
        return VALUES.get(string);
    }

    static {
        VALUES = new HashMap<String, afg>();
        for (afg afg2 : afg.values()) {
            VALUES.put(WY.stripColorCodesIncludingInvalid(afg2.getSkillTierDisplay()), afg2);
        }
    }
}

