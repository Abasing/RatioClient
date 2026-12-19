/*
 * Decompiled with CFR 0.152.
 */
import java.util.BitSet;
import java.util.List;
import static b.a;
import static c.a;

public class bgf {
    public boolean a(adq adq2, boq boq2, alz alz2, cj cj2, bfd bfd2) {
        afh afh2 = alz2.c();
        afh2.a(adq2, cj2);
        return this.a(adq2, boq2, alz2, cj2, bfd2, true);
    }

    public boolean a(adq adq2, boq boq2, alz alz2, cj cj2, bfd bfd2, boolean bl2) {
        cfr_renamed_1 = ave.x() && alz2.c().r() == 0 && boq2.b();
        try {
            afh afh2 = alz2.c();
            if (cfr_renamed_1) {
                return this.a(adq2, boq2, afh2, cj2, bfd2, bl2);
            }
            return this.b(adq2, boq2, afh2, cj2, bfd2, bl2);
        }
        catch (Throwable throwable) {
            b b2 = a(throwable, "Tesselating block model");
            c cfr_renamed_0 = b2.a("Block model being tesselated");
            a(cfr_renamed_0, cj2, alz2);
            cfr_renamed_0.a("Using AO", cfr_renamed_1);
            throw new e(b2);
        }
    }

    public boolean a(adq adq2, boq boq2, afh afh2, cj cj2, bfd bfd2, boolean bl2) {
        boolean cfr_renamed_5;
        cfr_renamed_5 = false;
        float[] fArray = new float[cq.values().length * 2];
        BitSet cfr_renamed_0 = new BitSet(3);
        b cfr_renamed_2 = new b();
        for (cq cq2 : cq.values()) {
            List<bgg> list = boq2.a(cq2);
            if (list.isEmpty()) continue;
            cj cfr_renamed_4 = cj2.a(cq2);
            if (bl2 && !afh2.a(adq2, cfr_renamed_4, cq2)) continue;
            this.a(adq2, afh2, cj2, bfd2, list, fArray, cfr_renamed_0, cfr_renamed_2);
            cfr_renamed_5 = true;
        }
        cfr_renamed_1 = boq2.a();
        if (cfr_renamed_1.size() > 0) {
            this.a(adq2, afh2, cj2, bfd2, cfr_renamed_1, fArray, cfr_renamed_0, cfr_renamed_2);
            cfr_renamed_5 = true;
        }
        return cfr_renamed_5;
    }

    public boolean b(adq adq2, boq boq2, afh afh2, cj cj2, bfd bfd2, boolean bl2) {
        boolean cfr_renamed_4;
        cfr_renamed_4 = false;
        BitSet bitSet = new BitSet(3);
        for (cq cq2 : cq.values()) {
            List<bgg> list = boq2.a(cq2);
            if (list.isEmpty()) continue;
            cj cfr_renamed_0 = cj2.a(cq2);
            if (bl2 && !afh2.a(adq2, cfr_renamed_0, cq2)) continue;
            int cfr_renamed_2 = afh2.c(adq2, cfr_renamed_0);
            this.a(adq2, afh2, cj2, cq2, cfr_renamed_2, false, bfd2, list, bitSet);
            cfr_renamed_4 = true;
        }
        cfr_renamed_1 = boq2.a();
        if (cfr_renamed_1.size() > 0) {
            this.a(adq2, afh2, cj2, null, -1, true, bfd2, cfr_renamed_1, bitSet);
            cfr_renamed_4 = true;
        }
        return cfr_renamed_4;
    }

