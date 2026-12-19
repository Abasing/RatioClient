/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class asg
extends ase {
    private static final Logger c = LogManager.getLogger();
    private ase d;

    public asg(long l2, ase ase2, ase ase3) {
        super(l2);
        this.a = ase2;
        this.d = ase3;
    }

    @Override
    public int[] a(int n2, int n3, int n4, int n5) {
        int[] nArray;
        int[] nArray2 = this.a.a(n2 - 1, n3 - 1, n4 + 2, n5 + 2);
        cfr_renamed_1 = this.d.a(n2 - 1, n3 - 1, n4 + 2, n5 + 2);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1) * (n4 + 2)];
                cfr_renamed_1 = cfr_renamed_1[cfr_renamed_1 + 1 + (i2 + 1) * (n4 + 2)];
                boolean bl2 = cfr_renamed_1 = (cfr_renamed_1 - 2) % 29 == 0;
                if (cfr_renamed_1 > 255) {
                    c.debug("old! " + cfr_renamed_1);
                }
                if (cfr_renamed_1 != 0 && cfr_renamed_1 >= 2 && (cfr_renamed_1 - 2) % 29 == 1 && cfr_renamed_1 < 128) {
                    if (ady.e(cfr_renamed_1 + 128) != null) {
                        nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1 + 128;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                    continue;
                }
                if (this.a(3) == 0 || cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_1;
                    if (cfr_renamed_1 == ady.r.az) {
                        cfr_renamed_1 = ady.G.az;
                    } else if (cfr_renamed_1 == ady.t.az) {
                        cfr_renamed_1 = ady.H.az;
                    } else if (cfr_renamed_1 == ady.Q.az) {
                        cfr_renamed_1 = ady.R.az;
                    } else if (cfr_renamed_1 == ady.S.az) {
                        cfr_renamed_1 = ady.q.az;
                    } else if (cfr_renamed_1 == ady.u.az) {
                        cfr_renamed_1 = ady.I.az;
                    } else if (cfr_renamed_1 == ady.V.az) {
                        cfr_renamed_1 = ady.W.az;
                    } else if (cfr_renamed_1 == ady.T.az) {
                        cfr_renamed_1 = ady.U.az;
                    } else if (cfr_renamed_1 == ady.q.az) {
                        cfr_renamed_1 = this.a(3) == 0 ? ady.H.az : ady.t.az;
                    } else if (cfr_renamed_1 == ady.B.az) {
                        cfr_renamed_1 = ady.C.az;
                    } else if (cfr_renamed_1 == ady.K.az) {
                        cfr_renamed_1 = ady.L.az;
                    } else if (cfr_renamed_1 == ady.p.az) {
                        cfr_renamed_1 = ady.N.az;
                    } else if (cfr_renamed_1 == ady.s.az) {
                        cfr_renamed_1 = ady.X.az;
                    } else if (cfr_renamed_1 == ady.Y.az) {
                        cfr_renamed_1 = ady.Z.az;
                    } else if (asg.a(cfr_renamed_1, ady.ab.az)) {
                        cfr_renamed_1 = ady.aa.az;
                    } else if (cfr_renamed_1 == ady.N.az && this.a(3) == 0) {
                        cfr_renamed_1 = this.a(2);
                        cfr_renamed_1 = cfr_renamed_1 == 0 ? ady.q.az : ady.t.az;
                    }
                    if (cfr_renamed_1 && cfr_renamed_1 != cfr_renamed_1) {
                        cfr_renamed_1 = ady.e(cfr_renamed_1 + 128) != null ? (cfr_renamed_1 += 128) : cfr_renamed_1;
                    }
                    if (cfr_renamed_1 == cfr_renamed_1) {
                        nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                        continue;
                    }
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 - 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + 1 + (i2 + 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 - 1 + (i2 + 1) * (n4 + 2)];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 + 1) * (n4 + 2)];
                    cfr_renamed_1 = 0;
                    if (asg.a(cfr_renamed_1, cfr_renamed_1)) {
                        ++cfr_renamed_1;
                    }
                    if (asg.a(cfr_renamed_1, cfr_renamed_1)) {
                        ++cfr_renamed_1;
                    }
                    if (asg.a(cfr_renamed_1, cfr_renamed_1)) {
                        ++cfr_renamed_1;
                    }
                    if (asg.a(cfr_renamed_1, cfr_renamed_1)) {
                        ++cfr_renamed_1;
                    }
                    if (cfr_renamed_1 >= 3) {
                        nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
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
}

