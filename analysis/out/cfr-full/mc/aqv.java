/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class aqv
extends aqq {
    public static final List<ady> d = Arrays.asList(ady.q, ady.r, ady.Y);
    private int f;
    private int g = 32;
    private int h = 8;

    public aqv() {
    }

    public aqv(Map<String, String> map) {
        this();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().equals("size")) {
                this.f = ns.a(entry.getValue(), this.f, 0);
                continue;
            }
            if (!entry.getKey().equals("distance")) continue;
            this.g = ns.a(entry.getValue(), this.g, this.h + 1);
        }
    }

    @Override
    public String a() {
        return "Village";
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
        Random random = this.c.a(cfr_renamed_1, cfr_renamed_1, 10387312);
        cfr_renamed_1 *= this.g;
        cfr_renamed_1 *= this.g;
        int cfr_renamed_17 = cfr_renamed_1;
        n2 = n3;
        return cfr_renamed_17 == (cfr_renamed_1 += random.nextInt(this.g - this.h)) && n2 == (cfr_renamed_1 += random.nextInt(this.g - this.h)) && (cfr_renamed_1 = this.c.v().a(cfr_renamed_17 * 16 + 8, n2 * 16 + 8, 0, d));
    }

    @Override
    protected aqu b(int n2, int n3) {
        return new a(this.c, this.b, n2, n3, this.f);
    }

    public static class a
    extends aqu {
        private boolean c;

        public a() {
        }

        public a(adm adm2, Random random, int n2, int n3, int n4) {
            super(n2, n3);
            int n5;
            List<aqw.e> list = aqw.a(random, n4);
            aqw.k cfr_renamed_0 = new aqw.k(adm2.v(), 0, random, (n2 << 4) + 2, (n3 << 4) + 2, list, n4);
            this.a.add(cfr_renamed_0);
            cfr_renamed_0.a(cfr_renamed_0, this.a, random);
            List<aqt> cfr_renamed_2 = cfr_renamed_0.g;
            List<aqt> cfr_renamed_4 = cfr_renamed_0.f;
            while (!cfr_renamed_2.isEmpty() || !cfr_renamed_4.isEmpty()) {
                Object cfr_renamed_5;
                if (cfr_renamed_2.isEmpty()) {
                    n5 = random.nextInt(cfr_renamed_4.size());
                    cfr_renamed_5 = cfr_renamed_4.remove(n5);
                    ((aqt)cfr_renamed_5).a(cfr_renamed_0, this.a, random);
                    continue;
                }
                n5 = random.nextInt(cfr_renamed_2.size());
                cfr_renamed_5 = cfr_renamed_2.remove(n5);
                ((aqt)cfr_renamed_5).a(cfr_renamed_0, this.a, random);
            }
            this.c();
            n5 = 0;
            for (aqt aqt2 : this.a) {
                if (aqt2 instanceof aqw.o) continue;
                ++n5;
            }
            this.c = n5 > 2;
        }

        @Override
        public boolean d() {
            return this.c;
        }

        @Override
        public void a(dn dn2) {
            super.a(dn2);
            dn2.a("Valid", this.c);
        }

        @Override
        public void b(dn dn2) {
            super.b(dn2);
            this.c = dn2.n("Valid");
        }
    }
}

