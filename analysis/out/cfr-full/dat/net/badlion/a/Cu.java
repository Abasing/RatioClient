/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  bpf
 *  bpj
 *  jy
 *  ns
 *  org.lwjgl.input.Mouse
 */
package net.badlion.a;

import net.badlion.a.aPT;
import net.badlion.a.aQl;
import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.h;
import org.lwjgl.input.Mouse;

public abstract class cu {
    protected final ave mc;
    protected int width;
    protected int height;
    protected int top;
    protected int bottom;
    protected int right;
    protected int left;
    protected final int hk;
    private int hl;
    private int hm;
    protected int hn;
    protected int ho;
    protected boolean hp = true;
    protected int hq = -2;
    protected float hr;
    protected float hs;
    protected int ht = -1;
    protected long hu;
    protected boolean hv = true;
    protected boolean hw = true;
    protected boolean hx;
    private boolean hy;
    protected int hz = 11;
    protected int hA;
    private boolean enabled = true;
    private static final aQl hB = new aQl("blc/textures/menu/serverlist/server-list-header.svg_large.png");
    private static final aQl hC = new aQl("blc/textures/menu/serverlist/vertical-scroller.svg_large.png");
    private static final aQl hD = new aQl("blc/textures/menu/serverlist/back-button.svg_large.png");
    private axu hE;

    public cu(ave ave2, int n2, int n3, int n4, int n5, int n6, axu axu2) {
        this.mc = ave2;
        this.width = n2;
        this.height = n3;
        this.top = n4;
        this.bottom = n5;
        this.hk = n6;
        this.left = 0;
        this.right = n2;
        this.hE = axu2;
    }

    public void e(int n2, int n3, int n4, int n5) {
        this.width = n2;
        this.height = n3;
        this.top = n4;
        this.bottom = n5;
        this.left = 0;
        this.right = n2;
    }

    public void n(boolean bl2) {
        this.hw = bl2;
    }

    protected void c(boolean bl2, int n2) {
        this.hx = bl2;
        this.hA = n2;
        if (!bl2) {
            this.hA = 0;
        }
    }

    protected abstract int er();

    protected abstract void b(int var1, boolean var2, int var3, int var4);

    protected abstract boolean I(int var1);

    protected int es() {
        return this.er() * (this.hk + this.hA + this.hz);
    }

    protected abstract void et();

    protected void i(int n2, int n3, int n4) {
    }

    protected abstract void d(int var1, int var2, int var3, int var4, int var5, int var6);

    protected void b(int n2, int n3, bfx bfx2) {
    }

    protected void l(int n2, int n3) {
    }

    protected void m(int n2, int n3) {
    }

    public int n(int n2, int n3) {
        int n4 = this.left + this.width / 2 - this.ez() / 2;
        int n5 = this.left + this.width / 2 + this.ez() / 2;
        int n6 = n3 - this.top - this.hA + (int)this.hs - 4;
        int n7 = n6 / (this.hk + this.hz);
        return n2 < this.eA() && n2 >= n4 && n2 <= n5 && n7 >= 0 && n6 >= 0 && n7 < this.er() ? n7 : -1;
    }

    public void o(int n2, int n3) {
        this.hl = n2;
        this.hm = n3;
    }

    protected void eu() {
        this.hs = ns.a((float)this.hs, (float)0.0f, (float)this.ev());
    }

    public int ev() {
        return Math.max(0, this.es() - (this.bottom - this.top - 4));
    }

    public int ew() {
        return (int)this.hs;
    }

    public boolean J(int n2) {
        return n2 >= this.top && n2 <= this.bottom && this.hn >= this.left && this.hn <= this.right;
    }

    public void K(int n2) {
        this.hs += (float)n2;
        this.eu();
        this.hq = -2;
    }

    public void b(avs avs2) {
        if (avs2.l) {
            if (avs2.k == this.hl) {
                this.hs -= (float)(this.hk * 2 / 3);
                this.hq = -2;
                this.eu();
            } else if (avs2.k == this.hm) {
                this.hs += (float)(this.hk * 2 / 3);
                this.hq = -2;
                this.eu();
            }
        }
    }

