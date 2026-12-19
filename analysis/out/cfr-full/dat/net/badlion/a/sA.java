/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.AC;
import net.badlion.a.Ah;
import net.badlion.a.Fe;
import net.badlion.a.He;
import net.badlion.a.Hq;
import net.badlion.a.Hr;
import net.badlion.a.Hs;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.Xv;
import net.badlion.a.aCN;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.agO;
import net.badlion.a.aga;
import net.badlion.a.age;
import net.badlion.a.agf;
import net.badlion.a.agw;
import net.badlion.a.ahC;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahF;
import net.badlion.a.ahH;
import net.badlion.a.ahU;
import net.badlion.a.ahV;
import net.badlion.a.aig;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.qk;
import net.badlion.a.rQ;
import net.badlion.a.sB;
import net.badlion.a.sC;
import net.badlion.a.sE;
import net.badlion.a.sF;
import net.badlion.a.sG;
import net.badlion.a.sH;
import net.badlion.a.sI;
import net.badlion.a.sJ;
import net.badlion.a.sK;
import net.badlion.a.sL;
import net.badlion.a.sM;
import net.badlion.a.sN;
import net.badlion.a.sO;
import net.badlion.a.sP;
import net.badlion.a.sQ;
import net.badlion.a.sR;
import net.badlion.a.sS;
import net.badlion.a.sT;
import net.badlion.a.sU;
import net.badlion.a.sV;
import net.badlion.a.sW;
import net.badlion.a.sX;
import net.badlion.a.sY;
import net.badlion.a.sr;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class sA
extends yM {
    private final Hq Nx;
    private final List<He> Ny = new ArrayList<He>();
    private final zt Nz;
    private final Hs NA;
    private He NB;
    private He NC;
    private boolean ND;
    private float NF = 0.0f;
    private zt NG;
    private boolean NH = false;
    private boolean NI = false;

    public sA() {
        agf agf2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
        this.aK(false);
        this.aG(false);
        this.aH(false);
        this.aP(true);
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = ((zt)new zt().bT("replay-timeline-menu-bar-left-container")).d(new zu[]{((zu)((AC)new AC(gP.xg).f(new sN(this))).i(new sB(this, agf2))).bT("replay-timeline-menu-button"), ((Hr)((Hr)((Hr)new Hr(LC.b("Speed", new Object[0]), new sS(this)).bT("replay-timeline-menu-speed")).D(0.1f, 10.0f)).aM(0.1f)).aN(db.getInstance().fC().ayt().ayH())});
        zu[] zuArray3 = new zu[1];
        this.Nx = (Hq)((Hq)new Hq().I(new sT(this))).bT("replay-timeline-menu-bar");
        zuArray3[0] = this.Nx;
        zuArray2[1] = ((zt)new zt().bT("replay-timeline-menu-bar-main-container")).d(zuArray3);
        zuArray2[2] = ((zt)new zt().bT("replay-timeline-menu-bar-right-container")).d(new zu[]{((AC)((AC)new AC(gP.vx).f(new sU(this))).y((zu<?>)new II(LC.b("Replay Effects", new Object[0]), new String[0]).a(IJ.a.LEFT))).bT("replay-timeline-menu-button")});
        zuArray[0] = ((zt)new zt().bT("replay-timeline-menu-bar-container")).d(zuArray2);
        this.Nz = (zt)((zt)new zt().bT("replay-timeline-menu-container")).d(zuArray);
        this.Nz.l(this.ws());
        this.NA = (Hs)new Hs().bT("replay-timeline-menu-slide");
        zt zt2 = (zt)((zt)new zt().bT("replay-timeline-menu-slide-container")).y(this.NA);
        this.NA.Et().y((zu<?>)((zt)new zt().bT("replay-timeline-menu-slide-content-wrapper")).d(this.d(agf2.azH(), LC.b("Add Event Marker", new Object[0])), this.d(agf2.azI(), LC.b("Capture Thumbnail", new Object[0])), this.d(agf2.azJ(), LC.b("Clear Keyframes", new Object[0])), this.d(agf2.azK(), LC.b("Open Keyframe Presets", new Object[0])), this.d(agf2.azL(), LC.b("Play/Pause Replay", new Object[0])), this.d(agf2.azM(), LC.b("Player Overview", new Object[0])), this.d(agf2.azV(), LC.b("Toggle Path Preview", new Object[0])), this.d(agf2.azW(), LC.b("Toggle Path Directions", new Object[0])), this.d(agf2.azQ(), LC.b("Reset Camera Tilt", new Object[0])), this.d(agf2.azR(), LC.b("Roll Clockwise", new Object[0])), this.d(agf2.azS(), LC.b("Roll Counterclockwise", new Object[0])), this.d(agf2.azT(), LC.b("Synchronize Timeline", new Object[0])), this.d(agf2.azU(), LC.b("Toggle Lighting", new Object[0])), this.d(agf2.azO(), LC.b("ReplayMod Settings", new Object[0])), this.d(agf2.azP(), LC.b("Replay Effects Menu", new Object[0])), this.d(agf2.azX(), LC.b("Delete Selected Keyframes", new Object[0]))));
        this.c(this.Nz, zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public static boolean e(long l2) {
        return l2 < 0L || l2 > 259200000L;
    }

    private Collection<zu<?>> ws() {
        ArrayList arrayList = new ArrayList();
        agf agf2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
        age age2 = db.getInstance().fC().ayj();
        String string = "";
        float f2 = 7200.0f;
        this.NB = this.NC = (He)((He)new He("", f2, new sW(this, age2)).a(new sV(this))).bT("replay-timeline-menu-bar");
        this.Ny.add(this.NC);
        zu[] zuArray = new zu[3];
        this.NG = (zt)((zt)new zt().bT("replay-timeline-menu-bar-left-container")).d(new zu[]{((zu)((AC)new AC(gP.xg).f(new sY(this, agf2))).i(new sX(this))).bT("replay-timeline-menu-button"), ((AC)new AC("replay-timeline-save-button", gP.vJ).f(new sC(this))).bT("replay-timeline-menu-button"), ((AC)new AC(gP.xf).f(new sE(this))).bT("replay-timeline-menu-button"), ((zu)((AC)new AC(gP.xd).f(new sG(this))).h(new sF(this))).bT("replay-timeline-menu-button"), ((zu)((AC)new AC(gP.xe).f(new sI(this))).h(new sH(this))).bT("replay-timeline-menu-button"), ((zu)((AC)new AC(gP.xc).f(new sK(this))).h(new sJ(this))).bT("replay-timeline-menu-button")});
        zuArray[0] = this.NG;
        zuArray[1] = ((zt)new zt().bT("replay-timeline-menu-bar-main-container")).d(this.NC);
        zuArray[2] = ((zt)new zt().bT("replay-timeline-menu-bar-right-container")).d(new zu[]{((AC)new AC(gP.vt).f(new sL(this))).bT("replay-timeline-menu-button"), ((AC)new AC(gP.vu).f(new sM(this))).bT("replay-timeline-menu-button"), ((AC)new AC(gP.xl).f(new sO(this))).bT("replay-timeline-menu-button")});
        arrayList.add((zu<?>)((zt)new zt().bT("replay-timeline-menu-keyframe-bar-container")).d(zuArray));
        for (String string2 : age2.azj().keySet()) {
            if (string2.isEmpty()) continue;
            He he2 = (He)((He)new He(string2, f2, new sQ(this, age2)).cs(false).a(new sP(this))).bT("replay-timeline-menu-bar");
            this.Ny.add(he2);
            arrayList.add((zu<?>)((zt)new zt().bT("replay-timeline-menu-keyframe-bar-container")).d(new zu[]{new zt().bT("replay-timeline-menu-bar-left-container"), ((zt)new zt().bT("replay-timeline-menu-bar-main-container")).d(he2), new zt().bT("replay-timeline-menu-bar-right-container")}));
            if (!string2.equals(age2.azm())) continue;
            this.NB = he2;
        }
        return arrayList;
    }

    @Override
    public void open() {
        super.open();
        this.a(db.getInstance().fC().ayj());
    }

    @Override
    public void close(boolean bl2) {
        if (this.NH || !db.getInstance().fC().ayv()) {
            super.close(bl2);
        }
    }

    @Override
    public void render() {
        boolean bl2;
        if (this.NI) {
            return;
        }
        Wr wr2 = db.minecraft.US();
        if (wr2 != null && wr2.afJ() != Wk.REPLAY_EMPTY_MENU || db.getInstance().fI().p(rQ.class)) {
            return;
        }
        super.render();
        agf agf2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
        aga aga2 = db.getInstance().fC().ayt();
        ahV ahV2 = db.getInstance().fC().wr();
        if (aga2.isPaused() && aga2.ayG() != this.Nx.getLongValue()) {
            this.Nx.aN((float)aga2.ayG() / 1000.0f);
        }
        if (aga2.ayV() == aig.PLAY || agf2.azn().running) {
            this.Nx.aN((float)aga2.ayG() / 1000.0f);
        }
        if (agf2.azn().running) {
            this.NB.aN((float)agf2.azn().getTime() / 1000.0f);
        } else if (aga2.ayV() == aig.PLAY) {
            this.NB.aN((float)aga2.ayG() / 1000.0f);
        }
        if (ahV2 != null && ahV2.aBL() != null && (bl2 = ahV2.aBL().dK()) != this.ND) {
            this.ND = bl2;
            if (this.ND) {
                this.NA.bj(db.minecraft.getGameSettings().isHideGUI());
                this.Nz.bj(db.minecraft.getGameSettings().isHideGUI());
            }
        }
        LinkedHashMap<String, List<ahC>> linkedHashMap = new LinkedHashMap<String, List<ahC>>();
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        int n2 = 0;
        for (Map.Entry<String, ahH> entry : db.getInstance().fC().ayj().azj().entrySet()) {
            hashMap.put(entry.getKey(), n2);
            agC agC2 = (agC)entry.getValue();
            linkedHashMap.put(entry.getKey(), agC2.aBj());
            ++n2;
        }
        for (Map.Entry<String, ahH> entry : linkedHashMap.entrySet()) {
            for (ahC ahC2 : (List)((Object)entry.getValue())) {
                long l2 = (long)(this.NC.Gq() * 1000.0f);
                long l3 = (long)(this.NC.Gp() * 1000.0f);
                Integer n3 = (Integer)hashMap.get(entry.getKey());
                Integer n4 = (Integer)hashMap.get(ahC2.getTarget());
                if (ahC2.getTime() < l2 || ahC2.getTime() > l3 || n3 == null || n4 == null) continue;
                He he2 = this.Ny.get(n3);
                He he3 = this.Ny.get(n4);
                float f2 = (float)ahC2.getTime() / (float)(l3 - l2);
                float f3 = 5.0f;
                float f4 = 2.0f;
                float f5 = he3.getY() - he2.getY() + f3;
                float f6 = he2.getX() + he2.getWidth() * f2 - f4 / 2.0f;
                float f7 = he2.getY() + f3;
                if (f5 < 0.0f) {
                    f7 += f5;
                    f5 = -f5;
                }
                gI.a(f6, f7, f4, f5, new aCN(-65536));
            }
        }
    }

    @Override
    public boolean a(char c2, int n2, boolean bl2, boolean bl3) {
        if (bl2) {
            agf agf2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
            if (agf2.azM().aa(n2)) {
                db.getInstance().fI().l(sr.class);
                return true;
            }
            if (agf2.azK().aa(n2)) {
                db.getInstance().fI().l(rQ.class);
                return true;
            }
            if (agf2.azJ().aa(n2)) {
                yM yM2 = db.getInstance().fI().e(new qk(LC.b("Clear Keyframes", new Object[0]), LC.b("Are you sure you want to clear all keyframes?", new Object[0]), LC.b("Clear", new Object[0]), LC.b("Cancel", new Object[0]), new sR(this)));
                if (yM2 != null) {
                    yM2.focus();
                }
            } else if (agf2.azT().aa(n2)) {
                this.wv();
            } else if (agf2.azH().aa(n2)) {
                this.ww();
            }
            if (n2 == db.jG.j(Xv.a.KEY_F1)) {
                this.NI = !this.NI;
            }
        }
        return super.a(c2, n2, bl2, bl3);
    }

    @Override
    public boolean aj(int n2) {
        int n3;
        int n4 = yQ.aD(db.minecraft.kY());
        if (this.NB.H(n4, n3 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ()))) {
            this.NF -= (float)n2 * (this.NC.Gp() - this.NC.Gq()) * 5.0E-4f;
            this.wu();
        }
        return super.aj(n2);
    }

    public void bs(String string) {
        for (He he2 : this.Ny) {
            if (!he2.FK().equals(string)) continue;
            this.NB = he2;
            break;
        }
    }

    public void f(Class<? extends yM> clazz) {
        this.NH = true;
        this.close();
        db.getInstance().fI().a(sA.class, clazz);
    }

    private void a(age age2) {
        float f2 = (float)age2.azi().ke() / 1000.0f;
        this.Nx.D(0.0f, f2);
        this.Nx.q(age2.azk());
        this.NB.aJ(f2);
    }

    private ahD az(int n2) {
        agC agC2 = db.getInstance().fC().ayj().azl();
        ahE ahE2 = agC2.getPaths().get(n2);
        ahD ahD2 = null;
        for (ahD ahD3 : ahE2.aAX()) {
            float f2;
            float f3 = this.NB.getLongValue();
            if (!(Math.abs(f3 - (f2 = (float)ahD3.getTime())) < (this.NB.Gp() - this.NB.Gq()) * 1000.0f / 250.0f)) continue;
            ahD2 = ahD3;
            break;
        }
        return ahD2;
    }

    private agw wt() {
        float f2;
        float f3;
        Vector3dc vector3dc;
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            vector3dc = uP2.bU(1.0f);
            f3 = uP2.WG();
            f2 = uP2.WH();
        } else {
            vector3dc = new Vector3d(0.0, 0.0, 0.0);
            f3 = 0.0f;
            f2 = 0.0f;
        }
        return new agw(vector3dc.x(), vector3dc.y(), vector3dc.z(), f3, f2, ahU.aBC());
    }

    private String a(agC.a a2) {
        if (a2 == agC.a.NO_TIMEFRAMES) {
            return LC.b("There must be at least two time keyframes!", new Object[0]);
        }
        if (a2 == agC.a.ILLEGAL_BACKWARD) {
            return LC.b("Time keyframes can't go backward!", new Object[0]);
        }
        if (a2 == agC.a.NO_CAMERA) {
            return LC.b("There must be at least two camera keyframes!", new Object[0]);
        }
        return LC.b("Everything is OK.", new Object[0]);
    }

    private void wu() {
        this.NF = Math.max(0.0f, this.NF);
        float f2 = this.NC.Gp() - this.NC.Gq();
        this.NF = Math.min(this.NF, this.NC.FC() - f2);
        for (He he2 : this.Ny) {
            he2.D(this.NF, this.NF + f2);
        }
    }

    private void wv() {
        agC agC2 = db.getInstance().fC().ayj().azl();
        ahD ahD2 = agC2.b(agC2.aAn(), this.NB.getLongValue());
        if (ahD2 != null) {
            float f2 = db.getInstance().fC().ayt().ayH();
            long l2 = ahD2.d(agD.bdX).get().intValue();
            long l3 = this.Nx.getLongValue() - l2;
            if (l3 > 0L) {
                this.NB.aN((float)(ahD2.getTime() + (long)((float)l3 * f2)) / 1000.0f);
            }
        } else {
            this.NB.aN(this.Nx.getValue());
        }
    }

    private void ww() {
        List<agO> list;
        ahU ahU2 = db.getInstance().fC().wr().aBO();
        agw agw2 = this.wt();
        agO agO2 = new agO();
        agO2.eW((int)this.Nx.getLongValue());
        agO2.B(agw2.bdI.x);
        agO2.C(agw2.bdI.y);
        agO2.D(agw2.bdI.z);
        agO2.cQ(agw2.bdJ.aAc());
        agO2.setPitch(agw2.bdJ.aAd());
        if (ahU2 != null) {
            agO2.cR(ahU.aBC());
        }
        if (!(list = db.getInstance().fC().ayj().azk()).contains(agO2)) {
            list.add(agO2);
        }
    }

    private zt d(gm gm2, String string) {
        return (zt)((zt)new zt().bT("replay-timeline-menu-slide-entry")).d(new zu[]{new Fe(gm2, LC.translate(agf.bdv, new Object[0])).bT("replay-timeline-menu-slide-keybind"), new Ah(string).bT("replay-timeline-menu-slide-text")});
    }

    public void wx() {
        He he2 = this.wy();
        agC agC2 = db.getInstance().fC().ayj().gc(he2.FK());
        Iterator<ahF> iterator = he2.FF().iterator();
        while (iterator.hasNext()) {
            ahF ahF2 = iterator.next();
            if (!(ahF2 instanceof ahD)) continue;
            ahD ahD2 = (ahD)ahF2;
            if (ahD2.aAV().contains(agD.bdX)) {
                agC2.b(agC2.aAn(), ahD2);
            } else {
                agC2.b(agC2.aAo(), ahD2);
            }
            iterator.remove();
        }
    }

    public He wy() {
        return this.NB;
    }

    public zt wz() {
        return this.NG;
    }

    public Hq wA() {
        return this.Nx;
    }

    public List<He> wB() {
        return this.Ny;
    }

    static /* synthetic */ He a(sA sA2) {
        return sA2.NB;
    }

    static /* synthetic */ He a(sA sA2, He he2) {
        sA2.NB = he2;
        return sA2.NB;
    }

    static /* synthetic */ String a(sA sA2, agC.a a2) {
        return sA2.a(a2);
    }

    static /* synthetic */ boolean b(sA sA2) {
        return sA2.ND;
    }

    static /* synthetic */ agw c(sA sA2) {
        return sA2.wt();
    }

    static /* synthetic */ Hq d(sA sA2) {
        return sA2.Nx;
    }

    static /* synthetic */ List e(sA sA2) {
        return sA2.Ny;
    }

    static /* synthetic */ void f(sA sA2) {
        sA2.wu();
    }
}

