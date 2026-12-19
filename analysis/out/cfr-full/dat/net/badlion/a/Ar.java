/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  arm
 *  auh
 *  auh$a
 *  cj
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.aFH;
import net.badlion.a.aFJ;
import net.badlion.a.aFK;
import net.badlion.a.aFL;
import net.badlion.a.aQt;
import net.badlion.a.db;

public class ar
extends aFH {
    @Override
    public aFK cZ() {
        auh auh2 = ave.A().s;
        if (auh2 == null || auh2.a != auh.a.b) {
            return null;
        }
        cj cj2 = auh2.a();
        afh afh2 = ave.A().f.p(cj2).c();
        if (afh2.t() == arm.a || !ave.A().f.af().a(cj2)) {
            return null;
        }
        if (!afh2.v()) {
            return null;
        }
        aFL aFL2 = db.getInstance().eY().bsE();
        aFJ aFJ2 = aFL2.bwH();
        if (aFJ2 == null) {
            return null;
        }
        Xe xe2 = Xe.values()[auh2.b.ordinal()];
        if (db.getInstance().eY().bsE().bwI().a(auh2.c.a, auh2.c.b, auh2.c.c, xe2, new aQt(auh2.a()), aFJ2, aFK.bwo(), true)) {
            return new aFK(auh2.c.a, auh2.c.b, auh2.c.c, xe2, auh2.a().n(), auh2.a().o(), auh2.a().p(), aFJ2.bru());
        }
        return null;
    }

    @Override
    public List<Xk> a(Xk xk2, Xk xk3) {
        ArrayList<Xk> arrayList = new ArrayList<Xk>();
        bdb bdb2 = ave.A().f;
        for (cj cj2 : cj.a((cj)((aQt)xk2).bJG(), (cj)((aQt)xk3).bJG())) {
            afh afh2 = bdb2.p(cj2).c();
            if (afh2.b() == -1 || !afh2.d()) continue;
            arrayList.add(new aQt(cj2));
        }
        return arrayList;
    }
}