    public void b(int n2, int n3, float f2) {
        if (this.hv) {
            this.hn = n2;
            this.ho = n3;
            int n4 = this.eA();
            int n5 = n4 + 6;
            this.eu();
            bfl.f();
            bfl.n();
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            int n6 = this.width / 2 - this.ez() / 2 - 10;
            int n7 = this.width / 2 + this.ez() / 2 + 10;
            avp.a(n6, 0, n7, this.height, -685233615);
            int n8 = this.left + this.width / 2 - this.ez() / 2 + 2;
            int n9 = this.top + 4 - (int)this.hs;
            if (this.hx) {
                this.b(n8, n9, bfx2);
            }
            this.f(n8, n9, n2, n3);
            avp.a(n6, this.top, n7, this.top - 24, -12170409);
            boolean bl2 = false;
            if (this.ho > 40 && this.ho < 56 && this.hn > n6 + 4 && this.hn < n6 + 16 + 4) {
                bl2 = true;
                if (Mouse.isButtonDown((int)0)) {
                    if (this.hE != null) {
                        this.mc.a(this.hE);
                    } else {
                        this.mc.a(new aPT(yQ.Aj()));
                    }
                    this.mc.W().a((bpj)bpf.a((jy)new aQl("gui.button.press").getResourceLocation(), (float)1.0f));
                }
            }
            db.minecraft.UM().q(hD);
            if (bl2) {
                bfl.c(0.5f, 0.5f, 0.5f, 1.0f);
            } else {
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            }
            avp.a(n6 + 4, 40, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            int n10 = 36;
            bfl.i();
            int n11 = 4;
            bfl.l();
            bfl.a(770, 771, 0, 1);
            bfl.c();
            bfl.j(7425);
            bfl.x();
            bfd2.a(7, bms.i);
            bfd2.b((double)n6, (double)(n10 + n11), 0.0).a(0.0, 1.0).b(0, 0, 0, 0).d();
            bfd2.b((double)n7, (double)(n10 + n11), 0.0).a(1.0, 1.0).b(0, 0, 0, 0).d();
            bfd2.b((double)n7, (double)n10, 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
            bfd2.b((double)n6, (double)n10, 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
            bfx2.b();
            int n12 = this.ev();
            if (n12 > 0) {
                int n13 = (this.bottom - this.top) * (this.bottom - this.top) / this.es();
                int n14 = (int)this.hs * (this.bottom - this.top - (n13 = ns.a((int)n13, (int)32, (int)(this.bottom - this.top - 8)))) / n12 + this.top;
                if (n14 < this.top) {
                    n14 = this.top;
                }
                bfl.w();
                db.minecraft.UM().q(hC);
                bfl.c(1.0f, 1.0f, 1.0f);
                avp.a(n4 + 2, n14, 0.0f, 0.0f, 3, n13, 3.0f, n13);
                bfl.x();
            }
            this.m(n2, n3);
            bfl.w();
            bfl.j(7424);
            bfl.d();
            bfl.k();
            db.jl.a(hB);
            bfl.c(1.0f, 1.0f, 1.0f);
            avp.a(n6, 0, 0.0f, 0.0f, n7 - n6, 36, n7 - n6, 36.0f);
            avp.a(n6, this.bottom, n7, this.height, -14144975);
            avp.a(n6, this.bottom + 1, n7, this.bottom, -683259049);
            bfl.c(1.0f, 1.0f, 1.0f);
        }
    }

    public void a(int n2, int n3, int n4, int n5, boolean bl2, String string) {
        int n6 = n5 * 5;
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl2) {
            this.mc.P().a(avs.newButtonHover);
        } else {
            this.mc.P().a(avs.backToGameButton);
        }
        bfl.l();
        bqs.c(770, 771, 1, 0);
        bfl.b(770, 771);
        avp.a(n2, n3, 0.0f, 0.0f, 5, n5, n6, n5);
        avp.a(n2 + 5, n3, 5.0f, 0.0f, n4 - 10, n5, n6, n5);
        avp.a(n2 + n4 - 5, n3, n6 - 5, 0.0f, 5, n5, n6, n5);
        bfl.k();
        W.bindHexColorRGBA(-15274);
        db.badlionFontRenderer.a((float)(n2 + 12), n3 - 1, string, 12.0f, h.a.TITLE);
    }

    public void ex() {
        if (this.J(this.ho)) {
            int n2;
            int n3;
            int n4;
            int n5;
            if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && this.ho >= this.top && this.ho <= this.bottom) {
                n5 = (this.width - this.ez()) / 2;
                n4 = (this.width + this.ez()) / 2;
                n3 = this.ho - this.top - this.hA + (int)this.hs - 4;
                n2 = n3 / this.hk;
                if (n2 < this.er() && this.hn >= n5 && this.hn <= n4 && n2 >= 0 && n3 >= 0) {
                    this.b(n2, false, this.hn, this.ho);
                    this.ht = n2;
                } else if (this.hn >= n5 && this.hn <= n4 && n3 < 0) {
                    this.l(this.hn - n5, this.ho - this.top + (int)this.hs - 4);
                }
            }
            if (Mouse.isButtonDown((int)0) && this.ey()) {
                if (this.hq == -1) {
                    n5 = 1;
                    if (this.ho >= this.top && this.ho <= this.bottom) {
                        int n6;
                        n4 = (this.width - this.ez()) / 2;
                        n3 = (this.width + this.ez()) / 2;
                        n2 = this.ho - this.top - this.hA + (int)this.hs - 4;
                        int n7 = n2 / this.hk;
                        if (n7 < this.er() && this.hn >= n4 && this.hn <= n3 && n7 >= 0 && n2 >= 0) {
                            n6 = n7 == this.ht && ave.J() - this.hu < 250L ? 1 : 0;
                            this.b(n7, n6 != 0, this.hn, this.ho);
                            this.ht = n7;
                            this.hu = ave.J();
                        } else if (this.hn >= n4 && this.hn <= n3 && n2 < 0) {
                            this.l(this.hn - n4, this.ho - this.top + (int)this.hs - 4);
                            n5 = 0;
                        }
                        n6 = this.eA();
                        int n8 = n6 + 6;
                        if (this.hn >= n6 && this.hn <= n8) {
                            this.hr = -1.0f;
                            int n9 = this.ev();
                            if (n9 < 1) {
                                n9 = 1;
                            }
                            int n10 = (int)((float)((this.bottom - this.top) * (this.bottom - this.top)) / (float)this.es());
                            n10 = ns.a((int)n10, (int)32, (int)(this.bottom - this.top - 8));
                            this.hr /= (float)(this.bottom - this.top - n10) / (float)n9;
                        } else {
                            this.hr = 1.0f;
                        }
                        this.hq = n5 != 0 ? this.ho : -2;
                    } else {
                        this.hq = -2;
                    }
                } else if (this.hq >= 0) {
                    this.hs -= (float)(this.ho - this.hq) * this.hr;
                    this.hq = this.ho;
                }
            } else {
                this.hq = -1;
            }
            n5 = Mouse.getEventDWheel();
            if (n5 != 0) {
                if (n5 > 0) {
                    n5 = -1;
                } else if (n5 < 0) {
                    n5 = 1;
                }
                this.hs += (float)(n5 * this.hk / 2);
            }
        }
    }

    public void setEnabled(boolean bl2) {
        this.enabled = bl2;
    }

    public boolean ey() {
        return this.enabled;
    }

    public int ez() {
        return 220;
    }

    protected void f(int n2, int n3, int n4, int n5) {
        int n6 = this.er();
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        for (int i2 = 0; i2 < n6; ++i2) {
            int n7 = n3 + i2 * (this.hk + this.hz) + this.hA;
            int n8 = this.hk - 4;
            if (n7 > this.bottom || n7 + n8 < this.top) {
                this.i(i2, n2, n7);
            }
            if (this.hw && this.I(i2)) {
                int n9 = this.left + (this.width / 2 - this.ez() / 2);
                int n10 = this.left + this.width / 2 + this.ez() / 2;
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                bfl.x();
                bfd2.a(7, bms.i);
                bfd2.b((double)n9, (double)(n7 + n8 + 2), 0.0).a(0.0, 1.0).b(128, 128, 128, 255).d();
                bfd2.b((double)n10, (double)(n7 + n8 + 2), 0.0).a(1.0, 1.0).b(128, 128, 128, 255).d();
                bfd2.b((double)n10, (double)(n7 - 2), 0.0).a(1.0, 0.0).b(128, 128, 128, 255).d();
                bfd2.b((double)n9, (double)(n7 - 2), 0.0).a(0.0, 0.0).b(128, 128, 128, 255).d();
                bfd2.b((double)(n9 + 1), (double)(n7 + n8 + 1), 0.0).a(0.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b((double)(n10 - 1), (double)(n7 + n8 + 1), 0.0).a(1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b((double)(n10 - 1), (double)(n7 - 1), 0.0).a(1.0, 0.0).b(0, 0, 0, 255).d();
                bfd2.b((double)(n9 + 1), (double)(n7 - 1), 0.0).a(0.0, 0.0).b(0, 0, 0, 255).d();
                bfx2.b();
                bfl.w();
            }
            this.d(i2, n2, n7, n8, n4, n5);
        }
    }

    public void connect(String string, int n2) {
        if (this.mc.f != null) {
            this.mc.f.H();
            this.mc.a((bdb)null);
            this.mc.a((axu)null);
        }
        this.mc.a(new awz(this.mc.m, this.mc, string, n2));
    }

    protected int eA() {
        return this.width / 2 + 124;
    }

    protected void g(int n2, int n3, int n4, int n5) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        float f2 = 32.0f;
        bfd2.a(7, bms.i);
        bfd2.b((double)this.left, (double)n3, 0.0).a(0.0, (float)n3 / 32.0f).b(64, 64, 64, n5).d();
        bfd2.b((double)(this.left + this.width), (double)n3, 0.0).a((float)this.width / 32.0f, (float)n3 / 32.0f).b(64, 64, 64, n5).d();
        bfd2.b((double)(this.left + this.width), (double)n2, 0.0).a((float)this.width / 32.0f, (float)n2 / 32.0f).b(64, 64, 64, n4).d();
        bfd2.b((double)this.left, (double)n2, 0.0).a(0.0, (float)n2 / 32.0f).b(64, 64, 64, n4).d();
        bfx2.b();
    }

    public void L(int n2) {
        this.left = n2;
        this.right = n2 + this.width;
    }

    public int eB() {
        return this.hk;
    }

    public int eC() {
        return this.hz;
    }
}

