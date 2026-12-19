/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Es;
import net.badlion.a.db;
import net.badlion.a.lZ;
import net.badlion.a.nh;

public class nn
extends lZ {
    public nn() {
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
    }

    @Override
    protected Es<?> rf() {
        return new nh(true);
    }

    @Override
    protected boolean ri() {
        return false;
    }
}

