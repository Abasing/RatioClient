/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableObject
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.YQ;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.ais;
import net.badlion.a.alj;
import net.badlion.a.alo;
import net.badlion.a.alp;
import net.badlion.a.alq;
import net.badlion.a.alr;
import net.badlion.a.als;
import net.badlion.a.alt;
import net.badlion.a.alu;
import net.badlion.a.alv;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;

public class ali {
    private final transient String[] bus = new String[]{"Primary Map", "Spirit Leap Overlay", "Secondary Map"};
    private transient int but = 0;
    private final transient MutableBoolean buu = new MutableBoolean(false);
    private final transient MutableBoolean buv = new MutableBoolean(false);
    private final transient MutableBoolean buw = new MutableBoolean(false);
    private final transient MutableBoolean bux = new MutableBoolean(false);
    private final transient MutableBoolean buy = new MutableBoolean(false);
    private final transient MutableBoolean buz = new MutableBoolean(false);
    private final transient MutableBoolean buA = new MutableBoolean(false);
    private final transient MutableBoolean buB = new MutableBoolean(false);
    @aBP
    public alj[] renderContexts = new alj[3];
    @aBP
    public MutableBoolean boxWitherDoors = new MutableBoolean(false);
    @aBP
    public MutableBoolean enableSpiritLeapOverlay = new MutableBoolean(false);
    @aBP
    public MutableBoolean leapMapSameAsPrimary = new MutableBoolean(true);
    @aBP
    public MutableBoolean clearedRoomInfo = new MutableBoolean(true);
    @aBP
    public MutableBoolean roomClearTime = new MutableBoolean(true);
    private transient boolean buC = false;

