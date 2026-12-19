/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class aqm
extends aqq {
    private static final List<ady> d = Arrays.asList(ady.r, ady.G, ady.K, ady.L, ady.v);
    private List<ady.c> f = Lists.newArrayList();
    private int g = 32;
    private int h = 8;

    public aqm() {
        this.f.add(new ady.c(wd.class, 1, 1, 1));
    }

    public aqm(Map<String, String> map) {
        this();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!entry.getKey().equals("distance")) continue;
            this.g = ns.a(entry.getValue(), this.g, this.h + 1);
        }
    }

    @Override
    public String a() {
        return "Temple";
    }

    @Override
    protected boolean a(int cfr_renamed_17, int n2) {
        int n3;
        cfr_renamed_1 = cfr_renamed_17;
        n3 = n2;
        if (cfr_renamed_17 < 0) {
            cfr_renamed_17 -= this.g - 1;
        }
        if (n2 < 0) {
            n2 -= this.g - 1;
        }
        cfr_renamed_1 = cfr_renamed_17 / this.g;
        cfr_renamed_1 = n2 / this.g;
        Random random = this.c.a(cfr_renamed_1, cfr_renamed_1, 14357617);
        cfr_renamed_1 *= this.g;
        cfr_renamed_1 *= this.g;
        int cfr_renamed_17 = cfr_renamed_1;
        n2 = n3;
        if (cfr_renamed_17 == (cfr_renamed_1 += random.nextInt(this.g - this.h)) && n2 == (cfr_renamed_1 += random.nextInt(this.g - this.h))) {
            ady ady2 = this.c.v().a(new cj(cfr_renamed_17 * 16 + 8, 0, n2 * 16 + 8));
            if (ady2 == null) {
                return false;
            }
            for (ady ady3 : d) {
                if (ady2 != ady3) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    protected aqu b(int n2, int n3) {
        return new a(this.c, this.b, n2, n3);
    }

    public boolean a(cj cj2) {
        aqu aqu2 = this.c(cj2);
        if (aqu2 == null || !(aqu2 instanceof a) || aqu2.a.isEmpty()) {
            return false;
        }
        aqt cfr_renamed_0 = aqu2.a.getFirst();
        return cfr_renamed_0 instanceof aqn.d;
    }

    public List<ady.c> b() {
        return this.f;
    }

    public static class a
    extends aqu {
        public a() {
        }

        public a(adm adm2, Random random, int n2, int n3) {
            super(n2, n3);
            ady ady2 = adm2.b(new cj(n2 * 16 + 8, 0, n3 * 16 + 8));
            if (ady2 == ady.K || ady2 == ady.L) {
                aqn.b b2 = new aqn.b(random, n2 * 16, n3 * 16);
                this.a.add(b2);
            } else if (ady2 == ady.v) {
                aqn.d d2 = new aqn.d(random, n2 * 16, n3 * 16);
                this.a.add(d2);
            } else if (ady2 == ady.r || ady2 == ady.G) {
                aqn.a a2 = new aqn.a(random, n2 * 16, n3 * 16);
                this.a.add(a2);
            }
            this.c();
        }
    }
}

