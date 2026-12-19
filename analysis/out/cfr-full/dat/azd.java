/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  acy
 *  acz
 *  ada
 *  avc
 *  bnq
 *  em
 *  ff
 *  im
 *  io.netty.buffer.Unpooled
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Mouse
 *  wm
 *  yb
 */
import io.netty.buffer.Unpooled;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;

public class azd
extends ayl {
    private static final Logger u = LogManager.getLogger();
    private static final jy v = new jy("textures/gui/container/villager.png");
    private acy w;
    private a x;
    private a y;
    private int z;
    private eu A;

    public azd(wm wm2, acy acy2, adm adm2) {
        super((xi)new yb(wm2, acy2, adm2));
        this.w = acy2;
        this.A = acy2.f_();
    }

    @Override
    public void b() {
        super.b();
        int n2 = (this.l - this.f) / 2;
        int n3 = (this.m - this.g) / 2;
        this.x = new a(1, n2 + 120 + 27, n3 + 24 - 1, true);
        this.n.add(this.x);
        this.y = new a(2, n2 + 36 - 19, n3 + 24 - 1, false);
        this.n.add(this.y);
        this.x.l = false;
        this.y.l = false;
    }

    @Override
    protected void b(int n2, int n3) {
        String string = this.A.c();
        this.q.a(string, this.f / 2 - this.q.a(string) / 2, 6, 0x404040);
        this.q.a(bnq.a((String)"container.inventory", (Object[])new Object[0]), 8, this.g - 96 + 2, 0x404040);
    }

    @Override
    public void e() {
        super.e();
        ada ada2 = this.w.b_((wn)this.j.h);
        if (ada2 != null) {
            this.x.l = this.z < ada2.size() - 1;
            this.y.l = this.z > 0;
        }
    }

    @Override
    protected void a(avs avs2) {
        ada ada2;
        boolean bl2 = false;
        if (avs2 == this.x) {
            ++this.z;
            ada2 = this.w.b_((wn)this.j.h);
            if (ada2 != null && this.z >= ada2.size()) {
                this.z = ada2.size() - 1;
            }
            bl2 = true;
        } else if (avs2 == this.y) {
            --this.z;
            if (this.z < 0) {
                this.z = 0;
            }
            bl2 = true;
        }
        if (bl2) {
            ((yb)this.h).d(this.z);
            ada2 = new em(Unpooled.buffer());
            ada2.writeInt(this.z);
            this.j.u().a((ff)new im("MC|TrSel", (em)ada2));
        }
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(v);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        ada ada2 = this.w.b_((wn)this.j.h);
        if (ada2 != null && !ada2.isEmpty()) {
            int n6 = this.z;
            if (n6 < 0 || n6 >= ada2.size()) {
                return;
            }
            acz acz2 = (acz)ada2.get(n6);
            if (acz2.h()) {
                this.j.P().a(v);
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                bfl.f();
                this.b(this.i + 83, this.r + 21, 212, 0, 28, 21);
                this.b(this.i + 83, this.r + 51, 212, 0, 28, 21);
            }
        }
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.MISC_INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        super.a(n2, n3, f2);
        ada ada2 = this.w.b_((wn)this.j.h);
        if (ada2 != null && !ada2.isEmpty()) {
            int n4 = (this.l - this.f) / 2;
            int n5 = (this.m - this.g) / 2;
            int n6 = this.z;
            acz acz2 = (acz)ada2.get(n6);
            zx zx2 = acz2.a();
            zx zx3 = acz2.b();
            zx zx4 = acz2.d();
            bfl.E();
            avc.c();
            bfl.f();
            bfl.B();
            bfl.g();
            bfl.e();
            this.k.a = 100.0f;
            this.k.b(zx2, n4 + 36, n5 + 24);
            this.k.a(this.q, zx2, n4 + 36, n5 + 24);
            if (zx3 != null) {
                this.k.b(zx3, n4 + 62, n5 + 24);
                this.k.a(this.q, zx3, n4 + 62, n5 + 24);
            }
            this.k.b(zx4, n4 + 120, n5 + 24);
            this.k.a(this.q, zx4, n4 + 120, n5 + 24);
            this.k.a = 0.0f;
            bfl.f();
            if (this.c(36, 24, 16, 16, n2, n3) && zx2 != null) {
                this.a(zx2, n2, n3);
            } else if (zx3 != null && this.c(62, 24, 16, 16, n2, n3) && zx3 != null) {
                this.a(zx3, n2, n3);
            } else if (zx4 != null && this.c(120, 24, 16, 16, n2, n3) && zx4 != null) {
                this.a(zx4, n2, n3);
            } else if (acz2.h() && (this.c(83, 21, 28, 21, n2, n3) || this.c(83, 51, 28, 21, n2, n3))) {
                this.a(bnq.a((String)"merchant.deprecated", (Object[])new Object[0]), n2, n3);
            }
            bfl.F();
            bfl.e();
            bfl.j();
            avc.b();
        }
        aaW.eG(bl2);
    }

    public acy a() {
        return this.w;
    }

    static class a
    extends avs {
        private final boolean o;

        public a(int n2, int n3, int n4, boolean bl2) {
            super(n2, n3, n4, 12, 19, "");
            this.o = bl2;
        }

        @Override
        public void a(ave ave2, int n2, int n3) {
            if (this.m) {
                ave2.P().a(v);
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                boolean bl2 = n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
                int n4 = 0;
                int n5 = 176;
                if (!this.l) {
                    n5 += this.f * 2;
                } else if (bl2) {
                    n5 += this.f;
                }
                if (!this.o) {
                    n4 += this.g;
                }
                this.b(this.h, this.i, n5, n4, this.f, this.g);
            }
        }
    }
}

