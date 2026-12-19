/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.Iterator;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EI;
import net.badlion.a.EJ;
import net.badlion.a.HQ;
import net.badlion.a.LC;
import net.badlion.a.aBV;
import net.badlion.a.awE;
import net.badlion.a.awW;
import net.badlion.a.db;
import net.badlion.a.vD;
import net.badlion.a.vE;
import net.badlion.a.vF;
import net.badlion.a.vG;
import net.badlion.a.vH;
import net.badlion.a.vI;
import net.badlion.a.vJ;
import net.badlion.a.vK;
import net.badlion.a.vL;
import net.badlion.a.vM;
import net.badlion.a.vN;
import net.badlion.a.vO;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;

public class vC
extends yM {
    public static final File Qf = new File(db.minecraft.UE() + "/schematics");
    @aBV
    public static final String Qg = LC.b("Export Schematic", new Object[0]);
    @aBV
    public static final String Qh = LC.b("Save Selection As Schematic", new Object[0]);
    private final EJ Qi;
    private final EJ Qj;
    private final EJ Qk;
    private final EJ Ql;
    private final EJ Qm;
    private final EJ Qn;
    private final AO<?> Qo;
    private final AO<?> Qp;
    private String filename;
    private final EI<?> Qq;
    private String format;
    private Iterator<String> Qr;

    public vC() {
        this.aM(true);
        this.Qr = null;
        this.format = this.xp();
        this.filename = "";
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[3];
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = ((AO)((AO)new AO(LC.b("Red Point", new Object[0])).bT("schematica-menu-export-button")).bT("schematica-menu-export-red-point-button")).f(new vD(this));
        zu[] zuArray4 = new zu[3];
        this.Qi = (EJ)new EJ("X", new vH(this)).cl(String.valueOf(awE.ckX.getX())).Bc();
        zuArray4[0] = this.Qi;
        this.Qj = (EJ)new EJ("Y", new vI(this)).cl(String.valueOf(awE.ckX.getY())).Bc();
        zuArray4[1] = this.Qj;
        this.Qk = (EJ)new EJ("Z", new vJ(this)).cl(String.valueOf(awE.ckX.getZ())).Bc();
        zuArray4[2] = this.Qk;
        zuArray3[1] = ((zt)new zt().bT("schematica-menu-export-point-numbers-container")).d(zuArray4);
        zuArray2[0] = ((zt)new zt().bT("schematica-menu-export-point-container")).d(zuArray3);
        zu[] zuArray5 = new zu[2];
        zuArray5[0] = ((AO)((AO)new AO(LC.b("Blue Point", new Object[0])).bT("schematica-menu-export-button")).bT("schematica-menu-export-blue-point-button")).f(new vK(this));
        zu[] zuArray6 = new zu[3];
        this.Ql = (EJ)new EJ("X", new vL(this)).cl(String.valueOf(awE.ckY.getX())).Bc();
        zuArray6[0] = this.Ql;
        this.Qm = (EJ)new EJ("Y", new vM(this)).cl(String.valueOf(awE.ckY.getY())).Bc();
        zuArray6[1] = this.Qm;
        this.Qn = (EJ)new EJ("Z", new vN(this)).cl(String.valueOf(awE.ckY.getZ())).Bc();
        zuArray6[2] = this.Qn;
        zuArray5[1] = ((Ab)new Ab().bT("schematica-menu-export-point-numbers-container")).d(zuArray6);
        zuArray2[1] = ((zt)new zt().bT("schematica-menu-export-point-container")).d(zuArray5);
        zu[] zuArray7 = new zu[5];
        zuArray7[0] = new Ah(Qh).bT("schematica-menu-export-save-title");
        this.Qp = (AO)((AO)new AO(LC.b("Format: Alpha (standard)", new Object[0])).bT("schematica-menu-export-save-button")).f(new vO(this));
        zuArray7[1] = this.Qp;
        this.Qq = (EI)new EI(LC.b("File Name", new Object[0]), (cx<String>)new vE(this)).bT("schematica-menu-export-save-input-field");
        zuArray7[2] = this.Qq;
        this.Qo = (AO)((AO)new AO(awE.ckU ? LC.b("Hide Selection", new Object[0]) : LC.b("Show Selection", new Object[0])).bT("schematica-menu-export-save-button")).f(new vF(this));
        zuArray7[3] = this.Qo;
        zuArray7[4] = ((AO)((AO)new AO(LC.b("Save", new Object[0])).bT("schematica-menu-export-save-button")).bT("schematica-menu-export-save-button-save")).f(new vG(this));
        zuArray2[2] = ((Ab)new Ab().bT("schematica-menu-export-save-container")).d(zuArray7);
        zuArray[0] = ((zt)new zt().bT("schematica-menu-export-container")).d(zuArray2);
        HQ hQ2 = (HQ)new HQ(Qg, LC.translate("Export a part of the world to schematic", new Object[0])).d(zuArray);
        this.p(hQ2);
        this.zy().v(hQ2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private String xp() {
        if (this.Qr == null) {
            assert (awW.clq.size() > 0) : LC.b("No formats are defined!", new Object[0]);
            assert (awW.clq.containsKey(awW.clr)) : LC.b("The default format does not exist!", new Object[0]);
            this.Qr = awW.clq.keySet().iterator();
            while (!this.Qr.next().equals(awW.clr)) {
            }
            return awW.clr;
        }
        if (!this.Qr.hasNext()) {
            this.Qr = awW.clq.keySet().iterator();
        }
        return this.Qr.next();
    }

    static /* synthetic */ EJ a(vC vC2) {
        return vC2.Qi;
    }

    static /* synthetic */ EJ b(vC vC2) {
        return vC2.Qj;
    }

    static /* synthetic */ EJ c(vC vC2) {
        return vC2.Qk;
    }

    static /* synthetic */ EJ d(vC vC2) {
        return vC2.Ql;
    }

    static /* synthetic */ EJ e(vC vC2) {
        return vC2.Qm;
    }

    static /* synthetic */ EJ f(vC vC2) {
        return vC2.Qn;
    }

    static /* synthetic */ String a(vC vC2, String string) {
        vC2.format = string;
        return vC2.format;
    }

    static /* synthetic */ String g(vC vC2) {
        return vC2.xp();
    }

    static /* synthetic */ String h(vC vC2) {
        return vC2.format;
    }

    static /* synthetic */ AO i(vC vC2) {
        return vC2.Qp;
    }

    static /* synthetic */ String b(vC vC2, String string) {
        vC2.filename = string;
        return vC2.filename;
    }

    static /* synthetic */ AO j(vC vC2) {
        return vC2.Qo;
    }

    static /* synthetic */ String k(vC vC2) {
        return vC2.filename;
    }

    static /* synthetic */ EI l(vC vC2) {
        return vC2.Qq;
    }
}

