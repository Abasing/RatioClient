/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.db;

public class azh {
    private final UUID uuid;
    private String username = "Loading...";

    public azh(UUID uUID2) {
        this.uuid = uUID2;
        db.getInstance().fH().LU().a(uUID2, false, (uUID, string) -> {
            this.username = string;
        });
    }

    public azh(UUID uUID, String string) {
        this.uuid = uUID;
        this.username = string;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getUsername() {
        return this.username;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        azh azh2 = (azh)object;
        return this.uuid.equals(azh2.uuid);
    }

    public int hashCode() {
        return this.uuid.hashCode();
    }
}

