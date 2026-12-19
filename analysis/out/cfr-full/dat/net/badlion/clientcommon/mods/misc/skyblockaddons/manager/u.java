/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.UP;
import net.badlion.a.UV;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.Vt;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.Yj;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akB;
import net.badlion.a.aka;
import net.badlion.a.akb;
import net.badlion.a.ake;
import net.badlion.a.aoU;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.eS;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fa;
import net.badlion.a.fk;
import net.badlion.a.fq;
import net.badlion.a.fx;
import net.badlion.clientcommon.util.cb;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class u
extends aiP {
    private static final Pattern blT = Pattern.compile("\u00a7cI can't reach any (?<mobName>[A-Za-z]*)(?:s)");
    private static final Pattern blU = Pattern.compile("([0-9])s ([0-9]) hits");
    private static final Object blV = new Object();
    private final Cache<Integer, Object> blW = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private a blX = null;
    private long blY = -1L;
    private b blZ = null;
    private String bma = null;
    private String bmb = null;
    private long bmc = -1L;
    private aCN titleColor;
    private aCN bmd;
    private int bme = -1;
    private String bmf = "";
    private long bmg = -1L;
    private long bmh = -1L;
    private boolean bmi = false;
    private String bmj = "";
    @aiG
    private final ajZ.a bmk = new ajZ.a().aHW().a(() -> aiP.getSkyblockAddons().showDungeon3FireFreezeTimer.isTrue()).hq("[BOSS] The Professor: Oh? You found my Guardians' one weakness?").aHW().a((aka aka2, Matcher matcher) -> {
        this.bmg = System.currentTimeMillis() + 5100L;
    });
    @aiG
    private final ajZ.a bml = new ajZ.a().a(() -> aiP.getSkyblockAddons().betterBatphone.isTrue() && this.bmi).a(ake.STARTS_WITH, "\u00a7a\u2706").a((aka aka2, Matcher matcher) -> {
        for (Xl xl2 : aka2.qE.ajr()) {
            UV uV2 = xl2.ajw().ajM();
            if (uV2 == null || !uV2.ZI() || uV2.getValue() == null || !uV2.getValue().startsWith("/cb ") || !uV2.getValue().contains("-")) continue;
            this.bmj = uV2.getValue();
            this.a(b.SLAYER_BOSS_FINISHED_REMINDER, System.currentTimeMillis());
            this.bmi = false;
            return;
        }
    });
    @aiG
    private final ajZ.a bmm = new ajZ.a().aHW().b(Pattern.compile("QUIVER! You have run out of (?<type>\\w+) Arrows!")).a(akb.bqF).a(() -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().noArrowsLeftAlert.isTrue()).a((aka aka2, Matcher matcher) -> {
        db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
        this.fo(-1);
        this.gU(matcher.group("type"));
        this.a(b.NO_ARROWS_LEFT_ALERT, System.currentTimeMillis());
    });
    @aiG
    private final ajZ.a bmn = new ajZ.a().aHW().b(Pattern.compile("QUIVER! You only have (?<arrows>[0-9]+) (?<type>\\w+) Arrows left!")).a(akb.bqF).a(() -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().noArrowsLeftAlert.isTrue()).a((aka aka2, Matcher matcher) -> {
        int n2 = Integer.parseInt(matcher.group("arrows"));
        db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
        this.fo(n2);
        this.gU(matcher.group("type"));
        this.a(b.NO_ARROWS_LEFT_ALERT, System.currentTimeMillis());
    });
    @aiG
    private ajZ.a bmo = new ajZ.a().aHW().hq("Mining Speed Boost is now available!").a(() -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().showMiningBoostAlert.isTrue()).a((aka aka2, Matcher matcher) -> {
        db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
        this.a(b.MINING_SPEED_BOOST, System.currentTimeMillis());
    });
    @aiG
    private final ajZ.a bmp = new ajZ.a().aHW().hq("New day! Your Sky Mall buff changed!").a(() -> aiP.getSkyblockAddons().skyMallBuffWarning.isTrue()).a(() -> asw.getCurrentLocation() != null).a(() -> asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT).a((aka aka2, Matcher matcher) -> {
        this.bmc = System.currentTimeMillis();
        this.blZ = b.NEW_SKYBLOCK_DAY;
        db.minecraft.UP().b("random.pop", 1.0f, 1.0f);
    });

    @aiG
    private void a(fk fk2) {
        if (fk2.kR() == Yj.PICKUP && fk2.kS() != null) {
            UZ uZ2;
            Vg vg2 = fk2.kS().abt().cJ(fk2.kS().abs());
            if (db.minecraft.US() != null && db.minecraft.US().afN() && (uZ2 = (UZ)db.minecraft.UP().Zb()).ZQ() != null && uZ2.ZQ().startsWith("Abiphone ") && !vg2.isEmpty() && vg2.aaG() && WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).trim().equals("Maddox the Slayer")) {
                this.bmi = true;
            }
        }
    }

    @aiG
    private void a(eS eS2) {
        Vg vg2;
        if (eS2.kI() == 1 && !(vg2 = db.minecraft.UP().YD()).isEmpty() && vg2.getDisplayName().equals("\u00a7aMaddox Batphone") && !this.bmi) {
            this.bmi = true;
        }
    }

    @aiG
    private void a(fa fa2) {
        if (db.minecraft.UT().aft() != null && fa2.kM() == 0 && !this.bmj.isEmpty() && db.minecraft.UP() != null) {
            db.minecraft.UP().dP(this.bmj);
            this.bmj = "";
        }
    }

    @aiG
    private void e(fT fT2) {
        Object object;
        ais ais2 = aiP.getSkyblockAddons();
        if (this.bmg != -1L) {
            if (this.bmg < System.currentTimeMillis()) {
                this.bmg = -1L;
                this.a(b.FIRE_FREEZE_ALERT, System.currentTimeMillis());
                this.gV((Object)((Object)WY.GREEN) + "NOW!");
            } else {
                this.a(b.FIRE_FREEZE_ALERT, System.currentTimeMillis());
                object = String.format(Locale.ROOT, "%.2f", (double)(this.bmg - System.currentTimeMillis()) / 1000.0);
                this.gV((Object)((Object)WY.RED) + (String)object + "s");
            }
        }
        if (ais2.showDungeon4BearSpawnTimer.isTrue() && db.minecraft.kA() != null && asw.isInDungeon() && ais.bhD.aJe() != null && ais.bhD.aJe() == akB.FLOOR_IV) {
            object = db.minecraft.kA().k(ais.aDt()).alW();
            if (this.bmh == -1L) {
                if (object.akS()) {
                    this.bmh = System.currentTimeMillis() + 3500L;
                }
            } else if (object.akV()) {
                this.bmh = -1L;
            }
            if (this.bmh > 0L) {
                if (this.bmh < System.currentTimeMillis()) {
                    this.a(b.SPIRIT_BEAR_SPAWN, System.currentTimeMillis());
                    this.gV((Object)((Object)WY.GREEN) + "NOW!");
                    if (System.currentTimeMillis() - this.bmh > 1000L) {
                        this.a(b.SPIRIT_BEAR_SPAWN, 0L);
                        this.bmh = 0L;
                    }
                } else {
                    this.a(b.SPIRIT_BEAR_SPAWN, System.currentTimeMillis());
                    String string = String.format(Locale.ROOT, "%.2f", (double)(this.bmh - System.currentTimeMillis()) / 1000.0);
                    this.gV((Object)((Object)WY.RED) + string + "s");
                }
            }
        }
    }

    @aiK(aDT=5)
    private void aFy() {
        long l2 = System.currentTimeMillis();
        int n2 = aiP.getSkyblockAddons().warningCooldown.intValue() * 1000;
        long l3 = l2 - this.blY;
        if (this.blX != null) {
            if (l3 > (long)n2) {
                this.blX = null;
            } else {
                return;
            }
        }
        if (l3 < (long)(n2 + 5000)) {
            return;
        }
        if (aiP.getSkyblockAddons().alertInventoryFull.isTrue() && db.minecraft.US() == null && ais.aCv() && ais.bhb.aFR()) {
            db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
            this.blX = a.FULL_INVENTORY_WARNING;
            this.blY = l2;
        }
    }

    @aiG
    private void c(fq fq2) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return;
        }
        ais ais2 = aiP.getSkyblockAddons();
        long l2 = System.currentTimeMillis();
        int n2 = ais2.warningCooldown.intValue() * 1000;
        long l3 = l2 - this.bmc;
        if (this.blZ != null && l3 > (long)n2) {
            this.blZ = null;
            this.bmb = null;
        }
        boolean bl2 = ais2.alertFullMinions.isTrue();
        boolean bl3 = ais2.alertStoppedMinions.isTrue();
        boolean bl4 = ais2.alertVoidgloomBeacon.isTrue();
        for (UI uI2 : yc2.getEntities()) {
            Object object;
            double d2;
            Object object2;
            double d3;
            if (uI2.Wz() && !uI2.lb() && ais2.hidePlayersNearNPCs.isTrue() && uI2.WZ() < 5) {
                float f2 = uI2.Xs();
                if (asy.baS().containsKey(uI2.WI())) {
                    if (f2 != 20.0f) {
                        asy.baS().remove(uI2.WI());
                    }
                } else if (asy.Z(uI2)) {
                    asy.baS().put(uI2.WI(), (Vector3dc)new Vector3d(uI2.lO(), uI2.lP(), uI2.lQ()));
                }
            }
            if (this.blZ != null && this.blZ != b.FIRE_PILLAR_ALERT && l3 < (long)n2) continue;
            if (uI2.WL()) {
                ais.bhr.G(uI2);
                if (uI2.WM()) {
                    String string = uI2.WN();
                    if (l3 >= (long)(n2 + 5000) && asw.getCurrentLocation() == asw.ISLAND) {
                        Matcher matcher;
                        if (bl2 && string.equals("\u00a7cMy storage is full! :(")) {
                            this.bmc = l2;
                            db.minecraft.UP().b("random.pop", 1.0f, 1.0f);
                            this.blZ = b.MINION_FULL_WARNING;
                        } else if (bl3 && (matcher = blT.matcher(string)).matches()) {
                            this.bmc = l2;
                            db.minecraft.UP().b("random.pop", 1.0f, 1.0f);
                            this.blZ = b.MINION_STOP_WARNING;
                            this.bma = matcher.group("mobName");
                        }
                    }
                }
            }
            if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd() && uI2 instanceof UO && uI2.Xk() && (d3 = uI2.f(db.minecraft.UP())) < 225.0 && (d3 < 90.0 || this.blW.getIfPresent((Object)uI2.Wy()) != null) && (object2 = ((UO)uI2).Yl()) != null && object2.alW().aax()) {
                if (bl4) {
                    this.bmc = l2;
                    db.minecraft.UP().b("random.pop", 1.0f, 1.0f);
                    this.blZ = b.VOIDGLOOM_BEACON;
                }
                if (ais2.voidgloomBeaconHighlight.isTrue() || ais2.voidgloomBeaconRedScreen.isTrue()) {
                    ais.bhF.b(uI2, uI2.lO(), uI2.lP(), uI2.lQ());
                }
            }
            if (ais.bhF.aGJ() != aoU.INFERNO_DEMONLORD || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInNether() || !uI2.WL() || !((d2 = uI2.f(db.minecraft.UP())) < 400.0) || !uI2.WM() || (object2 = WY.getTextWithoutFormattingCodes(uI2.WN())) == null) continue;
            if (((String)object2).contains("Inferno Demonlord") || ((String)object2).contains("\u2620 \u24c6\u24ca\u24b6\u24cf\u24be\u24be") || ((String)object2).contains("\u2620 \u24c9\u24ce\u24c5\u24bd\u24c4\u24ba\u24ca\u24c8")) {
                object = uI2.kA().e(uI2.lO() - 1.0, uI2.lP() - 1.0, uI2.lQ() - 1.0, uI2.lO() + 1.0, uI2.lP() + 1.0, uI2.lQ() + 1.0);
                UI uI3 = null;
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    UI uI4 = (UI)iterator.next();
                    if (!uI4.WQ() && !uI4.WR() && !uI4.WT()) continue;
                    if (uI3 == null) {
                        uI3 = uI4;
                        continue;
                    }
                    uI3 = null;
                    break;
                }
                if (uI3 == null) continue;
                ais.bhF.w(uI3);
                continue;
            }
            object = blU.matcher((CharSequence)object2);
            if (!((Matcher)object).matches()) continue;
            try {
                ais.bhF.a(ais2, uI2, Integer.parseInt(((Matcher)object).group(1)), Integer.parseInt(((Matcher)object).group(2)));
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    @aiG
    private void a(eL eL2) {
        Yc yc2 = db.minecraft.kA();
        UP uP2 = db.minecraft.UP();
        if (!(!aiP.getSkyblockAddons().enableTitaniumAlert.isTrue() || yc2 == null || uP2 == null || asw.getCurrentLocation() == asw.MINES_OF_DIVAN || eL2.ky().amm() || !eL2.kz().amm() || !(uP2.b(eL2.kx()) < 100.0) || yc2.k(eL2.kx().M(1, 0, 0)).amn() && yc2.k(eL2.kx().M(-1, 0, 0)).amn() && yc2.k(eL2.kx().M(0, 1, 0)).amn() && yc2.k(eL2.kx().M(0, -1, 0)).amn() && yc2.k(eL2.kx().M(0, 0, 1)).amn() && yc2.k(eL2.kx().M(0, 0, -1)).amn())) {
            this.a(a.TITANIUM_SPAWNED, System.currentTimeMillis());
        }
    }

    @aiG
    private void b(fx fx2) {
        this.blW.put((Object)fx2.lu().Wy(), blV);
    }

    @aiG
    private void b(fC fC2) {
        a a2 = this.blX;
        if (a2 != null) {
            int n2 = cb.bCU();
            int n3 = cb.bCW();
            String string = null;
            switch (a2) {
                case FULL_INVENTORY_WARNING: {
                    string = LC.b("Full Inventory!", new Object[0]);
                    break;
                }
                case MAGMA_BOSS_WARNING: {
                    string = LC.b("Magma Cube Boss!", new Object[0]);
                    break;
                }
                case SUMMONING_EYE_ALERT: {
                    string = LC.b("Summoning Eye!", new Object[0]);
                    break;
                }
                case SPECIAL_ZEALOT_ALERT: {
                    string = LC.b("Special Zealot!", new Object[0]);
                    break;
                }
                case LEGENDARY_SEA_CREATURE_WARNING: {
                    string = LC.b("Legendary Sea Creature Warning", new Object[0]);
                    break;
                }
                case BOSS_APPROACH_ALERT: {
                    string = LC.b("You are close to spawning a boss!", new Object[0]);
                    break;
                }
                case GREEN_JERRY_SPAWN: {
                    string = LC.b("Green Jerry spawning!", new Object[0]);
                    break;
                }
                case BLUE_JERRY_SPAWN: {
                    string = LC.b("Blue Jerry spawning!", new Object[0]);
                    break;
                }
                case PURPLE_JERRY_SPAWN: {
                    string = LC.b("Purple Jerry spawning!", new Object[0]);
                    break;
                }
                case GOLDEN_JERRY_SPAWN: {
                    string = LC.b("Golden Jerry spawning!", new Object[0]);
                    break;
                }
                case DUNGEON_270_REACHED: {
                    string = LC.b("270 Score Reached!", new Object[0]);
                    break;
                }
                case INQUISITOR_SPAWN: {
                    string = LC.b("Minios Inquisitor Spawned!", new Object[0]);
                    break;
                }
                case WORM_SPAWNING: {
                    string = LC.b("Worm Spawning...", new Object[0]);
                    break;
                }
                case WORM_SPAWNED: {
                    string = LC.b("Worm Spawned!", new Object[0]);
                    break;
                }
                case SCATHA_SPAWNED: {
                    string = LC.b("Scatha Spawned!", new Object[0]);
                    break;
                }
                case DIMENSIONAL_SLASH: {
                    string = LC.b("Dimensional Slash!", new Object[0]);
                    break;
                }
                case TITANIUM_SPAWNED: {
                    string = LC.b("Titanium Spawned!", new Object[0]);
                    break;
                }
                case WATCHER_FINISHED: {
                    string = LC.b("Watcher Finished Spawning!", new Object[0]);
                    break;
                }
                case STEAK_STAKE: {
                    string = LC.b("Steak Stake!", new Object[0]);
                    break;
                }
                case DUNGEON_300_REACHED: {
                    string = LC.b("300 Score Reached!", new Object[0]);
                    break;
                }
                case THUNDER_BOTTLE_FULL: {
                    string = LC.b("Thunder Bottle Full", new Object[0]);
                    break;
                }
                case TOTEM_OF_CORRUPTION_EXPIRING: {
                    string = LC.b("Totem Of Corruption Expires Soon!", new Object[0]);
                }
            }
            db.iW.aes();
            db.iW.s(n2 / 2, n3 / 2, 0.0f);
            Vt vt2 = db.minecraft.UO();
            int n4 = vt2.cq(string);
            float f2 = 4.0f;
            if ((float)n4 * f2 > (float)n2 * 0.9f) {
                f2 = (float)n2 * 0.9f / (float)n4;
            }
            db.iW.r(f2, f2, f2);
            int n5 = aiP.getSkyblockAddons().alertsColor.brc();
            if (this.titleColor != null) {
                n5 = this.titleColor.brc();
            }
            vt2.c(string, -vt2.cq(string) / 2, -20.0f, n5, true);
            db.iW.aet();
        }
        b b2 = this.blZ;
        String string = this.bma;
        if (b2 != null) {
            int n6 = cb.bCU();
            int n7 = cb.bCW();
            db.iW.aes();
            db.iW.s(n6 / 2, n7 / 2, 0.0f);
            db.iW.r(2.0f, 2.0f, 2.0f);
            String string2 = null;
            switch (b2) {
                case MINION_STOP_WARNING: {
                    string2 = LC.b("A {0} minion cannot reach and has stopped spawning!", string);
                    break;
                }
                case MINION_FULL_WARNING: {
                    string2 = LC.b("A minion on your island is full!", new Object[0]);
                    break;
                }
                case NO_ARROWS_LEFT_ALERT: {
                    if (this.bme == -1) {
                        string2 = LC.b("No {0} Arrows Left!", this.bmf);
                        break;
                    }
                    string2 = LC.b("Only {0} {1} arrows left!", this.bme, this.bmf);
                    break;
                }
                case SLAYER_BOSS_FINISHED_REMINDER: {
                    string2 = LC.b("Click on screen to open Batphone", this.bme);
                    break;
                }
                case VOIDGLOOM_BEACON: {
                    string2 = LC.b("The boss is holding a beacon!", new Object[0]);
                    break;
                }
                case VOIDGLOOM_BEACON_BEHIND: {
                    string2 = LC.b("The beacon is behind you!", new Object[0]);
                    break;
                }
                case VOIDGLOOM_SKULL: {
                    string2 = LC.b("The boss threw a skull!", new Object[0]);
                    break;
                }
                case NEW_SKYBLOCK_DAY: {
                    string2 = LC.b("SkyMall buff has changed!", new Object[0]);
                    break;
                }
                case FIRE_PILLAR_ALERT: {
                    string2 = LC.b("A fire pillar has spawned!", new Object[0]);
                    break;
                }
                case FIRE_PIT_ALERT: {
                    string2 = LC.b("A fire pit has spawned!", new Object[0]);
                    break;
                }
                case HYPERION_BROKEN_ALERT: {
                    string2 = LC.b("Necron's blade broken!", new Object[0]);
                    break;
                }
                case DROPSHIP_ALERT: {
                    string2 = LC.b("A dropship is exploding!", new Object[0]);
                    break;
                }
                case FIRE_FREEZE_ALERT: {
                    string2 = LC.b("Use fire freeze staff in:", new Object[0]);
                    break;
                }
                case SPIRIT_BEAR_SPAWN: {
                    string2 = LC.b("Spirit Bear Spawning In:", new Object[0]);
                    break;
                }
                case ITEM_FATIGUE: {
                    string2 = LC.b("Block Removing Item Fatigued!", new Object[0]);
                    break;
                }
                case ITEM_NO_FATIGUE: {
                    string2 = LC.b("Block Removing Item No Longer Fatigued!", new Object[0]);
                    break;
                }
                case POTION_RUNNING_OUT_SOON: {
                    string2 = LC.b("Potion about to run out!", new Object[0]);
                    break;
                }
                case POTION_RAN_OUT: {
                    string2 = LC.b("Potion ran out!", new Object[0]);
                    break;
                }
                case MINIBOSS_SPAWN: {
                    string2 = LC.b("Miniboss Spawned!", new Object[0]);
                    break;
                }
                case DRAGON_SPAWNING: {
                    string2 = LC.b("Dragon Spawning!", new Object[0]);
                    break;
                }
                case DRAGON_NEAR: {
                    string2 = LC.b("Dragon Near!", new Object[0]);
                    break;
                }
                case TWINCLAWS: {
                    string2 = LC.b("Twinclaws!", new Object[0]);
                    break;
                }
                case DIVANS_ALL_TOOLS: {
                    string2 = LC.b("All tools in inventory!", new Object[0]);
                    break;
                }
                case MINING_SPEED_BOOST: {
                    string2 = LC.b("Mining Speed Boost is now available!", new Object[0]);
                }
            }
            int n8 = aiP.getSkyblockAddons().minionWarningsColor.brc();
            if (this.bmd != null) {
                n8 = this.bmd.brc();
            }
            Vt vt3 = db.minecraft.UO();
            vt3.c(string2, -vt3.cq(string2) / 2, -23.0f, n8, true);
            db.iW.aet();
            db.iW.aes();
            db.iW.s(n6 / 2, n7 / 2, 0.0f);
            db.iW.r(1.5f, 1.5f, 1.5f);
            if (this.bmb != null) {
                vt3.c(this.bmb, -vt3.cq(this.bmb) / 2, -15.0f, n8, true);
            }
            db.iW.aet();
        }
    }

    a aFz() {
        return this.blX;
    }

    b aFA() {
        return this.blZ;
    }

    public void a(a a2, long l2) {
        this.E((aCN)null);
        this.blX = a2;
        this.blY = l2;
    }

    public void a(b b2, long l2) {
        this.F(null);
        this.blZ = b2;
        this.bmc = l2;
        this.gV(null);
    }

    long aFB() {
        return this.blY;
    }

    private void fo(int n2) {
        this.bme = n2;
    }

    private void gU(String string) {
        this.bmf = string;
    }

    public void gV(String string) {
        this.bmb = string;
    }

    public void E(aCN aCN2) {
        this.titleColor = aCN2;
    }

    public void F(aCN aCN2) {
        this.bmd = aCN2;
    }

    public static enum b {
        MINION_FULL_WARNING,
        MINION_STOP_WARNING,
        NO_ARROWS_LEFT_ALERT,
        SLAYER_BOSS_FINISHED_REMINDER,
        VOIDGLOOM_BEACON,
        VOIDGLOOM_SKULL,
        NEW_SKYBLOCK_DAY,
        VOIDGLOOM_BEACON_BEHIND,
        FIRE_PILLAR_ALERT,
        FIRE_PIT_ALERT,
        HYPERION_BROKEN_ALERT,
        DROPSHIP_ALERT,
        FIRE_FREEZE_ALERT,
        SPIRIT_BEAR_SPAWN,
        ITEM_NO_FATIGUE,
        ITEM_FATIGUE,
        POTION_RUNNING_OUT_SOON,
        POTION_RAN_OUT,
        MINIBOSS_SPAWN,
        DRAGON_SPAWNING,
        DRAGON_NEAR,
        TWINCLAWS,
        DIVANS_ALL_TOOLS,
        MINING_SPEED_BOOST;

    }

    public static enum a {
        FULL_INVENTORY_WARNING,
        MAGMA_BOSS_WARNING,
        SUMMONING_EYE_ALERT,
        SPECIAL_ZEALOT_ALERT,
        LEGENDARY_SEA_CREATURE_WARNING,
        BOSS_APPROACH_ALERT,
        GREEN_JERRY_SPAWN,
        BLUE_JERRY_SPAWN,
        PURPLE_JERRY_SPAWN,
        GOLDEN_JERRY_SPAWN,
        DUNGEON_270_REACHED,
        INQUISITOR_SPAWN,
        WORM_SPAWNING,
        WORM_SPAWNED,
        SCATHA_SPAWNED,
        DIMENSIONAL_SLASH,
        TITANIUM_SPAWNED,
        TOTEM_OF_CORRUPTION_EXPIRING,
        WATCHER_FINISHED,
        STEAK_STAKE,
        THUNDER_BOTTLE_FULL,
        DUNGEON_300_REACHED;

    }
}

