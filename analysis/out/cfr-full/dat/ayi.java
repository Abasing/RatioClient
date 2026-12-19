/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  awd
 *  awd$a
 *  bnq
 *  org.apache.commons.lang3.ArrayUtils
 */
import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.D;
import net.badlion.a.db;
import net.badlion.a.gk;
import org.apache.commons.lang3.ArrayUtils;

public class ayi
extends awd {
    private final ayj u;
    private final ave v;
    private final awd.a[] w;
    private int x = 0;

    public ayi(ayj ayj2, ave ave2) {
        super(ave2, ayj2.l, ayj2.m, 63, ayj2.m - 32, 20);
        int n2;
        String string;
        this.u = ayj2;
        this.v = ave2;
        avb[] avbArray = (avb[])ArrayUtils.clone((Object[])ave2.t.ax);
        gk[] gkArray = db.jI.lZ();
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Arrays.sort(avbArray);
        boolean bl2 = false;
        String string2 = null;
        for (avb object : avbArray) {
            string = object.e();
            if (!string.equals(string2)) {
                string2 = string;
                arrayList.add(new a(string));
            }
            if ((n2 = ave2.k.a(bnq.a((String)object.g(), (Object[])new Object[0]))) > this.x) {
                this.x = n2;
            }
            arrayList.add(new b(object));
        }
        for (gk gk2 : gkArray) {
            string = gk2.cI();
            if (!string.equals(string2)) {
                string2 = string;
                arrayList.add(new a(string));
            }
            arrayList.add(new b((D)gk2));
            n2 = ave2.k.a(gk2.getTitle());
            if (n2 <= this.x) continue;
            this.x = n2;
        }
        this.w = arrayList.toArray(new awd.a[0]);
    }

    protected int b() {
        return this.w.length;
    }

    public awd.a b(int n2) {
        return this.w[n2];
    }

    protected int d() {
        return super.d() + 15;
    }

    public int c() {
        return super.c() + 32;
    }

    public class b
    implements awd.a {
        private final avb b;
        private final String c;
        private final avs d;
        private final avs e;

        private b(avb avb2) {
            this.b = avb2;
            this.c = bnq.a((String)avb2.g(), (Object[])new Object[0]);
            this.d = new avs(0, 0, 0, 75, 20, bnq.a((String)avb2.g(), (Object[])new Object[0]));
            this.e = new avs(0, 0, 0, 50, 20, bnq.a((String)"controls.reset", (Object[])new Object[0]));
        }

        public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2) {
            boolean bl3 = ((ayi)ayi.this).u.f == this.b;
            ((ayi)ayi.this).v.k.a(this.c, n3 + 90 - ayi.this.x, n4 + n6 / 2 - ((ayi)ayi.this).v.k.a / 2, 0xFFFFFF);
            this.e.h = n3 + 190;
            this.e.i = n4;
            this.e.l = this.b.i() != this.b.h();
            this.e.a(ayi.this.v, n7, n8);
            this.d.h = n3 + 105;
            this.d.i = n4;
            this.d.j = avh.c(this.b.i());
            boolean bl4 = false;
            if (this.b.i() != 0) {
                for (avb avb2 : ((ayi)ayi.this).v.t.ax) {
                    if (avb2 == this.b || avb2.i() != this.b.i()) continue;
                    bl4 = true;
                    break;
                }
            }
            boolean bl5 = bl4 = bl4 || db.jI.c(this.b.i(), this.b);
            if (bl3) {
                this.d.j = a.p + "> " + a.o + this.d.j + a.p + " <";
            } else if (bl4) {
                this.d.j = a.m + this.d.j + a.p;
            }
            this.d.a(ayi.this.v, n7, n8);
        }

        public boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
            if (this.d.c(ayi.this.v, n3, n4)) {
                ((ayi)ayi.this).u.f = this.b;
                return true;
            }
            if (this.e.c(ayi.this.v, n3, n4)) {
                db.minecraft.getGameSettings().y(this.b);
                return true;
            }
            return false;
        }

        public void b(int n2, int n3, int n4, int n5, int n6, int n7) {
            this.d.a(n3, n4);
            this.e.a(n3, n4);
        }

        public void a(int n2, int n3, int n4) {
        }
    }

    public class a
    implements awd.a {
        private final String b;
        private final int c;

        public a(String string) {
            this.b = bnq.a((String)string, (Object[])new Object[0]);
            this.c = ((ayi)ayi.this).v.k.a(this.b);
        }

        public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2) {
            ((ayi)ayi.this).v.k.a(this.b, ((ayi)ayi.this).v.m.l / 2 - this.c / 2, n4 + n6 - ((ayi)ayi.this).v.k.a - 1, 0xFFFFFF);
        }

        public boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
            return false;
        }

        public void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        }

        public void a(int n2, int n3, int n4) {
        }
    }
}

