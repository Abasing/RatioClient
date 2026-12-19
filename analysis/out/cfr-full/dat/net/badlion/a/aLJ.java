/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableObject
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.akA;
import net.badlion.a.alB;
import net.badlion.a.alH;
import net.badlion.a.alL;
import net.badlion.a.alh;
import net.badlion.a.alk;
import net.badlion.a.all;
import net.badlion.a.alp;
import net.badlion.a.alq;
import net.badlion.a.alr;
import net.badlion.a.als;
import net.badlion.a.alt;
import net.badlion.a.alu;
import net.badlion.a.alv;
import net.badlion.a.alw;
import net.badlion.a.asA;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableObject;

public class alj {
    private static final Map<alL, aCN> buD = new alk(alL.class);
    private static final Map<alL, aCN> buE = new all(alL.class);
    private static final aCN buF = new aCN(-10734578);
    @aBP
    public MutableBoolean renderMap = new MutableBoolean(true);
    @aBP
    public MutableObject<alu> mapStyle = new MutableObject((Object)alu.LEGAL_MAP);
    @aBP
    public MutableObject<alt> showHeads = new MutableObject((Object)alt.HEADS);
    @aBP
    public MutableObject<alp> headBorder = new MutableObject((Object)alp.CLASS_COLORS);
    @aBP
    public MutableDouble headBorderThickness = new MutableDouble(1.0);
    @aBP
    public MutableDouble headScale = new MutableDouble(4.0);
    @aBP
    public MutableDouble tickScale = new MutableDouble(80.0);
    @aBP
    public MutableObject<alv> tickStyle = new MutableObject((Object)alv.SECRETS);
    @aBP
    public MutableObject<alv> tickStyleSecondary = new MutableObject((Object)alv.FANCY);
    @aBP
    public MutableObject<alv> tickStylePuzzle = new MutableObject((Object)alv.ROOM_NAME);
    @aBP
    public MutableBoolean secondaryForCompleted = new MutableBoolean(true);
    @aBP
    public MutableBoolean tickOverHeads = new MutableBoolean(false);
    @aBP
    public MutableBoolean centerTicks = new MutableBoolean(true);
    @aBP
    public MutableObject<alq> playerNames = new MutableObject((Object)alq.LEAP_HELD);
    @aBP
    public MutableObject<alr> currentRoomInfo = new MutableObject((Object)alr.OFF);
    @aBP
    public MutableObject<als> scoreInfo = new MutableObject((Object)als.SIMPLIFIED);
    @aBP
    public MutableBoolean scoreInfoSimplifiedShowMimicText = new MutableBoolean(true);
    @aBP
    public MutableBoolean showInBoss = new MutableBoolean(true);
    @aBP
    public MutableBoolean showTabs = new MutableBoolean(true);
    @aBP
    public MutableBoolean spinnyMap = new MutableBoolean(false);
    @aBP
    public MutableBoolean orientIcons = new MutableBoolean(true);
    @aBP
    public MutableBoolean centeredMap = new MutableBoolean(false);
    @aBP
    public aCN borderColor = new aCN(-16777216);
    @aBP
    public aCN backgroundColor = new aCN(0x55000000);
    @aBP
    public aCN normalRoomColor = new aCN(-9288933);
    @aBP
    public aCN spawnRoomColor = new aCN(-16745472);
    @aBP
    public aCN puzzleRoomColor = new aCN(-5092136);
    @aBP
    public aCN minibossRoomColor = new aCN(-1710797);
    @aBP
    public aCN fairyRoomColor = new aCN(-884827);
    @aBP
    public aCN bloodRoomColor = new aCN(-65536);
    @aBP
    public aCN trapRoomColor = new aCN(-2588877);
    @aBP
    public aCN unknownRoomColor = new aCN(-12500671);
    @aBP
    public aCN witherRoomColor = new aCN(-16777216);
    @aBP
    public MutableDouble roomGapPercent = new MutableDouble(20.0);
    @aBP
    public MutableDouble mapBorderWidth = new MutableDouble(1.5);
    @aBP
    public MutableDouble doorWidthPercent = new MutableDouble(30.0);
    @aBP
    public aCN selfHeadColor = new aCN(-16777216);
    @aBP
    public aCN othersHeadColor = new aCN(-16777216);
    @aBP
    public aCN mageHeadColor = new aCN(-12135726);
    @aBP
    public aCN healerHeadColor = new aCN(-1030416);
    @aBP
    public aCN archerHeadColor = new aCN(-14767566);
    @aBP
    public aCN tankHeadColor = new aCN(-6908266);
    @aBP
    public aCN berzHeadColor = new aCN(-65536);
    private transient boolean buG = false;

    public double aKz() {
        return this.mapBorderWidth.getValue();
    }