    private void a(adq adq2, afh afh2, cj cj2, bfd bfd2, List<bgg> list2, float[] fArray, BitSet bitSet, b b2) {
        List<bgg> list2;
        double d2 = cj2.n();
        cfr_renamed_1 = cj2.o();
        cfr_renamed_1 = cj2.p();
        afh.a cfr_renamed_0 = afh2.R();
        if (cfr_renamed_0 != afh.a.a) {
            long l2 = ns.a(cj2);
            d2 += ((double)((float)(l2 >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            cfr_renamed_1 += ((double)((float)(l2 >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (cfr_renamed_0 == afh.a.c) {
                cfr_renamed_1 += ((double)((float)(l2 >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        for (bgg cfr_renamed_2 : list2) {
            this.a(afh2, cfr_renamed_2.a(), cfr_renamed_2.d(), fArray, bitSet);
            b2.a(adq2, afh2, cj2, cfr_renamed_2.d(), fArray, bitSet);
            bfd2.a(cfr_renamed_2.a());
            bfd2.a(b2.c[0], b2.c[1], b2.c[2], b2.c[3]);
            if (cfr_renamed_2.b()) {
                int n2 = afh2.a(adq2, cj2, cfr_renamed_2.c());
                if (bfk.a) {
                    n2 = bml.c(n2);
                }
                float cfr_renamed_4 = (float)(n2 >> 16 & 0xFF) / 255.0f;
                float cfr_renamed_5 = (float)(n2 >> 8 & 0xFF) / 255.0f;
                float cfr_renamed_6 = (float)(n2 & 0xFF) / 255.0f;
                bfd2.a(b2.b[0] * cfr_renamed_4, b2.b[0] * cfr_renamed_5, b2.b[0] * cfr_renamed_6, 4);
                bfd2.a(b2.b[1] * cfr_renamed_4, b2.b[1] * cfr_renamed_5, b2.b[1] * cfr_renamed_6, 3);
                bfd2.a(b2.b[2] * cfr_renamed_4, b2.b[2] * cfr_renamed_5, b2.b[2] * cfr_renamed_6, 2);
                bfd2.a(b2.b[3] * cfr_renamed_4, b2.b[3] * cfr_renamed_5, b2.b[3] * cfr_renamed_6, 1);
            } else {
                bfd2.a(b2.b[0], b2.b[0], b2.b[0], 4);
                bfd2.a(b2.b[1], b2.b[1], b2.b[1], 3);
                bfd2.a(b2.b[2], b2.b[2], b2.b[2], 2);
                bfd2.a(b2.b[3], b2.b[3], b2.b[3], 1);
            }
            bfd2.a(d2, cfr_renamed_1, cfr_renamed_1);
        }
    }

    private void a(afh afh2, int[] nArray, cq cq2, float[] fArray2, BitSet bitSet) {
        float[] fArray2;
        float cfr_renamed_2;
        float f2 = 32.0f;
        cfr_renamed_1 = 32.0f;
        cfr_renamed_1 = 32.0f;
        cfr_renamed_1 = -32.0f;
        cfr_renamed_1 = -32.0f;
        cfr_renamed_1 = -32.0f;
        for (int i2 = 0; i2 < 4; ++i2) {
            cfr_renamed_2 = Float.intBitsToFloat(nArray[i2 * 7]);
            cfr_renamed_1 = Float.intBitsToFloat(nArray[i2 * 7 + 1]);
            cfr_renamed_1 = Float.intBitsToFloat(nArray[i2 * 7 + 2]);
            f2 = Math.min(f2, cfr_renamed_2);
            cfr_renamed_1 = Math.min(cfr_renamed_1, cfr_renamed_1);
            cfr_renamed_1 = Math.min(cfr_renamed_1, cfr_renamed_1);
            cfr_renamed_1 = Math.max(cfr_renamed_1, cfr_renamed_2);
            cfr_renamed_1 = Math.max(cfr_renamed_1, cfr_renamed_1);
            cfr_renamed_1 = Math.max(cfr_renamed_1, cfr_renamed_1);
        }
        if (fArray2 != null) {
            fArray2[cq.e.a()] = f2;
            fArray2[cq.f.a()] = cfr_renamed_1;
            fArray2[cq.a.a()] = cfr_renamed_1;
            fArray2[cq.b.a()] = cfr_renamed_1;
            fArray2[cq.c.a()] = cfr_renamed_1;
            fArray2[cq.d.a()] = cfr_renamed_1;
            fArray2[cq.e.a() + cq.values().length] = 1.0f - f2;
            fArray2[cq.f.a() + cq.values().length] = 1.0f - cfr_renamed_1;
            fArray2[cq.a.a() + cq.values().length] = 1.0f - cfr_renamed_1;
            fArray2[cq.b.a() + cq.values().length] = 1.0f - cfr_renamed_1;
            fArray2[cq.c.a() + cq.values().length] = 1.0f - cfr_renamed_1;
            fArray2[cq.d.a() + cq.values().length] = 1.0f - cfr_renamed_1;
        }
        float cfr_renamed_0 = 1.0E-4f;
        cfr_renamed_2 = 0.9999f;
        switch (cq2) {
            case a: {
                bitSet.set(1, f2 >= 1.0E-4f || cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 <= 0.9999f || cfr_renamed_1 <= 0.9999f);
                bitSet.set(0, (cfr_renamed_1 < 1.0E-4f || afh2.d()) && cfr_renamed_1 == cfr_renamed_1);
                break;
            }
            case b: {
                bitSet.set(1, f2 >= 1.0E-4f || cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 <= 0.9999f || cfr_renamed_1 <= 0.9999f);
                bitSet.set(0, (cfr_renamed_1 > 0.9999f || afh2.d()) && cfr_renamed_1 == cfr_renamed_1);
                break;
            }
            case c: {
                bitSet.set(1, f2 >= 1.0E-4f || cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 <= 0.9999f || cfr_renamed_1 <= 0.9999f);
                bitSet.set(0, (cfr_renamed_1 < 1.0E-4f || afh2.d()) && cfr_renamed_1 == cfr_renamed_1);
                break;
            }
            case d: {
                bitSet.set(1, f2 >= 1.0E-4f || cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 <= 0.9999f || cfr_renamed_1 <= 0.9999f);
                bitSet.set(0, (cfr_renamed_1 > 0.9999f || afh2.d()) && cfr_renamed_1 == cfr_renamed_1);
                break;
            }
            case e: {
                bitSet.set(1, cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 <= 0.9999f || cfr_renamed_1 <= 0.9999f);
                bitSet.set(0, (f2 < 1.0E-4f || afh2.d()) && f2 == cfr_renamed_1);
                break;
            }
            case f: {
                bitSet.set(1, cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 >= 1.0E-4f || cfr_renamed_1 <= 0.9999f || cfr_renamed_1 <= 0.9999f);
                bitSet.set(0, (cfr_renamed_1 > 0.9999f || afh2.d()) && f2 == cfr_renamed_1);
            }
        }
    }

    private void a(adq adq2, afh afh2, cj cj2, cq cq2, int n2, boolean bl2, bfd bfd22, List<bgg> list, BitSet bitSet) {
        double d2 = cj2.n();
        cfr_renamed_1 = cj2.o();
        cfr_renamed_1 = cj2.p();
        afh.a cfr_renamed_0 = afh2.R();
        if (cfr_renamed_0 != afh.a.a) {
            int n3 = cj2.n();
            cfr_renamed_1 = cj2.p();
            long cfr_renamed_2 = (long)(n3 * 3129871) ^ (long)cfr_renamed_1 * 116129781L;
            cfr_renamed_2 = cfr_renamed_2 * cfr_renamed_2 * 42317861L + cfr_renamed_2 * 11L;
            d2 += ((double)((float)(cfr_renamed_2 >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            cfr_renamed_1 += ((double)((float)(cfr_renamed_2 >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (cfr_renamed_0 == afh.a.c) {
                cfr_renamed_1 += ((double)((float)(cfr_renamed_2 >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        for (bgg cfr_renamed_4 : list) {
            bfd bfd22;
            if (bl2) {
                this.a(afh2, cfr_renamed_4.a(), cfr_renamed_4.d(), null, bitSet);
                n2 = bitSet.get(0) ? afh2.c(adq2, cj2.a(cfr_renamed_4.d())) : afh2.c(adq2, cj2);
            }
            bfd22.a(cfr_renamed_4.a());
            bfd22.a(n2, n2, n2, n2);
            if (cfr_renamed_4.b()) {
                cfr_renamed_1 = afh2.a(adq2, cj2, cfr_renamed_4.c());
                if (bfk.a) {
                    cfr_renamed_1 = bml.c(cfr_renamed_1);
                }
                float f2 = (float)(cfr_renamed_1 >> 16 & 0xFF) / 255.0f;
                cfr_renamed_1 = (float)(cfr_renamed_1 >> 8 & 0xFF) / 255.0f;
                cfr_renamed_1 = (float)(cfr_renamed_1 & 0xFF) / 255.0f;
                bfd22.a(f2, cfr_renamed_1, cfr_renamed_1, 4);
                bfd22.a(f2, cfr_renamed_1, cfr_renamed_1, 3);
                bfd22.a(f2, cfr_renamed_1, cfr_renamed_1, 2);
                bfd22.a(f2, cfr_renamed_1, cfr_renamed_1, 1);
            }
            bfd22.a(d2, cfr_renamed_1, cfr_renamed_1);
        }
    }

    public void a(boq boq2, float f22, float f3, float f4, float f5) {
        float f22;
        for (cq cq2 : cq.values()) {
            this.a(f22, f3, f4, f5, boq2.a(cq2));
        }
        this.a(f22, f3, f4, f5, boq2.a());
    }

    public void a(boq boq2, alz alz2, float f2, boolean bl2) {
        afh afh2 = alz2.c();
        afh2.j();
        bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
        int cfr_renamed_0 = afh2.h(afh2.b(alz2));
        if (bfk.a) {
            cfr_renamed_0 = bml.c(cfr_renamed_0);
        }
        float cfr_renamed_2 = (float)(cfr_renamed_0 >> 16 & 0xFF) / 255.0f;
        float cfr_renamed_4 = (float)(cfr_renamed_0 >> 8 & 0xFF) / 255.0f;
        float cfr_renamed_5 = (float)(cfr_renamed_0 & 0xFF) / 255.0f;
        if (!bl2) {
            bfl.c(f2, f2, f2, 1.0f);
        }
        this.a(boq2, f2, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
    }

    private void a(float f2, float f3, float f4, float f5, List<bgg> list) {
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        for (bgg bgg2 : list) {
            cfr_renamed_0.a(7, bms.b);
            cfr_renamed_0.a(bgg2.a());
            if (bgg2.b()) {
                cfr_renamed_0.d(f3 * f2, f4 * f2, f5 * f2);
            } else {
                cfr_renamed_0.d(f2, f2, f2);
            }
            df df2 = bgg2.d().m();
            cfr_renamed_0.b(df2.n(), df2.o(), df2.p());
            bfx2.b();
        }
    }

    public static enum a {
        a(new cq[]{cq.e, cq.f, cq.c, cq.d}, 0.5f, false, new d[0], new d[0], new d[0], new d[0]),
        b(new cq[]{cq.f, cq.e, cq.c, cq.d}, 1.0f, false, new d[0], new d[0], new d[0], new d[0]),
        c(new cq[]{cq.b, cq.a, cq.f, cq.e}, 0.8f, true, new d[]{bgf$d.b, bgf$d.k, bgf$d.b, bgf$d.e, bgf$d.h, bgf$d.e, bgf$d.h, bgf$d.k}, new d[]{bgf$d.b, bgf$d.l, bgf$d.b, bgf$d.f, bgf$d.h, bgf$d.f, bgf$d.h, bgf$d.l}, new d[]{bgf$d.a, bgf$d.l, bgf$d.a, bgf$d.f, bgf$d.g, bgf$d.f, bgf$d.g, bgf$d.l}, new d[]{bgf$d.a, bgf$d.k, bgf$d.a, bgf$d.e, bgf$d.g, bgf$d.e, bgf$d.g, bgf$d.k}),
        d(new cq[]{cq.e, cq.f, cq.a, cq.b}, 0.8f, true, new d[]{bgf$d.b, bgf$d.k, bgf$d.h, bgf$d.k, bgf$d.h, bgf$d.e, bgf$d.b, bgf$d.e}, new d[]{bgf$d.a, bgf$d.k, bgf$d.g, bgf$d.k, bgf$d.g, bgf$d.e, bgf$d.a, bgf$d.e}, new d[]{bgf$d.a, bgf$d.l, bgf$d.g, bgf$d.l, bgf$d.g, bgf$d.f, bgf$d.a, bgf$d.f}, new d[]{bgf$d.b, bgf$d.l, bgf$d.h, bgf$d.l, bgf$d.h, bgf$d.f, bgf$d.b, bgf$d.f}),
        e(new cq[]{cq.b, cq.a, cq.c, cq.d}, 0.6f, true, new d[]{bgf$d.b, bgf$d.d, bgf$d.b, bgf$d.j, bgf$d.h, bgf$d.j, bgf$d.h, bgf$d.d}, new d[]{bgf$d.b, bgf$d.c, bgf$d.b, bgf$d.i, bgf$d.h, bgf$d.i, bgf$d.h, bgf$d.c}, new d[]{bgf$d.a, bgf$d.c, bgf$d.a, bgf$d.i, bgf$d.g, bgf$d.i, bgf$d.g, bgf$d.c}, new d[]{bgf$d.a, bgf$d.d, bgf$d.a, bgf$d.j, bgf$d.g, bgf$d.j, bgf$d.g, bgf$d.d}),
        f(new cq[]{cq.a, cq.b, cq.c, cq.d}, 0.6f, true, new d[]{bgf$d.g, bgf$d.d, bgf$d.g, bgf$d.j, bgf$d.a, bgf$d.j, bgf$d.a, bgf$d.d}, new d[]{bgf$d.g, bgf$d.c, bgf$d.g, bgf$d.i, bgf$d.a, bgf$d.i, bgf$d.a, bgf$d.c}, new d[]{bgf$d.h, bgf$d.c, bgf$d.h, bgf$d.i, bgf$d.b, bgf$d.i, bgf$d.b, bgf$d.c}, new d[]{bgf$d.h, bgf$d.d, bgf$d.h, bgf$d.j, bgf$d.b, bgf$d.j, bgf$d.b, bgf$d.d});

        protected final cq[] g;
        protected final float h;
        protected final boolean i;
        protected final d[] j;
        protected final d[] k;
        protected final d[] l;
        protected final d[] m;
        private static final a[] n;

        private a(cq[] cqArray, float f2, boolean bl2, d[] dArray, d[] dArray2, d[] dArray3, d[] dArray4) {
            this.g = cqArray;
            this.h = f2;
            this.i = bl2;
            this.j = dArray;
            this.k = dArray2;
            this.l = dArray3;
            this.m = dArray4;
        }

        public static a a(cq cq2) {
            return n[cq2.a()];
        }

        static {
            n = new a[6];
            bgf$a.n[cq.a.a()] = a;
            bgf$a.n[cq.b.a()] = b;
            bgf$a.n[cq.c.a()] = c;
            bgf$a.n[cq.d.a()] = d;
            bgf$a.n[cq.e.a()] = e;
            bgf$a.n[cq.f.a()] = f;
        }
    }

    public static enum d {
        a(cq.a, false),
        b(cq.b, false),
        c(cq.c, false),
        d(cq.d, false),
        e(cq.e, false),
        f(cq.f, false),
        g(cq.a, true),
        h(cq.b, true),
        i(cq.c, true),
        j(cq.d, true),
        k(cq.e, true),
        l(cq.f, true);

        protected final int m;

        private d(cq cq2, boolean bl2) {
            this.m = cq2.a() + (bl2 ? cq.values().length : 0);
        }
    }

    class b {
        private final float[] b = new float[4];
        private final int[] c = new int[4];

        public void a(adq adq2, afh afh2, cj cj2, cq cq2, float[] fArray, BitSet bitSet) {
            int cfr_renamed_23;
            int cfr_renamed_22;
            int cfr_renamed_21;
            cj cfr_renamed_15;
            int cfr_renamed_14;
            cj cj3 = bitSet.get(0) ? cj2.a(cq2) : cj2;
            a cfr_renamed_0 = bgf$a.a(cq2);
            cfr_renamed_1 = cj3.a(cfr_renamed_0.g[0]);
            cfr_renamed_1 = cj3.a(cfr_renamed_0.g[1]);
            cfr_renamed_1 = cj3.a(cfr_renamed_0.g[2]);
            cfr_renamed_1 = cj3.a(cfr_renamed_0.g[3]);
            int cfr_renamed_2 = afh2.c(adq2, cfr_renamed_1);
            int cfr_renamed_4 = afh2.c(adq2, cfr_renamed_1);
            int cfr_renamed_5 = afh2.c(adq2, cfr_renamed_1);
            int cfr_renamed_6 = afh2.c(adq2, cfr_renamed_1);
            float cfr_renamed_7 = adq2.p(cfr_renamed_1).c().h();
            float cfr_renamed_8 = adq2.p(cfr_renamed_1).c().h();
            float cfr_renamed_9 = adq2.p(cfr_renamed_1).c().h();
            float cfr_renamed_10 = adq2.p(cfr_renamed_1).c().h();
            boolean cfr_renamed_11 = adq2.p(cfr_renamed_1.a(cq2)).c().q();
            boolean cfr_renamed_12 = adq2.p(cfr_renamed_1.a(cq2)).c().q();
            boolean cfr_renamed_3 = adq2.p(cfr_renamed_1.a(cq2)).c().q();
            boolean cfr_renamed_13 = adq2.p(cfr_renamed_1.a(cq2)).c().q();
            if (cfr_renamed_3 || cfr_renamed_11) {
                cfr_renamed_15 = cfr_renamed_1.a(cfr_renamed_0.g[2]);
                float f2 = adq2.p(cfr_renamed_15).c().h();
                cfr_renamed_14 = afh2.c(adq2, cfr_renamed_15);
            } else {
                f2 = cfr_renamed_7;
                cfr_renamed_14 = cfr_renamed_2;
            }
            if (cfr_renamed_13 || cfr_renamed_11) {
                cfr_renamed_15 = cfr_renamed_1.a(cfr_renamed_0.g[3]);
                f4 = adq2.p(cfr_renamed_15).c().h();
                cfr_renamed_21 = afh2.c(adq2, cfr_renamed_15);
            } else {
                f4 = cfr_renamed_7;
                cfr_renamed_21 = cfr_renamed_2;
            }
            if (cfr_renamed_3 || cfr_renamed_12) {
                cfr_renamed_15 = cfr_renamed_1.a(cfr_renamed_0.g[2]);
                cfr_renamed_1 = adq2.p(cfr_renamed_15).c().h();
                cfr_renamed_22 = afh2.c(adq2, cfr_renamed_15);
            } else {
                cfr_renamed_1 = cfr_renamed_8;
                cfr_renamed_22 = cfr_renamed_4;
            }
            if (cfr_renamed_13 || cfr_renamed_12) {
                cfr_renamed_15 = cfr_renamed_1.a(cfr_renamed_0.g[3]);
                cfr_renamed_1 = adq2.p(cfr_renamed_15).c().h();
                cfr_renamed_23 = afh2.c(adq2, cfr_renamed_15);
            } else {
                cfr_renamed_1 = cfr_renamed_8;
                cfr_renamed_23 = cfr_renamed_4;
            }
            int n2 = afh2.c(adq2, cj2);
            if (bitSet.get(0) || !adq2.p(cj2.a(cq2)).c().c()) {
                n2 = afh2.c(adq2, cj2.a(cq2));
            }
            float cfr_renamed_24 = bitSet.get(0) ? adq2.p(cj3).c().h() : adq2.p(cj2).c().h();
            c cfr_renamed_25 = bgf$c.a(cq2);
            if (!bitSet.get(1) || !cfr_renamed_0.i) {
                float f3 = (cfr_renamed_10 + cfr_renamed_7 + f4 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = (cfr_renamed_9 + cfr_renamed_7 + f2 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = (cfr_renamed_9 + cfr_renamed_8 + cfr_renamed_1 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = (cfr_renamed_10 + cfr_renamed_8 + cfr_renamed_1 + cfr_renamed_24) * 0.25f;
                this.c[((c)cfr_renamed_25).g] = this.a(cfr_renamed_6, cfr_renamed_2, cfr_renamed_21, n2);
                this.c[((c)cfr_renamed_25).h] = this.a(cfr_renamed_5, cfr_renamed_2, cfr_renamed_14, n2);
                this.c[((c)cfr_renamed_25).i] = this.a(cfr_renamed_5, cfr_renamed_4, cfr_renamed_22, n2);
                this.c[((c)cfr_renamed_25).j] = this.a(cfr_renamed_6, cfr_renamed_4, cfr_renamed_23, n2);
                this.b[((c)cfr_renamed_25).g] = f3;
                this.b[((c)cfr_renamed_25).h] = cfr_renamed_1;
                this.b[((c)cfr_renamed_25).i] = cfr_renamed_1;
                this.b[((c)cfr_renamed_25).j] = cfr_renamed_1;
            } else {
                float f4;
                cfr_renamed_1 = (cfr_renamed_10 + cfr_renamed_7 + f4 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = (cfr_renamed_9 + cfr_renamed_7 + f2 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = (cfr_renamed_9 + cfr_renamed_8 + cfr_renamed_1 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = (cfr_renamed_10 + cfr_renamed_8 + cfr_renamed_1 + cfr_renamed_24) * 0.25f;
                cfr_renamed_1 = fArray[cfr_renamed_0.j[0].m] * fArray[cfr_renamed_0.j[1].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.j[2].m] * fArray[cfr_renamed_0.j[3].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.j[4].m] * fArray[cfr_renamed_0.j[5].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.j[6].m] * fArray[cfr_renamed_0.j[7].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.k[0].m] * fArray[cfr_renamed_0.k[1].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.k[2].m] * fArray[cfr_renamed_0.k[3].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.k[4].m] * fArray[cfr_renamed_0.k[5].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.k[6].m] * fArray[cfr_renamed_0.k[7].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.l[0].m] * fArray[cfr_renamed_0.l[1].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.l[2].m] * fArray[cfr_renamed_0.l[3].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.l[4].m] * fArray[cfr_renamed_0.l[5].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.l[6].m] * fArray[cfr_renamed_0.l[7].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.m[0].m] * fArray[cfr_renamed_0.m[1].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.m[2].m] * fArray[cfr_renamed_0.m[3].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.m[4].m] * fArray[cfr_renamed_0.m[5].m];
                cfr_renamed_1 = fArray[cfr_renamed_0.m[6].m] * fArray[cfr_renamed_0.m[7].m];
                this.b[((c)cfr_renamed_25).g] = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
                this.b[((c)cfr_renamed_25).h] = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
                this.b[((c)cfr_renamed_25).i] = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
                this.b[((c)cfr_renamed_25).j] = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
                int cfr_renamed_17 = this.a(cfr_renamed_6, cfr_renamed_2, cfr_renamed_21, n2);
                int cfr_renamed_26 = this.a(cfr_renamed_5, cfr_renamed_2, cfr_renamed_14, n2);
                int cfr_renamed_27 = this.a(cfr_renamed_5, cfr_renamed_4, cfr_renamed_22, n2);
                int cfr_renamed_28 = this.a(cfr_renamed_6, cfr_renamed_4, cfr_renamed_23, n2);
                this.c[((c)cfr_renamed_25).g] = this.a(cfr_renamed_17, cfr_renamed_26, cfr_renamed_27, cfr_renamed_28, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                this.c[((c)cfr_renamed_25).h] = this.a(cfr_renamed_17, cfr_renamed_26, cfr_renamed_27, cfr_renamed_28, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                this.c[((c)cfr_renamed_25).i] = this.a(cfr_renamed_17, cfr_renamed_26, cfr_renamed_27, cfr_renamed_28, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                this.c[((c)cfr_renamed_25).j] = this.a(cfr_renamed_17, cfr_renamed_26, cfr_renamed_27, cfr_renamed_28, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
            }
        }

        private int a(int n2, int n3, int n4, int n5) {
            if (n2 == 0) {
                n2 = n5;
            }
            if (n3 == 0) {
                n3 = n5;
            }
            if (n4 == 0) {
                n4 = n5;
            }
            return n2 + n3 + n4 + n5 >> 2 & 0xFF00FF;
        }

        private int a(int n2, int n3, int n4, int n5, float f2, float f3, float f4, float f5) {
            int n6 = (int)((float)(n2 >> 16 & 0xFF) * f2 + (float)(n3 >> 16 & 0xFF) * f3 + (float)(n4 >> 16 & 0xFF) * f4 + (float)(n5 >> 16 & 0xFF) * f5) & 0xFF;
            cfr_renamed_1 = (int)((float)(n2 & 0xFF) * f2 + (float)(n3 & 0xFF) * f3 + (float)(n4 & 0xFF) * f4 + (float)(n5 & 0xFF) * f5) & 0xFF;
            return n6 << 16 | cfr_renamed_1;
        }
    }

    static enum c {
        a(0, 1, 2, 3),
        b(2, 3, 0, 1),
        c(3, 0, 1, 2),
        d(0, 1, 2, 3),
        e(3, 0, 1, 2),
        f(1, 2, 3, 0);

        private final int g;
        private final int h;
        private final int i;
        private final int j;
        private static final c[] k;

        private c(int n3, int n4, int n5, int n6) {
            this.g = n3;
            this.h = n4;
            this.i = n5;
            this.j = n6;
        }

        public static c a(cq cq2) {
            return k[cq2.a()];
        }

        static {
            k = new c[6];
            bgf$c.k[cq.a.a()] = a;
            bgf$c.k[cq.b.a()] = b;
            bgf$c.k[cq.c.a()] = c;
            bgf$c.k[cq.d.a()] = d;
            bgf$c.k[cq.e.a()] = e;
            bgf$c.k[cq.f.a()] = f;
        }
    }
}

