/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Hd;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.Yl;
import net.badlion.a.aBV;
import net.badlion.a.db;
import net.badlion.a.qW;
import net.badlion.a.rA;
import net.badlion.a.rB;
import net.badlion.a.rC;
import net.badlion.a.rD;
import net.badlion.a.rz;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ry
extends rD {
    @aBV
    public static final String Mq = LC.b("Profile Presets", new Object[0]);
    private YB Mr;

    public ry() {
        this.bp(Mq);
    }

    @Override
    public Collection<zu<?>> vR() {
        return Arrays.asList(((zt)new zt().bT("profile-preset-modal-center-container")).l(this.vW()), ((Ab)new Ab().bT("profile-preset-modal-bottom-container")).d(new zu[]{((AO)new AO(LC.b("Add Profile", new Object[0])).f(new rz(this))).bT("profile-preset-modal-button")}));
    }

    private Collection<zu<?>> vW() {
        ArrayList arrayList = new ArrayList();
        List<YB> list = db.getInstance().getModProfileManager().aop();
        Collections.sort(list, new rA(this));
        for (YB yB2 : list) {
            arrayList.add((zu<?>)((Hd)new Hd(yB2).j(new rC(this, yB2))).f(new rB(this, yB2)));
        }
        return arrayList;
    }

    private void f(YB yB2) {
        db.getInstance().getModProfileManager().b(yB2, (Yl)null);
        this.close();
        qW qW2 = db.getInstance().fI().r(qW.rb());
        if (qW2 != null) {
            qW2.sF();
        }
    }

    static /* synthetic */ YB a(ry ry2) {
        return ry2.Mr;
    }

    static /* synthetic */ void a(ry ry2, YB yB2) {
        ry2.f(yB2);
    }

    static /* synthetic */ YB b(ry ry2, YB yB2) {
        ry2.Mr = yB2;
        return ry2.Mr;
    }
}

