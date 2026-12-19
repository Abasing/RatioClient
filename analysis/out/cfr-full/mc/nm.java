/*
 * Decompiled with CFR 0.152.
 */
public class nm<V> {
    private transient a<V>[] a = new a[16];
    private transient int b;
    private int c = 12;
    private final float d;

    public nm() {
        this.d = 0.75f;
    }

    private static int g(int n2) {
        n2 ^= n2 >>> 20 ^ n2 >>> 12;
        return n2 ^ n2 >>> 7 ^ n2 >>> 4;
    }

    private static int a(int n2, int n3) {
        return n2 & n3 - 1;
    }

    public V a(int n2) {
        cfr_renamed_1 = nm.g(n2);
        a<V> a2 = this.a[nm.a(cfr_renamed_1, this.a.length)];
        while (a2 != null) {
            if (a2.a == n2) {
                return a2.b;
            }
            a2 = a2.c;
        }
        return null;
    }

    public boolean b(int n2) {
        return this.c(n2) != null;
    }

    final a<V> c(int n2) {
        cfr_renamed_1 = nm.g(n2);
        a<V> a2 = this.a[nm.a(cfr_renamed_1, this.a.length)];
        while (a2 != null) {
            if (a2.a == n2) {
                return a2;
            }
            a2 = a2.c;
        }
        return null;
    }

    public void a(int n2, V v2) {
        int n3 = nm.g(n2);
        cfr_renamed_1 = nm.a(n3, this.a.length);
        a<V> cfr_renamed_0 = this.a[cfr_renamed_1];
        while (cfr_renamed_0 != null) {
            if (cfr_renamed_0.a == n2) {
                cfr_renamed_0.b = v2;
                return;
            }
            cfr_renamed_0 = cfr_renamed_0.c;
        }
        this.a(n3, n2, v2, cfr_renamed_1);
    }

    private void h(int n2) {
        a<V>[] aArray = this.a;
        int cfr_renamed_0 = aArray.length;
        if (cfr_renamed_0 == 0x40000000) {
            this.c = Integer.MAX_VALUE;
            return;
        }
        a[] cfr_renamed_2 = new a[n2];
        this.a(cfr_renamed_2);
        this.a = cfr_renamed_2;
        this.c = (int)((float)n2 * this.d);
    }

    private void a(a<V>[] aArray) {
        cfr_renamed_1 = this.a;
        int n2 = aArray.length;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1.length; ++cfr_renamed_1) {
            a<V> a2 = cfr_renamed_1[cfr_renamed_1];
            if (a2 == null) continue;
            cfr_renamed_1[cfr_renamed_1] = null;
            do {
                cfr_renamed_1 = a2.c;
                int n3 = nm.a(a2.d, n2);
                a2.c = aArray[n3];
                aArray[n3] = a2;
            } while ((a2 = cfr_renamed_1) != null);
        }
    }

    public V d(int n2) {
        a<V> a2 = this.e(n2);
        return a2 == null ? null : (V)a2.b;
    }

    final a<V> e(int n2) {
        cfr_renamed_1 = nm.g(n2);
        cfr_renamed_1 = nm.a(cfr_renamed_1, this.a.length);
        a<V> a2 = cfr_renamed_1 = this.a[cfr_renamed_1];
        while (a2 != null) {
            cfr_renamed_1 = a2.c;
            if (a2.a == n2) {
                --this.b;
                if (cfr_renamed_1 == a2) {
                    this.a[cfr_renamed_1] = cfr_renamed_1;
                } else {
                    cfr_renamed_1.c = cfr_renamed_1;
                }
                return a2;
            }
            cfr_renamed_1 = a2;
            a2 = cfr_renamed_1;
        }
        return a2;
    }

    public void c() {
        a<V>[] aArray = this.a;
        for (int i2 = 0; i2 < aArray.length; ++i2) {
            aArray[i2] = null;
        }
        this.b = 0;
    }

    private void a(int n2, int n3, V v2, int n4) {
        a<V> a2 = this.a[n4];
        this.a[n4] = new a<V>(n2, n3, v2, a2);
        if (this.b++ >= this.c) {
            this.h(2 * this.a.length);
        }
    }

    static class a<V> {
        final int a;
        V b;
        a<V> c;
        final int d;

        a(int n2, int n3, V v2, a<V> a2) {
            this.b = v2;
            this.c = a2;
            this.a = n3;
            this.d = n2;
        }

        public final int a() {
            return this.a;
        }

        public final V b() {
            return this.b;
        }

        public final boolean equals(Object object) {
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            Integer cfr_renamed_0 = this.a();
            return (cfr_renamed_0 == (cfr_renamed_1 = Integer.valueOf(a2.a())) || cfr_renamed_0 != null && ((Object)cfr_renamed_0).equals(cfr_renamed_1)) && ((cfr_renamed_1 = this.b()) == (cfr_renamed_1 = a2.b()) || cfr_renamed_1 != null && cfr_renamed_1.equals(cfr_renamed_1));
        }

        public final int hashCode() {
            return nm.g(this.a);
        }

        public final String toString() {
            return this.a() + "=" + this.b();
        }
    }
}

