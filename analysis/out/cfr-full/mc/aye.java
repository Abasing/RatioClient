/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
import java.util.Random;
import org.lwjgl.input.Mouse;

public class aye
extends axu
implements ayg {
    private static final int y = mr.a * 24 - 112;
    private static final int z = mr.b * 24 - 112;
    private static final int A = mr.c * 24 - 77;
    private static final int B = mr.d * 24 - 77;
    private static final jy C = new jy("textures/gui/achievement/achievement_background.png");
    protected axu a;
    protected int f = 256;
    protected int g = 202;
    protected int h;
    protected int i;
    protected float r = 1.0f;
    protected double s;
    protected double t;
    protected double u;
    protected double v;
    protected double w;
    protected double x;
    private int D;
    private nb E;
    private boolean F = true;

    public aye(axu axu2, nb nb2) {
        this.a = axu2;
        this.E = nb2;
        int n2 = 141;
        cfr_renamed_1 = 141;
        this.u = this.w = (double)(mr.f.a * 24 - n2 / 2 - 12);
        this.s = this.w;
        this.v = this.x = (double)(mr.f.b * 24 - cfr_renamed_1 / 2);
        this.t = this.x;
    }

    @Override
    public void b() {
        this.j.u().a(new ig(ig.a.b));
        this.n.clear();
        this.n.add(new awe(1, this.l / 2 + 24, this.m / 2 + 74, 80, 20, bnq.a("gui.done", new Object[0])));
    }

    @Override
    protected void a(avs avs2) {
        if (this.F) {
            return;
        }
        if (avs2.k == 1) {
            this.j.a(this.a);
        }
    }

    @Override
    protected void a(char c2, int n2) {
        if (n2 == this.j.t.af.i()) {
            this.j.a((axu)null);
            this.j.n();
        } else {
            super.a(c2, n2);
        }
    }

    @Override
    public void a(int n22, int n3, float f2) {
        if (this.F) {
            this.c();
            this.a(this.q, bnq.a("multiplayer.downloadingStats", new Object[0]), this.l / 2, this.m / 2, 0xFFFFFF);
            this.a(this.q, c_[(int)(ave.J() / 150L % (long)c_.length)], this.l / 2, this.m / 2 + this.q.a * 2, 0xFFFFFF);
        } else {
            int n22;
            int n4;
            if (Mouse.isButtonDown((int)0)) {
                n4 = (this.l - this.f) / 2;
                cfr_renamed_1 = (this.m - this.g) / 2;
                cfr_renamed_1 = n4 + 8;
                cfr_renamed_1 = cfr_renamed_1 + 17;
                if ((this.D == 0 || this.D == 1) && n22 >= cfr_renamed_1 && n22 < cfr_renamed_1 + 224 && n3 >= cfr_renamed_1 && n3 < cfr_renamed_1 + 155) {
                    if (this.D == 0) {
                        this.D = 1;
                    } else {
                        this.u -= (double)((float)(n22 - this.h) * this.r);
                        this.v -= (double)((float)(n3 - this.i) * this.r);
                        this.w = this.s = this.u;
                        this.x = this.t = this.v;
                    }
                    this.h = n22;
                    this.i = n3;
                }
            } else {
                this.D = 0;
            }
            n4 = Mouse.getDWheel();
            float cfr_renamed_0 = this.r;
            if (n4 < 0) {
                this.r += 0.25f;
            } else if (n4 > 0) {
                this.r -= 0.25f;
            }
            this.r = ns.a(this.r, 1.0f, 2.0f);
            if (this.r != cfr_renamed_0) {
                float f3 = cfr_renamed_0 - this.r;
                cfr_renamed_1 = cfr_renamed_0 * (float)this.f;
                cfr_renamed_1 = cfr_renamed_0 * (float)this.g;
                cfr_renamed_1 = this.r * (float)this.f;
                cfr_renamed_1 = this.r * (float)this.g;
                this.u -= (double)((cfr_renamed_1 - cfr_renamed_1) * 0.5f);
                this.v -= (double)((cfr_renamed_1 - cfr_renamed_1) * 0.5f);
                this.w = this.s = this.u;
                this.x = this.t = this.v;
            }
            if (this.w < (double)y) {
                this.w = y;
            }
            if (this.x < (double)z) {
                this.x = z;
            }
            if (this.w >= (double)A) {
                this.w = A - 1;
            }
            if (this.x >= (double)B) {
                this.x = B - 1;
            }
            this.c();
            this.b(n22, n3, f2);
            bfl.f();
            bfl.i();
            this.f();
            bfl.e();
            bfl.j();
        }
    }

    @Override
    public void a() {
        if (this.F) {
            this.F = false;
        }
    }

    @Override
    public void e() {
        if (this.F) {
            return;
        }
        this.s = this.u;
        this.t = this.v;
        double d2 = this.w - this.u;
        cfr_renamed_1 = this.x - this.v;
        if (d2 * d2 + cfr_renamed_1 * cfr_renamed_1 < 4.0) {
            this.u += d2;
            this.v += cfr_renamed_1;
        } else {
            this.u += d2 * 0.85;
            this.v += cfr_renamed_1 * 0.85;
        }
    }

    protected void f() {
        int n2 = (this.l - this.f) / 2;
        cfr_renamed_1 = (this.m - this.g) / 2;
        this.q.a(bnq.a("gui.achievements", new Object[0]), n2 + 15, cfr_renamed_1 + 5, 0x404040);
    }

    protected void b(int n2, int n3, float f2) {
        int n4;
        int cfr_renamed_3;
        int cfr_renamed_11;
        int cfr_renamed_10;
        int n5;
        int cfr_renamed_7;
        int cfr_renamed_5;
        int n6 = ns.c(this.s + (this.u - this.s) * (double)f2);
        cfr_renamed_1 = ns.c(this.t + (this.v - this.t) * (double)f2);
        if (n6 < y) {
            n6 = y;
        }
        if (cfr_renamed_1 < z) {
            cfr_renamed_1 = z;
        }
        if (n6 >= A) {
            n6 = A - 1;
        }
        if (cfr_renamed_1 >= B) {
            cfr_renamed_1 = B - 1;
        }
        n4 = (this.l - this.f) / 2;
        cfr_renamed_1 = (this.m - this.g) / 2;
        cfr_renamed_1 = n4 + 16;
        cfr_renamed_1 = cfr_renamed_1 + 17;
        this.e = 0.0f;
        bfl.c(518);
        bfl.E();
        bfl.b(cfr_renamed_1, cfr_renamed_1, -200.0f);
        bfl.a(1.0f / this.r, 1.0f / this.r, 0.0f);
        bfl.w();
        bfl.f();
        bfl.B();
        bfl.g();
        cfr_renamed_1 = n6 + 288 >> 4;
        cfr_renamed_1 = cfr_renamed_1 + 288 >> 4;
        cfr_renamed_1 = (n6 + 288) % 16;
        cfr_renamed_1 = (cfr_renamed_1 + 288) % 16;
        cfr_renamed_1 = 4;
        cfr_renamed_1 = 8;
        cfr_renamed_1 = 10;
        cfr_renamed_1 = 22;
        cfr_renamed_1 = 37;
        Random cfr_renamed_0 = new Random();
        float cfr_renamed_2 = 16.0f / this.r;
        float cfr_renamed_4 = 16.0f / this.r;
        n5 = 0;
        while ((float)n5 * cfr_renamed_2 - (float)cfr_renamed_1 < 155.0f) {
            float f3 = 0.6f - (float)(cfr_renamed_1 + n5) / 25.0f * 0.3f;
            bfl.c(f3, f3, f3, 1.0f);
            cfr_renamed_5 = 0;
            while ((float)cfr_renamed_5 * cfr_renamed_4 - (float)cfr_renamed_1 < 224.0f) {
                cfr_renamed_0.setSeed(this.j.L().b().hashCode() + (cfr_renamed_1 + cfr_renamed_5) + (cfr_renamed_1 + n5) * 16);
                cfr_renamed_7 = cfr_renamed_0.nextInt(1 + cfr_renamed_1 + n5) + (cfr_renamed_1 + n5) / 2;
                bmi cfr_renamed_6 = this.a(afi.m);
                if (cfr_renamed_7 > 37 || cfr_renamed_1 + n5 == 35) {
                    afh afh2 = afi.h;
                    cfr_renamed_6 = this.a(afh2);
                } else if (cfr_renamed_7 == 22) {
                    cfr_renamed_6 = cfr_renamed_0.nextInt(2) == 0 ? this.a(afi.ag) : this.a(afi.aC);
                } else if (cfr_renamed_7 == 10) {
                    cfr_renamed_6 = this.a(afi.p);
                } else if (cfr_renamed_7 == 8) {
                    cfr_renamed_6 = this.a(afi.q);
                } else if (cfr_renamed_7 > 4) {
                    cfr_renamed_6 = this.a(afi.b);
                } else if (cfr_renamed_7 > 0) {
                    cfr_renamed_6 = this.a(afi.d);
                }
                this.j.P().a(bmh.g);
                this.a(cfr_renamed_5 * 16 - cfr_renamed_1, n5 * 16 - cfr_renamed_1, cfr_renamed_6, 16, 16);
                ++cfr_renamed_5;
            }
            ++n5;
        }
        bfl.j();
        bfl.c(515);
        this.j.P().a(C);
        for (n5 = 0; n5 < mr.e.size(); ++n5) {
            mq mq2 = mr.e.get(n5);
            if (mq2.c == null) continue;
            cfr_renamed_5 = mq2.a * 24 - n6 + 11;
            cfr_renamed_7 = mq2.b * 24 - cfr_renamed_1 + 11;
            int cfr_renamed_8 = mq2.c.a * 24 - n6 + 11;
            int cfr_renamed_9 = mq2.c.b * 24 - cfr_renamed_1 + 11;
            cfr_renamed_10 = this.E.a(mq2) ? 1 : 0;
            cfr_renamed_11 = this.E.b(mq2);
            int cfr_renamed_12 = this.E.c(mq2);
            if (cfr_renamed_12 > 4) continue;
            cfr_renamed_3 = -16777216;
            if (cfr_renamed_10 != 0) {
                cfr_renamed_3 = -6250336;
            } else if (cfr_renamed_11 != 0) {
                cfr_renamed_3 = -16711936;
            }
            this.a(cfr_renamed_5, cfr_renamed_8, cfr_renamed_7, cfr_renamed_3);
            this.b(cfr_renamed_8, cfr_renamed_7, cfr_renamed_9, cfr_renamed_3);
            if (cfr_renamed_5 > cfr_renamed_8) {
                this.b(cfr_renamed_5 - 11 - 7, cfr_renamed_7 - 5, 114, 234, 7, 11);
                continue;
            }
            if (cfr_renamed_5 < cfr_renamed_8) {
                this.b(cfr_renamed_5 + 11, cfr_renamed_7 - 5, 107, 234, 7, 11);
                continue;
            }
            if (cfr_renamed_7 > cfr_renamed_9) {
                this.b(cfr_renamed_5 - 5, cfr_renamed_7 - 11 - 7, 96, 234, 11, 7);
                continue;
            }
            if (cfr_renamed_7 >= cfr_renamed_9) continue;
            this.b(cfr_renamed_5 - 5, cfr_renamed_7 + 11, 96, 241, 11, 7);
        }
        cfr_renamed_1 = null;
        float f4 = (float)(n2 - cfr_renamed_1) * this.r;
        cfr_renamed_1 = (float)(n3 - cfr_renamed_1) * this.r;
        avc.c();
        bfl.f();
        bfl.B();
        bfl.g();
        for (cfr_renamed_7 = 0; cfr_renamed_7 < mr.e.size(); ++cfr_renamed_7) {
            float f5;
            mq mq3 = mr.e.get(cfr_renamed_7);
            int cfr_renamed_13 = mq3.a * 24 - n6;
            cfr_renamed_10 = mq3.b * 24 - cfr_renamed_1;
            if (cfr_renamed_13 < -24 || cfr_renamed_10 < -24 || !((float)cfr_renamed_13 <= 224.0f * this.r) || !((float)cfr_renamed_10 <= 155.0f * this.r)) continue;
            cfr_renamed_11 = this.E.c(mq3);
            if (this.E.a(mq3)) {
                f5 = 0.75f;
                bfl.c(f5, f5, f5, 1.0f);
            } else if (this.E.b(mq3)) {
                f5 = 1.0f;
                bfl.c(f5, f5, f5, 1.0f);
            } else if (cfr_renamed_11 < 3) {
                f5 = 0.3f;
                bfl.c(f5, f5, f5, 1.0f);
            } else if (cfr_renamed_11 == 3) {
                f5 = 0.2f;
                bfl.c(f5, f5, f5, 1.0f);
            } else {
                if (cfr_renamed_11 != 4) continue;
                f5 = 0.1f;
                bfl.c(f5, f5, f5, 1.0f);
            }
            this.j.P().a(C);
            if (mq3.g()) {
                this.b(cfr_renamed_13 - 2, cfr_renamed_10 - 2, 26, 202, 26, 26);
            } else {
                this.b(cfr_renamed_13 - 2, cfr_renamed_10 - 2, 0, 202, 26, 26);
            }
            if (!this.E.b(mq3)) {
                f5 = 0.1f;
                bfl.c(f5, f5, f5, 1.0f);
                this.k.a(false);
            }
            bfl.e();
            bfl.o();
            this.k.b(mq3.d, cfr_renamed_13 + 3, cfr_renamed_10 + 3);
            bfl.b(770, 771);
            bfl.f();
            if (!this.E.b(mq3)) {
                this.k.a(true);
            }
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            if (!(f4 >= (float)cfr_renamed_13) || !(f4 <= (float)(cfr_renamed_13 + 22)) || !(cfr_renamed_1 >= (float)cfr_renamed_10) || !(cfr_renamed_1 <= (float)(cfr_renamed_10 + 22))) continue;
            cfr_renamed_1 = mq3;
        }
        bfl.i();
        bfl.l();
        bfl.F();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(C);
        this.b(n4, cfr_renamed_1, 0, 0, this.f, this.g);
        this.e = 0.0f;
        bfl.c(515);
        bfl.i();
        bfl.w();
        super.a(n2, n3, f2);
        if (cfr_renamed_1 != null) {
            String string = cfr_renamed_1.e().c();
            cfr_renamed_1 = cfr_renamed_1.f();
            int cfr_renamed_14 = n2 + 12;
            cfr_renamed_10 = n3 - 4;
            cfr_renamed_11 = this.E.c(cfr_renamed_1);
            if (this.E.b(cfr_renamed_1)) {
                int n7 = Math.max(this.q.a(string), 120);
                cfr_renamed_3 = this.q.b(cfr_renamed_1, n7);
                if (this.E.a(cfr_renamed_1)) {
                    cfr_renamed_3 += 12;
                }
                this.a(cfr_renamed_14 - 3, cfr_renamed_10 - 3, cfr_renamed_14 + n7 + 3, cfr_renamed_10 + cfr_renamed_3 + 3 + 12, -1073741824, -1073741824);
                this.q.a(cfr_renamed_1, cfr_renamed_14, cfr_renamed_10 + 12, n7, -6250336);
                if (this.E.a(cfr_renamed_1)) {
                    this.q.a(bnq.a("achievement.taken", new Object[0]), (float)cfr_renamed_14, (float)(cfr_renamed_10 + cfr_renamed_3 + 4), -7302913);
                }
            } else if (cfr_renamed_11 == 3) {
                string = bnq.a("achievement.unknown", new Object[0]);
                int cfr_renamed_15 = Math.max(this.q.a(string), 120);
                cfr_renamed_1 = new fb("achievement.requires", cfr_renamed_1.c.e()).c();
                int cfr_renamed_21 = this.q.b(cfr_renamed_1, cfr_renamed_15);
                this.a(cfr_renamed_14 - 3, cfr_renamed_10 - 3, cfr_renamed_14 + cfr_renamed_15 + 3, cfr_renamed_10 + cfr_renamed_21 + 12 + 3, -1073741824, -1073741824);
                this.q.a(cfr_renamed_1, cfr_renamed_14, cfr_renamed_10 + 12, cfr_renamed_15, -9416624);
            } else if (cfr_renamed_11 < 3) {
                int cfr_renamed_22 = Math.max(this.q.a(string), 120);
                cfr_renamed_1 = new fb("achievement.requires", cfr_renamed_1.c.e()).c();
                int cfr_renamed_23 = this.q.b(cfr_renamed_1, cfr_renamed_22);
                this.a(cfr_renamed_14 - 3, cfr_renamed_10 - 3, cfr_renamed_14 + cfr_renamed_22 + 3, cfr_renamed_10 + cfr_renamed_23 + 12 + 3, -1073741824, -1073741824);
                this.q.a(cfr_renamed_1, cfr_renamed_14, cfr_renamed_10 + 12, cfr_renamed_22, -9416624);
            } else {
                string = null;
            }
            if (string != null) {
                this.q.a(string, (float)cfr_renamed_14, (float)cfr_renamed_10, this.E.b(cfr_renamed_1) ? (cfr_renamed_1.g() ? -128 : -1) : (cfr_renamed_1.g() ? -8355776 : -8355712));
            }
        }
        bfl.j();
        bfl.e();
        avc.a();
    }

    private bmi a(afh afh2) {
        return ave.A().ae().a().a(afh2.Q());
    }

    @Override
    public boolean d() {
        return !this.F;
    }
}

