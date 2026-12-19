/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Jc;
import net.badlion.a.db;
import net.badlion.clientcommon.hooks.m;

public class C
extends avs {
    private final String identifier;
    private Jc dd;

    public C(String string, Jc jc2, int n2, int n3, int n4, int n5, int n6, String string2) {
        super(n2, n3, n4, n5, n6, string2);
        this.identifier = string;
        this.dd = jc2;
    }

    @Override
    public void a(ave ave2, int n2, int n3) {
        super.a(ave2, n2, n3);
        if (this.m && this.dd != null && db.getInstance().fu().R(this.identifier)) {
            net.badlion.clientcommon.hooks.m.a(this.dd, this.h, this.i, this.f, this.g);
        }
    }

    @Override
    public boolean c(ave ave2, int n2, int n3) {
        boolean bl2 = super.c(ave2, n2, n3);
        if (bl2 && this.dd != null && this.dd.Ii()) {
            db.getInstance().fu().S(this.identifier);
            this.dd = null;
        }
        return bl2;
    }
}

