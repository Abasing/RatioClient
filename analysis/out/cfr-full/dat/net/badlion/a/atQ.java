/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.UUID;
import net.badlion.a.UP;
import net.badlion.a.atR;
import net.badlion.a.db;

class atQ
extends atR {
    atQ(String string, UUID uUID) {
        super(string, uUID);
    }

    @Override
    public UP ls() {
        return db.minecraft.UP();
    }

    @Override
    public Optional<Integer> bgY() {
        return Optional.of(17);
    }
}

