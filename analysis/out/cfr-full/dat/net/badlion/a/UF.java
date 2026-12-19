/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.PP;
import net.badlion.a.Qa;
import net.badlion.a.TS;
import net.badlion.a.TW;
import net.badlion.a.TY;
import net.badlion.a.db;

public class Uf
implements TS {
    @Override
    public void a(TW tW2) {
        PP pP2 = db.jd.abS();
        tW2.aN(0, 3).b(pP2.a("", null, null, null).Tp(), pP2.a("", null, null, null).Tp(), pP2.a("", null, null, null).Tp());
        TY tY2 = tW2.cF(3);
        tY2.d(pP2.a("", null, null, null).Tp());
        TY tY3 = tW2.cE(3);
        tY3.Uy();
        tW2.a(pP2.a("Done", new Qa(0, 0), null, null).Tp());
        tW2.Uv().Uy();
    }
}

