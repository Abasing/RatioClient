/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.gson.JsonObject;
import net.badlion.a.KD;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.KK;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.anU;
import net.badlion.a.aoH;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Z;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ah;
import net.badlion.clientcommon.util.ct;

public class ag
extends ait {
    private static final aCN bJs = new aCN(aCN.a.CHROMA);
    private static final long bJt = 30000L;
    private final transient KF[] bJu = new KF[]{new KF(), new KF(), new KF(), new KF()};
    private final transient KJ bJv;
    private final transient KJ bJw;
    private final transient KJ bJx;
    private final transient KJ bJy;
    private final transient KJ bJz;
    private final transient KJ bJA;
    private final transient KJ bJB;
    private final transient KJ bJC;
    private final transient KJ bJD;
    private final transient KJ bJE;
    private final transient KJ bJF;
    private final transient KJ bJG;
    private final transient KJ bJH;
    private final transient KJ bJI;
    private final transient KJ bJJ;
    private final transient KJ bJK = new KJ("32s").c(WY.AQUA);
    private final transient KK bJL = new KK(new KI(new KG().b(new KJ("Cooldown: ").c(WY.RED)).b(this.bJK)));
    private final transient KK bJM;
    private final transient KK bJN;
    private final transient KK bJO;
    private final transient KK bJP;
    private final transient KK bJQ;
    private final transient KK bJR;
    private final transient KK bJS;
    private final transient Ky bHD;
    private transient boolean bJT;
    private transient long bJU;
    private transient long bJV;
    private transient long bJW;
    @aBP
    private b stats;
    private final transient a bJX;

    public ag() {
        super("ScathaDisplay", "", true, new Yv[0]);
        this.bJF = new KJ("0").c(WY.WHITE);
        this.bJM = new KK(new KG().b(new KJ("Scathas since last pet drop: ").c(WY.GRAY)).b(this.bJF));
        this.bJI = new KJ("NA!");
        this.bJN = new KK(new KG().b(new KJ("Time since last Scatha: ").c(WY.GRAY)).b(this.bJI));
        this.bJJ = new KJ("NA!");
        this.bJO = new KK(new KG().b(new KJ("Time Scatha farming: ").c(WY.GRAY)).b(this.bJJ));
        this.bJy = new KJ("No Scatha for " + (Object)((Object)WY.WHITE) + "0" + (Object)((Object)WY.GRAY) + " spawns").c(WY.GRAY);
        this.bJP = new KK(this.bJy);
        this.bJG = new KJ("0.00");
        this.bJH = new KJ("0%");
        this.bJQ = new KK(new KI(new KG().b(new KF(Vl.CLOCK)).b(new KJ(" Day ").c(WY.GRAY)).b(this.bJG).b(new KJ("   ")).b(new KF(Vl.COMPASS)).b(new KJ(" ")).b(this.bJH).b(new KJ(" to wall").c(WY.GRAY))).bB(2.0f));
        this.bJz = new KJ("0");
        this.bJB = new KJ("0");
        this.bJD = new KJ("0");
        this.bJA = new KJ("0").c(WY.GRAY);
        this.bJC = new KJ("0").c(WY.GRAY);
        this.bJE = new KJ("0").c(WY.GRAY);
        this.bJR = new KK(new KG.b(KG.a.START, new KI(new KG().b(new KG(true, KG.a.START).b(new KJ("")).b(new KJ("Worms").c(WY.YELLOW)).b(new KJ("Scathas").c(WY.YELLOW)).b(new KJ("Total").A(bJs))).b(new KG(true, KG.a.CENTER).b(new KJ("Total").c(WY.BLUE)).b(this.bJz).b(this.bJB).b(this.bJD)).b(new KI(new KG(true, KG.a.CENTER).b(new KJ("Session").c(WY.AQUA)).b(this.bJA).b(this.bJC).b(this.bJE)).by(8.0f))).bB(2.0f)));
        this.bJv = new KJ("0").c(asF.RARE.getColorCode());
        this.bJw = new KJ("0").c(asF.EPIC.getColorCode());
        this.bJx = new KJ("0").c(asF.LEGENDARY.getColorCode());
        this.bJS = new KK(new KG(KG.a.CENTER).b(this.bJu[1].cV(true).j(1.25)).b(new KI(this.bJv).by(2.0f).bz(8.0f)).b(this.bJu[2].cV(true).j(1.25)).b(new KI(this.bJw).by(2.0f).bz(8.0f)).b(this.bJu[3].cV(true).j(1.25)).b(new KI(this.bJx).by(2.0f)));
        this.bHD = new KD(new KI(new KG(true, KG.a.CENTER).b(new KG(KG.a.CENTER).b(this.bJu[0].j(2.0).cV(true)).b(new KI(new KJ("Scatha Stats!").c(WY.GOLD).l(1.5)).by(4.0f))).b(this.bJL).b(this.bJM).b(this.bJN).b(this.bJO).b(this.bJP).b(this.bJQ).b(this.bJR).b(this.bJS)).bx(4.0f));
        this.stats = new b(null);
        this.bJX = new a(null);
        this.setShowInModslist(false);
        this.h(new d(l.MIDDLE_LEFT, 0.68f, 0.5f, 2.0f));
        ais.bgW.a("scathadisplay-init", (anU anU2) -> anU2.allProfiles.forEach(a2 -> {
            if (!a2.selected) {
                return;
            }
            if (a2.thePlayer.has("bestiary") && a2.thePlayer.getAsJsonObject("bestiary").has("kills")) {
                int n2;
                JsonObject jsonObject = a2.thePlayer.getAsJsonObject("bestiary").getAsJsonObject("kills");
                int n3 = 0;
                if (jsonObject.has("worm_5")) {
                    this.stats.wormTotalCount = n2 = jsonObject.get("worm_5").getAsInt();
                    n3 += n2;
                }
                if (jsonObject.has("scatha_10")) {
                    this.stats.scathaTotalCount = n2 = jsonObject.get("scatha_10").getAsInt();
                    n3 += n2;
                }
                if (n3 != 0) {
                    this.stats.totalCount = n3;
                }
            }
        }));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            this.e(this.bHD);
        }
        if (event instanceof fT && this.isEnabled()) {
            this.aTw();
        }
        super.onEvent(event);
    }

    private void aTw() {
        aoH aoH2;
        boolean bl2 = db.getInstance().fD().isOpen();
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!this.bJT && (aoH2 = ais.bhx.aFK().get("SCATHA;4")) != null) {
            this.bJT = true;
            for (KF kF2 : this.bJu) {
                kF2.d(aoH2.BB());
            }
        }
        this.bJG.cL(String.format("%.2f", Z.aUy().getA()));
        long l2 = System.currentTimeMillis();
        if (l2 - this.bJU < 30000L) {
            this.bJL.cY(ais2.scathaCounterCooldown.isFalse());
            this.bJK.cL(ct.formatTime(30000L - (l2 - this.bJU)));
        } else if (bl2) {
            this.bJL.cY(ais2.scathaCounterCooldown.isFalse());
            this.bJK.cL(ct.formatTime(21000L));
        } else {
            this.bJL.cY(true);
        }
        this.bJD.cL(String.format("%,d", this.stats.totalCount));
        this.bJE.cL(String.format("%,d", this.bJX.sessionCount));
        this.bJz.cL(String.format("%,d", this.stats.wormTotalCount));
        this.bJA.cL(String.format("%,d", this.bJX.wormSessionCount));
        this.bJB.cL(String.format("%,d", this.stats.scathaTotalCount));
        this.bJC.cL(String.format("%,d", this.bJX.scathaSessionCount));
        this.bJF.cL(String.format("%,d", this.stats.sinceLastPetCount));
        if (this.stats.streak <= 0) {
            this.bJy.cL(String.format("No Scatha for%s %,d %sspawns", new Object[]{WY.WHITE, -this.stats.streak, WY.GRAY}));
        } else {
            this.bJy.cL(String.format("Scatha streak:%s %,d", new Object[]{WY.WHITE, this.stats.streak}));
        }
        this.bJv.cL(String.format("%,d", this.stats.rarePetCount));
        this.bJw.cL(String.format("%,d", this.stats.epicPetCount));
        this.bJx.cL(String.format("%,d", this.stats.legendaryPetCount));
        if (this.bJV == 0L) {
            this.bJI.cL("NA");
        } else {
            this.bJI.cL(ct.formatTime(l2 - this.bJV));
        }
        if (this.bJW == 0L) {
            this.bJJ.cL("NA");
        } else {
            this.bJJ.cL(ct.formatTime(l2 - this.bJW));
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            int n2 = (Math.round(uP2.WG() / 90.0f) % 4 + 4) % 4;
            double d2 = 0.0;
            switch (n2) {
                case 2: {
                    d2 = (823.0 - uP2.lQ()) / 620.0;
                    break;
                }
                case 0: {
                    d2 = (uP2.lQ() - 203.0) / 620.0;
                    break;
                }
                case 1: {
                    d2 = (823.0 - uP2.lO()) / 620.0;
                    break;
                }
                case 3: {
                    d2 = (uP2.lO() - 203.0) / 620.0;
                }
            }
            this.bJH.cL((int)Math.floor(XG.E(d2, 0.0, 1.0) * 100.0) + "%");
        }
        this.bJM.cY(ais2.scathaCounterSinceLastPet.isFalse());
        this.bJN.cY(ais2.scathaCounterSinceLastScatha.isFalse());
        this.bJO.cY(ais2.scathaCounterTimeFarming.isFalse());
        this.bJP.cY(ais2.scathaCounterScathaStreak.isFalse());
        this.bJQ.cY(ais2.scathaCounterTimeAndWall.isFalse());
        this.bJR.cY(ais2.scathaCounterSpawnsTable.isFalse());
        this.bJS.cY(ais2.scathaCounterPetsCounter.isFalse());
    }

    public void aUF() {
        long l2;
        this.bJU = l2 = System.currentTimeMillis();
        if (this.bJW == 0L) {
            this.bJW = l2;
        }
    }

    public void fQ(boolean bl2) {
        ++this.bJX.sessionCount;
        ++this.stats.totalCount;
        if (bl2) {
            this.bJV = System.currentTimeMillis();
            ++this.stats.scathaTotalCount;
            ++this.bJX.scathaSessionCount;
            ++this.stats.sinceLastPetCount;
            this.stats.streak = this.stats.streak <= 0 ? 1 : ++this.stats.streak;
        } else {
            ++this.stats.wormTotalCount;
            ++this.bJX.wormSessionCount;
            this.stats.streak = this.stats.streak > 0 ? -1 : --this.stats.streak;
        }
    }

    public void c(asF asF2) {
        this.stats.sinceLastPetCount = 0;
        if (asF2 == asF.RARE) {
            ++this.stats.rarePetCount;
        } else if (asF2 == asF.EPIC) {
            ++this.stats.epicPetCount;
        } else if (asF2 == asF.LEGENDARY) {
            ++this.stats.legendaryPetCount;
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = db.getInstance().fD().isOpen();
        return ais2.isEnabled() && ais2.showScathaCounterHud.isTrue() && (asw.isOnSkyblock() && asw.getCurrentIsland() == asw.b.CRYSTAL_HOLLOWS || bl2);
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showScathaCounterHud.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Scatha Tracker", new Object[0]);
    }

    static {
        bJs.setColor(-16777216);
    }

    @aBN
    private static class a {
        public int wormSessionCount;
        public int scathaSessionCount;
        public int sessionCount;

        private a() {
        }

        /* synthetic */ a(ah ah2) {
            this();
        }
    }

    @aBN
    private static class b {
        public int rarePetCount;
        public int epicPetCount;
        public int legendaryPetCount;
        public int streak;
        public int wormTotalCount;
        public int scathaTotalCount;
        public int totalCount;
        public int sinceLastPetCount;

        private b() {
        }

        /* synthetic */ b(ah ah2) {
            this();
        }
    }
}

