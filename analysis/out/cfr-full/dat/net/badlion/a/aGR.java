/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;

public class agR {
    private final UUID uuid;
    private final String bek;
    private String name;

    public agR(UUID uUID, String string) {
        this.uuid = uUID;
        this.bek = string;
    }

    public agR(UUID uUID, String string, String string2) {
        this.uuid = uUID;
        this.bek = string;
        this.name = string2;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getFileExtension() {
        return this.bek;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        agR agR2 = (agR)object;
        return this.uuid.equals(agR2.uuid);
    }

    public int hashCode() {
        return this.uuid.hashCode();
    }

    public String toString() {
        return "ReplayAssetEntry{uuid=" + this.uuid + ", fileExtension='" + this.bek + '\'' + ", name='" + this.name + '\'' + '}';
    }
}

