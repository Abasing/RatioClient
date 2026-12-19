/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bed
 *  bms
 *  cj
 *  jy
 */
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;

public class bds
extends beb {
    private static final jy a = new jy("textures/particle/footprint.png");
    private int az;
    private int aA;
    private bmj aB;

    protected bds(bmj bmj2, adm adm2, double d2, double d3, double d4) {
        super(adm2, d2, d3, d4, 0.0, 0.0, 0.0);
        this.aB = bmj2;
        this.x = 0.0;
        this.w = 0.0;
        this.v = 0.0;
        this.aA = 200;
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        ais ais2;
        float f8;
        float f9;
        float f10 = ((float)this.az + f2) / (float)this.aA;
        if ((f9 = 2.0f - (f10 *= f10) * 2.0f) > 1.0f) {
            f9 = 1.0f;
        }
        f9 *= 0.2f;
        bfl.f();
        float f11 = 0.125f;
        float f12 = (float)(this.s - aw);
        float f13 = (float)(this.t - ax);
        float f14 = (float)(this.u - ay);
        float f15 = f8 = this.o.o(new cj((pk)this));
        if (asw.isOnSkyblock() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInHub() && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled() && ais2.mythologicalRitualRedParticles.isTrue()) {
            f15 = 1.0f;
            f8 = 0.0f;
            f9 = 0.5f;
        }
        this.aB.a(a);
        bfl.l();
        bfl.b(770, 771);
        bfd2.a(7, bms.i);
        bfd2.b((double)(f12 - 0.125f), (double)f13, (double)(f14 + 0.125f)).a(0.0, 1.0).a(f15, f8, f8, f9).d();
        bfd2.b((double)(f12 + 0.125f), (double)f13, (double)(f14 + 0.125f)).a(1.0, 1.0).a(f15, f8, f8, f9).d();
        bfd2.b((double)(f12 + 0.125f), (double)f13, (double)(f14 - 0.125f)).a(1.0, 0.0).a(f15, f8, f8, f9).d();
        bfd2.b((double)(f12 - 0.125f), (double)f13, (double)(f14 - 0.125f)).a(0.0, 0.0).a(f15, f8, f8, f9).d();
        bfx.a().b();
        bfl.k();
        bfl.e();
    }

    @Override
    public void t_() {
        ++this.az;
        if (this.az == this.aA) {
            this.J();
        }
    }

    @Override
    public int a() {
        return 3;
    }

    public static class a
    implements bed {
        public beb a(int n2, adm adm2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            return new bds(ave.A().P(), adm2, d2, d3, d4);
        }
    }
}

