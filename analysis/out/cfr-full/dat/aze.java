/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  bnq
 *  f
 *  ff
 *  ix
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.h;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class aze
extends axu {
    public aln a;
    private int f;
    private int g;
    private avs h;

    public aze(aln aln2) {
        this.a = aln2;
    }

    @Override
    public void b() {
        yQ.bc(true);
        this.n.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        this.h = new avs(0, this.l / 2 - 100, this.m / 4 + 120, bnq.a((String)"gui.done", (Object[])new Object[0]));
        this.n.add(this.h);
        this.a.a(false);
    }

    @Override
    public void m() {
        Keyboard.enableRepeatEvents((boolean)false);
        bcy bcy2 = this.j.u();
        if (bcy2 != null) {
            ais.bid.aOt();
            bcy2.a((ff)new ix(this.a.v(), this.a.a));
        }
        this.a.a(true);
        yQ.bc(false);
    }

    @Override
    public void e() {
        ++this.f;
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l && avs2.k == 0) {
            this.a.p_();
            for (int i2 = 0; i2 < 4; ++i2) {
                this.a.formattedText[i2] = null;
                this.a.unformattedText[i2] = null;
            }
            this.j.a((axu)null);
        }
    }

    @Override
    protected void a(char c2, int n2) {
        if (n2 == 200) {
            this.g = this.g - 1 & 3;
        }
        if (n2 == 208 || n2 == 28 || n2 == 156) {
            this.g = this.g + 1 & 3;
        }
        String string = this.a.a[this.g].c();
        if (n2 == 14 && string.length() > 0) {
            string = string.substring(0, string.length() - 1);
        }
        boolean bl2 = net.badlion.clientcommon.util.h.cCx;
        net.badlion.clientcommon.util.h.cCx = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();
        if (f.a((char)c2) && this.q.a(string + c2) <= 90) {
            string = string + c2;
        }
        net.badlion.clientcommon.util.h.cCx = bl2;
        this.a.a[this.g] = new fa(string);
        this.a.formattedText[this.g] = null;
        this.a.unformattedText[this.g] = null;
        if (n2 == 1) {
            this.a(this.h);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
            return;
        }
        boolean bl2 = aaW.a(aaW.c.MISC_INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        this.c();
        this.a(this.q, bnq.a((String)"sign.edit", (Object[])new Object[0]), this.l / 2, 40, 0xFFFFFF);
        ais.bid.bs(this.l / 2, 55);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.E();
        bfl.b(this.l / 2, 0.0f, 50.0f);
        float f3 = 93.75f;
        bfl.a(-f3, -f3, -f3);
        bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
        afh afh2 = this.a.w();
        if (afh2 == afi.an) {
            float f4 = (float)(this.a.u() * 360) / 16.0f;
            bfl.b(f4, 0.0f, 1.0f, 0.0f);
            bfl.b(0.0f, -1.0625f, 0.0f);
        } else {
            int n4 = this.a.u();
            float f5 = 0.0f;
            if (n4 == 2) {
                f5 = 180.0f;
            }
            if (n4 == 4) {
                f5 = 90.0f;
            }
            if (n4 == 5) {
                f5 = -90.0f;
            }
            bfl.b(f5, 0.0f, 1.0f, 0.0f);
            bfl.b(0.0f, -1.0625f, 0.0f);
        }
        if (this.f / 6 % 2 == 0) {
            this.a.f = this.g;
        }
        bhc.a.a(this.a, -0.5, -0.75, -0.5, 0.0f);
        this.a.f = -1;
        bfl.F();
        super.a(n2, n3, f2);
        aaW.eG(bl2);
    }
}

