/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  afg
 *  afi
 *  alz
 *  bed
 *  cj
 */
import net.badlion.a.XU;
import net.badlion.a.aCN;
import net.badlion.a.aQp;
import net.badlion.a.awv;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.d;

public class beo
extends beb {
    private alz a;
    private cj az;

    protected beo(adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, alz alz2) {
        super(adm2, d2, d3, d4, d5, d6, d7);
        this.a = alz2;
        this.a(ave.A().ae().a().a(alz2));
        this.i = alz2.c().I;
        this.at = 0.6f;
        this.as = 0.6f;
        this.ar = 0.6f;
        this.h /= 2.0f;
    }

    public beo a(cj cj2) {
        this.az = cj2;
        XU xU2 = Wrapper.getInstance().getActiveModProfile().getBedColorChanger().a(this.a.c() instanceof afg, cj2.n(), cj2.p());
        if (xU2 != null) {
            this.a(ave.A().T().a(aQp.cXf[xU2.id()].toString()));
        }
        if (this.a.c() == afi.c) {
            return this;
        }
        int n2 = this.a.c().d((adq)this.o, cj2);
        this.ar *= (float)(n2 >> 16 & 0xFF) / 255.0f;
        this.as *= (float)(n2 >> 8 & 0xFF) / 255.0f;
        this.at *= (float)(n2 & 0xFF) / 255.0f;
        return this;
    }

    public beo l() {
        this.az = new cj(this.s, this.t, this.u);
        afh afh2 = this.a.c();
        if (afh2 == afi.c) {
            return this;
        }
        int n2 = afh2.h(this.a);
        this.ar *= (float)(n2 >> 16 & 0xFF) / 255.0f;
        this.as *= (float)(n2 >> 8 & 0xFF) / 255.0f;
        this.at *= (float)(n2 & 0xFF) / 255.0f;
        return this;
    }

    @Override
    public int a() {
        return 1;
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        awv awv2;
        d d2;
        float f8 = ((float)this.b + this.d / 4.0f) / 16.0f;
        float f9 = f8 + 0.015609375f;
        float f10 = ((float)this.c + this.e / 4.0f) / 16.0f;
        float f11 = f10 + 0.015609375f;
        float f12 = 0.1f * this.h;
        if (this.av != null) {
            f8 = this.av.a(this.d / 4.0f * 16.0f);
            f9 = this.av.a((this.d + 1.0f) / 4.0f * 16.0f);
            f10 = this.av.b(this.e / 4.0f * 16.0f);
            f11 = this.av.b((this.e + 1.0f) / 4.0f * 16.0f);
        }
        if ((d2 = db.getInstance().getWrapper().getActiveModProfile().getParticles()).isEnabled() && (awv2 = d2.getParticleSettings(this.getClass())) != null && awv2.getEnabled().getValue().booleanValue()) {
            aCN aCN2 = awv2.bkC();
            this.au = aCN2.getAlpha();
            f12 = awv2.bkB().floatValue();
        }
        float f13 = (float)(this.p + (this.s - this.p) * (double)f2 - aw);
        float f14 = (float)(this.q + (this.t - this.q) * (double)f2 - ax);
        float f15 = (float)(this.r + (this.u - this.r) * (double)f2 - ay);
        int n2 = this.b(f2);
        int n3 = n2 >> 16 & 0xFFFF;
        int n4 = n2 & 0xFFFF;
        bfd2.b((double)(f13 - f3 * f12 - f6 * f12), (double)(f14 - f4 * f12), (double)(f15 - f5 * f12 - f7 * f12)).a(f8, f11).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfd2.b((double)(f13 - f3 * f12 + f6 * f12), (double)(f14 + f4 * f12), (double)(f15 - f5 * f12 + f7 * f12)).a(f8, f10).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfd2.b((double)(f13 + f3 * f12 + f6 * f12), (double)(f14 + f4 * f12), (double)(f15 + f5 * f12 + f7 * f12)).a(f9, f10).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
        bfd2.b((double)(f13 + f3 * f12 - f6 * f12), (double)(f14 - f4 * f12), (double)(f15 + f5 * f12 - f7 * f12)).a(f9, f11).a(this.ar, this.as, this.at, this.au).a(n3, n4).d();
    }

    @Override
    public int b(float f2) {
        int n2 = super.b(f2);
        int n3 = 0;
        if (this.o.e(this.az)) {
            n3 = this.o.b(this.az, 0);
        }
        return n2 == 0 ? n3 : n2;
    }

    public static class a
    implements bed {
        public beb a(int n2, adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new beo(adm2, d2, d3, d4, d5, d6, d7, afh.d(nArray[0])).l();
        }
    }
}

