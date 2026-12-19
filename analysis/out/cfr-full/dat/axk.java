/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  ff
 *  is
 *  is$a
 */
import net.badlion.a.yQ;

public class axk
extends awv {
    @Override
    public void b() {
        super.b();
        this.n.add(new avs(1, this.l / 2 - 100, this.m - 40, bnq.a((String)"multiplayer.stopSleeping", (Object[])new Object[0])));
    }

    @Override
    protected void a(char c2, int n2) {
        if (n2 == 1) {
            this.f();
            return;
        }
        if (n2 != 28 && n2 != 156) {
            super.a(c2, n2);
        } else {
            String string = this.a.b().trim();
            if (!string.isEmpty()) {
                this.j.h.e(string);
            }
            this.a.a("");
            this.j.q.d().d();
        }
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.k == 1) {
            this.f();
        } else {
            super.a(avs2);
        }
    }

    private void f() {
        bcy bcy2 = this.j.h.a;
        bcy2.a((ff)new is((pk)this.j.h, is.a.c));
        yQ.bc(false);
    }
}

