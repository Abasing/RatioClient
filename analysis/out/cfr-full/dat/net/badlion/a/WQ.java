/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.BW;
import net.badlion.a.DJ;
import net.badlion.a.EI;
import net.badlion.a.EO;
import net.badlion.a.HT;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.aAi;
import net.badlion.a.aBV;
import net.badlion.a.aCU;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.wR;
import net.badlion.a.wS;
import net.badlion.a.wU;
import net.badlion.a.wX;
import net.badlion.a.wY;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.type.cosmetics.response.d;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class wQ
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(wQ.class);
    @aBV
    public static final String Rz = LC.b("HD Skins", new Object[0]);
    @aBV
    public static final String RA = LC.b("Preview Skin", new Object[0]);
    private static final String EL = "https://support.badlion.net/hc/en-us/articles/360013991319-HD-Skins";
    private final Executor NO = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("HD Skin Menu Thread").build());
    private final EI<?> RB;
    private final DJ<?> NQ;
    private final BW BO;
    private final zu<?> RC;
    private HT RD;
    private final List<HT> RE = new ArrayList<HT>();

    public wQ() {
        this.aM(true);
        this.aO(false);
        zu[] zuArray = new zu[2];
        zuArray[0] = new Aa(Rz, new zu[]{new AC("hd-skin-menu-help", gP.vD).f(new wR(this))}).BU();
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[3];
        zu[] zuArray4 = new zu[3];
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = new Ah(LC.b("Name:", new Object[0])).bT("hd-skin-menu-name-label");
        this.RB = (EI)new EI(LC.b("Type something", new Object[0]), EO.aff).bT("hd-skin-menu-name-input");
        zuArray5[1] = this.RB;
        zuArray4[0] = ((zt)new zt().bT("hd-skin-menu-input-line")).d(zuArray5);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = new Ah(LC.b("File:", new Object[0])).bT("hd-skin-menu-name-label");
        this.NQ = (DJ)new DJ(LC.b("Max Res 1024x1024", new Object[0]), new wS(this)).bT("hd-skin-menu-name-input");
        zuArray6[1] = this.NQ;
        zuArray4[1] = ((zt)new zt().bT("hd-skin-menu-input-line")).d(zuArray6);
        zuArray4[2] = ((zt)new zt().bT("hd-skin-menu-input-line")).d(new zu[]{((zt)new zt().bT("hd-skin-menu-name-input")).d(new zu[]{((AO)new AO(RA).bT("hd-skin-menu-name-button")).f(new wU(this)), ((AO)((AO)new AO(LC.b("Upload Skin", new Object[0])).bT("hd-skin-menu-name-button")).bT("hd-skin-menu-name-upload-button")).f(new wX(this))})});
        zuArray3[0] = ((zt)new zt().bT("hd-skin-menu-inputs-anchor")).d(zuArray4);
        zuArray3[1] = ((zt)new zt().bT("hd-skin-menu-available-skins-label-row")).d(new zu[]{new Ah(LC.b("Skins Available:", new Object[0])).bT("hd-skin-menu-available-skins-label")});
        this.RC = new zt().bT("hd-skin-menu-available-skins-container");
        zuArray3[2] = this.RC;
        zuArray2[0] = ((Ab)new Ab().bT("hd-skin-menu-left-container")).d(zuArray3);
        zu[] zuArray7 = new zu[2];
        zuArray7[0] = ((Ab)new Ab().bT("hd-skin-menu-player-preview-header")).y((zu<?>)new Ah(LC.b("Skin Preview", new Object[0])).bT("hd-skin-menu-player-preview-text"));
        this.BO = (BW)new BW().bT("hd-skin-menu-player-preview-element");
        zuArray7[1] = this.BO;
        zuArray2[1] = ((zt)new zt().bT("hd-skin-menu-right-container")).d(zuArray7);
        zuArray[1] = ((zt)new zt().bT("hd-skin-menu-main-container")).d(zuArray2);
        Ab ab2 = (Ab)((Ab)new Ab().bT("hd-skin-menu-container")).d(zuArray);
        this.xW();
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.RD != null) {
            this.e(db.getInstance().fa().hz(this.RD.Gg().getId()));
        }
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2) {
            this.a((HT)null);
            this.e(null);
        }
        return bl2;
    }

    public void xW() {
        this.RE.clear();
        int n2 = -1;
        List<aCU> list = db.getInstance().eY().a(aNH.HD_SKIN);
        if (list != null && list.size() > 0) {
            n2 = list.get(0).bru();
        }
        try {
            String string = db.getInstance().getWrapper().getSkins("");
            d d2 = (d)db.iR.fromJson(string, d.class);
            ArrayList<HT> arrayList = new ArrayList<HT>();
            for (d.a object : d2.Fe()) {
                String string2 = object.getName();
                Date date = new Date(object.bwU());
                String string3 = object.getUrl();
                aAi.a a2 = aAi.a.valueOf(object.getState().equalsIgnoreCase("WAITING") ? "PENDING" : object.getState());
                int n3 = object.getId();
                aAi aAi2 = new aAi(string2, date, string3, a2, n3);
                db.getInstance().fa().i(aAi2.getId(), aAi2.boW());
                HT hT2 = new HT(this, aAi2);
                arrayList.add(hT2);
                if (n2 != n3) continue;
                hT2.cx(true);
            }
            for (zu zu2 : this.RC.getChildren()) {
                zu2.rE();
            }
            this.RC.getChildren().clear();
            db.minecraft.q(new wY(this, arrayList));
            LOGGER.debug("Finished updating skin list.");
        }
        catch (Throwable throwable) {
            LOGGER.warn("Something went wrong while updating the skin list!" + throwable.getMessage(), throwable);
        }
    }

    public void e(WJ wJ2) {
        this.BO.h(wJ2);
    }

    public void a(HT hT2) {
        if (hT2 != null) {
            hT2.setSelected(true);
        }
        if (this.RD != null) {
            this.RD.setSelected(false);
        }
        this.RD = hT2;
    }

    public void b(HT hT2) {
        for (HT hT3 : this.RE) {
            hT3.cx(hT2 == hT3);
        }
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ DJ a(wQ wQ2) {
        return wQ2.NQ;
    }

    static /* synthetic */ Executor b(wQ wQ2) {
        return wQ2.NO;
    }

    static /* synthetic */ EI c(wQ wQ2) {
        return wQ2.RB;
    }

    static /* synthetic */ zu d(wQ wQ2) {
        return wQ2.RC;
    }

    static /* synthetic */ List e(wQ wQ2) {
        return wQ2.RE;
    }
}

