/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AK;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EJ;
import net.badlion.a.Fe;
import net.badlion.a.HQ;
import net.badlion.a.LC;
import net.badlion.a.Xe;
import net.badlion.a.aBV;
import net.badlion.a.awE;
import net.badlion.a.awP;
import net.badlion.a.db;
import net.badlion.a.wg;
import net.badlion.a.wh;
import net.badlion.a.wi;
import net.badlion.a.wj;
import net.badlion.a.wk;
import net.badlion.a.wl;
import net.badlion.a.wm;
import net.badlion.a.wn;
import net.badlion.a.wo;
import net.badlion.a.wp;
import net.badlion.a.wq;
import net.badlion.a.wr;
import net.badlion.a.ws;
import net.badlion.a.wt;
import net.badlion.a.wu;
import net.badlion.a.wv;
import net.badlion.a.ww;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class wf
extends yM {
    @aBV
    public static final String QL = LC.translate("Move Schematic", new Object[0]);
    @aBV
    public static final String QM = LC.b("Printer", new Object[0]);
    private final EJ QN;
    private final EJ QO;
    private final EJ QP;
    private final AO<?> QQ;
    private final AO<?> QR;
    private a QS;

    public wf() {
        this.aM(true);
        awP awP2 = awE.ckW;
        boolean bl2 = awE.ckT.getPrinter().dV();
        this.QS = bl2 ? a.ON : a.OFF;
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[4];
        zuArray2[0] = ((zt)new zt().bT("schematica-menu-move-top-section")).d(new zu[]{new Ah(LC.b("Materials", new Object[0])).bT("schematica-menu-move-top-section-label"), ((AO)new AO(LC.b("Materials", new Object[0])).f(new wg(this))).bT("schematica-menu-move-top-section-button")});
        zuArray2[1] = ((zt)new zt().bT("schematica-menu-move-top-section")).d(new zu[]{new Ah(QM).bT("schematica-menu-move-top-section-label"), new AK("{0}", this.QS, a.values(), new wp(this), new wq(this)).bT("schematica-menu-move-top-section-button")});
        zu[] zuArray3 = new zu[3];
        zuArray3[0] = new Ah(QL).bT("schematica-menu-move-title");
        zu[] zuArray4 = new zu[3];
        this.QN = new EJ("X", new wr(this)).cl(String.valueOf(awP2.em().getX()));
        zuArray4[0] = this.QN;
        this.QO = new EJ("Y", new ws(this)).cl(String.valueOf(awP2.em().getY()));
        zuArray4[1] = this.QO;
        this.QP = new EJ("Z", new wt(this)).cl(String.valueOf(awP2.em().getZ()));
        zuArray4[2] = this.QP;
        zuArray3[1] = ((zt)new zt().bT("schematica-menu-move-moving-controls")).d(zuArray4);
        zu[] zuArray5 = new zu[3];
        zuArray5[0] = ((AO)new AO(LC.b("Unload", new Object[0])).f(new ww(this))).bT("schematica-menu-move-moving-button");
        this.QR = (AO)((AO)new AO(LC.b("All", new Object[0])).f(new wu(this))).bT("schematica-menu-move-moving-button");
        zuArray5[1] = this.QR;
        zuArray5[2] = new EJ(null, new wv(this));
        zuArray3[2] = ((zt)new zt().bT("schematica-menu-move-moving-controls")).d(zuArray5);
        zuArray2[2] = ((zt)new zt().bT("schematica-menu-move-moving")).d(zuArray3);
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = new AO(LC.b("Operations", new Object[0])).bT("schematica-menu-move-title");
        zu[] zuArray7 = new zu[6];
        this.QQ = (AO)((AO)new AO(LC.b("Hide", new Object[0])).f(new wh(this))).bT("schematica-menu-move-operations-button");
        zuArray7[0] = this.QQ;
        zuArray7[1] = ((AO)new AO(LC.b("Move Here", new Object[0])).f(new wi(this))).bT("schematica-menu-move-operations-button");
        zuArray7[2] = ((AO)new AO(LC.b("Flip", new Object[0])).f(new wj(this))).bT("schematica-menu-move-operations-button");
        zuArray7[3] = ((AO)new AO(LC.b("Rotate", new Object[0])).f(new wk(this))).bT("schematica-menu-move-operations-button");
        zuArray7[4] = new AK(LC.cW("Flip : {0}"), awE.clb, new Xe[]{Xe.UP, Xe.SOUTH, Xe.EAST}, new wl(this), new wm(this)).bT("schematica-menu-move-operations-button");
        zuArray7[5] = new AK(LC.cW("Rotate : {0}"), awE.clc, Xe.values(), new wn(this), new wo(this)).bT("schematica-menu-move-operations-button");
        zuArray6[1] = ((zt)new zt().bT("schematica-menu-move-operations-button-container")).d(zuArray7);
        zuArray2[3] = ((zt)new zt().bT("schematica-menu-move-operations")).d(zuArray6);
        zuArray[0] = ((zt)new zt().bT("schematica-menu-move-top")).d(zuArray2);
        zuArray[1] = ((Ab)new Ab().bT("schematica-menu-move-footer-container")).d(new zu[]{((zt)new zt().bT("schematica-menu-move-footer-line")).d(new zu[]{new Ah(LC.b("Load Menu", new Object[0])).bT("schematica-menu-move-footer-label"), new Fe(db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jB(), LC.b("Schematica", new Object[0])).bT("schematica-menu-move-footer-keybind")}), ((zt)new zt().bT("schematica-menu-move-footer-line")).d(new zu[]{new Ah(LC.b("Export Menu", new Object[0])).bT("schematica-menu-move-footer-label"), new Fe(db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jD(), LC.b("Schematica", new Object[0])).bT("schematica-menu-move-footer-keybind")}), ((zt)new zt().bT("schematica-menu-move-footer-line")).d(new zu[]{new Ah(LC.b("Move Menu", new Object[0])).bT("schematica-menu-move-footer-label"), new Fe(db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jC(), LC.b("Schematica", new Object[0])).bT("schematica-menu-move-footer-keybind")})});
        HQ hQ2 = (HQ)new HQ(QL, LC.translate("Select the schematic to load", new Object[0])).d(zuArray);
        this.p(hQ2);
        this.zy().v(hQ2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    static /* synthetic */ a a(wf wf2, a a2) {
        wf2.QS = a2;
        return wf2.QS;
    }

    static /* synthetic */ EJ a(wf wf2) {
        return wf2.QN;
    }

    static /* synthetic */ EJ b(wf wf2) {
        return wf2.QO;
    }

    static /* synthetic */ EJ c(wf wf2) {
        return wf2.QP;
    }

    static /* synthetic */ AO d(wf wf2) {
        return wf2.QR;
    }

    static /* synthetic */ AO e(wf wf2) {
        return wf2.QQ;
    }

    static enum a {
        ON(LC.cW("On")),
        OFF(LC.cW("Off"));

        private final String value;

        private a(String string2) {
            this.value = string2;
        }

        public String getValue() {
            return LC.translate(this.value, new Object[0]);
        }
    }
}