    private double aKA() {
        switch ((alu)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                return 25.0;
            }
            case LEGAL_MAP: {
                return 23.0;
            }
        }
        return this.roomGapPercent.getValue();
    }

    public double c(alw alw2) {
        double d2 = this.aKA();
        return (100.0 - this.aKz() * 2.0) / (double)Math.max(alw2.aKT(), alw2.aKU()) * (100.0 - d2) / 100.0;
    }

    public double d(alw alw2) {
        double d2;
        switch ((alu)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                d2 = 42.0;
                break;
            }
            case LEGAL_MAP: {
                d2 = 33.0;
                break;
            }
            default: {
                d2 = this.doorWidthPercent.getValue();
            }
        }
        return this.c(alw2) * d2 / 100.0;
    }

    public void tickColors() {
        this.borderColor.awq();
        this.backgroundColor.awq();
        switch ((alu)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                for (aCN aCN2 : buD.values()) {
                    aCN2.awq();
                }
                break;
            }
            case LEGAL_MAP: {
                for (aCN aCN3 : buE.values()) {
                    aCN3.awq();
                }
                buF.awq();
                break;
            }
            case CUSTOM: {
                this.normalRoomColor.awq();
                this.spawnRoomColor.awq();
                this.puzzleRoomColor.awq();
                this.minibossRoomColor.awq();
                this.fairyRoomColor.awq();
                this.bloodRoomColor.awq();
                this.trapRoomColor.awq();
                this.unknownRoomColor.awq();
                this.witherRoomColor.awq();
            }
        }
        this.selfHeadColor.awq();
        this.othersHeadColor.awq();
        this.mageHeadColor.awq();
        this.healerHeadColor.awq();
        this.archerHeadColor.awq();
        this.tankHeadColor.awq();
        this.berzHeadColor.awq();
    }

    public double e(alw alw2) {
        double d2 = this.aKA();
        return (100.0 - this.aKz() * 2.0) / (double)Math.max(alw2.aKT(), alw2.aKU()) * d2 / 100.0;
    }

    public aCN a(alL alL2, boolean bl2) {
        switch ((alu)((Object)this.mapStyle.getValue())) {
            case HYPIXEL: {
                return buD.get((Object)alL2);
            }
            case LEGAL_MAP: {
                if (bl2 && alL2 == alL.NORMAL) {
                    return buF;
                }
                return buE.get((Object)alL2);
            }
            case CUSTOM: {
                switch (alL2) {
                    case SPAWN: {
                        return this.spawnRoomColor;
                    }
                    case NORMAL: {
                        return this.normalRoomColor;
                    }
                    case PUZZLE: {
                        return this.puzzleRoomColor;
                    }
                    case MINIBOSS: {
                        return this.minibossRoomColor;
                    }
                    case FAIRY: {
                        return this.fairyRoomColor;
                    }
                    case BLOOD: {
                        return this.bloodRoomColor;
                    }
                    case TRAP: {
                        return this.trapRoomColor;
                    }
                    case UNKNOWN: {
                        return this.unknownRoomColor;
                    }
                    case WITHER: {
                        return this.witherRoomColor;
                    }
                }
            }
        }
        return null;
    }

    public boolean aKB() {
        if (this.playerNames.getValue() == alq.LEAP_HELD) {
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return false;
            }
            Vg vg2 = uP2.YD();
            if (vg2 == null) {
                return false;
            }
            String string = asA.ad(vg2);
            return "SPIRIT_LEAP".equals(string) || "INFINITE_SPIRIT_LEAP".equals(string);
        }
        return this.playerNames.getValue() == alq.ALWAYS;
    }

    public boolean aKC() {
        return this.tickStyle.getValue() != alv.SECRETS && this.tickStyle.getValue() != alv.ROOM_NAME && this.tickStyle.getValue() != alv.SECRETS_AND_NAME || this.tickStyleSecondary.getValue() != alv.NONE;
    }

    public alh f(alH alH2) {
        alv alv2;
        if (alH2.aLA() != alL.PUZZLE) {
            boolean bl2 = this.aKD();
            if (bl2 && alH2.aLJ() != -1 && (alH2.aLJ() != alH2.aLI() || !this.secondaryForCompleted.isTrue())) {
                return null;
            }
            alv2 = bl2 ? (alv)((Object)this.tickStyleSecondary.getValue()) : (alv)((Object)this.tickStyle.getValue());
        } else {
            alv2 = (alv)((Object)this.tickStylePuzzle.getValue());
        }
        switch (alv2) {
            case FANCY: {
                switch (alH2.aLG()) {
                    case COMPLETED: {
                        return alh.FANCY_GREEN;
                    }
                    case CLEARED: {
                        return alh.FANCY_WHITE;
                    }
                    case ADJACENT: {
                        return alh.FANCY_UNKNOWN;
                    }
                    case FAILED: {
                        return alh.FANCY_CROSS;
                    }
                }
            }
            case HIGHRES: {
                switch (alH2.aLG()) {
                    case COMPLETED: {
                        return alh.HIGHRES_GREEN;
                    }
                    case CLEARED: {
                        return alh.HIGHRES_WHITE;
                    }
                    case ADJACENT: {
                        return alh.HIGHRES_UNKNOWN;
                    }
                    case FAILED: {
                        return alh.HIGHRES_CROSS;
                    }
                }
            }
            case HYPIXEL_OLD: {
                switch (alH2.aLG()) {
                    case COMPLETED: {
                        return alh.HYPIXEL_OLD_GREEN;
                    }
                    case CLEARED: {
                        return alh.HYPIXEL_OLD_WHITE;
                    }
                    case ADJACENT: {
                        return alh.HYPIXEL_OLD_UNKNOWN;
                    }
                    case FAILED: {
                        return alh.HYPIXEL_OLD_CROSS;
                    }
                }
            }
            case HYPIXEL_NEW: {
                switch (alH2.aLG()) {
                    case COMPLETED: {
                        return alh.HYPIXEL_NEW_GREEN;
                    }
                    case CLEARED: {
                        return alh.HYPIXEL_NEW_WHITE;
                    }
                    case ADJACENT: {
                        return alh.HYPIXEL_NEW_UNKNOWN;
                    }
                    case FAILED: {
                        return alh.HYPIXEL_NEW_CROSS;
                    }
                }
            }
        }
        return null;
    }

    public double f(alw alw2) {
        return this.c(alw2) * this.tickScale.getValue() / 100.0;
    }

    public boolean aKD() {
        return this.tickStyle.getValue() == alv.ROOM_NAME || this.tickStyle.getValue() == alv.SECRETS || this.tickStyle.getValue() == alv.SECRETS_AND_NAME;
    }

    public aCN b(alB alB2) {
        akA akA2;
        if (this.headBorder.getValue() == alp.CLASS_COLORS && (akA2 = alB2.aJD()) != null) {
            switch (akA2) {
                case MAGE: {
                    return this.mageHeadColor;
                }
                case TANK: {
                    return this.tankHeadColor;
                }
                case ARCHER: {
                    return this.archerHeadColor;
                }
                case HEALER: {
                    return this.healerHeadColor;
                }
                case BERSERKER: {
                    return this.berzHeadColor;
                }
            }
        }
        if (alB2.lb()) {
            return this.selfHeadColor;
        }
        return this.othersHeadColor;
    }

    public boolean aKE() {
        return this.buG;
    }

    public void aKF() {
        this.buG = true;
    }

    public alj aKG() {
        alj alj2 = new alj();
        alj2.renderMap = this.renderMap;
        alj2.mapStyle = this.mapStyle;
        alj2.showHeads = this.showHeads;
        alj2.headBorder = this.headBorder;
        alj2.headBorderThickness = this.headBorderThickness;
        alj2.headScale = this.headScale;
        alj2.tickScale = this.tickScale;
        alj2.tickStyle = this.tickStyle;
        alj2.tickStyleSecondary = this.tickStyleSecondary;
        alj2.tickStylePuzzle = this.tickStylePuzzle;
        alj2.secondaryForCompleted = this.secondaryForCompleted;
        alj2.tickOverHeads = this.tickOverHeads;
        alj2.centerTicks = this.centerTicks;
        alj2.playerNames = this.playerNames;
        alj2.currentRoomInfo = this.currentRoomInfo;
        alj2.scoreInfo = this.scoreInfo;
        alj2.scoreInfoSimplifiedShowMimicText = this.scoreInfoSimplifiedShowMimicText;
        alj2.showInBoss = this.showInBoss;
        alj2.showTabs = this.showTabs;
        alj2.spinnyMap = this.spinnyMap;
        alj2.orientIcons = this.orientIcons;
        alj2.centeredMap = this.centeredMap;
        alj2.borderColor = this.borderColor;
        alj2.backgroundColor = this.backgroundColor;
        alj2.normalRoomColor = this.normalRoomColor;
        alj2.spawnRoomColor = this.spawnRoomColor;
        alj2.puzzleRoomColor = this.puzzleRoomColor;
        alj2.minibossRoomColor = this.minibossRoomColor;
        alj2.fairyRoomColor = this.fairyRoomColor;
        alj2.bloodRoomColor = this.bloodRoomColor;
        alj2.trapRoomColor = this.trapRoomColor;
        alj2.unknownRoomColor = this.unknownRoomColor;
        alj2.witherRoomColor = this.witherRoomColor;
        alj2.roomGapPercent = this.roomGapPercent;
        alj2.mapBorderWidth = this.mapBorderWidth;
        alj2.doorWidthPercent = this.doorWidthPercent;
        alj2.selfHeadColor = this.selfHeadColor;
        alj2.othersHeadColor = this.othersHeadColor;
        alj2.mageHeadColor = this.mageHeadColor;
        alj2.healerHeadColor = this.healerHeadColor;
        alj2.archerHeadColor = this.archerHeadColor;
        alj2.tankHeadColor = this.tankHeadColor;
        alj2.berzHeadColor = this.berzHeadColor;
        return alj2;
    }
}

