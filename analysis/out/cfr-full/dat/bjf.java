/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgr$b
 *  boq
 *  jy
 *  ns
 */
import java.util.Random;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.render.ItemPhysic;
import net.badlion.clientcommon.mods.render.f;

public class bjf
extends biv<uz> {
    private final bjh a;
    private Random e = new Random();

    public bjf(biu biu2, bjh bjh2) {
        super(biu2);
        this.a = bjh2;
        this.c = 0.15f;
        this.d = 0.75f;
    }

    private int a(uz uz2, double d2, double d3, double d4, float f2, boq boq2) {
        float f3;
        zx zx2 = uz2.l();
        zw zw2 = zx2.b();
        if (zw2 == null) {
            return 0;
        }
        boolean bl2 = boq2.c();
        int n2 = this.a(zx2);
        float f4 = 0.25f;
        float f5 = ns.a((float)(((float)uz2.o() + f2) / 10.0f + uz2.a)) * 0.1f + 0.1f;
        float f6 = boq2.f().b((bgr.b)bgr.b.f).d.y;
        bfl.b((float)d2, (float)d3 + f5 + 0.25f * f6, (float)d4);
        if (bl2 || this.b.g != null) {
            boolean bl3;
            f f7 = Wrapper.getInstance().getActiveModProfile().getAnimations();
            boolean bl4 = bl3 = f7.isEnabled() && f7.bcN().isTrue();
            if (bl3) {
                bfl.b(180.0f - this.b.e, 0.0f, 1.0f, 0.0f);
                bfl.b(-this.b.f, 1.0f, 0.0f, 0.0f);
            } else {
                f3 = (((float)uz2.o() + f2) / 20.0f + uz2.a) * 57.295776f;
                bfl.b(f3, 0.0f, 1.0f, 0.0f);
            }
        }
        if (!bl2) {
            float f8 = -0.0f * (float)(n2 - 1) * 0.5f;
            float f9 = -0.0f * (float)(n2 - 1) * 0.5f;
            f3 = -0.046875f * (float)(n2 - 1) * 0.5f;
            bfl.b(f8, f9, f3);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        return n2;
    }

    private int a(zx zx2) {
        int n2 = 1;
        if (zx2.b > 48) {
            n2 = 5;
        } else if (zx2.b > 32) {
            n2 = 4;
        } else if (zx2.b > 16) {
            n2 = 3;
        } else if (zx2.b > 1) {
            n2 = 2;
        }
        return n2;
    }

    @Override
    public void a(uz uz2, double d2, double d3, double d4, float f2, float f3) {
        ItemPhysic itemPhysic = (ItemPhysic)Wrapper.getInstance().getActiveModProfile().getItemPhysic();
        if (itemPhysic.isEnabled() && itemPhysic.doRender(this, uz2, d2, d3, d4)) {
            super.a(uz2, d2, d3, d4, f2, f3);
            return;
        }
        zx zx2 = uz2.l();
        this.e.setSeed(187L);
        boolean bl2 = false;
        if (this.c(uz2)) {
            this.b.a.b(this.a(uz2)).b(false, false);
            bl2 = true;
        }
        bfl.B();
        bfl.a(516, 0.1f);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.E();
        boq boq2 = this.a.a().a(zx2);
        int n2 = this.a(uz2, d2, d3, d4, f3, boq2);
        for (int i2 = 0; i2 < n2; ++i2) {
            float f4;
            float f5;
            float f6;
            if (boq2.c()) {
                bfl.E();
                if (i2 > 0) {
                    f6 = (this.e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    f5 = (this.e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    f4 = (this.e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    bfl.b(f6, f5, f4);
                }
                f5 = (f6 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().u(uz2.l().getBadlionItemStack())) == 0.5f ? 0.0f : 0.3f;
                bfl.a(f6, f6, f6);
                bfl.b(0.0f, f5, 0.0f);
                boq2.f().a(bgr.b.f);
                this.a.a(zx2, boq2);
                bfl.F();
                continue;
            }
            bfl.E();
            f6 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().v(uz2.l().getBadlionItemStack());
            f5 = f6 == 1.0f ? 0.0f : 0.2f;
            bfl.a(f6, f6, f6);
            bfl.b(0.0f, f5, 0.0f);
            boq2.f().a(bgr.b.f);
            this.a.a(zx2, boq2);
            bfl.F();
            f4 = boq2.f().o.d.x;
            float f7 = boq2.f().o.d.y;
            float f8 = boq2.f().o.d.z;
            bfl.b(0.0f * f4, 0.0f * f7, 0.046875f * f8);
        }
        bfl.F();
        bfl.C();
        bfl.k();
        this.c(uz2);
        if (bl2) {
            this.b.a.b(this.a(uz2)).a();
        }
        super.a(uz2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(uz uz2) {
        return bmh.g;
    }
}

