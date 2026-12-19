/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.He;
import net.badlion.a.LC;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahF;
import net.badlion.a.ahQ;
import net.badlion.a.ahT;
import net.badlion.a.db;
import net.badlion.a.qC;
import net.badlion.a.sA;
import net.badlion.a.tX;
import net.badlion.a.um;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ul
extends tX {
    private final sA OT;
    private ahT OU = ahT.QUADRATIC;
    private MutableBoolean OV = new MutableBoolean(true);
    private MutableBoolean OW = new MutableBoolean(false);
    private MutableBoolean OX = new MutableBoolean(false);

    public ul(sA sA2) {
        super(LC.b("Replay Path Smoothing", new Object[0]), LC.b("Confirm", new Object[0]), LC.b("Cancel", new Object[0]));
        this.OT = sA2;
        this.setup();
    }

    @Override
    public Collection<zu<?>> wI() {
        return Lists.newArrayList((Object[])new zu[]{((zt)new zt().bT("replay-edit-popup-entry")).d(new zu[]{new Ah(LC.b("Smooth Position", new Object[0])).bT("replay-edit-popup-entry-text"), new Ar(this.OV).bT("replay-edit-popup-icon")}), ((zt)new zt().bT("replay-edit-popup-entry")).d(new zu[]{new Ah(LC.b("Smooth Angle", new Object[0])).bT("replay-edit-popup-entry-text"), new Ar(this.OW).bT("replay-edit-popup-icon")}), ((zt)new zt().bT("replay-edit-popup-entry")).d(new zu[]{new Ah(LC.b("Smooth Time", new Object[0])).bT("replay-edit-popup-entry-text"), new Ar(this.OX).bT("replay-edit-popup-icon")})});
    }

    @Override
    public void wK() {
        List<ahD> list;
        super.wK();
        try {
            list = this.wN();
        }
        catch (a a2) {
            db.getInstance().fI().f(new qC(LC.b("Could not smooth path!", new Object[0]), a2.getMessage(), LC.b("Close", new Object[0])));
            return;
        }
        String string = this.OT.wy().FK();
        agC agC2 = db.getInstance().fC().ayj().gc(string);
        ahQ ahQ2 = new ahQ().b(agC2).P(list).a(this.OU).eV(this.OV.getValue()).eW(this.OW.getValue()).eX(this.OX.getValue());
        ahQ2.aBz();
        agC2.a(agC2.aAo());
        agC2.aAo().aAZ();
    }

    private List<ahD> wN() {
        Object object;
        ahF ahF22;
        He he2 = this.OT.wy();
        List<ahF> list = he2.FF();
        if (list == null || list.size() <= 2) {
            throw new a(LC.b("Not enough keyframes selected!", new Object[0]));
        }
        ArrayList<ahD> arrayList = new ArrayList<ahD>();
        for (ahF ahF22 : list) {
            if (ahF22 instanceof ahD && (object = (ahD)ahF22).d(agD.bdV).isPresent()) {
                arrayList.add((ahD)object);
                continue;
            }
            throw new a(LC.b("Only position keyframes can be used!", new Object[0]));
        }
        Collections.sort(arrayList, new um(this));
        ahD ahD2 = (ahD)arrayList.get(0);
        ahF22 = (ahD)arrayList.get(arrayList.size() - 1);
        object = he2.FK();
        agC agC2 = db.getInstance().fC().ayj().gc((String)object);
        if (agC2 == null) {
            throw new a(LC.b("Could not find timeline!", new Object[0]));
        }
        long l2 = ahD2.getTime();
        long l3 = ahF22.getTime();
        ahE ahE2 = agC2.aAo();
        for (ahD ahD3 : ahE2.aAX()) {
            if (ahD3.getTime() <= l2 || ahD3.getTime() >= l3 || arrayList.contains(ahD3)) continue;
            throw new a(LC.b("Found unselected keyframe between selection!", new Object[0]));
        }
        return arrayList;
    }

    private static class a
    extends Exception {
        public a(String string) {
            super(string);
        }
    }
}

