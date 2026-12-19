/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Dg;
import net.badlion.a.EI;
import net.badlion.a.ET;
import net.badlion.a.LC;
import net.badlion.a.axJ;
import net.badlion.a.axP;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.ayA;
import net.badlion.a.ayz;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ayy
extends qH {
    private static final ET cnM = new ayz();
    private static final ET cnN = new ayA();
    private axS Fu;
    private boolean Fv;

    public ayy(double d2, double d3, double d4) {
        super(false);
        axR axR2 = new axR();
        axR2.B(d2);
        axR2.C(d3);
        axR2.D(d4);
        axR2.a(new axP());
        axR2.bmo();
        axJ axJ2 = db.getInstance().getActiveModProfile().getWaypoints();
        ArrayList<axS> arrayList = new ArrayList<axS>(axJ2.blH());
        arrayList.add(null);
        this.Fu = arrayList.stream().filter(axS2 -> axS2 != null && axS2.getName().equals(axJ2.lastSelectedGroupName)).findFirst().orElse(null);
        if (this.Fu == null) {
            axJ2.lastSelectedGroupName = null;
            this.Fu = (axS)arrayList.get(0);
        }
        this.Fv = false;
        if (this.Fu == null) {
            this.Fu = new axS();
            this.Fv = true;
            axJ2.lastSelectedGroupName = this.Fu.getName();
        }
        EI eI2 = (EI)((zu)((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            this.Fu.lc((String)string);
            axJ2.lastSelectedGroupName = this.Fu.getName();
        })).ck(this.Fu.getName())).bj(!this.Fv);
        Ah ah2 = (Ah)((Ah)new Ah("<->").bT("lite-popup-menu-label")).bj(!this.Fv);
        EI eI3 = (EI)((zu)((EI)((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            axJ2.expiryDurationMS = axJ2.expireSetting.getTimeMS((String)string);
        })).ck(axJ2.expireSetting.formatTime(axJ2.expiryDurationMS))).c(cnM)).bj(axJ2.expireSetting == axJ.e.NEVER);
        Ah ah3 = (Ah)((Ah)new Ah("<->").bT("lite-popup-menu-label")).bj(axJ2.expireSetting == axJ.e.NEVER);
        zu[] zuArray = new zu[6];
        zuArray[0] = ((Ab)new Ab().bT("lite-popup-menu-header")).d(new zu[]{new Ah(LC.translate("Add Waypoint From Chat", new Object[0])).bT("lite-popup-menu-header-title-small"), new AB("lite-popup-menu").f(this::close)});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Name", new Object[0])).bT("lite-popup-menu-label");
        zuArray2[1] = ((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(axR2::setName)).ck(axR2.getName());
        zuArray[1] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(zuArray2);
        zuArray[2] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(new zu[]{(zu)((Ah)new Ah(LC.b("XYZ  ", new Object[0])).bT("lite-popup-menu-label")).P(8.0f), ((EI)((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                axR2.B(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck(String.valueOf(axR2.getX()))).c(cnN), ((EI)((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                axR2.C(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck(String.valueOf(axR2.getY()))).c(cnN), ((EI)((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                axR2.D(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck(String.valueOf(axR2.lg()))).c(cnN)});
        zuArray[3] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(new zu[]{new Ah(LC.b("Group", new Object[0])).bT("lite-popup-menu-label"), (zu)((Dg)new Dg<axS>(this.Fu, arrayList.toArray(new axS[0]), axS2 -> {
            if (axS2 == null) {
                this.Fv = true;
                this.Fu = new axS();
                eI2.ck(this.Fu.getName());
            } else {
                this.Fv = false;
                this.Fu = axS2;
            }
            axJ2.lastSelectedGroupName = this.Fu.getName();
            eI2.bj(!this.Fv);
            ah2.bj(!this.Fv);
        }, axS2 -> axS2 == null ? LC.b("+ New Group", new Object[0]) : axS2.getName()).bT("popup-menu-input-field")).K(0.4f), ah2, eI2});
        zuArray[4] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(new zu[]{new Ah(LC.b("Expire", new Object[0])).bT("lite-popup-menu-label"), (zu)((Dg)new Dg<axJ.e>(axJ2.expireSetting, axJ.e.values(), e2 -> {
            axJ2.expireSetting = e2;
            eI3.ck("");
            axJ2.expiryDurationMS = -1L;
            if (e2 == axJ.e.NEVER) {
                ah3.bj(true);
                eI3.bj(true);
            } else {
                ah3.bj(false);
                eI3.bj(false);
            }
        }, axJ.e::getDisplay).bT("popup-menu-input-field")).K(0.4f), ah3, eI3});
        zuArray[5] = ((Ab)new Ab().bT("lite-popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Add Waypoint", new Object[0])).c("lite-popup-menu-btn", "lite-popup-confirm")).f(() -> {
            this.Fu.a(axR2);
            if (axJ2.expireSetting != axJ.e.NEVER) {
                axR2.aq(System.currentTimeMillis() + axJ2.expiryDurationMS);
            }
            if (this.Fv) {
                axJ2.blH().add(this.Fu);
            }
            this.close();
        })});
        Object t2 = ((Ab)new Ab().bT("lite-popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

