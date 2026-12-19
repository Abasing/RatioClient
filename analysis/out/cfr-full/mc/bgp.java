/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.lwjgl.util.vector.Vector3f
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.lwjgl.util.vector.Vector3f;

public class bgp {
    public static final List<String> a = Lists.newArrayList((Object[])new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"});

    public bgl a(bmh bmh2, bgl bgl2) {
        HashMap hashMap = Maps.newHashMap();
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (int i2 = 0; i2 < a.size() && bgl2.b(cfr_renamed_1 = a.get(i2)); ++i2) {
            String string = bgl2.c(cfr_renamed_1);
            hashMap.put(cfr_renamed_1, string);
            bmi cfr_renamed_2 = bmh2.a(new jy(string).toString());
            cfr_renamed_0.addAll(this.a(i2, cfr_renamed_1, cfr_renamed_2));
        }
        if (cfr_renamed_0.isEmpty()) {
            return null;
        }
        hashMap.put("particle", bgl2.b("particle") ? bgl2.c("particle") : (String)hashMap.get("layer0"));
        return new bgl(cfr_renamed_0, (Map<String, String>)hashMap, false, false, bgl2.g());
    }

    private List<bgh> a(int n2, String string, bmi bmi2) {
        HashMap hashMap = Maps.newHashMap();
        hashMap.put(cq.d, new bgi(null, n2, string, new bgk(new float[]{0.0f, 0.0f, 16.0f, 16.0f}, 0)));
        hashMap.put(cq.c, new bgi(null, n2, string, new bgk(new float[]{16.0f, 0.0f, 0.0f, 16.0f}, 0)));
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        cfr_renamed_0.add(new bgh(new Vector3f(0.0f, 0.0f, 7.5f), new Vector3f(16.0f, 16.0f, 8.5f), hashMap, null, true));
        cfr_renamed_0.addAll(this.a(bmi2, string, n2));
        return cfr_renamed_0;
    }

    private List<bgh> a(bmi bmi2, String string, int n2) {
        float f2 = bmi2.c();
        cfr_renamed_1 = bmi2.d();
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (a a2 : this.a(bmi2)) {
            float f3 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = 0.0f;
            cfr_renamed_1 = a2.b();
            cfr_renamed_1 = a2.c();
            cfr_renamed_1 = a2.d();
            b cfr_renamed_2 = a2.a();
            switch (cfr_renamed_2) {
                case a: {
                    f3 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = 16.0f / f2;
                    cfr_renamed_1 = 16.0f / (cfr_renamed_1 - 1.0f);
                    break;
                }
                case b: {
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    f3 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = 16.0f / f2;
                    cfr_renamed_1 = 16.0f / (cfr_renamed_1 - 1.0f);
                    break;
                }
                case c: {
                    f3 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = 16.0f / (f2 - 1.0f);
                    cfr_renamed_1 = 16.0f / cfr_renamed_1;
                    break;
                }
                case d: {
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    f3 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1;
                    cfr_renamed_1 = cfr_renamed_1 = cfr_renamed_1 + 1.0f;
                    cfr_renamed_1 = 16.0f / (f2 - 1.0f);
                    cfr_renamed_1 = 16.0f / cfr_renamed_1;
                }
            }
            cfr_renamed_1 = 16.0f / f2;
            cfr_renamed_1 = 16.0f / cfr_renamed_1;
            f3 *= cfr_renamed_1;
            cfr_renamed_1 *= cfr_renamed_1;
            cfr_renamed_1 *= cfr_renamed_1;
            cfr_renamed_1 *= cfr_renamed_1;
            cfr_renamed_1 = 16.0f - cfr_renamed_1;
            cfr_renamed_1 = 16.0f - cfr_renamed_1;
            HashMap cfr_renamed_4 = Maps.newHashMap();
            cfr_renamed_4.put(cfr_renamed_2.a(), new bgi(null, n2, string, new bgk(new float[]{cfr_renamed_1 *= cfr_renamed_1, cfr_renamed_1 *= cfr_renamed_1, cfr_renamed_1 *= cfr_renamed_1, cfr_renamed_1 *= cfr_renamed_1}, 0)));
            switch (cfr_renamed_2) {
                case a: {
                    cfr_renamed_0.add(new bgh(new Vector3f(f3, cfr_renamed_1, 7.5f), new Vector3f(cfr_renamed_1, cfr_renamed_1, 8.5f), cfr_renamed_4, null, true));
                    break;
                }
                case b: {
                    cfr_renamed_0.add(new bgh(new Vector3f(f3, cfr_renamed_1, 7.5f), new Vector3f(cfr_renamed_1, cfr_renamed_1, 8.5f), cfr_renamed_4, null, true));
                    break;
                }
                case c: {
                    cfr_renamed_0.add(new bgh(new Vector3f(f3, cfr_renamed_1, 7.5f), new Vector3f(f3, cfr_renamed_1, 8.5f), cfr_renamed_4, null, true));
                    break;
                }
                case d: {
                    cfr_renamed_0.add(new bgh(new Vector3f(cfr_renamed_1, cfr_renamed_1, 7.5f), new Vector3f(cfr_renamed_1, cfr_renamed_1, 8.5f), cfr_renamed_4, null, true));
                }
            }
        }
        return cfr_renamed_0;
    }

    private List<a> a(bmi bmi2) {
        int n2 = bmi2.c();
        cfr_renamed_1 = bmi2.d();
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (cfr_renamed_1 = 0; cfr_renamed_1 < bmi2.k(); ++cfr_renamed_1) {
            int[] nArray = bmi2.a(cfr_renamed_1)[0];
            for (int i2 = 0; i2 < cfr_renamed_1; ++i2) {
                for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
                    boolean bl2 = !this.a(nArray, cfr_renamed_1, i2, n2, cfr_renamed_1);
                    this.a(b.a, cfr_renamed_0, nArray, cfr_renamed_1, i2, n2, cfr_renamed_1, bl2);
                    this.a(b.b, cfr_renamed_0, nArray, cfr_renamed_1, i2, n2, cfr_renamed_1, bl2);
                    this.a(b.c, cfr_renamed_0, nArray, cfr_renamed_1, i2, n2, cfr_renamed_1, bl2);
                    this.a(b.d, cfr_renamed_0, nArray, cfr_renamed_1, i2, n2, cfr_renamed_1, bl2);
                }
            }
        }
        return cfr_renamed_0;
    }

