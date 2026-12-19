/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  alz
 *  amo
 *  avc
 *  bgr$b
 *  boq
 *  cj
 *  jy
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.client.mods.render;

import java.util.Random;
import net.badlion.a.XG;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.c;
import org.lwjgl.opengl.GL11;

@aBP
public class ItemPhysic
extends c {
    private static final ave mc = ave.A();
    private static final Random random = new Random();

    public boolean doRender(bjf bjf2, pk pk2, double d2, double d3, double d4) {
        float f2;
        uz uz2 = (uz)pk2;
        zx zx2 = uz2.l();
        if (uz2.o() == 0) {
            return false;
        }
        random.setSeed(zx2.b() == null ? 187L : (long)(zw.b(zx2.b()) + zx2.i()));
        jy jy2 = bmh.g;
        bjf2.a(jy2);
        bjf2.d().a.b(jy2).b(false, false);
        db.iW.aeo();
        db.iW.i(516, 0.1f);
        db.iW.adZ();
        avc.b();
        db.iW.n(770, 771, 1, 0);
        db.iW.aes();
        boq boq2 = mc.ag().a().a(zx2);
        int n2 = this.getModelCount(zx2);
        boolean bl2 = boq2.c();
        boolean bl3 = !mc.V() && uz2.o() > 0 && (bl2 || ItemPhysic.mc.af().g != null);
        double d5 = (double)(System.nanoTime() - this.tick) / 2500000.0 * this.rotateSpeed.doubleValue();
        db.iW.s((float)d2, (float)d3, (float)d4);
        GL11.glRotatef((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)uz2.y, (float)0.0f, (float)0.0f, (float)1.0f);
        if (bl2) {
            db.iW.z(0.0, -0.2, -0.08);
        } else if (pk2.o.p(pk2.c()).c() == afi.aH) {
            db.iW.z(0.0, 0.0, -0.14);
        } else {
            db.iW.z(0.0, 0.0, -0.04);
        }
        if (bl3) {
            Double d6;
            double d7;
            if (bl2) {
                if (!uz2.C) {
                    d7 = d5 * 2.0;
                    d6 = this.getFluidDensity(uz2, true);
                    if (d6 != null) {
                        d7 /= d6 / 1000.0 * 10.0;
                    }
                    uz2.z = (float)((double)uz2.z + d7);
                }
            } else if (!(Double.isNaN(uz2.s) || Double.isNaN(uz2.t) || Double.isNaN(uz2.u) || uz2.o == null)) {
                if (uz2.C) {
                    uz2.z = 0.0f;
                } else {
                    d7 = d5 * 2.0;
                    d6 = this.getFluidDensity(uz2, false);
                    if (d6 != null) {
                        d7 /= d6 / 1000.0 * 10.0;
                    }
                    uz2.z = (float)((double)uz2.z + d7);
                }
            }
            if (bl2) {
                db.iW.z(0.0, 0.2, 0.0);
            }
            db.iW.A(uz2.z, 1.0f, 0.0f, 0.0f);
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (!bl2) {
            float f3 = -0.0f * (float)(n2 - 1) * 0.5f;
            f2 = -0.0f * (float)(n2 - 1) * 0.5f;
            float f4 = -0.09375f * (float)(n2 - 1) * 0.5f;
            db.iW.s(f3, f2, f4);
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            if (bl2) {
                db.iW.aes();
                if (i2 > 0) {
                    f2 = (random.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    float f5 = (random.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    float f6 = (random.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    db.iW.s(f2, f5, f6);
                }
                f2 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().u(zx2.getBadlionItemStack());
                bfl.a(f2, f2, f2);
                boq2.f().a(bgr.b.f);
                mc.ag().a(zx2, boq2);
                db.iW.aet();
                continue;
            }
            db.iW.aes();
            f2 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().v(zx2.getBadlionItemStack());
            bfl.a(f2, f2, f2);
            boq2.f().a(bgr.b.f);
            mc.ag().a(zx2, boq2);
            db.iW.aet();
            db.iW.s(0.0f, 0.0f, 0.05375f);
        }
        db.iW.aet();
        db.iW.aep();
        db.iW.aea();
        bjf2.a(bmh.g);
        bjf2.d().a.b(jy2).a();
        return true;
    }

    private ahv getFluid(uz uz2, boolean bl2) {
        int n2;
        cj cj2;
        alz alz2;
        afh afh2;
        if (uz2.o == null) {
            return null;
        }
        double d2 = uz2.t + (double)uz2.aS();
        int n3 = XG.w(uz2.s);
        int n4 = XG.w(XG.w(d2));
        if (bl2) {
            --n4;
        }
        if (!((afh2 = (alz2 = uz2.o.p(cj2 = new cj(n3, n4, n2 = XG.w(uz2.u)))).c()) instanceof ahv)) {
            return null;
        }
        ahv ahv2 = (ahv)afh2;
        if (bl2) {
            return ahv2;
        }
        double d3 = ahv.b((Integer)alz2.b((amo)ahv.b));
        if (d3 < 0.0 ? d2 > (double)n4 + (1.0 - (d3 *= -1.0)) : d2 < (double)n4 + d3) {
            return ahv2;
        }
        return null;
    }

    private Double getFluidDensity(uz uz2, boolean bl2) {
        ahv ahv2 = this.getFluid(uz2, false);
        if (ahv2 == null) {
            if (bl2) {
                ahv2 = this.getFluid(uz2, true);
            }
            if (ahv2 == null) {
                return null;
            }
        }
        if (ahv2 == afi.j || ahv2 == afi.i) {
            return 1000.0;
        }
        return 3000.0;
    }

    private int getModelCount(zx zx2) {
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
}