    public void a(YQ yQ2, ais ais2) {
        Object object;
        Integer[] integerArray;
        if (this.renderContexts[0] == null) {
            this.reset();
        }
        if (this.but == 1 && this.enableSpiritLeapOverlay.isFalse()) {
            this.but = 0;
        }
        String string = LC.b("Dungeon Map Options For: ", new Object[0]);
        Integer n3 = this.but;
        if (this.enableSpiritLeapOverlay.isTrue()) {
            Integer[] integerArray2 = new Integer[3];
            integerArray2[0] = 0;
            integerArray2[1] = 1;
            integerArray = integerArray2;
            integerArray2[2] = 2;
        } else {
            Integer[] integerArray3 = new Integer[2];
            integerArray3[0] = 0;
            integerArray = integerArray3;
            integerArray3[1] = 2;
        }
        alo alo2 = new alo(new Ze<Integer>(string, n3, integerArray, n2 -> {
            this.but = n2;
            ais2.refreshSettingsPage();
        }, n2 -> this.bus[n2]), (MutableBoolean)null, null);
        yQ2.a((YN<?, ?>)alo2);
        alj alj2 = this.fx(this.but);
        if (!alj2.aKE()) {
            object = this.but == 0 ? LC.b("Enable Map", new Object[0]) : LC.b("Enable Secondary Map", new Object[0]);
            alo2.b(new YN[]{new Zh((String)object, alj2.renderMap, ais2.refreshSettings)});
        } else {
            alo2.b(new YN[]{new Zh(LC.b("Spirit Leap Matches Primary", new Object[0]), this.leapMapSameAsPrimary, ais2.refreshSettings)});
        }
        if (alj2.aKE() && this.leapMapSameAsPrimary.isFalse() || !alj2.aKE() && alj2.renderMap.isTrue()) {
            alo alo3;
            alo alo4;
            object = new alo(new Ze<alu>(LC.b("Map Style", new Object[0]), (alu)((Object)alj2.mapStyle.getValue()), (V[])alu.values(), alu2 -> {
                alj2.mapStyle.setValue((Object)alu2);
                ais2.refreshSettingsPage();
            }), this.buu, ais2::refreshSettingsPage);
            alo2.b((YN<?, ?>)object);
            alo alo5 = new alo((YN)new Zj(LC.b("Border Color", new Object[0]), alj2.borderColor).aoK(), this.buA, ais2::refreshSettingsPage);
            ((alo)object).b((YN<?, ?>)alo5);
            alo5.b(new YN[]{new Zl(LC.b("Border Width", new Object[0]), alj2.mapBorderWidth, 0.0f, 5.0f, 0.5f)});
            ((alo)object).b(new YN[]{new Zj(LC.b("Background Color", new Object[0]), alj2.backgroundColor).aoK()});
            if (alj2.mapStyle.getValue() == alu.CUSTOM) {
                ((alo)object).b(new Zl(LC.b("Room Gap", new Object[0]), alj2.roomGapPercent, 0.0f, 100.0f, 5.0f), new Zl(LC.b("Door width", new Object[0]), alj2.doorWidthPercent, 0.0f, 100.0f, 5.0f), new Zj(LC.b("Room Color - Normal", new Object[0]), alj2.normalRoomColor).aoK(), new Zj(LC.b("Room Color - Spawn", new Object[0]), alj2.spawnRoomColor).aoK(), new Zj(LC.b("Room Color - Puzzle", new Object[0]), alj2.puzzleRoomColor).aoK(), new Zj(LC.b("Room Color - Miniboss", new Object[0]), alj2.minibossRoomColor).aoK(), new Zj(LC.b("Room Color - Fairy", new Object[0]), alj2.fairyRoomColor).aoK(), new Zj(LC.b("Room Color - Blood", new Object[0]), alj2.bloodRoomColor).aoK(), new Zj(LC.b("Room Color - Trap", new Object[0]), alj2.trapRoomColor).aoK(), new Zj(LC.b("Room Color - Unknown", new Object[0]), alj2.unknownRoomColor).aoK(), new Zj(LC.b("Door Color - Wither", new Object[0]), alj2.witherRoomColor).aoK());
            }
            alo alo6 = new alo(new Ze<alv>(LC.b("Tick Style", new Object[0]), (alv)((Object)alj2.tickStyle.getValue()), (V[])alv.knownRoomValues(), alv2 -> {
                alj2.tickStyle.setValue((Object)alv2);
                ais2.refreshSettingsPage();
            }), this.buv, ais2::refreshSettingsPage);
            alo2.b((YN<?, ?>)alo6);
            if (alj2.tickStyle.getValue() == alv.ROOM_NAME || alj2.tickStyle.getValue() == alv.SECRETS || alj2.tickStyle.getValue() == alv.SECRETS_AND_NAME) {
                alo4 = new alo(new Ze<alv>(LC.b("Secondary Tick Style", new Object[0]), (alv)((Object)alj2.tickStyleSecondary.getValue()), (V[])alv.unknownRoomValues(), alv2 -> alj2.tickStyleSecondary.setValue((Object)alv2), LC.b("Secondary style is used when the exact room has not been identified yet.", new Object[0])), this.buw, ais2::refreshSettingsPage);
                alo6.b((YN<?, ?>)alo4);
                alo4.b(new YN[]{new Zh(LC.b("Use Secondary Tick Style For Completed Rooms", new Object[0]), alj2.secondaryForCompleted)});
            }
            alo6.b(new YN[]{new Ze<alv>(LC.b("Puzzle Tick Style", new Object[0]), (alv)((Object)alj2.tickStylePuzzle.getValue()), (V[])alv.knownRoomValues(), alv2 -> alj2.tickStylePuzzle.setValue((Object)alv2))});
            alo6.hC(LC.b("Advanced", new Object[0]));
            alo6.b(new Zh(LC.b("Center Checkmarks", new Object[0]), alj2.centerTicks), new Zh(LC.b("Show Over Heads", new Object[0]), alj2.tickOverHeads), new Zl(LC.b("Tick Scale", new Object[0]), alj2.tickScale, 0.0f, 100.0f, 10.0f));
            alo4 = new alo(new Ze<alt>(LC.b("Player Heads", new Object[0]), (alt)((Object)alj2.showHeads.getValue()), (V[])alt.values(), alt2 -> {
                alj2.showHeads.setValue((Object)alt2);
                ais2.refreshSettingsPage();
            }), this.bux, ais2::refreshSettingsPage);
            alo2.b((YN<?, ?>)alo4);
            alo4.b(new YN[]{new Zl(LC.b("Head Scale", new Object[0]), alj2.headScale, 1.0f, 6.0f, 0.5f)});
            if (alj2.showHeads.getValue() != alt.ICONS && alj2.showHeads.getValue() != alt.OFF) {
                alo3 = new alo(new Ze<alp>(LC.b("Head Border", new Object[0]), (alp)((Object)alj2.headBorder.getValue()), (V[])alp.values(), alp2 -> {
                    alj2.headBorder.setValue((Object)alp2);
                    ais2.refreshSettingsPage();
                }), this.buy, ais2::refreshSettingsPage);
                alo4.b((YN<?, ?>)alo3);
                if (alj2.headBorder.getValue() != alp.NONE) {
                    alo3.b(new YN[]{new Zl(LC.b("Head Border Thickness", new Object[0]), alj2.headBorderThickness, 0.0f, 2.0f, 0.25f)});
                }
                if (alj2.headBorder.getValue() == alp.SINGLE_COLOR) {
                    if (alj2.showHeads.getValue() != alt.SELF_ICON) {
                        alo3.b(new YN[]{new Zj(LC.b("Self Border Color", new Object[0]), alj2.selfHeadColor).aoK()});
                    }
                    alo3.b(new YN[]{new Zj(LC.b("Others Border Color", new Object[0]), alj2.othersHeadColor).aoK()});
                }
                if (alj2.headBorder.getValue() == alp.CLASS_COLORS) {
                    alo3.b(new Zj(LC.b("Archer Border Color", new Object[0]), alj2.archerHeadColor).aoK(), new Zj(LC.b("Mage Border Color", new Object[0]), alj2.mageHeadColor).aoK(), new Zj(LC.b("Berserk Border Color", new Object[0]), alj2.berzHeadColor).aoK(), new Zj(LC.b("Tank Border Color", new Object[0]), alj2.tankHeadColor).aoK(), new Zj(LC.b("Healer Border Color", new Object[0]), alj2.healerHeadColor).aoK());
                }
            }
            if (!alj2.aKE()) {
                alo4.b((YN<?, ?>)new Ze<alq>(LC.b("Player Names On Map", new Object[0]), (alq)((Object)alj2.playerNames.getValue()), (V[])alq.values(), alq2 -> {
                    alj2.playerNames.setValue((Object)alq2);
                    ais2.refreshSettingsPage();
                }));
                alo3 = new alo(new Ze<als>(LC.b("Score Under Map Style", new Object[0]), (als)((Object)alj2.scoreInfo.getValue()), (V[])als.values(), als2 -> {
                    alj2.scoreInfo.setValue((Object)als2);
                    ais2.refreshSettingsPage();
                }), this.buz, ais2::refreshSettingsPage);
                alo2.b((YN<?, ?>)alo3);
                if (alj2.scoreInfo.getValue() == als.SIMPLIFIED) {
                    alo3.b(new YN[]{new Zh(LC.b("Show 'Mimic:' Before Tick/Cross", new Object[0]), alj2.scoreInfoSimplifiedShowMimicText)});
                }
                alo2.hC("Other");
                alo alo7 = new alo((YN)new Zh(LC.b("Spinny Map", new Object[0]), alj2.spinnyMap, ais2.refreshSettings), this.buB, ais2::refreshSettingsPage);
                if (alj2.spinnyMap.isTrue()) {
                    alo7.b((YN<?, ?>)new Zh(LC.b("Orient Icons", new Object[0]), alj2.orientIcons));
                }
                alo2.b(new Zh(LC.b("Show Map In Boss", new Object[0]), alj2.showInBoss), new Zh(LC.b("Show Tabs On Map", new Object[0]), alj2.showTabs), alo7, new Zh(LC.b("Centered Map", new Object[0]), alj2.centeredMap), new Ze<alr>(LC.b("Current Room Info", new Object[0]), (alr)((Object)alj2.currentRoomInfo.getValue()), (V[])alr.values(), alr2 -> alj2.currentRoomInfo.setValue((Object)alr2)));
            }
        }
        yQ2.a(new Zh(LC.b("Spirit Leap Overlay", new Object[0]), this.enableSpiritLeapOverlay, ais2.refreshSettings), new Zh(LC.b("Box Wither Doors", new Object[0]), this.boxWitherDoors), new Zh(LC.b("Room Clear Time (Puzzle/Trap/Blood/MiniBoss)", new Object[0]), this.roomClearTime), new Zh(LC.b("Dungeon Clear Breakdown", new Object[0]), LC.b("Gives info about how much each person contributed at the end of the run.", new Object[0]), this.clearedRoomInfo));
    }

