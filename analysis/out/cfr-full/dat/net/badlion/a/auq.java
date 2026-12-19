/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.BufferedWriter;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.a;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.auA;
import net.badlion.a.auC;
import net.badlion.a.auD;
import net.badlion.a.auE;
import net.badlion.a.auh;
import net.badlion.a.auk;
import net.badlion.a.aum;
import net.badlion.a.aun;
import net.badlion.a.aup;
import net.badlion.a.aur;
import net.badlion.a.aus;
import net.badlion.a.aut;
import net.badlion.a.auu;
import net.badlion.a.auv;
import net.badlion.a.auw;
import net.badlion.a.aux_;
import net.badlion.a.auy;
import net.badlion.a.ayT;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.fS;
import net.badlion.a.fj;
import net.badlion.a.gN;
import net.badlion.a.gO;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cq;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class auq
extends bF {
    private static final JsonParser chp = new JsonParser();
    private static final Logger LOGGER = LogManager.getLogger(auq.class);
    private static final gN chq = gO.c("hystats", "minecraft", "blc/textures/mod/icon/hystats.png").oN();
    private static final gN chr = gO.c("hystatsBedwars", "minecraft", "blc/textures/mod/icon/hystats/bedwars.png").oN();
    private static final gN chs = gO.c("hystatsSkywars", "minecraft", "blc/textures/mod/icon/hystats/skywars.png").oN();
    private static final gN cht = gO.c("hystatsDuels", "minecraft", "blc/textures/mod/icon/hystats/duels.png").oN();
    private static final gN chu = gO.c("hystatsMurdermystery", "minecraft", "blc/textures/mod/icon/hystats/murdermystery.png").oN();
    private static final gN chv = gO.c("hystatsPit", "minecraft", "blc/textures/mod/icon/hystats/pit.png").oN();
    private static final gN chw = gO.c("hystatsHungerGames", "minecraft", "blc/textures/mod/icon/hystats/hungergames.png").oN();
    private static final gN chx = gO.c("hystatsMegaWalls", "minecraft", "blc/textures/mod/icon/hystats/megawalls.png").oN();
    @aBP
    private final MutableBoolean showSession = new MutableBoolean(false);
    @aBP
    protected final MutableBoolean showKillStats = new MutableBoolean(true);
    @aBP
    protected final MutableBoolean showKillStatsSession = new MutableBoolean(true);
    @aBP
    protected final MutableBoolean showWinStats = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showWinStatsSession = new MutableBoolean(true);
    @aBP
    protected final MutableBoolean showCoins = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showWinstreak = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showWinstreakSession = new MutableBoolean(true);
    @aBP
    protected final aCN generalLabelColor = new aCN(new U(-65536));
    @aBP
    protected final aCN sessionLabelColor = new aCN(new U(-8552966));
    @aBP
    protected final aCN numberColorText = new aCN(new U(-1));
    @aBP
    @aBX(bpW="3.5")
    protected final aCN generalTitleColor = new aCN(new U(-65536));
    @aBP
    protected final MutableBoolean generalTitleColorToggled = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    protected final aCN sessionTitleColor = new aCN(new U(-8552966));
    @aBP
    protected final MutableBoolean sessionTitleColorToggled = new MutableBoolean(false);
    @aBP
    private final MutableDouble decimalAmount = new MutableDouble(1.0);
    @aBP
    private final MutableBoolean showApiKey = new MutableBoolean(false);
    @aBP
    private final MutableBoolean showGeneralStats = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showKDR = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showKDRSession = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showWinRatio = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showWinRatioSession = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showGeneralTitle = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showSessionTitle = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    private final MutableBoolean separateBoxes = new MutableBoolean(true);
    @aBP
    private b sessionBox;
    @aBP
    private b sessionDefaultBox;
    @aBP
    private f generalDefaultBox;
    @aBP
    private final auk bedwars = new auk();
    @aBP
    private final auE skywars = new auE();
    @aBP
    private final aun duels = new aun();
    @aBP
    private final auC pit = new auC();
    @aBP
    private final auA murderMystery = new auA();
    @aBP
    private final aup hungerGames = new aup();
    @aBP
    private final auy megaWalls = new auy();
    protected transient cx<MutableBoolean> chy = this.refreshSettingsPageCallback();
    private final transient cx<MutableBoolean> chz = new aur(this);
    private transient boolean chA = false;
    private transient auv chB = null;
    private final transient MutableInt[] caY = new MutableInt[64];
    private final transient auh aUF;
    private final transient auh chC;
    protected transient JsonObject chD;
    private transient int chE = 0;
    protected final transient File chF = new File(db.minecraft.UE(), "BLClient-HyStats");
    private transient auv<?>[] chG;
    protected transient int width;
    private transient f chH;
    private transient f chI;
    private transient File chJ;
    private transient String chK = null;

    public auq() {
        super("HyStats", LC.cW("Shows your current stats for different Hypixel games."), false, Yv.HYPIXEL);
        this.names.add("Hypixel");
        this.h(new b(l.MIDDLE_RIGHT, 0.547f, 0.0f, 330.0f, 200.0f, 1920, 1080));
        this.bit();
        this.aUF = new auh(this);
        this.chC = new auh(this);
        for (int i2 = 0; i2 < this.caY.length; ++i2) {
            this.caY[i2] = new MutableInt(-1);
        }
        this.addModCredits(new Yu(LC.cW("Created by KAD7")).a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UChu2M5dWnvZpkD4iAWiR_Iw").a(Yu.a.TWITTER, "https://twitter.com/kad7gaming"));
        this.iconDimension = new aU(222, 300);
        this.setShouldUseSettingsCategorySquares(true);
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
        this.registerEvent(net.badlion.clientcommon.event.a.SWITCH_ACCOUNT);
        this.chJ = new File(this.chF, db.minecraft.lT().getPlayerUUID().toString());
        this.chG = new auv[]{this.bedwars, this.skywars, this.duels, this.pit, this.murderMystery, this.hungerGames, this.megaWalls};
        for (auv<?> auv2 : this.chG) {
            auv2.chT = this;
            auv2.chV = new File(this.chJ, auv2.getApiName() + ".json");
        }
        this.bix();
        if (this.showSession.getValue().booleanValue() && this.separateBoxes.getValue().booleanValue()) {
            a a2 = db.getInstance().getModProfileManager().aon();
            a2.a(this.sessionBox);
        }
        if (this.generalDefaultBox != null) {
            this.defaultBox = this.generalDefaultBox;
        }
        if (this.chB instanceof aun && this.chB.lastGameMode == null) {
            this.chB.lastGameMode = aun.b.UHCDEATHMATCH;
        }
        super.init();
        if (this.generalDefaultBox == null) {
            if (this.box instanceof i) {
                gy.a((i)this.box);
            }
            if (this.box != null) {
                this.box.setSize(330.0f, 200.0f);
                this.defaultBox = this.generalDefaultBox = this.box.clone();
            }
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fj) {
            fj fj2 = (fj)event;
            aKv.b b2 = fj2.kQ();
            if (b2 == null) {
                return;
            }
            String string = b2.getServer();
            if (!Objects.equals(this.chK, string) && this.chA) {
                if (this.chK != null && this.chK.contains("lobby") && string != null && string.equals("lobby") && Objects.equals(this.biw(), this.chB)) {
                    return;
                }
                db.jp.l(this::biu);
                this.chB = this.biw();
            }
            this.chK = string;
        } else if (event instanceof fS) {
            fS fS2 = (fS)event;
            this.chJ = new File(this.chF, fS2.lT().getPlayerUUID().toString());
            this.bix();
        } else if (event instanceof fC) {
            this.generalLabelColor.awq();
            this.numberColorText.awq();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.NONE);
        YQ yQ3 = yQ2.b(LC.b("Common", new Object[0]), chq);
        this.a(yO2, f2, new bF[0]);
        YQ yQ4 = yQ3.fi(LC.b("General", new Object[0]));
        yQ4.a(new Zh(LC.b("Show General State", new Object[0]), this.showGeneralStats), new Zh(LC.b("Show Kill Stats", new Object[0]), this.showKillStats, this.chy));
        String string = LC.b("Show KDR", new Object[0]);
        if (this.showKillStats.getValue().booleanValue()) {
            yQ4.a(new YN[]{new Zh(LC.b("Show KDR", new Object[0]), this.showKDR)});
        }
        yQ4.a(new YN[]{new Zh(LC.b("Show Win Stats", new Object[0]), this.showWinStats, this.chy)});
        String string2 = LC.b("Show Win Loss Ratio", new Object[0]);
        if (this.showWinStats.getValue().booleanValue()) {
            yQ4.a(new YN[]{new Zh(LC.b("Show Win/Loss Ratio", new Object[0]), this.showWinRatio)});
        }
        yQ4.a(new Zh(LC.b("Show Coins", new Object[0]), this.showCoins), new Zh(LC.b("Show Win Streak", new Object[0]), this.showWinstreak), new Zj(LC.b("General Color", new Object[0]), this.generalLabelColor), new Zj(LC.b("General Title Color", new Object[0]), this.generalTitleColor));
        YQ yQ5 = yQ3.fi(LC.b("HyStats", new Object[0]));
        yQ5.a(new Zh(LC.b("Separate Boxes", new Object[0]), this.separateBoxes), new Zj(LC.b("Number Color", new Object[0]), this.numberColorText), new Zl(LC.b("Decimal Amount", new Object[0]), this.decimalAmount, 0.0f, 3.0f, 1.0f));
        yQ5.a(LC.b("Reset Session", new Object[0]), new aus(this));
        YQ yQ6 = yQ3.fi(LC.b("Session", new Object[0]));
        yQ6.a(new Zh(LC.b("Show Session", new Object[0]), this.showSession, this.chz), new Zh(LC.b("Show Kill Stats", new Object[0]), this.showKillStatsSession, this.refreshSettingsPageCallback()));
        if (this.showKillStatsSession.getValue().booleanValue()) {
            yQ6.a(new YN[]{new Zh(LC.b("Show KDR", new Object[0]), this.showKDRSession)});
        }
        yQ6.a(new YN[]{new Zh(LC.b("Show Win Stats", new Object[0]), this.showWinStatsSession, this.refreshSettingsPageCallback())});
        if (this.showWinStatsSession.getValue().booleanValue()) {
            yQ6.a(new YN[]{new Zh(LC.b("Show Win/Loss Ratio", new Object[0]), this.showWinRatioSession)});
        }
        yQ6.a(new Zh(LC.b("Show Win Streak", new Object[0]), this.showWinstreakSession), new Zj(LC.b("Session Title Color", new Object[0]), this.sessionTitleColor), new Zj(LC.b("Session Color", new Object[0]), this.sessionLabelColor));
        YQ yQ7 = yQ2.b(LC.b("Bedwars", new Object[0]), chr);
        this.bedwars.b(yQ7);
        YQ yQ8 = yQ2.b(LC.b("Skywars", new Object[0]), chs);
        this.skywars.b(yQ8);
        YQ yQ9 = yQ2.b(LC.b("Duels", new Object[0]), cht);
        this.duels.b(yQ9);
        this.pit.b(yQ2.b(LC.b("Pit", new Object[0]), chv));
        YQ yQ10 = yQ2.b(LC.b("Murder Mystery", new Object[0]), chu);
        this.murderMystery.b(yQ10);
        YQ yQ11 = yQ2.b(LC.b("Blitz Survival Games", new Object[0]), chw);
        this.hungerGames.b(yQ11);
        YQ yQ12 = yQ2.b(LC.b("Mega Walls", new Object[0]), chx);
        this.megaWalls.b(yQ12);
        YQ[] yQArray = new YQ[]{yQ7, yQ8, yQ9, null, yQ10, yQ11, yQ12};
        int n2 = 0;
        for (auv<?> auv2 : this.chG) {
            String string3 = LC.b("Game Mode", new Object[0]);
            Enum[] enumArray = (Enum[])auv2.biE().getClass().getEnumConstants();
            if (enumArray.length <= 1) {
                ++n2;
                continue;
            }
            String[] stringArray = new String[enumArray.length + 1];
            int n3 = 0;
            Object object = enumArray;
            int n4 = ((Enum[])object).length;
            for (int i2 = 0; i2 < n4; ++i2) {
                Enum enum_ = object[i2];
                stringArray[n3] = auv2.a(enum_);
                ++n3;
            }
            stringArray[enumArray.length] = object = LC.b("Auto", new Object[0]);
            Object object2 = auv2.biF() ? object : stringArray[((Enum)auv2.biE()).ordinal()];
            yQArray[n2].a(new YN[]{new Ze<String>(string3, (String)object2, (V[])stringArray, new aut(this, auv2, (String)object, stringArray, enumArray))});
            ++n2;
        }
        this.generalLabelColor.init();
        this.numberColorText.init();
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.generalLabelColor.setColor(-65536);
        this.sessionLabelColor.setColor(-8552966);
        this.numberColorText.setColor(-1);
        this.generalTitleColor.setColor(-65536);
        this.sessionTitleColor.setColor(-8552966);
        this.decimalAmount.setValue(1.0);
        if (this.showSession.getValue().booleanValue()) {
            auv<?>[] auvArray = db.getInstance().getModProfileManager().aon();
            auvArray.b(this.sessionBox);
        }
        this.showSession.setValue(false);
        this.showKillStats.setValue(true);
        this.showKDR.setValue(true);
        this.showWinStats.setValue(true);
        this.showWinRatio.setValue(true);
        this.showCoins.setValue(true);
        this.showWinstreak.setValue(true);
        this.showApiKey.setValue(false);
        this.chD = null;
        this.showGeneralStats.setValue(true);
        this.showWinStatsSession.setValue(true);
        this.showWinStatsSession.setValue(true);
        this.showKillStatsSession.setValue(true);
        this.showWinStatsSession.setValue(true);
        this.showKDRSession.setValue(true);
        this.showWinRatioSession.setValue(true);
        this.showWinstreakSession.setValue(true);
        this.showGeneralTitle.setValue(true);
        this.showSessionTitle.setValue(true);
        this.separateBoxes.setValue(true);
        for (auv<?> auv2 : this.chG) {
            auv2.ahU();
        }
        this.bis();
        super.reset();
    }

    public void bis() {
        for (auv<?> auv2 : this.chG) {
            auv2.o(null);
            if (!auv2.chV.isFile() || auv2.chV.delete()) continue;
            LOGGER.error("Failed to delete hystats session files.");
        }
    }

    public void bit() {
        this.sessionBox = new b(l.MIDDLE_RIGHT, 0.547f, 0.5f, 330.0f, 200.0f, 1920, 1080);
        this.sessionDefaultBox = (b)this.sessionBox.clone();
    }

    @Override
    protected void eF(boolean bl2) {
        int n2;
        boolean bl3 = db.getInstance().fD().isOpen();
        if (!this.isEnabled() || this.chB == null) {
            if (!bl3) {
                return;
            }
            this.aDY();
            this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            this.a(this.caY[0], 0, -7, ab.a(LC.b("Hystats:", new Object[0]), WY.RED));
            this.a(this.caY[1], 0, 7, ab.a(LC.b("No game found or disabled", new Object[0]), WY.RED));
            this.aDZ();
            return;
        }
        boolean bl4 = this.graphicModeSettings.iG().getValue();
        boolean bl5 = bl4 || !db.jn.Mm() || bl2;
        this.chB.acc = 0;
        this.chE = 0;
        this.fd(bl5);
        if (this.chD == null) {
            this.a(new cq(this.caY[this.chE++], LC.b(this.chB.getApiName() + " Display", new Object[0])), new cq(this.caY[this.chE++], LC.b("Waiting for data from API...", new Object[0])));
            this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            this.fe(bl5);
            return;
        }
        JsonElement[] jsonElementArray = new JsonElement[this.chB.biB().length];
        auD auD2 = new auD(jsonElementArray);
        aKv aKv2 = db.getInstance().getActiveModProfile().getHypixelDetector();
        aKv.b b2 = aKv2.bEb();
        String string = null;
        if (b2 != null) {
            string = b2.getMode();
        }
        if (string != null && !string.isEmpty() && this.chB.biF()) {
            this.chB.kQ(string);
        }
        String string2 = this.chB.getPrefix();
        String string3 = this.chB.getSuffix();
        JsonObject jsonObject = this.chD;
        if (this.chB instanceof auC && jsonObject.has("pit_stats_ptl")) {
            jsonObject = jsonObject.get("pit_stats_ptl").getAsJsonObject();
        }
        for (n2 = 0; n2 < jsonElementArray.length; ++n2) {
            JsonElement jsonElement = jsonObject.get(this.b(n2, string2, string3));
            if (jsonElement == null) {
                jsonElement = new JsonPrimitive((Number)0);
            }
            jsonElementArray[n2] = jsonElement;
        }
        if (this.showGeneralStats.getValue().booleanValue()) {
            this.chB.acc = 0;
            this.width = 0;
            this.chB.a(auD2, false, this.generalLabelColor);
        } else if (bl3) {
            this.a(new cq(this.caY[this.chE++], LC.b("HyStats General Settings", new Object[0])));
        }
        if (this.separateBoxes.getValue().booleanValue()) {
            this.fe(bl5);
        }
        n2 = this.chB.acc * 2 + 20;
        int n3 = this.width;
        this.generalDefaultBox = this.defaultBox;
        JsonObject jsonObject2 = this.chB.biD();
        if (this.chB instanceof auC) {
            if (jsonObject2 == null) {
                if (!this.separateBoxes.getValue().booleanValue()) {
                    this.fe(bl5);
                }
                return;
            }
            if (jsonObject2.has("pit_stats_ptl")) {
                jsonObject2 = jsonObject2.get("pit_stats_ptl").getAsJsonObject();
            }
        }
        if (this.chB.biD() != null && this.showSession.getValue().booleanValue() && !bl2) {
            int n4;
            JsonElement[] jsonElementArray2 = new JsonElement[this.chB.biB().length];
            auD auD3 = new auD(jsonElementArray2);
            for (n4 = 0; n4 < jsonElementArray2.length; ++n4) {
                JsonElement jsonElement = jsonObject2.get(this.b(n4, string2, string3));
                if (jsonElement == null) {
                    jsonElement = new JsonPrimitive((Number)0);
                }
                jsonElementArray2[n4] = new JsonPrimitive((Number)(auD2.getInt(n4) - jsonElement.getAsInt()));
            }
            if (this.showGeneralStats.getValue().booleanValue()) {
                this.chB.acc += 12;
            }
            if (!(this.chB instanceof auC) && (n4 = auD3.c(aum.WINSTREAK)) < 0) {
                this.chB.biD().add(this.b(aum.WINSTREAK.ordinal(), string2, string3), (JsonElement)new JsonPrimitive((Number)0));
            }
            if (this.separateBoxes.getValue().booleanValue()) {
                this.gB(bl5);
            }
            this.chB.a(auD3, true, this.sessionLabelColor);
            if (this.separateBoxes.getValue().booleanValue()) {
                this.gC(bl5);
            }
        }
        if (!this.separateBoxes.getValue().booleanValue()) {
            this.fe(bl5);
        }
        if (this.separateBoxes.getValue().booleanValue()) {
            if (this.showGeneralStats.getValue().booleanValue() || bl3) {
                this.aUF.c(0.0f, 0.0f, this.ayg(), n2, this.graphicModeSettings.jg());
                this.H(0, 0, (int)((double)n3 * 2.1), n2);
            }
        } else {
            this.aUF.c(0.0f, 0.0f, this.ayg(), this.chB.acc * 2 + 20, this.graphicModeSettings.jg());
            this.H(0, 0, (int)((double)this.width * 2.1), this.chB.acc * 2 + 20);
        }
    }

    public void b(auD auD2, boolean bl2, aCN aCN2) {
        this.a(auD2, bl2, aCN2, true);
    }

    public void a(auD auD2, boolean bl2, aCN aCN2, boolean bl3) {
        this.a(auD2, bl2, aCN2, bl3, true, true);
    }

    public void a(auD auD2, boolean bl2, aCN aCN2, boolean bl3, boolean bl4, boolean bl5) {
        this.a(bl2, aCN2);
        if (bl4) {
            this.e(auD2, bl2, aCN2);
        }
        if (bl5) {
            this.d(auD2, bl2, aCN2);
        }
        this.c(auD2, bl2, aCN2);
        if (bl3 && (this.showWinstreak.getValue().booleanValue() && !bl2 || bl2 && this.showWinstreakSession.getValue().booleanValue())) {
            this.chB.acc += 12;
            this.a(2, LC.b("Winstreak", new Object[0]) + ": ", aCN2, String.valueOf(auD2.c(aum.WINSTREAK)));
        }
    }

    public void a(boolean bl2, aCN aCN2) {
        this.chB.acc += 2;
        aCN aCN3 = aCN2;
        if (bl2) {
            if (this.sessionTitleColorToggled.getValue().booleanValue()) {
                aCN3 = this.sessionTitleColor;
            }
        } else if (this.generalTitleColorToggled.getValue().booleanValue()) {
            aCN3 = this.generalTitleColor;
        }
        this.a(2.0f, this.chB.a(this.chB.biE()) + (bl2 ? LC.b(" Session ", new Object[0]) : " ") + LC.b("Stats", new Object[0]), aCN3);
    }

    public void c(auD auD2, boolean bl2, aCN aCN2) {
        if (this.showCoins.getValue().booleanValue() && !bl2) {
            this.chB.acc += 12;
            this.a(2, LC.b("Total Coins", new Object[0]) + ": ", aCN2, String.valueOf(auD2.c(aum.COINS)));
        }
    }

    public void d(auD auD2, boolean bl2, aCN aCN2) {
        int n2 = auD2.c(aum.LOSSES);
        int n3 = auD2.c(aum.WINS);
        float f2 = (float)n3 / (float)n2;
        if (Float.isInfinite(f2)) {
            f2 = auD2.d(aum.WINS);
        }
        if (this.showWinStats.getValue().booleanValue() && !bl2 || bl2 && this.showWinStatsSession.getValue().booleanValue()) {
            this.chB.acc += 12;
            this.a(auD2.c(aum.WINS), f2, LC.b("Wins", new Object[0]) + ": ", " W/L: ", aCN2, (boolean)(bl2 ? this.showWinRatioSession.getValue() : this.showWinRatio.getValue()));
        }
    }

    public void e(auD auD2, boolean bl2, aCN aCN2) {
        int n2 = auD2.c(aum.DEATHS);
        float f2 = auD2.d(aum.KILLS) / (float)n2;
        if (Float.isInfinite(f2)) {
            f2 = auD2.d(aum.KILLS);
        }
        if (this.showKillStats.getValue().booleanValue() && !bl2 || bl2 && this.showKillStatsSession.getValue().booleanValue()) {
            this.chB.acc += 12;
            this.a(auD2.c(aum.KILLS), f2, LC.b("Kills", new Object[0]) + ": ", " K/D: ", aCN2, (boolean)(bl2 ? this.showKDRSession.getValue() : this.showKDR.getValue()));
        }
    }

    public void gB(boolean bl2) {
        this.chH = this.box;
        this.box = this.sessionBox;
        this.chI = this.defaultBox;
        this.defaultBox = this.sessionDefaultBox;
        this.fd(bl2);
        this.chB.acc = 0;
        this.width = 0;
    }

    private void gC(boolean bl2) {
        int n2 = this.chB.acc * 2 + 20;
        this.chC.c(0.0f, 0.0f, this.ayg(), n2, this.graphicModeSettings.jg());
        this.H(0, 0, (int)((double)this.width * 2.1), n2);
        this.fe(bl2);
        this.box = this.chH;
        this.defaultBox = this.chI;
    }

    protected void a(int n2, String string, aCN aCN2, String string2) {
        this.a((float)n2, string, aCN2);
        int n3 = this.cq(string);
        this.a((float)(n2 + n3), string2, this.numberColorText);
        this.width = Math.max(n3 + this.cq(string2), this.width);
    }

    protected float a(float f2, String string, aCN aCN2) {
        float f3 = this.a(this.caY[this.chE++], f2, (float)this.chB.acc, string, aCN2);
        this.width = Math.max((int)f3, this.width);
        return f3;
    }

    protected void a(int n2, float f2, String string, String string2, aCN aCN2, boolean bl2) {
        this.a(n2, f2, string, string2, 0, "", aCN2, bl2);
    }

    protected void a(int n2, float f2, String string, String string2, int n3, String string3, aCN aCN2, boolean bl2) {
        int n4 = this.a(n2, string, aCN2);
        if (bl2) {
            this.a(this.caY[this.chE++], (float)(n4 + 2 - n3), (float)this.chB.acc, string2, aCN2);
            String string4 = this.dx(f2) + string3;
            this.a(this.caY[this.chE++], (float)((n4 += this.cq(string2) - n3) + 2), (float)this.chB.acc, string4, this.numberColorText);
            this.width = Math.max(n4 + this.cq(string4), this.width);
        }
    }

    protected void a(int n2, int n3, String string, String string2, aCN aCN2, boolean bl2) {
        this.a(n2, n3, string, string2, 0, "", aCN2, bl2);
    }

    protected void a(int n2, int n3, String string, String string2, int n4, String string3, aCN aCN2, boolean bl2) {
        int n5 = this.a(n2, string, aCN2);
        if (bl2) {
            this.a(this.caY[this.chE++], (float)(n5 + 2 - n4), (float)this.chB.acc, string2, aCN2);
            String string4 = n3 + string3;
            this.a(this.caY[this.chE++], (float)((n5 += this.cq(string2) - n4) + 2), (float)this.chB.acc, string4, this.numberColorText);
            this.width = Math.max(n5 + this.cq(string4), this.width);
        }
    }

    private int a(int n2, String string, aCN aCN2) {
        this.a(this.caY[this.chE++], 2.0f, (float)this.chB.acc, string, aCN2);
        int n3 = this.cq(string);
        this.a(this.caY[this.chE++], (float)(n3 + 2), (float)this.chB.acc, String.valueOf(n2), this.numberColorText);
        n3 += this.cq(String.valueOf(n2)) + 4;
        n3 = Math.max(this.cq(LC.b("Overall Stats", new Object[0])) + 28, n3);
        return n3;
    }

    private void biu() {
        auv<?> auv2 = this.biw();
        if (auv2 == null) {
            return;
        }
        JsonObject jsonObject = this.biv();
        if (jsonObject == null || !jsonObject.has("playerData")) {
            return;
        }
        JsonObject jsonObject2 = jsonObject.get("playerData").getAsJsonObject();
        if (jsonObject2 == null || !jsonObject2.has("stats")) {
            return;
        }
        JsonObject jsonObject3 = jsonObject2.get("stats").getAsJsonObject();
        if (jsonObject3 == null || !jsonObject3.has(auv2.getApiName())) {
            return;
        }
        JsonObject jsonObject4 = jsonObject3.getAsJsonObject(auv2.getApiName());
        db.minecraft.q(() -> {
            this.chD = jsonObject4;
            this.chB = auv2;
        });
        this.biz();
    }

    private JsonObject biv() {
        String string = db.iR.toJson((Object)new auw(db.minecraft.lT().getPlayerUUID()));
        LOGGER.info("Sending HyStats api request: {}", (Object)string);
        String string2 = db.getInstance().getWrapper().getHypixelData(string);
        LOGGER.info("Received HyStats api response: {}", (Object)string2);
        aux_ aux_2 = (aux_)db.iR.fromJson(string2, aux_.class);
        if (aux_2.success) {
            return aux_2.data;
        }
        LOGGER.error("Failed to get HyStats data");
        return null;
    }

    protected String dx(float f2) {
        if (Float.isNaN(f2)) {
            return "0";
        }
        if (this.decimalAmount.getValue() == 0.0) {
            return String.valueOf((int)f2);
        }
        StringBuilder stringBuilder = new StringBuilder(String.valueOf(this.e(f2, this.decimalAmount.getValue().intValue())));
        int n2 = stringBuilder.indexOf(".");
        if (n2 == -1) {
            n2 = stringBuilder.indexOf(",");
        }
        if (n2 == -1) {
            return stringBuilder.toString();
        }
        int n3 = stringBuilder.length() - 1 - n2;
        int n4 = 0;
        while ((double)n4 < this.decimalAmount.getValue() - (double)n3) {
            stringBuilder.append("0");
            ++n4;
        }
        return stringBuilder.toString();
    }

    public double e(double d2, int n2) {
        double d3 = Math.pow(10.0, n2);
        int n3 = (int)(d2 * d3);
        return (double)n3 / d3;
    }

    protected int h(char c2) {
        if (this.graphicModeSettings.iG().getValue().booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2, c2);
        }
        return db.minecraft.UO().h(c2);
    }

    protected int cq(String string) {
        if (this.graphicModeSettings.iG().getValue().booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return db.minecraft.UO().cq(string);
    }

    private auv<?> biw() {
        aKv.b b2 = db.getInstance().getActiveModProfile().getHypixelDetector().bEb();
        if (b2 == null) {
            return null;
        }
        String string = b2.bEk();
        if (string == null) {
            return null;
        }
        switch (string = string.toLowerCase(Locale.ROOT)) {
            case "bedwars": {
                return this.bedwars;
            }
            case "skywars": {
                return this.skywars;
            }
            case "duels": {
                return this.duels;
            }
            case "pit": {
                return this.pit;
            }
            case "murder_mystery": {
                return this.murderMystery;
            }
            case "survival_games": {
                return this.hungerGames;
            }
            case "walls3": {
                return this.megaWalls;
            }
        }
        return null;
    }

    public void bix() {
        this.gD(true);
        AtomicInteger atomicInteger = new AtomicInteger(this.chG.length);
        for (auv<?> auv2 : this.chG) {
            db.jp.l(new auu(this, auv2, atomicInteger));
        }
    }

    public void biy() {
        File[] fileArray = this.chF.listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file : fileArray) {
            if (!file.getName().endsWith(".json")) continue;
            if (!file.renameTo(new File(this.chJ, file.getName()))) {
                LOGGER.error("Failed to move file " + file.getName() + " to user directory.");
                continue;
            }
            LOGGER.debug("Moved file " + file.getName() + " to user directory.");
        }
    }

    public void biz() {
        this.gD(false);
        if (this.chB.chV.isFile()) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : this.chD.entrySet()) {
            jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
        }
        this.chB.o(this.chD);
        db.jp.l(() -> {
            try (BufferedWriter bufferedWriter = x.v(this.chB.chV);){
                db.iQ.toJson((JsonElement)jsonObject, (Appendable)bufferedWriter);
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to write session to file");
            }
        });
    }

    public void gD(boolean bl2) {
        if (!this.chF.exists() && !this.chF.mkdirs()) {
            LOGGER.error("Failed to make hystats directories");
            return;
        }
        if (!this.chJ.exists()) {
            if (!this.chJ.mkdirs()) {
                LOGGER.error("Failed to make user dir");
            } else if (bl2) {
                this.biy();
            }
        }
    }

    public String b(int n2, String string, String string2) {
        boolean bl2;
        String string3 = this.chB.biB()[n2];
        boolean bl3 = bl2 = n2 != aum.COINS.ordinal() && n2 != aum.WINSTREAK.ordinal() && this.chB.hh(n2);
        if (n2 == aum.WINSTREAK.ordinal() && this.chB instanceof aun) {
            bl2 = true;
            if (string.length() > 2) {
                string2 = "_mode_" + string.substring(0, string.length() - 1);
                string = "";
            }
        }
        if (this.chB.lastGameMode == aun.b.BRIDGE && (n2 == aun.a.KILLS.ordinal() || n2 == aun.a.DEATHS.ordinal())) {
            string = string + "bridge_";
        }
        return (bl2 ? string : "") + string3 + (bl2 ? string2 : "");
    }

    static /* synthetic */ MutableBoolean a(auq auq2) {
        return auq2.separateBoxes;
    }

    static /* synthetic */ b b(auq auq2) {
        return auq2.sessionBox;
    }

    static /* synthetic */ JsonParser biA() {
        return chp;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ boolean a(auq auq2, boolean bl2) {
        auq2.chA = bl2;
        return auq2.chA;
    }
}

