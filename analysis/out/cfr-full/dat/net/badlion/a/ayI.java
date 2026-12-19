/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.List;
import net.badlion.a.ayj;
import net.badlion.a.ayl;
import net.badlion.a.db;

public class ayi
extends ayl {
    public ayi(String string) {
        super(string);
    }

    @Override
    protected Collection<ayl.a> bmK() {
        List list = (List)db.iR.fromJson(this.data, new ayj(this).getType());
        return list;
    }
}

