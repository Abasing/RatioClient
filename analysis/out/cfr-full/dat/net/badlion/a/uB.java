/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.AM;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.Dg;
import net.badlion.a.HB;
import net.badlion.a.HE;
import net.badlion.a.Hu;
import net.badlion.a.II;
import net.badlion.a.LC;
import net.badlion.a.WK;
import net.badlion.a.gP;
import net.badlion.a.uC;
import net.badlion.a.uD;
import net.badlion.a.uE;
import net.badlion.a.uF;
import net.badlion.a.uG;
import net.badlion.a.uH;
import net.badlion.a.uI;
import net.badlion.a.uJ;
import net.badlion.a.uT;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableInt;

public class uB
extends uT {
    @Override
    protected void k(zu<?> zu2) {
        zt zt2 = (zt)((zt)new zt().bT("lite-resource-pack-menu-anchor")).d(new zu[]{zu2.bT("lite-resource-pack-menu-container")});
        super.k(zt2);
    }

    @Override
    protected zu<?> wQ() {
        return ((Ab)((Ab)new Ab().bT("resource-pack-menu-footer-container")).bT("lite-resource-pack-menu-footer-container")).d(new zu[]{new AO("lite-resource-pack-menu-footer", uT.PD).f(new uC(this)), new AO("lite-resource-pack-menu-footer", uT.PE).f(new uD(this)), new AO("lite-resource-pack-menu-footer", LC.b("Apply", new Object[0])).f(new uE(this)), new AO("lite-resource-pack-menu-footer", LC.b("Done", new Object[0])).f(new uF(this))});
    }

    @Override
    protected HE a(File file, String string) {
        return new Hu(this, file, this.PF, string);
    }

    @Override
    protected zu<?> wR() {
        return ((AM)((Ay)((AM)new AM().bT("lite-resource-pack-menu-background-toggle")).j(new uH(this))).f(new uG(this))).d(new zu[]{new Ae(gP.vS).bT("lite-resource-pack-menu-background-toggle-icon"), new II(LC.b("Toggle Panorama Background", new Object[0]), new String[0])});
    }

    @Override
    protected HB a(WK wK2, int n2, MutableInt mutableInt) {
        return new HB("lite-resource-pack-menu-column-resource-pack-title", this, wK2, n2, mutableInt);
    }

    @Override
    protected zu<?> wS() {
        return new Dg<uT.a>(this.PL, uT.a.values(), new uI(this), new uJ(this)).bT("resource-pack-menu-column-header-sort-dropdown");
    }
}

