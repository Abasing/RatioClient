/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amZ {
    private static final Logger LOGGER = LogManager.getLogger(amZ.class);
    private static final aCN bro = new aCN(1.0f, 0.0f, 0.0f, 1.0f);
    private static final aCN bzC = new aCN(1.0f, 0.5f, 0.0f, 1.0f);
    private static final aCN bzD = new aCN(1.0f, 1.0f, 0.0f, 1.0f);
    private static final aCN brp = new aCN(0.0f, 1.0f, 0.0f, 1.0f);
    private static final int Y = 79;
    private final int x;
    private final int z;
    private a bzE = a.EMPTY;
    private int bzF = 0;

    public amZ(int n2, int n3) {
        this.x = n2;
        this.z = n3;
    }

    public void reset() {
        this.bzE = a.EMPTY;
        this.bzF = 0;
    }

    public void update() {
        for (UI uI2 : db.minecraft.kA().getEntities()) {
            if (!uI2.zM() || !uI2.WL() || uI2.isDead() || uI2.WN() == null || Math.abs(uI2.lO() - (double)this.x) + Math.abs(uI2.lQ() - (double)this.z) > 1.0) continue;
            String string = WY.getTextWithoutFormattingCodes(uI2.WN());
            if (string.equals("PROGRESS: COMPLETE")) {
                this.bzE = a.BUILDING;
                this.bzF = 100;
            } else if (string.startsWith("PROGRESS: ")) {
                this.bzE = a.BUILDING;
                String string2 = string.split(" ")[1].replace("%", "");
                try {
                    this.bzF = Integer.parseInt(string2);
                }
                catch (NumberFormatException numberFormatException) {
                    LOGGER.error("Failed to parse building progress!");
                }
            }
            if (!string.equals("\u2713 SUPPLIES RECEIVED \u2713")) continue;
            this.bzE = a.FULL;
        }
    }

    public void cM(float f2) {
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().showKuudraSupplyPiles.isFalse() || this.bzE == a.FULL || this.bzE == a.BUILDING && this.bzF == 100) {
            return;
        }
        aCN aCN2 = this.bzE == a.BUILDING && this.bzF > 90 ? brp : (this.bzE == a.BUILDING && this.bzF > 65 ? bzD : (this.bzE == a.BUILDING && this.bzF > 50 ? bzC : bro));
        ci.a((double)this.x - 0.5, 0.0, (double)this.z - 0.5, aCN2, true, f2);
    }

    public void dg(float f2) {
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
            return;
        }
        if (this.bzE != a.BUILDING) {
            return;
        }
        if (this.bzF == 100) {
            return;
        }
        String string = this.bzF > 90 ? WY.GREEN.toString() : (this.bzF > 65 ? WY.YELLOW.toString() : (this.bzF > 50 ? WY.GOLD.toString() : WY.RED.toString()));
        ci.a(this.x, 80.0, (double)this.z, string + this.bzF + "%", false, true, false, f2);
    }

    public boolean aOI() {
        return this.bzE == a.FULL;
    }

    public int aOJ() {
        return this.bzF;
    }

    public double g(double d2, double d3) {
        return Math.pow((double)this.x - d2, 2.0) + Math.pow((double)this.z - d3, 2.0);
    }

    public double getX() {
        return this.x;
    }

    public double lg() {
        return this.z;
    }

    private static enum a {
        EMPTY,
        FULL,
        BUILDING;

    }
}

