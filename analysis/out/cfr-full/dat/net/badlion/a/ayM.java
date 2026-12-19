/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.axR;
import net.badlion.a.ayN;

public class ayM
extends axR {
    private final transient UUID uuid;
    private final transient Map<UUID, Runnable> col = new HashMap<UUID, Runnable>();
    private final transient ayN com;

    public ayM(axR axR2, ayN ayN2) {
        this(UUID.randomUUID(), axR2, ayN2);
    }

    public ayM(UUID uUID, axR axR2, ayN ayN2) {
        super(axR2);
        this.uuid = uUID;
        this.com = ayN2;
    }

    public UUID aLx() {
        return this.uuid;
    }

    public void bmY() {
        for (Runnable runnable : this.col.values().toArray(new Runnable[0])) {
            runnable.run();
        }
    }

    public UUID M(Runnable runnable) {
        UUID uUID = UUID.randomUUID();
        this.col.put(uUID, runnable);
        return uUID;
    }

    public void F(UUID uUID) {
        this.col.remove(uUID);
    }

    public void bmZ() {
        this.col.clear();
    }

    @Override
    public void bmr() {
        this.com.a(this);
    }
}

