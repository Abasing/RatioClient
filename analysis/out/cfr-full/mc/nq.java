/*
 * Decompiled with CFR 0.152.
 */
public class nq<V> {
    private transient a<V>[] a = new a[4096];
    private transient int b;
    private int c = this.a.length - 1;
    private int d = 3072;
    private final float e;
    private volatile transient int f;

    public nq() {
        this.e = 0.75f;
    }

    private static int g(long l2) {
        return nq.a((int)(l2 ^ l2 >>> 32));
    }

    private static int a(int n2) {
        n2 ^= n2 >>> 20 ^ n2 >>> 12;
        return n2 ^ n2 >>> 7 ^ n2 >>> 4;
    }

    private static int a(int n2, int n3) {
        return n2 & n3;
    }

    public int a() {
        return this.b;
    }

    public V a(long l2) {
        int n2 = nq.g(l2);
        a<V> cfr_renamed_0 = this.a[nq.a(n2, this.c)];
        while (cfr_renamed_0 != null) {
            if (cfr_renamed_0.a == l2) {
                return cfr_renamed_0.b;
            }
            cfr_renamed_0 = cfr_renamed_0.c;
        }
        return null;
    }

    public boolean b(long l2) {
        return this.c(l2) != null;
    }

    final a<V> c(long l2) {
        int n2 = nq.g(l2);
        a<V> cfr_renamed_0 = this.a[nq.a(n2, this.c)];
        while (cfr_renamed_0 != null) {
            if (cfr_renamed_0.a == l2) {
                return cfr_renamed_0;
            }
            cfr_renamed_0 = cfr_renamed_0.c;
        }
        return null;
    }

    public void a(long l2, V v2) {
        int n2 = nq.g(l2);
        cfr_renamed_1 = nq.a(n2, this.c);
        a<V> cfr_renamed_0 = this.a[cfr_renamed_1];
        while (cfr_renamed_0 != null) {
            if (cfr_renamed_0.a == l2) {
                cfr_renamed_0.b = v2;
                return;
            }
            cfr_renamed_0 = cfr_renamed_0.c;
        }
        ++this.f;
        this.a(n2, l2, v2, cfr_renamed_1);
    }

    private void b(int n2) {
        a<V>[] aArray = this.a;
        int cfr_renamed_0 = aArray.length;
        if (cfr_renamed_0 == 0x40000000) {
            this.d = Integer.MAX_VALUE;
            return;
        }
        a[] cfr_renamed_2 = new a[n2];
        this.a(cfr_renamed_2);
        this.a = cfr_renamed_2;
        this.c = this.a.length - 1;
        this.d = (int)((float)n2 * this.e);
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
                int n3 = nq.a(a2.d, n2 - 1);
                a2.c = aArray[n3];
                aArray[n3] = a2;
            } while ((a2 = cfr_renamed_1) != null);
        }
    }

    public V d(long l2) {
        a<V> a2 = this.e(l2);
        return a2 == null ? null : (V)a2.b;
    }

    final a<V> e(long l2) {
        int n2 = nq.g(l2);
        cfr_renamed_1 = nq.a(n2, this.c);
        a<V> cfr_renamed_0 = cfr_renamed_1 = this.a[cfr_renamed_1];
        while (cfr_renamed_0 != null) {
            a a2 = cfr_renamed_0.c;
            if (cfr_renamed_0.a == l2) {
                ++this.f;
                --this.b;
                if (cfr_renamed_1 == cfr_renamed_0) {
                    this.a[cfr_renamed_1] = a2;
                } else {
                    cfr_renamed_1.c = a2;
                }
                return cfr_renamed_0;
            }
            cfr_renamed_1 = cfr_renamed_0;
            cfr_renamed_0 = a2;
        }
        return cfr_renamed_0;
    }

    private void a(int n2, long l2, V v2, int n3) {
        a<V> a2 = this.a[n3];
        this.a[n3] = new a<V>(n2, l2, v2, a2);
        if (this.b++ >= this.d) {
            this.b(2 * this.a.length);
        }
    }

    static class a<V> {
        final long a;
        V b;
        a<V> c;
        final int d;

        a(int n2, long l2, V v2, a<V> a2) {
            this.b = v2;
            this.c = a2;
            this.a = l2;
            this.d = n2;
        }

        public final long a() {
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
            Long cfr_renamed_0 = this.a();
            return (cfr_renamed_0 == (cfr_renamed_1 = Long.valueOf(a2.a())) || cfr_renamed_0 != null && ((Object)cfr_renamed_0).equals(cfr_renamed_1)) && ((cfr_renamed_1 = this.b()) == (cfr_renamed_1 = a2.b()) || cfr_renamed_1 != null && cfr_renamed_1.equals(cfr_renamed_1));
        }

        public final int hashCode() {
            return nq.g(this.a);
        }

        public final String toString() {
            return this.a() + "=" + this.b();
        }
    }
}

