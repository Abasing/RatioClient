/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.aBN;

@aBN
public class alX {
    private final UUID uuid;
    private final double x;
    private final double y;
    private final double z;
    private final double yaw;

    public alX(UUID uUID, double d2, double d3, double d4, double d5) {
        this.uuid = uUID;
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.yaw = d5;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double lg() {
        return this.z;
    }

    public double aLX() {
        return this.yaw;
    }
}

