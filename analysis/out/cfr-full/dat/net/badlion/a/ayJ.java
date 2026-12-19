/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.tuple.Pair
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Aw;
import net.badlion.a.Az;
import net.badlion.a.Dg;
import net.badlion.a.FH;
import net.badlion.a.IB;
import net.badlion.a.LC;
import net.badlion.a.YQ;
import net.badlion.a.Yq;
import net.badlion.a.Zr;
import net.badlion.a.aln;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.ayG;
import net.badlion.a.ayL;
import net.badlion.a.ayN;
import net.badlion.a.ayx;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.nd;
import net.badlion.a.yM;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class ayJ
extends aln<ayJ> {
    private final axS Fu;
    private final UUID cog;
    private final List<Pair<String, zu<?>>> cnU;

    public ayJ(axS axS2, float f2, FH fH2, MutableBoolean mutableBoolean, Runnable runnable, List<Pair<String, zu<?>>> list, UUID uUID) {
        super(f2, fH2, mutableBoolean, runnable, new ArrayList(list));
        this.Fu = axS2;
        this.cnU = list;
        this.cog = uUID;
    }

    public static ayJ a(float f2, Runnable runnable, axS axS2, List<axS> list, Yq yq2, Runnable runnable2) {
        float f3 = f2;
        float f4 = db.getInstance().fu().hl() == nd.CENTER ? (f3 -= 16.0f) - 16.0f : (f3 -= 12.0f) - 22.0f;
        ArrayList arrayList = new ArrayList();
        FH fH2 = new FH(f4, axS2.getName() + " [" + axS2.bmu().size() + "]", new Aw(axS2.getEnabled(), mutableBoolean -> axS2.bmr()));
        int n2 = 0;
        if (list != null) {
            ++n2;
            fH2.a(0, (zu<?>)((Az)new Az("waypoint-group-list-btn", gP.vk).f(() -> {
                list.remove(axS2);
                runnable.run();
            })).cd(LC.b("Click again to delete", new Object[0])).bT("waypoint-group-list-button-elm"));
        }
        fH2.EH().aa(f4 - (float)(db.getInstance().fu().hl() == nd.CENTER ? 390 : 250) + (float)(n2 == 0 ? 25 : 0));
        fH2.a(n2, (zu<?>)((AC)new AC("waypoint-group-list-btn", gP.vv).f(() -> db.getInstance().fI().a((yM)new ayG(null, axS2, runnable), true))).bT("waypoint-group-list-button-elm"));
        IB iB2 = null;
        Dg dg2 = null;
        if (db.getInstance().fu().hl() == nd.CENTER) {
            iB2 = (IB)new IB(axS2.bmw(), ayx.values(), ayx2 -> {
                axS2.a((ayx)((Object)ayx2));
                axS2.bmr();
                axS2.cnn = -1;
            }, ayx::prettyName).bT("waypoint-group-list-rendermode");
            fH2.a(3 + n2, iB2);
        } else {
            dg2 = (Dg)new Dg<ayx>(axS2.bmw(), ayx.values(), ayx2 -> {
                axS2.a((ayx)((Object)ayx2));
                axS2.bmr();
                axS2.cnn = -1;
            }, ayx::prettyName).c("waypoint-group-list-rendermode", "mod-option-lite-dropdown", "waypoint-group-list-rendermode-sidebar");
            fH2.a(3 + n2, dg2);
        }
        if (!(axS2 instanceof ayN)) {
            arrayList.add(new Zr(LC.b("Name", new Object[0]), axS2.getName(), string -> {
                axS2.lc((String)string);
                fH2.cp(string + " [" + axS2.bmu().size() + "]");
                fH2.Bl();
            }).a(yq2, f2));
        }
        arrayList.add(ayJ.a(() -> {
            axS2.sort();
            runnable.run();
        }, f2));
        if (axS2.bmt().isTrue()) {
            arrayList.add(new YQ.d("", new ayL(f3, axS2, runnable, yq2, runnable2)).a(yq2, f3));
        }
        arrayList.add(new YQ.a(LC.b("Add Waypoint", new Object[0]), () -> {
            axR axR2 = new axR();
            axR2.B(db.minecraft.UP().lO() - 0.5);
            axR2.C(db.minecraft.UP().lP());
            axR2.D(db.minecraft.UP().lQ() - 0.5);
            axS2.a(axR2);
            if (!axR2.h(axS2)) {
                axR2.bmo();
            }
            runnable.run();
        }).a(yq2, f3 + (float)(db.getInstance().fu().hl() == nd.CENTER ? 16 : 8) + 24.0f - 8.0f));
        IB iB3 = iB2;
        Dg dg3 = dg2;
        return new ayJ(axS2, f3, fH2, axS2.bmt(), runnable, arrayList, axS2 instanceof ayN ? ((ayN)axS2).e((Boolean bl2) -> {
            if (bl2.booleanValue()) {
                runnable.run();
                return;
            }
            ((Aw)fH2.EF()).L(axS2.getEnabled());
            if (iB3 != null) {
                iB3.j(axS2.bmw().ordinal(), false);
            }
            if (dg3 != null) {
                dg3.i(axS2.bmw());
            }
        }) : null);
    }

    public axS bmW() {
        return this.Fu;
    }

    public void bmX() {
        if (!this.isOpen()) {
            return;
        }
        ayL ayL2 = null;
        for (Pair<String, zu<?>> pair : this.cnU) {
            if (ayL2 != null) {
                this.x((zu)pair.getRight());
                ((zu)pair.getRight()).rE();
                ayL2.r(ayL2.getHeight() + ((zu)pair.getRight()).getHeight() + 8.0f, Float.MAX_VALUE);
                ayL2 = null;
            }
            if (!(pair.getRight() instanceof ayL)) continue;
            ayL2 = (ayL)pair.getRight();
        }
        this.Bl();
    }

    private static Pair<String, zu<?>> a(Runnable runnable, float f2) {
        AO aO2 = (AO)new AO(LC.b("Sort", new Object[0])).f(runnable::run);
        FH fH2 = new FH(f2, LC.b("Waypoints:", new Object[0]), null, null, null, null, "", aO2, true);
        aO2.bT("waypoint-group-list-sort-button");
        return Pair.of((Object)LC.b("Waypoints:", new Object[0]), (Object)fH2);
    }

    @Override
    public void nQ() {
        super.nQ();
        if (this.cog != null) {
            ((ayN)this.Fu).F(this.cog);
            ((ayN)this.Fu).bmZ();
        }
    }
}