    public void reset() {
        this.enableSpiritLeapOverlay.setValue(false);
        this.boxWitherDoors.setValue(false);
        this.roomClearTime.setValue(true);
        this.leapMapSameAsPrimary.setValue(true);
        this.clearedRoomInfo.setValue(true);
        this.renderContexts[0] = this.aKw();
        this.renderContexts[1] = this.aKx();
        this.renderContexts[2] = this.aKy();
    }

    private alj aKw() {
        return new alj();
    }

    private alj aKx() {
        alj alj2 = new alj();
        if (this.leapMapSameAsPrimary.isTrue()) {
            alj2 = this.renderContexts[0].aKG();
        }
        this.a(alj2);
        return alj2;
    }

    private alj aKy() {
        alj alj2 = new alj();
        alj2.spinnyMap.setValue(true);
        alj2.centeredMap.setValue(true);
        alj2.renderMap.setValue(false);
        alj2.scoreInfo.setValue((Object)als.NONE);
        alj2.showTabs.setValue(false);
        alj2.showInBoss.setValue(false);
        return alj2;
    }

    private void a(alj alj2) {
        alj2.showTabs = new az(false);
        alj2.scoreInfo = new MutableObject((Object)als.NONE);
        alj2.playerNames = new MutableObject((Object)alq.ALWAYS);
        alj2.spinnyMap = new az(false);
        alj2.centeredMap = new az(false);
        alj2.aKF();
    }

    public alj fx(int n2) {
        if (this.renderContexts[0] == null) {
            this.reset();
        }
        if (this.renderContexts[0].mapStyle.getValue() == null) {
            this.renderContexts[0].mapStyle.setValue((Object)alu.LEGAL_MAP);
        }
        if (!this.buC && n2 == 1 && this.leapMapSameAsPrimary.isTrue()) {
            this.buC = true;
            this.aKx();
        }
        if (n2 == 1) {
            this.renderContexts[1].aKF();
        }
        return this.renderContexts[n2];
    }
}

