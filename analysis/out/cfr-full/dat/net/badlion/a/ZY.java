/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ah;
import net.badlion.a.IR;
import net.badlion.a.Lk;
import net.badlion.a.aCN;
import net.badlion.a.db;

public class zy
extends Ah<zy> {
    private aCN Wt = Lk.ard;

    public zy(String string) {
        super(string);
        this.bA(true);
    }

    @Override
    public void a(IR iR2) {
        db.jv.LK();
        db.jv.LL();
        super.a(iR2);
        db.jv.LM();
        db.jv.LN();
        db.jv.a(2.0f, 1.3f, this.Wt);
    }

    public zy g(aCN aCN2) {
        this.Wt = aCN2;
        return this;
    }
}

