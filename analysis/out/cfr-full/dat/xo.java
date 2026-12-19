/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  og
 */
import net.badlion.a.UZ;
import net.badlion.a.aOB;

public class xo
extends xi {
    private og a;
    private int f;

    public xo(og og2, og og3, wn wn2) {
        int n2;
        int n3;
        this.a = og3;
        this.f = og3.o_() / 9;
        og3.b(wn2);
        int n4 = (this.f - 4) * 18;
        for (n3 = 0; n3 < this.f; ++n3) {
            for (n2 = 0; n2 < 9; ++n2) {
                this.a(new yg(og3, n2 + n3 * 9, 8 + n2 * 18, 18 + n3 * 18));
            }
        }
        for (n3 = 0; n3 < 3; ++n3) {
            for (n2 = 0; n2 < 9; ++n2) {
                this.a(new yg(og2, n2 + n3 * 9 + 9, 8 + n2 * 18, 103 + n3 * 18 + n4));
            }
        }
        for (n3 = 0; n3 < 9; ++n3) {
            this.a(new yg(og2, n3, 8 + n3 * 18, 161 + n4));
        }
    }

    @Override
    public boolean a(wn wn2) {
        return this.a.a(wn2);
    }

    @Override
    public zx b(wn wn2, int n2) {
        zx zx2 = null;
        yg yg2 = (yg)this.c.get(n2);
        if (yg2 != null && yg2.e()) {
            zx zx3 = yg2.d();
            zx2 = zx3.k();
            if (n2 < this.f * 9 ? !this.a(zx3, this.f * 9, this.c.size(), true) : !this.a(zx3, 0, this.f * 9, false)) {
                return null;
            }
            if (zx3.b == 0) {
                yg2.d(null);
            } else {
                yg2.f();
            }
        }
        return zx2;
    }

    @Override
    public void b(wn wn2) {
        super.b(wn2);
        this.a.c(wn2);
    }

    public og e() {
        return this.a;
    }

    @Override
    public UZ getBadlionContainer() {
        if (this.badlionContainer == null) {
            this.badlionContainer = new aOB(this);
        }
        return (UZ)this.badlionContainer;
    }
}

