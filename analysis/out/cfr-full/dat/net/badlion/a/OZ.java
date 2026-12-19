/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.EN;
import net.badlion.a.Es;
import net.badlion.a.IH;
import net.badlion.a.II;
import net.badlion.a.In;
import net.badlion.a.LC;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vm;
import net.badlion.a.WY;
import net.badlion.a.aHj;
import net.badlion.a.aIR;
import net.badlion.a.aIY;
import net.badlion.a.aIZ;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.lB;
import net.badlion.a.mx;
import net.badlion.a.oG;
import net.badlion.a.oK;
import net.badlion.a.oR;
import net.badlion.a.oY;
import net.badlion.a.ph;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bq;
import net.badlion.clientcommon.util.bv;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class oZ
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(oZ.class);
    private final Map<oY, ph> JA = new HashMap<oY, ph>();
    private final EN<?> BI;
    private final Es<?> FJ;
    private Ab<?> JB;
    private zu<?> JC;
    private In JD;
    private Ah<?> JE;
    private II JF;
    private aIZ JG;
    private int JH = 0;
    private oY JI = oY.PLAYER;
    private boolean JJ;

    public oZ() {
        this.uP();
        this.FJ = new oR(true);
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        this.JB = this.rd();
        zuArray2[0] = this.JB;
        zuArray[0] = ((zt)new zt().bT("lite-center-insider-menu-container")).d(zuArray2);
        this.FJ.d(zuArray);
        this.FJ.a(aHj.SKYBLOCK_STATS);
        this.uQ();
        this.uR();
        zt zt2 = (zt)new zt().bT("skyblock-center-igm-filter-tab-btn-editgui-anchor2");
        this.FJ.st().y(zt2);
        zu<?> zu2 = mx.ai(false);
        if (zu2 != null) {
            this.aO(false);
            zt2.y(zu2);
        }
        zt2.d(new zu[]{((AO)new AO(LC.b("Edit GUI", new Object[0])).f(() -> db.getInstance().fI().l(lB.qS()))).bT("skyblock-center-igm-filter-tab-btn-editgui")});
        this.BI = this.FJ.sk();
        this.BI.B(string -> {});
        this.p(this.FJ);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.FJ.st().Bl();
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(false);
        this.aO(false);
        this.aM(true);
        this.aL(true);
        this.a(new yX(zc.CENTER, 100L));
        this.uX();
    }

    private void uP() {
        for (oY oY2 : oY.values()) {
            try {
                ph ph2 = oY2.getProviderClass().getDeclaredConstructor(oZ.class).newInstance(this);
                this.JA.put(oY2, ph2);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private void uQ() {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            zu<?> zu2 = iterator.next();
            zu2.rE();
            iterator.remove();
        }
    }

    private void uR() {
        for (oY oY2 : oY.values()) {
            if (oY2.getFancyName().isEmpty()) continue;
            this.a(oY2);
        }
    }

    private void a(oY oY2) {
        IH iH2 = (IH)new IH("center-igm-filter-tab", (String)null, oY2.getFancyName()).s(() -> this.JI == oY2).f(() -> {
            if (this.JJ) {
                return;
            }
            this.JA.get((Object)this.JI).uY();
            this.JI = oY2;
            this.uT();
        });
        this.FJ.st().y(iH2);
        iH2.bT("skyblock-center-igm-filter-tab-btn");
    }

    private Ab<?> rd() {
        zu[] zuArray = new zu[2];
        this.JC = ((Ab)new Ab().bT("sba-stats-menu-main-container")).l(this.JA.get((Object)oY.LOADING).a(null));
        zuArray[0] = this.JC;
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = ((zu)((EI)new EI(LC.b("Search For Player", new Object[0])).ck(db.minecraft.lT().getUsername())).A(this::bj)).bT("sba-stats-menu-profile-input");
        this.JD = (In)new In(Vm.cT(4), db.minecraft.lT().getPlayerUUID(), db.minecraft.lT().getUsername()).bT("sba-stats-menu-3d-player-item");
        zuArray2[1] = this.JD;
        zu[] zuArray3 = new zu[1];
        this.JF = new II(LC.b("Using Average Prices: {0}", "...") + "\n" + LC.b("Using Lowest Bin: {0}", "..."), "sba-profile-viewer");
        zuArray3[0] = this.JF;
        this.JE = (Ah)((Ah)new Ah((Object)((Object)WY.GREEN) + LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)WY.GOLD) + "...").bT("sba-stats-menu-3d-viewer-subtitle")).d(zuArray3);
        zuArray2[2] = this.JE;
        zuArray[1] = ((Ae)new Ae(gP.xR).bT("sba-stats-menu-3d-player-bg")).d(zuArray2);
        return (Ab)((Ab)new Ab().bT("sba-stats-menu-3d-player-wrapper")).d(zuArray);
    }

    public void uS() {
        this.JC.Bl();
    }

    public static Class<? extends yM> rb() {
        return oZ.class;
    }

    @Override
    protected void open() {
        if (db.getInstance().fu().hz().isTrue()) {
            db.getInstance().fI().a(oK.class, false);
        }
        super.open();
    }

    @Override
    public void close(boolean bl2) {
        this.JA.get((Object)this.JI).uY();
        super.close(bl2);
        db.getInstance().fI().o(oK.class);
    }

    private void uT() {
        this.c((UUID)null, (String)null);
    }

    private void c(UUID uUID, String string) {
        if (this.JG == null) {
            return;
        }
        aIR aIR2 = this.uW();
        for (zu<?> vgArray : this.JC.getChildren()) {
            vgArray.rE();
        }
        this.JC.Bi();
        ph ph2 = this.JA.get((Object)this.JI);
        if (ph2 == null) {
            return;
        }
        this.JC.l(ph2.a(aIR2));
        if (uUID != null && string != null) {
            this.JJ = false;
            ph2.uY();
            Vg[] vgArray = Vm.cT(4);
            if (aIR2.inventoryStats.armor != null && aIR2.inventoryStats.armor.bzC() != null && aIR2.inventoryStats.armor.bzC().ej("i")) {
                VO vO2 = aIR2.inventoryStats.armor.bzC().n("i", 10);
                int n2 = vO2.adA();
                for (int i2 = 0; i2 < n2 && i2 <= 3; ++i2) {
                    VN vN2 = vO2.cY(i2);
                    vgArray[3 - i2] = oG.a(vN2);
                }
            }
            this.JD.f(uUID, string);
            this.JD.a(vgArray);
            this.JE.ca((Object)((Object)WY.GREEN) + LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)WY.GOLD) + bv.ax(aIR2.generalStats.skyhelperSkyhelperNetworth));
            this.JF.cA(LC.b("Using Skyhelper Prices: {0}", bv.ax(aIR2.generalStats.skyhelperSkyhelperNetworth)) + "\n" + LC.b("Using Average Prices: {0}", bv.ax(aIR2.generalStats.skyhelperAverageNetworth)) + "\n" + LC.b("Using Lowest Bin: {0}", bv.ax(aIR2.generalStats.skyhelperLowestBinNetworth)));
        }
        this.JB.Bl();
    }

    private void uU() {
        this.JJ = true;
        for (zu<?> zu2 : this.JC.getChildren()) {
            zu2.rE();
        }
        this.JC.Bi();
        this.JC.l(this.JA.get((Object)oY.LOADING).a(null));
        this.JC.Bl();
        this.JD.a(Vm.cT(4));
        this.JE.ca((Object)((Object)WY.GREEN) + LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)WY.GOLD) + "...");
        this.JF.cA(LC.b("Using Average Prices: {0}", "...") + "\n" + LC.b("Using Lowest Bin: {0}", "..."));
        this.JB.Bl();
    }

    private void uV() {
        this.JJ = false;
        for (zu<?> zu2 : this.JC.getChildren()) {
            zu2.rE();
        }
        this.JC.Bi();
        this.JC.l(this.JA.get((Object)oY.NO_STATS_FOUND).a(null));
        this.JC.Bl();
    }

    private aIR uW() {
        List<aIR> list = this.JG.data.profiles;
        if (this.JH >= list.size()) {
            this.JH = 0;
        }
        return list.get(this.JH);
    }

    private void uX() {
        this.d(db.minecraft.lT().getPlayerUUID(), db.minecraft.lT().getUsername());
    }

    private void bj(String string) {
        this.d(null, string);
    }

    private void d(UUID uUID, String string) {
        if (this.JJ) {
            return;
        }
        this.uU();
        db.jp.l(() -> {
            Object object;
            UUID uUID2 = uUID;
            if (uUID2 == null && ((Optional)(object = bq.mz(string))).isPresent()) {
                uUID2 = ((Optional)object).get().getB();
            }
            if (uUID2 == null) {
                db.minecraft.q(() -> {
                    LOGGER.debug("Failed fetching UUID for name: " + string);
                    this.uV();
                });
                return;
            }
            LOGGER.debug("Checking Skyblock profile for player: " + uUID2);
            object = new aIY();
            ((aIY)object).uuid = uUID2;
            String string2 = db.iR.toJson(object);
            LOGGER.debug("Checking Skyblock profile request : '" + string2 + "'");
            String string3 = db.getInstance().getWrapper().getHypixelData(string2);
            LOGGER.debug("Checking Skyblock profile response: '" + string3 + "' for: " + string);
            aIZ aIZ2 = (aIZ)db.iR.fromJson(string3, aIZ.class);
            if (!aIZ2.success) {
                db.minecraft.q(() -> {
                    LOGGER.warn("Failed to fetch Skyblock profile info: " + string3);
                    this.uV();
                });
                return;
            }
            UUID uUID3 = uUID2;
            db.minecraft.q(() -> {
                this.JG = aIZ2;
                this.JH = 0;
                this.c(uUID3, string);
            });
        });
    }
}

