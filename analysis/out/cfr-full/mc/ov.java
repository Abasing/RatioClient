/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;

public class ov {
    private final List<ou> a = Lists.newArrayList();
    private final pr b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private String h;

    public ov(pr pr2) {
        this.b = pr2;
    }

    public void a() {
        this.j();
        if (this.b.k_()) {
            afh afh2 = this.b.o.p(new cj(this.b.s, this.b.aR().b, this.b.u)).c();
            if (afh2 == afi.au) {
                this.h = "ladder";
            } else if (afh2 == afi.bn) {
                this.h = "vines";
            }
        } else if (this.b.V()) {
            this.h = "water";
        }
    }

    public void a(ow ow2, float f2, float f3) {
        this.g();
        this.a();
        ou ou2 = new ou(ow2, this.b.W, f2, f3, this.h, this.b.O);
        this.a.add(ou2);
        this.c = this.b.W;
        this.g = true;
        if (ou2.f() && !this.f && this.b.ai()) {
            this.f = true;
            this.e = this.d = this.b.W;
            this.b.h_();
        }
    }

    public eu b() {
        eu cfr_renamed_4;
        if (this.a.size() == 0) {
            return new fb("death.attack.generic", this.b.f_());
        }
        ou ou2 = this.i();
        cfr_renamed_1 = this.a.get(this.a.size() - 1);
        eu cfr_renamed_0 = cfr_renamed_1.h();
        pk cfr_renamed_2 = cfr_renamed_1.a().j();
        if (ou2 != null && cfr_renamed_1.a() == ow.i) {
            eu eu2 = ou2.h();
            if (ou2.a() == ow.i || ou2.a() == ow.j) {
                cfr_renamed_4 = new fb("death.fell.accident." + this.a(ou2), this.b.f_());
            } else if (!(eu2 == null || cfr_renamed_0 != null && eu2.equals(cfr_renamed_0))) {
                pk pk2 = ou2.a().j();
                zx zx2 = cfr_renamed_1 = pk2 instanceof pr ? ((pr)pk2).bA() : null;
                cfr_renamed_4 = cfr_renamed_1 != null && cfr_renamed_1.s() ? new fb("death.fell.assist.item", this.b.f_(), eu2, cfr_renamed_1.C()) : new fb("death.fell.assist", this.b.f_(), eu2);
            } else if (cfr_renamed_0 != null) {
                zx zx3 = cfr_renamed_1 = cfr_renamed_2 instanceof pr ? ((pr)cfr_renamed_2).bA() : null;
                cfr_renamed_4 = cfr_renamed_1 != null && cfr_renamed_1.s() ? new fb("death.fell.finish.item", this.b.f_(), cfr_renamed_0, cfr_renamed_1.C()) : new fb("death.fell.finish", this.b.f_(), cfr_renamed_0);
            } else {
                cfr_renamed_4 = new fb("death.fell.killer", this.b.f_());
            }
        } else {
            cfr_renamed_4 = cfr_renamed_1.a().b(this.b);
        }
        return cfr_renamed_4;
    }

    public pr c() {
        pr pr2 = null;
        wn cfr_renamed_0 = null;
        float cfr_renamed_2 = 0.0f;
        float cfr_renamed_4 = 0.0f;
        for (ou ou2 : this.a) {
            if (ou2.a().j() instanceof wn && (cfr_renamed_0 == null || ou2.c() > cfr_renamed_4)) {
                cfr_renamed_4 = ou2.c();
                cfr_renamed_0 = (wn)ou2.a().j();
            }
            if (!(ou2.a().j() instanceof pr) || pr2 != null && !(ou2.c() > cfr_renamed_2)) continue;
            cfr_renamed_2 = ou2.c();
            pr2 = (pr)ou2.a().j();
        }
        if (cfr_renamed_0 != null && cfr_renamed_4 >= cfr_renamed_2 / 3.0f) {
            return cfr_renamed_0;
        }
        return pr2;
    }

    private ou i() {
        ou ou2 = null;
        cfr_renamed_1 = null;
        int cfr_renamed_0 = 0;
        float cfr_renamed_2 = 0.0f;
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            ou ou3 = this.a.get(i2);
            ou ou4 = cfr_renamed_1 = i2 > 0 ? this.a.get(i2 - 1) : null;
            if ((ou3.a() == ow.i || ou3.a() == ow.j) && ou3.i() > 0.0f && (ou2 == null || ou3.i() > cfr_renamed_2)) {
                ou2 = i2 > 0 ? cfr_renamed_1 : ou3;
                cfr_renamed_2 = ou3.i();
            }
            if (ou3.g() == null || cfr_renamed_1 != null && !(ou3.c() > (float)cfr_renamed_0)) continue;
            cfr_renamed_1 = ou3;
        }
        if (cfr_renamed_2 > 5.0f && ou2 != null) {
            return ou2;
        }
        if (cfr_renamed_0 > 5 && cfr_renamed_1 != null) {
            return cfr_renamed_1;
        }
        return null;
    }

    private String a(ou ou2) {
        return ou2.g() == null ? "generic" : ou2.g();
    }

    public int f() {
        if (this.f) {
            return this.b.W - this.d;
        }
        return this.e - this.d;
    }

    private void j() {
        this.h = null;
    }

    public void g() {
        int n2;
        int n3 = n2 = this.f ? 300 : 100;
        if (this.g && (!this.b.ai() || this.b.W - this.c > n2)) {
            boolean bl2 = this.f;
            this.g = false;
            this.f = false;
            this.e = this.b.W;
            if (bl2) {
                this.b.j();
            }
            this.a.clear();
        }
    }

    public pr h() {
        return this.b;
    }
}

