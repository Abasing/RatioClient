/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import net.badlion.a.UP;
import net.badlion.a.db;
import org.joml.Vector3dc;

public class adV {
    private final int x;
    private final int z;

    public adV(int n2, int n3) {
        this.x = n2;
        this.z = n3;
    }

    public static adV bg(int n2, int n3) {
        return new adV(n2 / 4, n3 / 4);
    }

    public static adV bh(int n2, int n3) {
        return new adV(Math.floorDiv(n2, 64), Math.floorDiv(n3, 64));
    }

    public static adV b(DataInputStream dataInputStream) {
        return new adV(dataInputStream.readInt(), dataInputStream.readInt());
    }

    public void write(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.x);
        dataOutputStream.writeInt(this.z);
    }

    public int auM() {
        return this.x * 4;
    }

    public int auN() {
        return this.z * 4;
    }

    public int auO() {
        return this.x * 16 * 4;
    }

    public int auP() {
        return this.z * 16 * 4;
    }

    public int auQ() {
        return (this.x + 1) * 16 * 4 - 1;
    }

    public int auR() {
        return (this.z + 1) * 16 * 4 - 1;
    }

    public long asLong() {
        return (long)this.x & 0xFFFFFFFFL | ((long)this.z & 0xFFFFFFFFL) << 32;
    }

    public int hashCode() {
        int n2 = 1664525 * this.x + 1013904223;
        int n3 = 1664525 * (this.z ^ 0xDEADBEEF) + 1013904223;
        return n2 ^ n3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof adV)) {
            return false;
        }
        adV adV2 = (adV)object;
        return this.x == adV2.x && this.z == adV2.z;
    }

    public double auS() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return Double.MAX_VALUE;
        }
        double d2 = uP2.lO() - (double)this.auO() - 32.0;
        double d3 = Math.max(0.0, Math.abs(uP2.lP() - 150.0) - 170.0);
        double d4 = uP2.lQ() - (double)this.auP() - 32.0;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public double c(Vector3dc vector3dc) {
        double d2 = vector3dc.x() - (double)this.auO() - 32.0;
        double d3 = vector3dc.z() - (double)this.auP() - 32.0;
        return d2 * d2 + d3 * d3;
    }

    public adV es(int n2) {
        return new adV(this.x / n2, this.z / n2);
    }

    public int auT() {
        return this.x;
    }

    public int auU() {
        return this.z;
    }

    public double a(adV adV2) {
        return Math.pow(adV2.auO() - this.auO(), 2.0) + Math.pow(adV2.auP() - this.auP(), 2.0);
    }
}

