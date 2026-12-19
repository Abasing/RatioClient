/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WT;

public class awj {
    private int x;
    private int z;

    public awj() {
    }

    public awj(int n2, int n3) {
        this.bG(n2, n3);
    }

    public awj bG(int n2, int n3) {
        this.x = n2;
        this.z = n3;
        return this;
    }

    public boolean J(int n2, int n3, int n4, int n5) {
        int n6 = this.x;
        int n7 = this.z;
        int n8 = this.x + 16;
        int n9 = this.z + 16;
        return n6 <= n4 && n7 <= n5 && n2 <= n8 && n3 <= n9;
    }

    public int getX() {
        return this.x;
    }

    public int getZ() {
        return this.z;
    }

    public int auM() {
        return this.x * 16;
    }

    public int auN() {
        return this.z * 16;
    }

    public int bjU() {
        return this.auM() << 4;
    }

    public int bjV() {
        return this.auN() << 4;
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
        if (!(object instanceof awj)) {
            return false;
        }
        awj awj2 = (awj)object;
        return this.x == awj2.x && this.z == awj2.z;
    }

    public static awj b(WT wT2) {
        return awj.bH(wT2.aNq, wT2.aNr);
    }

    public static awj bH(int n2, int n3) {
        return new awj(n2 / 16, n3 / 16);
    }
}

