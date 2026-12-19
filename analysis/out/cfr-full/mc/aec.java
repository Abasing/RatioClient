/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aec {
    private ase b;
    private ase c;
    private adz d = new adz(this);
    private List<ady> e = Lists.newArrayList();
    private String f = "";

    protected aec() {
        this.e.add(ady.t);
        this.e.add(ady.q);
        this.e.add(ady.u);
        this.e.add(ady.I);
        this.e.add(ady.H);
        this.e.add(ady.K);
        this.e.add(ady.L);
    }

    public aec(long l2, adr adr2, String string) {
        this();
        this.f = string;
        ase[] aseArray = ase.a(l2, adr2, string);
        this.b = aseArray[0];
        this.c = aseArray[1];
    }

    public aec(adm adm2) {
        this(adm2.J(), adm2.P().u(), adm2.P().B());
    }

    public List<ady> a() {
        return this.e;
    }

    public ady a(cj cj2) {
        return this.a(cj2, null);
    }

    public ady a(cj cj2, ady ady2) {
        return this.d.a(cj2.n(), cj2.p(), ady2);
    }

    public float[] a(float[] fArray2, int n22, int n3, int n4, int n5) {
        int n22;
        asc.a();
        if (fArray2 == null || fArray2.length < n4 * n5) {
            float[] fArray2 = new float[n4 * n5];
        }
        int[] cfr_renamed_0 = this.c.a(n22, n3, n4, n5);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n4 * n5; ++cfr_renamed_1) {
            try {
                float f2 = (float)ady.a(cfr_renamed_0[cfr_renamed_1], ady.ad).h() / 65536.0f;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                }
                fArray2[cfr_renamed_1] = f2;
                continue;
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Invalid Biome id");
                c cfr_renamed_2 = b2.a("DownfallBlock");
                cfr_renamed_2.a("biome id", cfr_renamed_1);
                cfr_renamed_2.a("downfalls[] size", fArray2.length);
                cfr_renamed_2.a("x", n22);
                cfr_renamed_2.a("z", n3);
                cfr_renamed_2.a("w", n4);
                cfr_renamed_2.a("h", n5);
                throw new e(b2);
            }
        }
        return fArray2;
    }

    public float a(float f2, int n2) {
        return f2;
    }

    public ady[] a(ady[] adyArray2, int n22, int n3, int n4, int n5) {
        int n22;
        asc.a();
        if (adyArray2 == null || adyArray2.length < n4 * n5) {
            ady[] adyArray2 = new ady[n4 * n5];
        }
        int[] cfr_renamed_0 = this.b.a(n22, n3, n4, n5);
        try {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4 * n5; ++cfr_renamed_1) {
                adyArray2[cfr_renamed_1] = ady.a(cfr_renamed_0[cfr_renamed_1], ady.ad);
            }
        }
        catch (Throwable cfr_renamed_2) {
            b b2 = b.a(cfr_renamed_2, "Invalid Biome id");
            c cfr_renamed_4 = b2.a("RawBiomeBlock");
            cfr_renamed_4.a("biomes[] size", adyArray2.length);
            cfr_renamed_4.a("x", n22);
            cfr_renamed_4.a("z", n3);
            cfr_renamed_4.a("w", n4);
            cfr_renamed_4.a("h", n5);
            throw new e(b2);
        }
        return adyArray2;
    }

    public ady[] b(ady[] adyArray, int n2, int n3, int n4, int n5) {
        return this.a(adyArray, n2, n3, n4, n5, true);
    }

    public ady[] a(ady[] adyArray2, int n22, int n3, int n4, int n5, boolean bl22) {
        int n22;
        boolean bl22;
        asc.a();
        if (adyArray2 == null || adyArray2.length < n4 * n5) {
            ady[] adyArray2 = new ady[n4 * n5];
        }
        if (bl22 && n4 == 16 && n5 == 16 && (n22 & 0xF) == 0 && (n3 & 0xF) == 0) {
            ady[] adyArray3 = this.d.c(n22, n3);
            System.arraycopy(adyArray3, 0, adyArray2, 0, n4 * n5);
            return adyArray2;
        }
        int[] cfr_renamed_0 = this.c.a(n22, n3, n4, n5);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n4 * n5; ++cfr_renamed_1) {
            adyArray2[cfr_renamed_1] = ady.a(cfr_renamed_0[cfr_renamed_1], ady.ad);
        }
        return adyArray2;
    }

    public boolean a(int n2, int n3, int n4, List<ady> list) {
        asc.a();
        int n5 = n2 - n4 >> 2;
        cfr_renamed_1 = n3 - n4 >> 2;
        cfr_renamed_1 = n2 + n4 >> 2;
        cfr_renamed_1 = n3 + n4 >> 2;
        cfr_renamed_1 = cfr_renamed_1 - n5 + 1;
        cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1 + 1;
        int[] cfr_renamed_0 = this.b.a(n5, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        try {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1 * cfr_renamed_1; ++cfr_renamed_1) {
                ady ady2 = ady.e(cfr_renamed_0[cfr_renamed_1]);
                if (list.contains(ady2)) continue;
                return false;
            }
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Invalid Biome id");
            c cfr_renamed_2 = b2.a("Layer");
            cfr_renamed_2.a("Layer", this.b.toString());
            cfr_renamed_2.a("x", n2);
            cfr_renamed_2.a("z", n3);
            cfr_renamed_2.a("radius", n4);
            cfr_renamed_2.a("allowed", list);
            throw new e(b2);
        }
        return true;
    }

    public cj a(int n2, int n3, int n4, List<ady> list, Random random) {
        asc.a();
        int n5 = n2 - n4 >> 2;
        cfr_renamed_1 = n3 - n4 >> 2;
        cfr_renamed_1 = n2 + n4 >> 2;
        cfr_renamed_1 = n3 + n4 >> 2;
        cfr_renamed_1 = cfr_renamed_1 - n5 + 1;
        cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1 + 1;
        int[] cfr_renamed_0 = this.b.a(n5, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        cj cfr_renamed_2 = null;
        cfr_renamed_1 = 0;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1 * cfr_renamed_1; ++cfr_renamed_1) {
            cfr_renamed_1 = n5 + cfr_renamed_1 % cfr_renamed_1 << 2;
            cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1 / cfr_renamed_1 << 2;
            ady ady2 = ady.e(cfr_renamed_0[cfr_renamed_1]);
            if (!list.contains(ady2) || cfr_renamed_2 != null && random.nextInt(cfr_renamed_1 + 1) != 0) continue;
            cfr_renamed_2 = new cj(cfr_renamed_1, 0, cfr_renamed_1);
            ++cfr_renamed_1;
        }
        return cfr_renamed_2;
    }

    public void b() {
        this.d.a();
    }
}

