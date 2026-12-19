/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  awc
 *  awe
 *  awj
 *  awu
 *  awx
 *  awy
 *  axx
 *  axy
 *  axz
 *  azz
 *  baa
 *  bnq
 *  bpf
 *  bpg
 *  bpj
 *  bpy
 *  jy
 *  oj
 */
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.aPT;
import net.badlion.a.db;
import net.badlion.a.gQ;
import net.badlion.a.yQ;

public class axn
extends axu
implements awx {
    private static final avh.a[] f = new avh.a[]{avh.a.c};
    private final axu g;
    private final avh h;
    private avs i;
    private awc r;
    protected String a = "Options";

    public axn(axu axu2, avh avh2) {
        this.g = axu2;
        this.h = avh2;
    }

    @Override
    public void b() {
        oj oj2;
        int n2 = 0;
        this.a = bnq.a((String)"options.title", (Object[])new Object[0]);
        for (avh.a a2 : f) {
            if (a2.a()) {
                this.n.add(new awj(a2.c(), this.l / 2 - 155 + n2 % 2 * 160, this.m / 6 - 12 + 24 * (n2 >> 1), a2));
            } else {
                awe awe2 = new awe(a2.c(), this.l / 2 - 155 + n2 % 2 * 160, this.m / 6 - 12 + 24 * (n2 >> 1), a2, this.h.c(a2));
                this.n.add(awe2);
            }
            ++n2;
        }
        if (this.j.f != null) {
            oj2 = this.j.f.aa();
            this.i = new avs(108, this.l / 2 - 155 + n2 % 2 * 160, this.m / 6 - 12 + 24 * (n2 >> 1), 150, 20, this.a(oj2));
            this.n.add(this.i);
            if (this.j.F() && !this.j.f.P().t()) {
                this.i.a(this.i.b() - 20);
                this.r = new awc(109, this.i.h + this.i.b(), this.i.i);
                this.n.add(this.r);
                this.r.b(this.j.f.P().z());
                this.r.l = !this.r.c();
                this.i.l = !this.r.c();
            } else {
                this.i.l = false;
            }
        } else {
            oj2 = new awe(avh.a.S.c(), this.l / 2 - 155 + n2 % 2 * 160, this.m / 6 - 12 + 24 * (n2 >> 1), avh.a.S, this.h.c(avh.a.S));
            this.n.add(oj2);
        }
        this.n.add(new avs(110, this.l / 2 - 155, this.m / 6 + 48 - 6, 150, 20, bnq.a((String)"options.skinCustomisation", (Object[])new Object[0])));
        this.n.add(new avs(8675309, this.l / 2 + 5, this.m / 6 + 48 - 6, 150, 20, "Super Secret Settings..."){

            @Override
            public void a(bpz bpz2) {
                bpy bpy2 = bpz2.a(bpg.g, bpg.e, bpg.f, bpg.h, bpg.d);
                if (bpy2 != null) {
                    bpz2.a((bpj)bpf.a((jy)bpy2.c(), (float)0.5f));
                }
            }
        });
        this.n.add(new avs(106, this.l / 2 - 155, this.m / 6 + 72 - 6, 150, 20, bnq.a((String)"options.sounds", (Object[])new Object[0])));
        this.n.add(new avs(107, this.l / 2 + 5, this.m / 6 + 72 - 6, 150, 20, bnq.a((String)"options.stream", (Object[])new Object[0])));
        this.n.add(new avs(101, this.l / 2 - 155, this.m / 6 + 96 - 6, 150, 20, bnq.a((String)"options.video", (Object[])new Object[0])));
        this.n.add(new avs(100, this.l / 2 + 5, this.m / 6 + 96 - 6, 150, 20, bnq.a((String)"options.controls", (Object[])new Object[0])));
        this.n.add(new avs(102, this.l / 2 - 155, this.m / 6 + 120 - 6, 150, 20, bnq.a((String)"options.language", (Object[])new Object[0])));
        this.n.add(new avs(103, this.l / 2 + 5, this.m / 6 + 120 - 6, 150, 20, bnq.a((String)"options.chat.title", (Object[])new Object[0])));
        this.n.add(new avs(105, this.l / 2 - 155, this.m / 6 + 144 - 6, 150, 20, bnq.a((String)"options.resourcepack", (Object[])new Object[0])));
        this.n.add(new avs(104, this.l / 2 + 5, this.m / 6 + 144 - 6, 150, 20, bnq.a((String)"options.snooper.view", (Object[])new Object[0])));
        this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 168, bnq.a((String)"gui.done", (Object[])new Object[0])));
    }

    public String a(oj oj2) {
        fa fa2 = new fa("");
        fa2.a((eu)((Object)new fb("options.difficulty", new Object[0])));
        fa2.a(": ");
        fa2.a((eu)((Object)new fb(oj2.b(), new Object[0])));
        return fa2.d();
    }

    @Override
    public void a(boolean bl2, int n2) {
        this.j.a(this);
        if (n2 == 109 && bl2 && this.j.f != null) {
            this.j.f.P().e(true);
            this.r.b(true);
            this.r.l = false;
            this.i.l = false;
        }
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l) {
            avh.a a2;
            if (avs2.k < 100 && avs2 instanceof awe) {
                a2 = ((awe)avs2).c();
                this.h.a(a2, 1);
                avs2.j = this.h.c(avh.a.a(avs2.k));
            }
            if (avs2.k == 108) {
                this.j.f.P().a(oj.a((int)(this.j.f.aa().a() + 1)));
                this.i.j = this.a(this.j.f.aa());
            }
            if (avs2.k == 109) {
                this.j.a((axu)new awy((awx)this, new fb("difficulty.lock.title", new Object[0]).d(), new fb("difficulty.lock.question", new Object[]{new fb(this.j.f.P().y().b(), new Object[0])}).d(), 109));
            }
            if (avs2.k == 110) {
                this.j.t.b();
                this.j.a((axu)new axx((axu)this));
            }
            if (avs2.k == 8675309) {
                this.j.o.d();
            }
            if (avs2.k == 101) {
                this.j.t.b();
                this.j.a(new ayb(this, this.h));
            }
            if (avs2.k == 100) {
                this.j.t.b();
                if (db.eX()) {
                    this.j.t.b();
                    this.j.a(new ayj(this, this.h));
                } else {
                    this.j.a(new aPT());
                    db.getInstance().fI().d(new gQ(this.j.f == null ? yQ.Aj() : yQ.Am()));
                }
            }
            if (avs2.k == 102) {
                this.j.t.b();
                this.j.a(new axl(this, this.h, this.j.S()));
            }
            if (avs2.k == 103) {
                this.j.t.b();
                this.j.a((axu)new awu((axu)this, this.h));
            }
            if (avs2.k == 104) {
                this.j.t.b();
                this.j.a((axu)new axy((axu)this, this.h));
            }
            if (avs2.k == 200) {
                this.j.t.b();
                this.j.a(this.g);
            }
            if (avs2.k == 105) {
                this.j.t.b();
                db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Resourcepacks").Qr());
                this.j.a(new aPT());
                db.getInstance().fI().j(yQ.Ak());
            }
            if (avs2.k == 106) {
                this.j.t.b();
                this.j.a((axu)new axz((axu)this, this.h));
            }
            if (avs2.k == 107) {
                this.j.t.b();
                a2 = this.j.Y();
                if (a2.i() && a2.A()) {
                    this.j.a((axu)new azz((axu)this, this.h));
                } else {
                    baa.a((axu)this);
                }
            }
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        this.c();
        this.a(this.q, this.a, this.l / 2, 15, 0xFFFFFF);
        super.a(n2, n3, f2);
    }
}

