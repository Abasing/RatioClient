/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bmg
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  ns
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class bmf {
    private final int a;
    public final Set<a> b = Sets.newHashSetWithExpectedSize((int)256);
    private final List<b> c = Lists.newArrayListWithCapacity((int)256);
    private int d;
    private int e;
    private final int f;
    private final int g;
    private final boolean h;
    private final int i;

    public bmf(int n2, int n3, boolean bl2, int n4, int n5) {
        this.a = n5;
        this.f = n2;
        this.g = n3;
        this.h = bl2;
        this.i = n4;
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public void a(bmi bmi2) {
        a a2 = new a(bmi2, this.a);
        if (this.i > 0) {
            a2.a(this.i);
        }
        this.b.add(a2);
    }

    public void c() {
        a[] aArray = this.b.toArray(new a[this.b.size()]);
        Arrays.sort(aArray);
        for (a a2 : aArray) {
            if (this.a(a2)) continue;
            String string = String.format("Unable to fit: %s - size: %dx%d - Maybe try a lowerresolution resourcepack?", a2.a().i(), a2.a().c(), a2.a().d());
            throw new bmg(a2, string);
        }
        if (this.h) {
            this.d = ns.b((int)this.d);
            this.e = ns.b((int)this.e);
        }
    }

    public List<bmi> d() {
        ArrayList arrayList = Lists.newArrayList();
        for (b object : this.c) {
            object.a(arrayList);
        }
        ArrayList arrayList2 = Lists.newArrayList();
        for (b b2 : arrayList) {
            a a2 = b2.a();
            bmi bmi2 = a2.a();
            bmi2.a(this.d, this.e, b2.b(), b2.c(), a2.e());
            arrayList2.add(bmi2);
        }
        return arrayList2;
    }

    private static int b(int n2, int n3) {
        return (n2 >> n3) + ((n2 & (1 << n3) - 1) == 0 ? 0 : 1) << n3;
    }

    private boolean a(a a2) {
        for (int i2 = 0; i2 < this.c.size(); ++i2) {
            if (this.c.get(i2).a(a2)) {
                return true;
            }
            a2.d();
            if (this.c.get(i2).a(a2)) {
                return true;
            }
            a2.d();
        }
        return this.b(a2);
    }

    private boolean b(a a2) {
        b b2;
        boolean bl2;
        int n2;
        int n3;
        boolean bl3;
        int n4 = Math.min(a2.b(), a2.c());
        boolean bl4 = bl3 = this.d == 0 && this.e == 0;
        if (this.h) {
            boolean bl5;
            boolean bl6;
            n3 = ns.b((int)this.d);
            n2 = ns.b((int)this.e);
            int n5 = ns.b((int)(this.d + n4));
            int n6 = ns.b((int)(this.e + n4));
            boolean bl7 = n5 <= this.f;
            boolean bl8 = bl6 = n6 <= this.g;
            if (!bl7 && !bl6) {
                return false;
            }
            boolean bl9 = n3 != n5;
            boolean bl10 = bl5 = n2 != n6;
            bl2 = bl9 ^ bl5 ? !bl9 : bl7 && n3 <= n2;
        } else {
            n3 = this.d + n4 <= this.f ? 1 : 0;
            int n7 = n2 = this.e + n4 <= this.g ? 1 : 0;
            if (n3 == 0 && n2 == 0) {
                return false;
            }
            bl2 = n3 != 0 && (bl3 || this.d <= this.e);
        }
        n3 = Math.max(a2.b(), a2.c());
        if (ns.b((int)((bl2 ? this.e : this.d) + n3)) > (bl2 ? this.g : this.f)) {
            return false;
        }
        if (bl2) {
            if (a2.b() > a2.c()) {
                a2.d();
            }
            if (this.e == 0) {
                this.e = a2.c();
            }
            b2 = new b(this.d, 0, a2.b(), this.e);
            this.d += a2.b();
        } else {
            b2 = new b(0, this.e, this.d, a2.c());
            this.e += a2.c();
        }
        b2.a(a2);
        this.c.add(b2);
        return true;
    }

    public static class b {
        private final int a;
        private final int b;
        private final int c;
        private final int d;
        private List<b> e;
        private a f;

        public b(int n2, int n3, int n4, int n5) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = n5;
        }

        public a a() {
            return this.f;
        }

        public int b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public boolean a(a a2) {
            b b2;
            int n2 = a2.b();
            int n3 = a2.c();
            ArrayDeque<b> arrayDeque = new ArrayDeque<b>();
            arrayDeque.push(this);
            while ((b2 = (b)arrayDeque.poll()) != null) {
                if (b2.f != null || n2 > b2.c || n3 > b2.d) continue;
                if (n2 == b2.c && n3 == b2.d) {
                    b2.f = a2;
                    return true;
                }
                if (b2.e == null) {
                    b2.e = Lists.newArrayListWithCapacity((int)1);
                    b2.e.add(new b(b2.a, b2.b, n2, n3));
                    int n4 = b2.c - n2;
                    int n5 = b2.d - n3;
                    if (n5 > 0 && n4 > 0) {
                        int n6;
                        int n7 = Math.max(b2.d, n4);
                        if (n7 >= (n6 = Math.max(b2.c, n5))) {
                            b2.e.add(new b(b2.a, b2.b + n3, n2, n5));
                            b2.e.add(new b(b2.a + n2, b2.b, n4, b2.d));
                        } else {
                            b2.e.add(new b(b2.a + n2, b2.b, n4, n3));
                            b2.e.add(new b(b2.a, b2.b + n3, b2.c, n5));
                        }
                    } else if (n4 == 0) {
                        b2.e.add(new b(b2.a, b2.b + n3, n2, n5));
                    } else if (n5 == 0) {
                        b2.e.add(new b(b2.a + n2, b2.b, n4, n3));
                    }
                }
                arrayDeque.addAll(b2.e);
            }
            return false;
        }

        public void a(List<b> list) {
            if (this.f != null) {
                list.add(this);
            } else if (this.e != null) {
                for (b b2 : this.e) {
                    b2.a(list);
                }
            }
        }

        public String toString() {
            return "Slot{originX=" + this.a + ", originY=" + this.b + ", width=" + this.c + ", height=" + this.d + ", texture=" + this.f + ", subSlots=" + this.e + '}';
        }
    }

    public static class a
    implements Comparable<a> {
        private final bmi a;
        private final int b;
        private final int c;
        private final int d;
        private boolean e;
        private float f = 1.0f;

        public a(bmi bmi2, int n2) {
            this.a = bmi2;
            this.b = bmi2.c();
            this.c = bmi2.d();
            this.d = n2;
            this.e = bmf.b(this.c, n2) > bmf.b(this.b, n2);
        }

        public bmi a() {
            return this.a;
        }

        public int b() {
            return this.e ? bmf.b((int)((float)this.c * this.f), this.d) : bmf.b((int)((float)this.b * this.f), this.d);
        }

        public int c() {
            return this.e ? bmf.b((int)((float)this.b * this.f), this.d) : bmf.b((int)((float)this.c * this.f), this.d);
        }

        public void d() {
            this.e = !this.e;
        }

        public boolean e() {
            return this.e;
        }

        public void a(int n2) {
            if (this.b > n2 && this.c > n2) {
                this.f = (float)n2 / (float)Math.min(this.b, this.c);
            }
        }

        public String toString() {
            return "Holder{width=" + this.b + ", height=" + this.c + '}';
        }

        public int a(a a2) {
            int n2;
            if (this.c() == a2.c()) {
                if (this.b() == a2.b()) {
                    if (this.a.i() == null) {
                        return a2.a.i() == null ? 0 : -1;
                    }
                    return this.a.i().compareTo(a2.a.i());
                }
                n2 = this.b() < a2.b() ? 1 : -1;
            } else {
                n2 = this.c() < a2.c() ? 1 : -1;
            }
            return n2;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return this.a((a)object);
        }
    }
}

