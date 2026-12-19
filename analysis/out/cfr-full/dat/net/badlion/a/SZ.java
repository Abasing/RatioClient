/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.DJ;
import net.badlion.a.Dz;
import net.badlion.a.EI;
import net.badlion.a.Hr;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.WF;
import net.badlion.a.Wr;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aCZ;
import net.badlion.a.aDL;
import net.badlion.a.aDf;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHp;
import net.badlion.a.aHs;
import net.badlion.a.aNH;
import net.badlion.a.agf;
import net.badlion.a.aic;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.qk;
import net.badlion.a.ta;
import net.badlion.a.tb;
import net.badlion.a.tc;
import net.badlion.a.td;
import net.badlion.a.te;
import net.badlion.a.tf;
import net.badlion.a.th;
import net.badlion.a.ti;
import net.badlion.a.tj;
import net.badlion.a.tk;
import net.badlion.a.tl;
import net.badlion.a.tm;
import net.badlion.a.tn;
import net.badlion.a.to;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class sZ
extends qH {
    private static final Logger LOGGER = LogManager.getLogger(sZ.class);
    private final int NN;
    private final Executor NO = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Popup Thread").build());
    private final Dz<aic.a> NP;
    private final DJ<?> NQ;
    private final EI<?> NR;
    private final EI<?> NS;
    private final EI<?> NT;
    private final Hr NU;
    private final EI<?> NV;
    private String NX;

    public sZ() {
        this.NN = GL11.glGetInteger((int)3379);
        this.aM(true);
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = new Aa().BU();
        zu[] zuArray3 = new zu[10];
        zu[] zuArray4 = new zu[2];
        zuArray4[0] = new Ah(LC.b("Encoding Presets", new Object[0])).bT("replay-video-menu-entry-text");
        this.NP = (Dz)new Dz<aic.a>(this.wD().azB(), aic.a.values(), new ta(this), new th(this)).bT("replay-video-menu-entry-element");
        zuArray4[1] = this.NP;
        zuArray3[0] = ((zt)new zt().bT("replay-video-menu-entry")).d(zuArray4);
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = new Ah(LC.b("Video Resolution", new Object[0])).bT("replay-video-menu-entry-text");
        zu[] zuArray6 = new zu[3];
        this.NR = (EI)new EI(LC.b("Width", new Object[0]), String.valueOf(this.wD().azD().getValue()), new ti(this)).bT("replay-video-menu-entry-partial");
        zuArray6[0] = this.NR;
        zuArray6[1] = new Ah("x").bT("replay-video-menu-font");
        this.NS = (EI)new EI(LC.b("Height", new Object[0]), String.valueOf(this.wD().azC().getValue()), new tj(this)).bT("replay-video-menu-entry-partial");
        zuArray6[2] = this.NS;
        zuArray5[1] = ((zt)new zt().bT("replay-video-menu-entry-partial-container")).d(zuArray6);
        zuArray3[1] = ((zt)new zt().bT("replay-video-menu-entry")).d(zuArray5);
        zu[] zuArray7 = new zu[2];
        zuArray7[0] = new Ah(LC.b("Video Bitrate (kbps)", new Object[0])).bT("replay-video-menu-entry-text");
        this.NT = (EI)new EI("", String.valueOf(this.wD().azE().getValue()), new tk(this)).bT("replay-video-menu-entry-element");
        zuArray7[1] = this.NT;
        zuArray3[2] = ((zt)new zt().bT("replay-video-menu-entry")).d(zuArray7);
        zu[] zuArray8 = new zu[2];
        zuArray8[0] = new Ah(LC.b("Video Framerate", new Object[0])).bT("replay-video-menu-entry-text");
        this.NU = (Hr)((Hr)((Hr)((Hr)new Hr(LC.b("Framerate", new Object[0]), new tl(this)).a(new DecimalFormat("0")).D(10.0f, 120.0f)).aN(this.wD().azF().getValue().floatValue())).aM(1.0f)).bT("replay-video-menu-entry-element");
        zuArray8[1] = this.NU;
        zuArray3[3] = ((zt)new zt().bT("replay-video-menu-entry")).d(zuArray8);
        zuArray3[4] = ((zt)new zt().bT("replay-video-menu-entry")).d(new zu[]{new Ah(LC.b("Show Nametags", new Object[0])).bT("replay-video-menu-entry-text"), ((zt)new zt().bT("replay-video-menu-entry-element")).d(new zu[]{new Ar(new tm(this), (boolean)db.getInstance().getActiveModProfile().getReplay().azx().getValue()).bT("replay-video-menu-entry-checkbox")})});
        zuArray3[5] = ((zt)new zt().bT("replay-video-menu-entry")).d(new zu[]{new Ah(LC.b("Output File", new Object[0])).bT("replay-video-menu-entry-text"), new EI(LC.b("File name", new Object[0]), (cx<String>)new tn(this)).bT("replay-video-menu-entry-element")});
        zu[] zuArray9 = new zu[2];
        zuArray9[0] = new Ah(LC.b("Directory", new Object[0])).bT("replay-video-menu-entry-text");
        zu[] zuArray10 = new zu[1];
        this.NQ = (DJ)new DJ(LC.b("Directory", new Object[0]), new to(this)).bT("replay-video-menu-entry-full");
        zuArray10[0] = this.NQ;
        zuArray9[1] = ((zt)new zt().bT("replay-video-menu-entry-partial-container")).d(zuArray10);
        zuArray3[6] = ((zt)new zt().bT("replay-video-menu-entry")).d(zuArray9);
        zuArray3[7] = ((zt)new zt().bT("replay-video-menu-entry")).d(new zu[]{new Ah(LC.b("Force Chunk Loading", new Object[0])).bT("replay-video-menu-entry-text"), ((zt)new zt().bT("replay-video-menu-entry-element")).d(new zu[]{new II(LC.b("Try to force load all pending chunks before rendering each frame to avoid popup.{0}Might substantially increase rendering time.", "\n"), new String[0]).a(IJ.a.MOUSE_RIGHT), new Ar(new tb(this), db.getInstance().getActiveModProfile().getReplay().azz().booleanValue()).bT("replay-video-menu-entry-checkbox")})});
        zuArray3[8] = ((zt)new zt().bT("replay-video-menu-entry")).d(new zu[]{new Ah(LC.b("Use Command", new Object[0])).bT("replay-video-menu-entry-text"), ((zt)new zt().bT("replay-video-menu-entry-element")).d(new zu[]{new Ar(new tc(this), db.getInstance().getActiveModProfile().getReplay().azy().booleanValue()).bT("replay-video-menu-entry-checkbox")})});
        zu[] zuArray11 = new zu[2];
        zuArray11[0] = new Ah(LC.b("Custom Command", new Object[0])).bT("replay-video-menu-entry-text");
        this.NV = (EI)new EI(LC.b("FFMPEG Command", new Object[0]), (cx<String>)new td(this)).bT("replay-video-menu-entry-element");
        zuArray11[1] = this.NV;
        zuArray3[9] = ((zt)new zt().bT("replay-video-menu-entry")).d(zuArray11);
        zuArray2[1] = ((Ab)new Ab().bT("replay-video-menu-center-container")).d(zuArray3);
        zuArray2[2] = ((Ab)new Ab().bT("replay-video-menu-bottom-container")).d(new zu[]{((AO)new AO(LC.b("Reset", new Object[0])).f(new te(this))).bT("replay-video-menu-button"), ((AO)new AO(LC.b("Render", new Object[0])).f(new tf(this))).bT("replay-video-menu-button")});
        zuArray[0] = ((zt)new zt().bT("replay-video-menu-main-container")).d(zuArray2);
        Ab ab2 = (Ab)((Ab)new Ab().bT("replay-video-menu-container")).d(zuArray);
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.NQ.DD().ck(this.wD().azG());
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().getModProfileManager().aoe();
        db.minecraft.k((Wr)null);
    }

    private void reset() {
        sZ sZ2 = this;
        agf agf2 = sZ2.wD();
        agf2.azp();
        sZ2.NP.i(agf2.azB());
        sZ2.NR.ck(String.valueOf(agf2.azD()));
        sZ2.NS.ck(String.valueOf(agf2.azC()));
        sZ2.NT.ck(String.valueOf(agf2.azE()));
        sZ2.NU.aN(agf2.azF().floatValue());
        sZ2.NQ.DD().ck(agf2.azG());
        sZ2.NV.ck(String.valueOf(agf2.azA()));
    }

    private void wC() {
        agf agf2 = db.getInstance().getActiveModProfile().getReplay();
        try {
            Object object;
            sZ sZ2 = this;
            int n2 = sZ2.wD().azF().getValue();
            int n3 = sZ2.wD().azD().getValue();
            int n4 = sZ2.wD().azC().getValue();
            int n5 = sZ2.wD().azE().getValue() * 1024;
            String string = this.NX;
            a a2 = sZ2.a(n3, n4, n5, string);
            aCX aCX2 = db.getInstance().eY();
            for (UI object22 : db.minecraft.kA().getEntities()) {
                if (!(object22 instanceof UP)) continue;
                UP uP2 = (UP)object22;
                List<aCU> list = aCX2.H(uP2.WI());
                aCZ aCZ2 = uP2.Zr();
                if (list == null) continue;
                for (aCU aCU2 : list) {
                    aHp aHp2;
                    aDf aDf2;
                    aHs<aHp> aHs2;
                    aDL.c c2;
                    if (aCU2 == null) {
                        LOGGER.error("Cosmetic info is null it shouldn't be? {} {}", (Object)aCU2, (Object)uP2.WI());
                    }
                    if (aCU2 == null || aCU2.brv() != aNH.CAPE || !db.getInstance().eY().S(aCU2) || (c2 = aCX2.bsu().f(aCU2.brK())) == null || (aHs2 = (aDf2 = aCZ2.c(c2)).btV()) == null || (aHp2 = aHs2.byE()) == null) continue;
                    aHp2.byb();
                }
            }
            if (a2 != a.OK) {
                object = new qk(LC.b("Can not render video", new Object[0]), sZ2.a(a2), LC.b("Ok", new Object[0]), null, null);
                db.getInstance().fI().a((yM)object, true);
                return;
            }
            string = agf2.azn().azo().gm(string);
            object = sZ2.wD().azB();
            String string2 = sZ2.wD().azy().isTrue() ? sZ2.wD().azA() : "";
            agf2.azn().a(new aic((aic.a)((Object)object), n3, n4, n2, n5, string, string2));
            db.getInstance().fI().o(sZ.class);
        }
        catch (Exception exception) {
            LOGGER.warn("Something went wrong trying to render a replay: ", (Throwable)exception);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Rendering failed!", new Object[0])).lN(exception.getMessage() == null ? LC.b("Unknown error, submit your logs.", new Object[0]) : exception.getMessage()).a(aHH.a.ERROR).byS());
        }
    }

    private String a(a a2) {
        if (a2 == a.ODD_RESOLUTION) {
            return LC.b("Width and height of the video must be even!", new Object[0]);
        }
        if (a2 == a.ILLEGAL_RESOLUTION) {
            return LC.b("Width and height of the video must be above 0{0} and below {1} pixels!", "\n", this.NN);
        }
        if (a2 == a.ILLEGAL_BITRATE) {
            return LC.b("Bitrate must be above 0 kbps!", new Object[0]);
        }
        if (a2 == a.EMPTY_NAME) {
            return LC.b("Output file name must be not empty!", new Object[0]);
        }
        if (a2 == a.ILLEGAL_RESOLUTION_AA) {
            return LC.b("Width and height of the video must be less than or equal to the screen width when rendering with AntiAliasing", new Object[0]);
        }
        return LC.b("Everything is OK.", new Object[0]);
    }

    private a a(int n2, int n3, int n4, String string) {
        if (n2 % 2 == 1 || n3 % 2 == 1) {
            return a.ODD_RESOLUTION;
        }
        if (n2 <= 0 || n3 <= 0 || n2 > this.NN || n3 > this.NN) {
            return a.ILLEGAL_RESOLUTION;
        }
        if (n4 <= 0) {
            return a.ILLEGAL_BITRATE;
        }
        if (string.isEmpty()) {
            return a.EMPTY_NAME;
        }
        if ((n2 > db.minecraft.UH() || n3 >= db.minecraft.UI()) && WF.aie()) {
            return a.ILLEGAL_RESOLUTION_AA;
        }
        return a.OK;
    }

    private agf wD() {
        return db.getInstance().getActiveModProfile().getReplay();
    }

    static /* synthetic */ agf a(sZ sZ2) {
        return sZ2.wD();
    }

    static /* synthetic */ String a(sZ sZ2, String string) {
        sZ2.NX = string;
        return sZ2.NX;
    }

    static /* synthetic */ DJ b(sZ sZ2) {
        return sZ2.NQ;
    }

    static /* synthetic */ Executor c(sZ sZ2) {
        return sZ2.NO;
    }

    static /* synthetic */ void d(sZ sZ2) {
        sZ2.reset();
    }

    static /* synthetic */ void e(sZ sZ2) {
        sZ2.wC();
    }

    public static enum a {
        OK,
        ODD_RESOLUTION,
        ILLEGAL_RESOLUTION,
        ILLEGAL_BITRATE,
        EMPTY_NAME,
        ILLEGAL_RESOLUTION_AA;

    }
}

