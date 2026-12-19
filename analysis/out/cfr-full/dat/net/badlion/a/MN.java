/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Dg;
import net.badlion.a.EI;
import net.badlion.a.LC;
import net.badlion.a.axJ;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class mn
extends qH {
    private axS Fu;
    private boolean Fv;

    public mn(axR axR2) {
        super(false);
        axJ axJ2 = db.getInstance().getActiveModProfile().getWaypoints();
        ArrayList<axS> arrayList = new ArrayList<axS>(axJ2.blH());
        arrayList.add(null);
        this.Fu = (axS)arrayList.get(0);
        this.Fv = false;
        if (this.Fu == null) {
            this.Fu = new axS();
            this.Fv = true;
        }
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ah(LC.b("Name", new Object[0])).bT("lite-popup-menu-label");
        Object t2 = ((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> this.Fu.lc((String)string))).ck(this.Fu.getName());
        zuArray[1] = t2;
        zt zt2 = (zt)((zt)new zt().bT("lite-popup-menu-anchor-row")).d(zuArray);
        if (!this.Fv) {
            zt2.bj(true);
        }
        zu[] zuArray2 = new zu[6];
        zuArray2[0] = ((Ab)new Ab().bT("lite-popup-menu-header")).d(new zu[]{new Ah(LC.translate("Add Waypoint", new Object[0])).bT("lite-popup-menu-header-title-small"), new AB("lite-popup-menu").f(this::close)});
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Name", new Object[0])).bT("lite-popup-menu-label");
        zuArray3[1] = ((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(axR2::setName)).ck(axR2.getName());
        zuArray2[1] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(zuArray3);
        zuArray2[2] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(new zu[]{new Ah(LC.b("X:", new Object[0])).bT("lite-popup-menu-label"), ((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                axR2.B(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck("" + axR2.getX()), new Ah(LC.b("Y:", new Object[0])).bT("lite-popup-menu-label"), ((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                axR2.C(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck("" + axR2.getY()), new Ah(LC.b("Z:", new Object[0])).bT("lite-popup-menu-label"), ((EI)((EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner")).z(string -> {
            try {
                axR2.D(Double.parseDouble(string));
            }
            catch (Exception exception) {
                // empty catch block
            }
        })).ck("" + axR2.lg())});
        zuArray2[3] = ((zt)new zt().bT("lite-popup-menu-anchor-row")).d(new zu[]{new Ah(LC.b("Group", new Object[0])).bT("lite-popup-menu-label"), new Dg<axS>((axS)arrayList.get(0), (T[])arrayList.toArray(new axS[0]), axS2 -> {
            if (axS2 == null) {
                this.Fv = true;
                this.Fu = new axS();
                t2.ck(this.Fu.getName());
            } else {
                this.Fv = false;
                this.Fu = axS2;
            }
            zt2.bj(!this.Fv);
        }, (Function<axS, String>)((Function)axS2 -> axS2 == null ? LC.b("New Group", new Object[0]) : axS2.getName())).bT("popup-menu-dropdown")});
        zuArray2[4] = zt2;
        zuArray2[5] = ((Ab)new Ab().bT("lite-popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).bT("lite-popup-menu-btn")).f(this::close), ((AO)new AO(LC.b("Confirm", new Object[0])).c("lite-popup-menu-btn", "lite-popup-confirm")).f(() -> {
            this.Fu.a(axR2);
            if (this.Fv) {
                axJ2.blH().add(this.Fu);
            }
            this.close();
        })});
        Object t3 = ((Ab)new Ab().bT("lite-popup-menu")).d(zuArray2);
        this.p((zu<?>)t3);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

