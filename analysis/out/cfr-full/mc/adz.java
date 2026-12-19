/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class adz {
    private final aec a;
    private long b;
    private nq<a> c = new nq();
    private List<a> d = Lists.newArrayList();

    public adz(aec aec2) {
        this.a = aec2;
    }

    public a a(int n2, int n3) {
        long l2 = (long)(n2 >>= 4) & 0xFFFFFFFFL | ((long)(n3 >>= 4) & 0xFFFFFFFFL) << 32;
        a cfr_renamed_0 = this.c.a(l2);
        if (cfr_renamed_0 == null) {
            cfr_renamed_0 = new a(n2, n3);
            this.c.a(l2, cfr_renamed_0);
            this.d.add(cfr_renamed_0);
        }
        cfr_renamed_0.e = MinecraftServer.az();
        return cfr_renamed_0;
    }

    public ady a(int n2, int n3, ady ady2) {
        cfr_renamed_1 = this.a(n2, n3).a(n2, n3);
        if (cfr_renamed_1 == null) {
            return ady2;
        }
        return cfr_renamed_1;
    }

    public void a() {
        long l2 = MinecraftServer.az();
        cfr_renamed_1 = l2 - this.b;
        if (cfr_renamed_1 > 7500L || cfr_renamed_1 < 0L) {
            this.b = l2;
            for (int i2 = 0; i2 < this.d.size(); ++i2) {
                a a2 = this.d.get(i2);
                long cfr_renamed_0 = l2 - a2.e;
                if (cfr_renamed_0 <= 30000L && cfr_renamed_0 >= 0L) continue;
                this.d.remove(i2--);
                long cfr_renamed_2 = (long)a2.c & 0xFFFFFFFFL | ((long)a2.d & 0xFFFFFFFFL) << 32;
                this.c.d(cfr_renamed_2);
            }
        }
    }

    public ady[] c(int n2, int n3) {
        return this.a((int)n2, (int)n3).b;
    }

    public class a {
        public float[] a = new float[256];
        public ady[] b = new ady[256];
        public int c;
        public int d;
        public long e;

        public a(int n2, int n3) {
            this.c = n2;
            this.d = n3;
            adz.this.a.a(this.a, n2 << 4, n3 << 4, 16, 16);
            adz.this.a.a(this.b, n2 << 4, n3 << 4, 16, 16, false);
        }

        public ady a(int n2, int n3) {
            return this.b[n2 & 0xF | (n3 & 0xF) << 4];
        }
    }
}

