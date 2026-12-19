/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class ey {
    public String pz;
    public float x;
    public float y;
    public float z;
    public float dK = 1.0f;
    public float dL = 1.0f;
    public float dM = 1.0f;
    public float pA;
    public float pB;
    public float pC;

    public ey(String string) {
        this.pz = string;
    }

    public ey kd() {
        ey ey2 = new ey(this.pz);
        ey2.x = this.x;
        ey2.y = this.y;
        ey2.z = this.z;
        ey2.dK = this.dK;
        ey2.dL = this.dL;
        ey2.dM = this.dM;
        ey2.pA = this.pA;
        ey2.pB = this.pB;
        ey2.pC = this.pC;
        return ey2;
    }

    public /* synthetic */ Object clone() {
        return this.kd();
    }
}