    private void a(b b2, List<a> list, int[] nArray, int n2, int n3, int n4, int n5, boolean bl2) {
        boolean bl3 = cfr_renamed_1 = this.a(nArray, n2 + b2.b(), n3 + b2.c(), n4, n5) && bl2;
        if (cfr_renamed_1) {
            this.a(list, b2, n2, n3);
        }
    }

    private void a(List<a> list, b b2, int n2, int n3) {
        a a2 = null;
        for (a a3 : list) {
            if (a3.a() != b2) continue;
            int n4 = cfr_renamed_1 = b2.d() ? n3 : n2;
            if (a3.d() != cfr_renamed_1) continue;
            a2 = a3;
            break;
        }
        int cfr_renamed_0 = b2.d() ? n3 : n2;
        int n5 = cfr_renamed_1 = b2.d() ? n2 : n3;
        if (a2 == null) {
            list.add(new a(b2, cfr_renamed_1, cfr_renamed_0));
        } else {
            a2.a(cfr_renamed_1);
        }
    }

    private boolean a(int[] nArray, int n2, int n3, int n4, int n5) {
        if (n2 < 0 || n3 < 0 || n2 >= n4 || n3 >= n5) {
            return true;
        }
        return (nArray[n3 * n4 + n2] >> 24 & 0xFF) == 0;
    }

    static class a {
        private final b a;
        private int b;
        private int c;
        private final int d;

        public a(b b2, int n2, int n3) {
            this.a = b2;
            this.b = n2;
            this.c = n2;
            this.d = n3;
        }

        public void a(int n2) {
            if (n2 < this.b) {
                this.b = n2;
            } else if (n2 > this.c) {
                this.c = n2;
            }
        }

        public b a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }
    }

    static enum b {
        a(cq.b, 0, -1),
        b(cq.a, 0, 1),
        c(cq.f, -1, 0),
        d(cq.e, 1, 0);

        private final cq e;
        private final int f;
        private final int g;

        private b(cq cq2, int n3, int n4) {
            this.e = cq2;
            this.f = n3;
            this.g = n4;
        }

        public cq a() {
            return this.e;
        }

        public int b() {
            return this.f;
        }

        public int c() {
            return this.g;
        }

        private boolean d() {
            return this == b || this == a;
        }
    }
}

