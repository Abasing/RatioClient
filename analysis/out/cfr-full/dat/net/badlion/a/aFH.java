/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aBN;

@aBN
public enum afh {
    FIREBALL_FIGHT(LC.cW("Fireball Fight"), "fireballfight"),
    BRIDGE(LC.cW("Bridge"), "bridge"),
    BEDWARS(LC.cW("Bedwars"), "bedwars"),
    BEDFIGHT(LC.cW("Bed Fight"), "bedfight"),
    SUMO(LC.cW("Sumo"), "sumo"),
    SKYWARS(LC.cW("Skywars"), "skywars"),
    SWORD(LC.cW("Sword (1.9+)"), "sword"),
    CRYSTAL(LC.cW("Crystal (1.9+)"), "crystal"),
    SMP(LC.cW("SMP (1.9+)"), "smp"),
    DIAPOT(LC.cW("Diamond Pot (1.9+)"), "diapot"),
    NETHPOT(LC.cW("Netherite Pot (1.9+)"), "nethpot"),
    NEWUHC(LC.cW("UHC (1.9+)"), "newuhc");

    private final String displayName;
    private final String apiName;

    private afh(String string2, String string3) {
        this.displayName = string2;
        this.apiName = string3;
    }

    public String getDisplayName() {
        return LC.translate(this.displayName, new Object[0]);
    }

    public String getApiName() {
        return this.apiName;
    }
}

