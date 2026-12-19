/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aqi
extends aqq {
    private List<ady.c> d = Lists.newArrayList();

    public aqi() {
        this.d.add(new ady.c(vl.class, 10, 2, 3));
        this.d.add(new ady.c(vw.class, 5, 4, 4));
        this.d.add(new ady.c(wa.class, 10, 4, 4));
        this.d.add(new ady.c(vu.class, 3, 4, 4));
    }

    @Override
    public String a() {
        return "Fortress";
    }

    public List<ady.c> b() {
        return this.d;
    }

    @Override
    protected boolean a(int n2, int n3) {
        cfr_renamed_1 = n2 >> 4;
        cfr_renamed_1 = n3 >> 4;
        this.b.setSeed((long)(cfr_renamed_1 ^ cfr_renamed_1 << 4) ^ this.c.J());
        this.b.nextInt();
        if (this.b.nextInt(3) != 0) {
            return false;
        }
        if (n2 != (cfr_renamed_1 << 4) + 4 + this.b.nextInt(8)) {
            return false;
        }
        return n3 == (cfr_renamed_1 << 4) + 4 + this.b.nextInt(8);
    }

    @Override
    protected aqu b(int n2, int n3) {
        return new a(this.c, this.b, n2, n3);
    }

    public static class a
    extends aqu {
        public a() {
        }

        public a(adm adm2, Random random, int n2, int n3) {
            super(n2, n3);
            aqj.q q2 = new aqj.q(random, (n2 << 4) + 2, (n3 << 4) + 2);
            this.a.add(q2);
            q2.a(q2, this.a, random);
            List<aqt> cfr_renamed_0 = q2.e;
            while (!cfr_renamed_0.isEmpty()) {
                int n4 = random.nextInt(cfr_renamed_0.size());
                aqt cfr_renamed_2 = cfr_renamed_0.remove(n4);
                cfr_renamed_2.a(q2, this.a, random);
            }
            this.c();
            this.a(adm2, random, 48, 70);
        }
    }
}

