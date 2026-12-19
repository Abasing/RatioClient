/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Es;
import net.badlion.a.db;
import net.badlion.a.ma;
import net.badlion.a.oK;
import net.badlion.a.oR;

public class oT
extends ma {
    @Override
    protected Es<?> rf() {
        return new oR(false);
    }

    @Override
    protected boolean ri() {
        return false;
    }

    @Override
    protected void open() {
        if (db.getInstance().fu().hz().isTrue()) {
            db.getInstance().fI().a(oK.class, false);
        }
        super.open();
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().fI().o(oK.class);
    }
}

