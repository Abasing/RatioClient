/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.AK;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.HO;
import net.badlion.a.HQ;
import net.badlion.a.LC;
import net.badlion.a.aBV;
import net.badlion.a.awE;
import net.badlion.a.awJ;
import net.badlion.a.awO;
import net.badlion.a.db;
import net.badlion.a.vZ;
import net.badlion.a.wa;
import net.badlion.a.wb;
import net.badlion.a.wd;
import net.badlion.a.we;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class vY
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(vY.class);
    @aBV
    public static final String QF = LC.b("Materials", new Object[0]);
    private final zt QG;
    private awJ QH = awJ.NAME_ASC;
    private final List<awO> QI;
    private String fileName = "Schematica-materials";

    public vY() {
        this.aM(true);
        this.QI = awE.ckT.getMaterials(db.minecraft.UP(), awE.ckW, db.minecraft.kA());
        zu[] zuArray = new zu[3];
        zuArray[0] = ((zt)new zt().bT("schematica-menu-material-header")).d(new zu[]{new Ah(LC.translate("Material", new Object[0])).bT("schematica-menu-material-label"), new AK("{0}", this.QH, awJ.values(), new vZ(this), new wa(this)).bT("schematica-menu-material-button")});
        this.QG = (zt)((zt)new zt().bT("schematica-menu-material-container")).l(this.xu());
        zuArray[1] = this.QG;
        zuArray[2] = ((Ab)new Ab().bT("schematica-menu-material-footer-container")).d(new zu[]{((AO)new AO(LC.b("Name", new Object[0])).f(new wb(this))).bT("schematica-menu-material-footer-button"), ((AO)new AO(LC.b("Save To File", new Object[0])).f(new wd(this))).bT("schematica-menu-material-footer-button"), ((AO)new AO(LC.b("Done", new Object[0])).f(new we(this))).bT("schematica-menu-material-footer-button")});
        HQ hQ2 = (HQ)new HQ(QF, LC.b("List of materials needed for schematic", new Object[0])).d(zuArray);
        this.p(hQ2);
        this.zy().v(hQ2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public void xt() {
        this.QG.rE();
        this.QG.getChildren().clear();
        this.QG.l(this.xu());
        this.QG.k(this);
        this.QG.Bl();
    }

    public List<zu<?>> xu() {
        ArrayList arrayList = new ArrayList();
        this.QH.sort(this.QI);
        for (awO awO2 : this.QI) {
            arrayList.add(new HO(awO2));
        }
        return arrayList;
    }

    static /* synthetic */ awJ a(vY vY2, awJ awJ2) {
        vY2.QH = awJ2;
        return vY2.QH;
    }

    static /* synthetic */ String a(vY vY2) {
        return vY2.fileName;
    }

    static /* synthetic */ String a(vY vY2, String string) {
        vY2.fileName = string;
        return vY2.fileName;
    }

    static /* synthetic */ List b(vY vY2) {
        return vY2.QI;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }
}

