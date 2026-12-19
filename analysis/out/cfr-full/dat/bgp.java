/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgh
 *  bgi
 *  bgj
 *  bgk
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  jy
 *  org.lwjgl.util.vector.Vector3f
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.R;
import org.lwjgl.util.vector.Vector3f;

public class bgp {
    public static final List<String> a = Lists.newArrayList((Object[])new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"});

    public bgl a(bmh bmh2, bgl bgl2) {
        HashMap hashMap = Maps.newHashMap();
        ArrayList arrayList = Lists.newArrayList();
        if (!R.doItemStitching(bmh2, bgl2, arrayList, hashMap) || arrayList.isEmpty()) {
            String string;
            for (int i2 = 0; i2 < a.size() && bgl2.b(string = a.get(i2)); ++i2) {
                String string2 = bgl2.c(string);
                hashMap.put(string, string2);
                bmi bmi2 = bmh2.a(new jy(string2).toString());
                arrayList.addAll(this.a(i2, string, bmi2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        hashMap.put("particle", bgl2.b("particle") ? bgl2.c("particle") : (String)hashMap.get("layer0"));
        return new bgl(arrayList, (Map<String, String>)hashMap, false, false, bgl2.g());
    }

    private List<bgh> a(int n2, String string, bmi bmi2) {
        HashMap hashMap = Maps.newHashMap();
        hashMap.put(cq.d, new bgi((cq)null, n2, string, new bgk(new float[]{0.0f, 0.0f, 16.0f, 16.0f}, 0)));
        hashMap.put(cq.c, new bgi((cq)null, n2, string, new bgk(new float[]{16.0f, 0.0f, 0.0f, 16.0f}, 0)));
        ArrayList arrayList = Lists.newArrayList();
        arrayList.add(new bgh(new Vector3f(0.0f, 0.0f, 7.5f), new Vector3f(16.0f, 16.0f, 8.5f), (Map)hashMap, (bgj)null, true));
        arrayList.addAll(this.a(bmi2, string, n2));
        return arrayList;
    }

    private List<bgh> a(bmi bmi2, String string, int n2) {
        float f2 = bmi2.c();
        float f3 = bmi2.d();
        ArrayList arrayList = Lists.newArrayList();
        for (a a2 : this.a(bmi2)) {
            float f4 = 0.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            float f7 = 0.0f;
            float f8 = 0.0f;
            float f9 = 0.0f;
            float f10 = 0.0f;
            float f11 = 0.0f;
            float f12 = 0.0f;
            float f13 = 0.0f;
            float f14 = a2.b();
            float f15 = a2.c();
            float f16 = a2.d();
            b b2 = a2.a();
            switch (b2) {
                case a: {
                    f8 = f14;
                    f4 = f14;
                    f6 = f9 = f15 + 1.0f;
                    f10 = f16;
                    f5 = f16;
                    f11 = f16;
                    f7 = f16;
                    f12 = 16.0f / f2;
                    f13 = 16.0f / (f3 - 1.0f);
                    break;
                }
                case b: {
                    f11 = f16;
                    f10 = f16;
                    f8 = f14;
                    f4 = f14;
                    f6 = f9 = f15 + 1.0f;
                    f5 = f16 + 1.0f;
                    f7 = f16 + 1.0f;
                    f12 = 16.0f / f2;
                    f13 = 16.0f / (f3 - 1.0f);
                    break;
                }
                case c: {
                    f8 = f16;
                    f4 = f16;
                    f9 = f16;
                    f6 = f16;
                    f11 = f14;
                    f5 = f14;
                    f7 = f10 = f15 + 1.0f;
                    f12 = 16.0f / (f2 - 1.0f);
                    f13 = 16.0f / f3;
                    break;
                }
                case d: {
                    f9 = f16;
                    f8 = f16;
                    f4 = f16 + 1.0f;
                    f6 = f16 + 1.0f;
                    f11 = f14;
                    f5 = f14;
                    f7 = f10 = f15 + 1.0f;
                    f12 = 16.0f / (f2 - 1.0f);
                    f13 = 16.0f / f3;
                }
            }
            float f17 = 16.0f / f2;
            float f18 = 16.0f / f3;
            f4 *= f17;
            f6 *= f17;
            f5 *= f18;
            f7 *= f18;
            f5 = 16.0f - f5;
            f7 = 16.0f - f7;
            HashMap hashMap = Maps.newHashMap();
            hashMap.put(b2.a(), new bgi((cq)null, n2, string, new bgk(new float[]{f8 *= f12, f10 *= f13, f9 *= f12, f11 *= f13}, 0)));
            switch (b2) {
                case a: {
                    arrayList.add(new bgh(new Vector3f(f4, f5, 7.5f), new Vector3f(f6, f5, 8.5f), (Map)hashMap, (bgj)null, true));
                    break;
                }
                case b: {
                    arrayList.add(new bgh(new Vector3f(f4, f7, 7.5f), new Vector3f(f6, f7, 8.5f), (Map)hashMap, (bgj)null, true));
                    break;
                }
                case c: {
                    arrayList.add(new bgh(new Vector3f(f4, f5, 7.5f), new Vector3f(f4, f7, 8.5f), (Map)hashMap, (bgj)null, true));
                    break;
                }
                case d: {
                    arrayList.add(new bgh(new Vector3f(f6, f5, 7.5f), new Vector3f(f6, f7, 8.5f), (Map)hashMap, (bgj)null, true));
                }
            }
        }
        return arrayList;
    }

    private List<a> a(bmi bmi2) {
        int n2 = bmi2.c();
        int n3 = bmi2.d();
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < bmi2.k(); ++i2) {
            int[] nArray = bmi2.a(i2)[0];
            for (int i3 = 0; i3 < n3; ++i3) {
                for (int i4 = 0; i4 < n2; ++i4) {
                    boolean bl2 = !this.a(nArray, i4, i3, n2, n3);
                    this.a(b.a, arrayList, nArray, i4, i3, n2, n3, bl2);
                    this.a(b.b, arrayList, nArray, i4, i3, n2, n3, bl2);
                    this.a(b.c, arrayList, nArray, i4, i3, n2, n3, bl2);
                    this.a(b.d, arrayList, nArray, i4, i3, n2, n3, bl2);
                }
            }
        }
        return arrayList;
    }

    private void a(b b2, List<a> list, int[] nArray, int n2, int n3, int n4, int n5, boolean bl2) {
        boolean bl3;
        boolean bl4 = bl3 = this.a(nArray, n2 + b2.b(), n3 + b2.c(), n4, n5) && bl2;
        if (bl3) {
            this.a(list, b2, n2, n3);
        }
    }

    private void a(List<a> list, b b2, int n2, int n3) {
        int n4;
        a a2 = null;
        for (a a3 : list) {
            int n5;
            if (a3.a() != b2) continue;
            int n6 = n5 = b2.d() ? n3 : n2;
            if (a3.d() != n5) continue;
            a2 = a3;
            break;
        }
        int n7 = b2.d() ? n3 : n2;
        int n8 = n4 = b2.d() ? n2 : n3;
        if (a2 == null) {
            list.add(new a(b2, n4, n7));
        } else {
            a2.a(n4);
        }
    }

    private boolean a(int[] nArray, int n2, int n3, int n4, int n5) {
        return n2 >= 0 && n3 >= 0 && n2 < n4 && n3 < n5 ? (nArray[n3 * n4 + n2] >> 24 & 0xFF) == 0 : true;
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
}

