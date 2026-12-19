/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class avt
extends avp {
    private static final Logger a = LogManager.getLogger();
    private final ave f;
    private final List<String> g = Lists.newArrayList();
    private final List<ava> h = Lists.newArrayList();
    private final List<ava> i = Lists.newArrayList();
    private int j;
    private boolean k;

    public avt(ave ave2) {
        this.f = ave2;
    }

    public void a(int n2) {
        int cfr_renamed_9;
        int cfr_renamed_8;
        int n3;
        if (this.f.t.m == wn.b.c) {
            return;
        }
        cfr_renamed_1 = this.i();
        boolean bl2 = false;
        int cfr_renamed_0 = 0;
        int cfr_renamed_2 = this.i.size();
        float cfr_renamed_4 = this.f.t.q * 0.9f + 0.1f;
        if (cfr_renamed_2 <= 0) {
            return;
        }
        if (this.e()) {
            bl2 = true;
        }
        float cfr_renamed_5 = this.h();
        int cfr_renamed_6 = ns.f((float)this.f() / cfr_renamed_5);
        bfl.E();
        bfl.b(2.0f, 20.0f, 0.0f);
        bfl.a(cfr_renamed_5, cfr_renamed_5, 1.0f);
        for (n3 = 0; n3 + this.j < this.i.size() && n3 < cfr_renamed_1; ++n3) {
            ava ava2 = this.i.get(n3 + this.j);
            if (ava2 == null || (cfr_renamed_1 = n2 - ava2.b()) >= 200 && !bl2) continue;
            double cfr_renamed_7 = (double)cfr_renamed_1 / 200.0;
            cfr_renamed_7 = 1.0 - cfr_renamed_7;
            cfr_renamed_7 *= 10.0;
            cfr_renamed_7 = ns.a(cfr_renamed_7, 0.0, 1.0);
            cfr_renamed_7 *= cfr_renamed_7;
            cfr_renamed_8 = (int)(255.0 * cfr_renamed_7);
            if (bl2) {
                cfr_renamed_8 = 255;
            }
            cfr_renamed_8 = (int)((float)cfr_renamed_8 * cfr_renamed_4);
            ++cfr_renamed_0;
            if (cfr_renamed_8 <= 3) continue;
            cfr_renamed_9 = 0;
            int cfr_renamed_10 = -n3 * 9;
            avt.a(cfr_renamed_9, cfr_renamed_10 - 9, cfr_renamed_9 + cfr_renamed_6 + 4, cfr_renamed_10, cfr_renamed_8 / 2 << 24);
            String cfr_renamed_11 = ava2.a().d();
            bfl.l();
            this.f.k.a(cfr_renamed_11, (float)cfr_renamed_9, (float)(cfr_renamed_10 - 8), 0xFFFFFF + (cfr_renamed_8 << 24));
            bfl.c();
            bfl.k();
        }
        if (bl2) {
            n3 = this.f.k.a;
            bfl.b(-3.0f, 0.0f, 0.0f);
            cfr_renamed_1 = cfr_renamed_2 * n3 + cfr_renamed_2;
            cfr_renamed_1 = cfr_renamed_0 * n3 + cfr_renamed_0;
            cfr_renamed_1 = this.j * cfr_renamed_1 / cfr_renamed_2;
            cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 / cfr_renamed_1;
            if (cfr_renamed_1 != cfr_renamed_1) {
                cfr_renamed_8 = cfr_renamed_1 > 0 ? 170 : 96;
                cfr_renamed_9 = this.k ? 0xCC3333 : 0x3333AA;
                avt.a(0, -cfr_renamed_1, 2, -cfr_renamed_1 - cfr_renamed_1, cfr_renamed_9 + (cfr_renamed_8 << 24));
                avt.a(2, -cfr_renamed_1, 1, -cfr_renamed_1 - cfr_renamed_1, 0xCCCCCC + (cfr_renamed_8 << 24));
            }
        }
        bfl.F();
    }

    public void a() {
        this.i.clear();
        this.h.clear();
        this.g.clear();
    }

    public void a(eu eu2) {
        this.a(eu2, 0);
    }

    public void a(eu eu2, int n2) {
        this.a(eu2, n2, this.f.q.e(), false);
        a.info("[CHAT] " + eu2.c());
    }

    private void a(eu eu2, int n2, int n3, boolean bl22) {
        boolean bl22;
        if (n2 != 0) {
            this.c(n2);
        }
        int n4 = ns.d((float)this.f() / this.h());
        List<eu> cfr_renamed_0 = avu.a(eu2, n4, this.f.k, false, false);
        boolean cfr_renamed_2 = this.e();
        for (eu eu3 : cfr_renamed_0) {
            if (cfr_renamed_2 && this.j > 0) {
                this.k = true;
                this.b(1);
            }
            this.i.add(0, new ava(n3, eu3, n2));
        }
        while (this.i.size() > 100) {
            this.i.remove(this.i.size() - 1);
        }
        if (!bl22) {
            this.h.add(0, new ava(n3, eu2, n2));
            while (this.h.size() > 100) {
                this.h.remove(this.h.size() - 1);
            }
        }
    }

    public void b() {
        this.i.clear();
        this.d();
        for (int i2 = this.h.size() - 1; i2 >= 0; --i2) {
            ava ava2 = this.h.get(i2);
            this.a(ava2.a(), ava2.c(), ava2.b(), true);
        }
    }

    public List<String> c() {
        return this.g;
    }

    public void a(String string) {
        if (this.g.isEmpty() || !this.g.get(this.g.size() - 1).equals(string)) {
            this.g.add(string);
        }
    }

    public void d() {
        this.j = 0;
        this.k = false;
    }

    public void b(int n2) {
        this.j += n2;
        cfr_renamed_1 = this.i.size();
        if (this.j > cfr_renamed_1 - this.i()) {
            this.j = cfr_renamed_1 - this.i();
        }
        if (this.j <= 0) {
            this.j = 0;
            this.k = false;
        }
    }

    public eu a(int n2, int n3) {
        if (!this.e()) {
            return null;
        }
        avr avr2 = new avr(this.f);
        int cfr_renamed_0 = avr2.e();
        float cfr_renamed_2 = this.h();
        int cfr_renamed_4 = n2 / cfr_renamed_0 - 3;
        int cfr_renamed_5 = n3 / cfr_renamed_0 - 27;
        cfr_renamed_4 = ns.d((float)cfr_renamed_4 / cfr_renamed_2);
        cfr_renamed_5 = ns.d((float)cfr_renamed_5 / cfr_renamed_2);
        if (cfr_renamed_4 < 0 || cfr_renamed_5 < 0) {
            return null;
        }
        int cfr_renamed_6 = Math.min(this.i(), this.i.size());
        if (cfr_renamed_4 <= ns.d((float)this.f() / this.h()) && cfr_renamed_5 < this.f.k.a * cfr_renamed_6 + cfr_renamed_6) {
            int n4 = cfr_renamed_5 / this.f.k.a + this.j;
            if (n4 >= 0 && n4 < this.i.size()) {
                ava ava2 = this.i.get(n4);
                int cfr_renamed_7 = 0;
                for (eu eu2 : ava2.a()) {
                    if (!(eu2 instanceof fa) || (cfr_renamed_7 += this.f.k.a(avu.a(((fa)eu2).g(), false))) <= cfr_renamed_4) continue;
                    return eu2;
                }
            }
            return null;
        }
        return null;
    }

    public boolean e() {
        return this.f.m instanceof awv;
    }

    public void c(int n2) {
        ava ava2;
        Iterator<ava> iterator = this.i.iterator();
        while (iterator.hasNext()) {
            ava2 = iterator.next();
            if (ava2.c() != n2) continue;
            iterator.remove();
        }
        iterator = this.h.iterator();
        while (iterator.hasNext()) {
            ava2 = iterator.next();
            if (ava2.c() != n2) continue;
            iterator.remove();
            break;
        }
    }

    public int f() {
        return avt.a(this.f.t.F);
    }

    public int g() {
        return avt.b(this.e() ? this.f.t.H : this.f.t.G);
    }

    public float h() {
        return this.f.t.E;
    }

    public static int a(float f2) {
        int n2 = 320;
        cfr_renamed_1 = 40;
        return ns.d(f2 * (float)(n2 - cfr_renamed_1) + (float)cfr_renamed_1);
    }

    public static int b(float f2) {
        int n2 = 180;
        cfr_renamed_1 = 20;
        return ns.d(f2 * (float)(n2 - cfr_renamed_1) + (float)cfr_renamed_1);
    }

    public int i() {
        return this.g() / 9;
    }
}

