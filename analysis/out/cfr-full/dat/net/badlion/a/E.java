/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 */
package net.badlion.a;

import net.badlion.a.D;
import net.badlion.a.WD;
import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.gj;
import net.badlion.a.gk;

public class E
extends gj {
    @Override
    public String a(int n2, WD wD2) {
        for (avb avb2 : ave.A().t.ax) {
            if (wD2 != null && bnq.a((String)avb2.g(), (Object[])new Object[0]).equals(wD2.getDescription()) || avb2.i() != n2) continue;
            return bnq.a((String)avb2.g(), (Object[])new Object[0]);
        }
        return null;
    }

    @Override
    public gk a(String string, Xv.a a2) {
        return new D(string, db.jG.j(a2), gj.rQ);
    }

    @Override
    public gk a(String string, Xv.a a2, String string2) {
        return new D(string, db.jG.j(a2), string2);
    }

    @Override
    public void cK() {
        avb.a();
    }
}

