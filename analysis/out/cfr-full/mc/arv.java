/*
 * Decompiled with CFR 0.152.
 */
public class arv
extends ase {
    public arv(long l2, ase ase2) {
        super(l2);
        this.a = ase2;
    }

    @Override
    public int[] a(int n2, int n3, int n4, int n5) {
        int[] nArray;
        int[] nArray2 = this.a.a(n2 - 1, n3 - 1, n4 + 2, n5 + 2);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1) * (n4 + 2)];
                if (this.a(nArray2, nArray, cfr_renamed_1, i2, n4, cfr_renamed_1, ady.s.az, ady.J.az) || this.b(nArray2, nArray, cfr_renamed_1, i2, n4, cfr_renamed_1, ady.ab.az, ady.aa.az) || this.b(nArray2, nArray, cfr_renamed_1, i2, n4, cfr_renamed_1, ady.ac.az, ady.aa.az) || this.b(nArray2, nArray, cfr_renamed_1, i2, n4, cfr_renamed_1, ady.V.az, ady.u.az)) continue;
                if (cfr_renamed_1 == ady.r.az) {
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 - 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + 1 + (i2 + 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 - 1 + (i2 + 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 + 1) * (n4 + 2)];
                    if (cfr_renamed_1 == ady.B.az || cfr_renamed_1 == ady.B.az || cfr_renamed_1 == ady.B.az || cfr_renamed_1 == ady.B.az) {
                        nArray[cfr_renamed_1 + i2 * n4] = ady.X.az;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                    continue;
                }
                if (cfr_renamed_1 == ady.v.az) {
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 - 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + 1 + (i2 + 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 - 1 + (i2 + 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 + 1) * (n4 + 2)];
                    if (cfr_renamed_1 == ady.r.az || cfr_renamed_1 == ady.r.az || cfr_renamed_1 == ady.r.az || cfr_renamed_1 == ady.r.az || cfr_renamed_1 == ady.T.az || cfr_renamed_1 == ady.T.az || cfr_renamed_1 == ady.T.az || cfr_renamed_1 == ady.T.az || cfr_renamed_1 == ady.B.az || cfr_renamed_1 == ady.B.az || cfr_renamed_1 == ady.B.az || cfr_renamed_1 == ady.B.az) {
                        nArray[cfr_renamed_1 + i2 * n4] = ady.q.az;
                        continue;
                    }
                    if (cfr_renamed_1 == ady.K.az || cfr_renamed_1 == ady.K.az || cfr_renamed_1 == ady.K.az || cfr_renamed_1 == ady.K.az) {
                        nArray[cfr_renamed_1 + i2 * n4] = ady.M.az;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                    continue;
                }
                nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
            }
        }
        return nArray;
    }

    private boolean a(int[] nArray, int[] nArray2, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (arv.a(n5, n6)) {
            cfr_renamed_1 = nArray[n2 + 1 + (n3 + 1 - 1) * (n4 + 2)];
            cfr_renamed_1 = nArray[n2 + 1 + 1 + (n3 + 1) * (n4 + 2)];
            cfr_renamed_1 = nArray[n2 + 1 - 1 + (n3 + 1) * (n4 + 2)];
            cfr_renamed_1 = nArray[n2 + 1 + (n3 + 1 + 1) * (n4 + 2)];
            nArray2[n2 + n3 * n4] = !this.b(cfr_renamed_1, n6) || !this.b(cfr_renamed_1, n6) || !this.b(cfr_renamed_1, n6) || !this.b(cfr_renamed_1, n6) ? n7 : n5;
            return true;
        }
        return false;
    }

    private boolean b(int[] nArray, int[] nArray2, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (n5 == n6) {
            cfr_renamed_1 = nArray[n2 + 1 + (n3 + 1 - 1) * (n4 + 2)];
            cfr_renamed_1 = nArray[n2 + 1 + 1 + (n3 + 1) * (n4 + 2)];
            cfr_renamed_1 = nArray[n2 + 1 - 1 + (n3 + 1) * (n4 + 2)];
            cfr_renamed_1 = nArray[n2 + 1 + (n3 + 1 + 1) * (n4 + 2)];
            nArray2[n2 + n3 * n4] = !arv.a(cfr_renamed_1, n6) || !arv.a(cfr_renamed_1, n6) || !arv.a(cfr_renamed_1, n6) || !arv.a(cfr_renamed_1, n6) ? n7 : n5;
            return true;
        }
        return false;
    }

    private boolean b(int n2, int n3) {
        if (arv.a(n2, n3)) {
            return true;
        }
        ady ady2 = ady.e(n2);
        cfr_renamed_1 = ady.e(n3);
        if (ady2 != null && cfr_renamed_1 != null) {
            ady.b b2 = ady2.m();
            return b2 == (cfr_renamed_1 = cfr_renamed_1.m()) || b2 == ady.b.c || cfr_renamed_1 == ady.b.c;
        }
        return false;
    }
}

