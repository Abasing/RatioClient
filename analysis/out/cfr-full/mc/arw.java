/*
 * Decompiled with CFR 0.152.
 */
public class arw
extends ase {
    private ady[] c = new ady[]{ady.r, ady.r, ady.r, ady.Y, ady.Y, ady.q};
    private ady[] d = new ady[]{ady.t, ady.S, ady.s, ady.q, ady.Q, ady.v};
    private ady[] e = new ady[]{ady.t, ady.s, ady.u, ady.q};
    private ady[] f = new ady[]{ady.B, ady.B, ady.B, ady.T};
    private final ant g;

    public arw(long l2, ase ase2, adr adr2, String string) {
        super(l2);
        this.a = ase2;
        if (adr2 == adr.h) {
            this.c = new ady[]{ady.r, ady.t, ady.s, ady.v, ady.q, ady.u};
            this.g = null;
        } else {
            this.g = adr2 == adr.f ? ant.a.a(string).b() : null;
        }
    }

    @Override
    public int[] a(int n2, int n3, int n4, int n5) {
        int[] nArray;
        int[] nArray2 = this.a.a(n2, n3, n4, n5);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                cfr_renamed_1 = nArray2[cfr_renamed_1 + i2 * n4];
                cfr_renamed_1 = (cfr_renamed_1 & 0xF00) >> 8;
                cfr_renamed_1 &= 0xFFFFF0FF;
                if (this.g != null && this.g.F >= 0) {
                    nArray[cfr_renamed_1 + i2 * n4] = this.g.F;
                    continue;
                }
                if (arw.b(cfr_renamed_1)) {
                    nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                    continue;
                }
                if (cfr_renamed_1 == ady.D.az) {
                    nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                    continue;
                }
                if (cfr_renamed_1 == 1) {
                    if (cfr_renamed_1 > 0) {
                        if (this.a(3) == 0) {
                            nArray[cfr_renamed_1 + i2 * n4] = ady.ac.az;
                            continue;
                        }
                        nArray[cfr_renamed_1 + i2 * n4] = ady.ab.az;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = this.c[this.a((int)this.c.length)].az;
                    continue;
                }
                if (cfr_renamed_1 == 2) {
                    if (cfr_renamed_1 > 0) {
                        nArray[cfr_renamed_1 + i2 * n4] = ady.K.az;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = this.d[this.a((int)this.d.length)].az;
                    continue;
                }
                if (cfr_renamed_1 == 3) {
                    if (cfr_renamed_1 > 0) {
                        nArray[cfr_renamed_1 + i2 * n4] = ady.V.az;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = this.e[this.a((int)this.e.length)].az;
                    continue;
                }
                nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1 == 4 ? this.f[this.a((int)this.f.length)].az : ady.D.az;
            }
        }
        return nArray;
    }
}

