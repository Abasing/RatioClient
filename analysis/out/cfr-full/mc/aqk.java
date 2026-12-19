/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class aqk
extends aqq {
    private int f = 32;
    private int g = 5;
    public static final List<ady> d = Arrays.asList(ady.p, ady.N, ady.w, ady.z, ady.A);
    private static final List<ady.c> h = Lists.newArrayList();

    public aqk() {
    }

    public aqk(Map<String, String> map) {
        this();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().equals("spacing")) {
                this.f = ns.a(entry.getValue(), this.f, 1);
                continue;
            }
            if (!entry.getKey().equals("separation")) continue;
            this.g = ns.a(entry.getValue(), this.g, 1);
        }
    }

    @Override
    public String a() {
        return "Monument";
    }

    @Override
    protected boolean a(int cfr_renamed_17, int n2) {
        int n3;
        cfr_renamed_1 = cfr_renamed_17;
        n3 = n2;
        if (cfr_renamed_17 < 0) {
            cfr_renamed_17 -= this.f - 1;
        }
        if (n2 < 0) {
            n2 -= this.f - 1;
        }
        cfr_renamed_1 = cfr_renamed_17 / this.f;
        cfr_renamed_1 = n2 / this.f;
        Random random = this.c.a(cfr_renamed_1, cfr_renamed_1, 10387313);
        cfr_renamed_1 *= this.f;
        cfr_renamed_1 *= this.f;
        int cfr_renamed_17 = cfr_renamed_1;
        n2 = n3;
        if (cfr_renamed_17 == (cfr_renamed_1 += (random.nextInt(this.f - this.g) + random.nextInt(this.f - this.g)) / 2) && n2 == (cfr_renamed_1 += (random.nextInt(this.f - this.g) + random.nextInt(this.f - this.g)) / 2)) {
            if (this.c.v().a(new cj(cfr_renamed_17 * 16 + 8, 64, n2 * 16 + 8), null) != ady.N) {
                return false;
            }
            boolean bl2 = this.c.v().a(cfr_renamed_17 * 16 + 8, n2 * 16 + 8, 29, d);
            if (bl2) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected aqu b(int n2, int n3) {
        return new a(this.c, this.b, n2, n3);
    }

    public List<ady.c> b() {
        return h;
    }

    static {
        h.add(new ady.c(vt.class, 1, 2, 4));
    }

    public static class a
    extends aqu {
        private Set<adg> c = Sets.newHashSet();
        private boolean d;

        public a() {
        }

        public a(adm adm2, Random random, int n2, int n3) {
            super(n2, n3);
            this.b(adm2, random, n2, n3);
        }

        private void b(adm adm2, Random random, int n2, int n3) {
            random.setSeed(adm2.J());
            long l2 = random.nextLong();
            cfr_renamed_1 = random.nextLong();
            cfr_renamed_1 = (long)n2 * l2;
            cfr_renamed_1 = (long)n3 * cfr_renamed_1;
            random.setSeed(cfr_renamed_1 ^ cfr_renamed_1 ^ adm2.J());
            int cfr_renamed_0 = n2 * 16 + 8 - 29;
            int cfr_renamed_2 = n3 * 16 + 8 - 29;
            cq cfr_renamed_4 = cq.c.a.a(random);
            this.a.add(new aql.h(random, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4));
            this.c();
            this.d = true;
        }

        @Override
        public void a(adm adm2, Random random, aqe aqe2) {
            if (!this.d) {
                this.a.clear();
                this.b(adm2, random, this.e(), this.f());
            }
            super.a(adm2, random, aqe2);
        }

        @Override
        public boolean a(adg adg2) {
            if (this.c.contains(adg2)) {
                return false;
            }
            return super.a(adg2);
        }

        @Override
        public void b(adg adg2) {
            super.b(adg2);
            this.c.add(adg2);
        }

        @Override
        public void a(dn dn22) {
            dn dn22;
            super.a(dn22);
            du du2 = new du();
            for (adg adg2 : this.c) {
                dn dn3 = new dn();
                dn3.a("X", adg2.a);
                dn3.a("Z", adg2.b);
                du2.a(dn3);
            }
            dn22.a("Processed", du2);
        }

        @Override
        public void b(dn dn2) {
            super.b(dn2);
            if (dn2.b("Processed", 9)) {
                du du2 = dn2.c("Processed", 10);
                for (int i2 = 0; i2 < du2.c(); ++i2) {
                    dn dn3 = du2.b(i2);
                    this.c.add(new adg(dn3.f("X"), dn3.f("Z")));
                }
            }
        }
    }
}

