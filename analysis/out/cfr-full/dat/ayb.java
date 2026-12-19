/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  awd
 *  awe
 *  bnq
 */
import net.badlion.a.Up;
import net.badlion.a.aPS;

public class ayb
extends axu {
    private axu f;
    protected String a = "Video Settings";
    private avh g;
    private awd h;
    private static final avh.a[] i = new avh.a[]{avh.a.l, avh.a.f, avh.a.m, avh.a.i, avh.a.h, avh.a.g, avh.a.n, avh.a.d, avh.a.k, avh.a.o, avh.a.v, avh.a.w, avh.a.D, avh.a.P, avh.a.x, avh.a.R};
    private avs fullscreenButton = null;
    private final Up fullscreenTooltip = Up.dF("This button is disabled on Mac OS due to graphics driver instability.");

    public ayb(axu axu2, avh avh2) {
        this.f = axu2;
        this.g = avh2;
    }

    @Override
    public void b() {
        this.a = bnq.a((String)"options.videoTitle", (Object[])new Object[0]);
        this.n.clear();
        this.n.add(new avs(200, this.l / 2 - 100, this.m - 27, bnq.a((String)"gui.done", (Object[])new Object[0])));
        if (!bqs.P) {
            avh.a[] aArray = new avh.a[i.length - 1];
            int n2 = 0;
            for (avh.a a2 : i) {
                if (a2 == avh.a.x) break;
                aArray[n2] = a2;
                ++n2;
            }
            this.h = new awf(this.j, this.l, this.m, 32, this.m - 32, 25, aArray);
        } else {
            this.h = new awf(this.j, this.l, this.m, 32, this.m - 32, 25, i);
        }
        if (ave.a) {
            for (int i2 = 0; i2 < this.h.b(); ++i2) {
                awf.a a3 = (awf.a)this.h.b(i2);
                if (a3.b instanceof awe && ((awe)a3.b).c() == avh.a.v) {
                    a3.b.l = false;
                    this.fullscreenButton = a3.b;
                    continue;
                }
                if (!(a3.c instanceof awe) || ((awe)a3.c).c() != avh.a.v) continue;
                a3.c.l = false;
                this.fullscreenButton = a3.c;
            }
        }
    }

    @Override
    public void k() {
        super.k();
        this.h.p();
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l && avs2.k == 200) {
            this.j.t.b();
            this.j.a(this.f);
        }
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        int n5 = this.g.aL;
        super.a(n2, n3, n4);
        this.h.b(n2, n3, n4);
        if (this.g.aL != n5) {
            avr avr2 = new avr(this.j);
            int n6 = avr2.a();
            int n7 = avr2.b();
            this.a(this.j, n6, n7);
        }
    }

    @Override
    protected void b(int n2, int n3, int n4) {
        int n5 = this.g.aL;
        super.b(n2, n3, n4);
        this.h.c(n2, n3, n4);
        if (this.g.aL != n5) {
            avr avr2 = new avr(this.j);
            int n6 = avr2.a();
            int n7 = avr2.b();
            this.a(this.j, n6, n7);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        this.c();
        this.h.a(n2, n3, f2);
        this.a(this.q, this.a, this.l / 2, 5, 0xFFFFFF);
        super.a(n2, n3, f2);
        if (this.fullscreenButton != null && this.fullscreenButton.a()) {
            this.fullscreenTooltip.a(new aPS(this), n2, n3);
        }
    }
}

