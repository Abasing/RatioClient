/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avk
 *  nu
 */
import net.badlion.a.db;
import net.badlion.a.ml;

public class avi
implements nu {
    private String a = "";
    private ave b;
    private String c = "";
    private long d = ave.J();
    private boolean e;
    private avr f;
    private bfw g;

    public avi(ave ave2) {
        this.b = ave2;
        this.f = new avr(ave2);
        this.g = new bfw(ave2.d, ave2.e, false);
        this.g.a(9728);
    }

    public void b(String string) {
        this.e = false;
        this.d(string);
    }

    public void a(String string) {
        this.e = true;
        this.d(string);
    }

    private void d(String string) {
        this.c = string;
        if (!this.b.B) {
            if (!this.e) {
                throw new avk();
            }
        } else {
            bfl.m(256);
            bfl.n(5889);
            bfl.D();
            if (bqs.i()) {
                int n2 = this.f.e();
                bfl.a(0.0, this.f.a() * n2, this.f.b() * n2, 0.0, 100.0, 300.0);
            } else {
                avr avr2 = new avr(this.b);
                bfl.a(0.0, avr2.c(), avr2.d(), 0.0, 100.0, 300.0);
            }
            bfl.n(5888);
            bfl.D();
            bfl.b(0.0f, 0.0f, -200.0f);
        }
    }

    public void c(String string) {
        if (!this.b.B) {
            if (!this.e) {
                throw new avk();
            }
        } else {
            this.d = 0L;
            this.a = string;
            this.a(-1);
            this.d = 0L;
        }
    }

    public void a(int n2) {
        if (!this.b.B) {
            if (!this.e) {
                throw new avk();
            }
        } else {
            long l2 = ave.J();
            if (l2 - this.d >= 100L) {
                this.d = l2;
                if (this.a.isEmpty() && this.c.isEmpty() && !ave.A().E()) {
                    return;
                }
                this.b.getLoadingScreenManager().a(null, this.c, ml.SINGLEPLAYER_JOIN);
                this.b.b().a(false);
                bfl.l();
                bfl.d();
                bfl.p();
                db.getInstance().fI().render();
                this.b.b().e();
                this.b.b().c(this.b.d, this.b.e);
                bfl.d();
                bfl.a(516, 0.1f);
                this.b.h();
                try {
                    Thread.yield();
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    public void a() {
    }
}

