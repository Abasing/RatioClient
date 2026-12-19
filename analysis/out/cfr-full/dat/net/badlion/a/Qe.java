/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.PP;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gN;

public class Qe
extends PY {
    private final gN aHt;

    public Qe(gN gN2, Qa qa2, PP.a a2) {
        super(qa2, a2.width, a2.height);
        this.aHt = gN2;
    }

    public void render(int n2, int n3) {
        int n4 = this.getWidth();
        int n5 = this.getHeight();
        int n6 = this.Tu().aL(n4, n2);
        int n7 = this.Tu().aM(n5, n3);
        db.iW.adZ();
        gI.a(n6, n7, n4, n5, 0.0f, 0.0f, 0.0f, 0.0f, aCN.afV, true, false, null, this.aHt.nz(), 0.0f, 0.0f, 1.0f, 1.0f);
    }
}

