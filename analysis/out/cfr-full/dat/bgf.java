/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  afv
 *  agg
 *  ajz
 *  ajz$a
 *  aki
 *  alz
 *  amo
 *  bgg
 *  bms
 *  boq
 *  c
 *  cj
 *  df
 *  e
 *  jy
 *  ns
 *  zd
 */
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import net.badlion.a.R;
import net.badlion.a.aQE;
import net.badlion.a.aQt;
import net.badlion.a.ais;
import net.badlion.a.akC;
import net.badlion.a.bY;
import net.badlion.a.cM;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.aQ;
import net.badlion.clientcommon.util.W;
import static b.a;
import static c.a;

public class bgf {
    public boolean a(adq adq2, boq boq2, alz alz2, cj cj2, bfd bfd2) {
        afh afh2 = alz2.c();
        afh2.a(adq2, cj2);
        return this.a(adq2, boq2, alz2, cj2, bfd2, true);
    }

    public boolean a(adq adq2, boq boq2, alz alz2, cj cj2, bfd bfd2, boolean bl2) {
        boolean bl3 = ave.x() && alz2.c().r() == 0 && boq2.b();
        try {
            afh afh2 = alz2.c();
            return bl3 ? this.renderModelAmbientOcclusion(adq2, alz2, boq2, afh2, cj2, bfd2, bl2) : this.renderModelStandard(adq2, alz2, boq2, afh2, cj2, bfd2, bl2);
        }
        catch (Throwable throwable) {
            b b2 = a(throwable, "Tesselating block model");
            c c2 = b2.a("Block model being tesselated");
            a((c)c2, (cj)cj2, (alz)alz2);
            c2.a("Using AO", (Object)bl3);
            throw new e(b2);
        }
    }

    public boolean renderModelAmbientOcclusion(adq adq2, alz alz2, boq boq2, afh afh2, cj cj2, bfd bfd2, boolean bl2) {
        if (Wrapper.checkClearglassBlock(afh2, adq2, cj2)) {
            return true;
        }
        boolean bl3 = false;
        float[] fArray = new float[cq.values().length * 2];
        BitSet bitSet = new BitSet(3);
        b b2 = new b();
        for (cq cq2 : cq.values()) {
            List list = boq2.a(cq2);
            if (list.isEmpty()) continue;
            cj cj3 = cj2.a(cq2);
            if (bl2 && !afh2.a(adq2, cj3, cq2)) continue;
            if (bfd2 instanceof cM) {
                ((cM)bfd2).c(cq2);
            }
            this.renderModelAmbientOcclusionQuads(adq2, alz2, afh2, cj2, bfd2, list, fArray, bitSet, b2);
            bl3 = true;
        }
        List list = boq2.a();
        if (list.size() > 0) {
            this.renderModelAmbientOcclusionQuads(adq2, alz2, afh2, cj2, bfd2, list, fArray, bitSet, b2);
            bl3 = true;
        }
        return bl3;
    }

    public boolean renderModelStandard(adq adq2, alz alz2, boq boq2, afh afh2, cj cj2, bfd bfd2, boolean bl2) {
        if (Wrapper.checkClearglassBlock(afh2, adq2, cj2)) {
            return true;
        }
        boolean bl3 = false;
        BitSet bitSet = new BitSet(3);
        for (cq cq2 : cq.values()) {
            List list = boq2.a(cq2);
            if (list.isEmpty()) continue;
            cj cj3 = cj2.a(cq2);
            if (bl2 && !afh2.a(adq2, cj3, cq2)) continue;
            int n2 = afh2.c(adq2, cj3);
            if (bfd2 instanceof cM) {
                ((cM)bfd2).c(cq2);
            }
            this.renderModelStandardQuads(adq2, alz2, afh2, cj2, cq2, n2, false, bfd2, list, bitSet);
            bl3 = true;
        }
        List list = boq2.a();
        if (list.size() > 0) {
            this.renderModelStandardQuads(adq2, alz2, afh2, cj2, null, -1, true, bfd2, list, bitSet);
            bl3 = true;
        }
        return bl3;
    }

    private void renderModelAmbientOcclusionQuads(adq adq2, alz alz2, afh afh2, cj cj2, bfd bfd2, List<bgg> list, float[] fArray, BitSet bitSet, b b2) {
        double d2 = cj2.n();
        double d3 = cj2.o();
        double d4 = cj2.p();
        afh.a a2 = afh2.R();
        if (a2 != afh.a.a) {
            long l2 = ns.a((df)cj2);
            d2 += ((double)((float)(l2 >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            d4 += ((double)((float)(l2 >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (a2 == afh.a.c) {
                d3 += ((double)((float)(l2 >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        for (bgg bgg2 : list) {
            if (bfd2 instanceof cM) {
                ((cM)bfd2).c(bgg2.d());
            }
            this.a(afh2, bgg2.a(), bgg2.d(), fArray, bitSet);
            b2.a(adq2, afh2, cj2, bgg2.d(), fArray, bitSet);
            bfd2.a(bgg2.a());
            bfd2.a(b2.c[0], b2.c[1], b2.c[2], b2.c[3]);
            if (bgg2.b()) {
                float f2;
                float f3;
                float f4;
                int n2 = afh2.a(adq2, cj2, bgg2.c());
                if (bfk.a) {
                    n2 = bml.c(n2);
                }
                if (R.applyBiomeBlockBlending(afh2, adq2, cj2, bfd2, f4 = (float)(n2 >> 16 & 0xFF) / 255.0f, f3 = (float)(n2 >> 8 & 0xFF) / 255.0f, f2 = (float)(n2 & 0xFF) / 255.0f, b2.b)) {
                    bfd2.a(b2.b[0] * f4, b2.b[0] * f3, b2.b[0] * f2, 4);
                    bfd2.a(b2.b[1] * f4, b2.b[1] * f3, b2.b[1] * f2, 3);
                    bfd2.a(b2.b[2] * f4, b2.b[2] * f3, b2.b[2] * f2, 2);
                    bfd2.a(b2.b[3] * f4, b2.b[3] * f3, b2.b[3] * f2, 1);
                }
            } else {
                bfd2.a(b2.b[0], b2.b[0], b2.b[0], 4);
                bfd2.a(b2.b[1], b2.b[1], b2.b[1], 3);
                bfd2.a(b2.b[2], b2.b[2], b2.b[2], 2);
                bfd2.a(b2.b[3], b2.b[3], b2.b[3], 1);
            }
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (ais2.aDe() && (alz2.c() instanceof agg || alz2.c() instanceof ajz)) {
                int n3 = 0;
                if (alz2.c() instanceof ajz) {
                    amo amo2 = bY.a(alz2, "variant");
                    if (amo2 != null && alz2.b(amo2) == ajz.a.c) {
                        n3 = W.c(ais2.cracakedStoneBrickColor.Ay());
                    }
                } else {
                    n3 = W.c(ais2.dispenserColor.Ay());
                }
                if (n3 != 0) {
                    bfd2.a(n3);
                }
            }
            bfd2.a(d2, d3, d4);
        }
    }

    private void a(afh afh2, int[] nArray, cq cq2, float[] fArray, BitSet bitSet) {
        float f2;
        float f3 = 32.0f;
        float f4 = 32.0f;
        float f5 = 32.0f;
        float f6 = -32.0f;
        float f7 = -32.0f;
        float f8 = -32.0f;
        for (int i2 = 0; i2 < 4; ++i2) {
            f2 = Float.intBitsToFloat(nArray[i2 * 7]);
            float f9 = Float.intBitsToFloat(nArray[i2 * 7 + 1]);
            float f10 = Float.intBitsToFloat(nArray[i2 * 7 + 2]);
            f3 = Math.min(f3, f2);
            f4 = Math.min(f4, f9);
            f5 = Math.min(f5, f10);
            f6 = Math.max(f6, f2);
            f7 = Math.max(f7, f9);
            f8 = Math.max(f8, f10);
        }
        if (fArray != null) {
            fArray[cq.e.a()] = f3;
            fArray[cq.f.a()] = f6;
            fArray[cq.a.a()] = f4;
            fArray[cq.b.a()] = f7;
            fArray[cq.c.a()] = f5;
            fArray[cq.d.a()] = f8;
            fArray[cq.e.a() + cq.values().length] = 1.0f - f3;
            fArray[cq.f.a() + cq.values().length] = 1.0f - f6;
            fArray[cq.a.a() + cq.values().length] = 1.0f - f4;
            fArray[cq.b.a() + cq.values().length] = 1.0f - f7;
            fArray[cq.c.a() + cq.values().length] = 1.0f - f5;
            fArray[cq.d.a() + cq.values().length] = 1.0f - f8;
        }
        float f11 = 1.0E-4f;
        f2 = 0.9999f;
        switch (cq2) {
            case a: {
                bitSet.set(1, f3 >= 1.0E-4f || f5 >= 1.0E-4f || f6 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f4 < 1.0E-4f || afh2.d()) && f4 == f7);
                break;
            }
            case b: {
                bitSet.set(1, f3 >= 1.0E-4f || f5 >= 1.0E-4f || f6 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f7 > 0.9999f || afh2.d()) && f4 == f7);
                break;
            }
            case c: {
                bitSet.set(1, f3 >= 1.0E-4f || f4 >= 1.0E-4f || f6 <= 0.9999f || f7 <= 0.9999f);
                bitSet.set(0, (f5 < 1.0E-4f || afh2.d()) && f5 == f8);
                break;
            }
            case d: {
                bitSet.set(1, f3 >= 1.0E-4f || f4 >= 1.0E-4f || f6 <= 0.9999f || f7 <= 0.9999f);
                bitSet.set(0, (f8 > 0.9999f || afh2.d()) && f5 == f8);
                break;
            }
            case e: {
                bitSet.set(1, f4 >= 1.0E-4f || f5 >= 1.0E-4f || f7 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f3 < 1.0E-4f || afh2.d()) && f3 == f6);
                break;
            }
            case f: {
                bitSet.set(1, f4 >= 1.0E-4f || f5 >= 1.0E-4f || f7 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f6 > 0.9999f || afh2.d()) && f3 == f6);
            }
        }
    }

    private void renderModelStandardQuads(adq adq2, alz alz2, afh afh2, cj cj2, cq cq2, int n2, boolean bl2, bfd bfd2, List<bgg> list, BitSet bitSet) {
        double d2 = cj2.n();
        double d3 = cj2.o();
        double d4 = cj2.p();
        afh.a a2 = afh2.R();
        if (a2 != afh.a.a) {
            int n3 = cj2.n();
            int n4 = cj2.p();
            long l2 = (long)(n3 * 3129871) ^ (long)n4 * 116129781L;
            l2 = l2 * l2 * 42317861L + l2 * 11L;
            d2 += ((double)((float)(l2 >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            d4 += ((double)((float)(l2 >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (a2 == afh.a.c) {
                d3 += ((double)((float)(l2 >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        for (bgg bgg2 : list) {
            amo amo2;
            Map<amo, Comparable> map;
            Object object;
            if (bfd2 instanceof cM) {
                ((cM)bfd2).c(bgg2.d());
            }
            if (bl2) {
                this.a(afh2, bgg2.a(), bgg2.d(), (float[])null, bitSet);
                n2 = bitSet.get(0) ? afh2.c(adq2, cj2.a(bgg2.d())) : afh2.c(adq2, cj2);
            }
            bfd2.a(bgg2.a());
            bfd2.a(n2, n2, n2, n2);
            int n5 = -1;
            aQ aQ2 = db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
            if (aQ2 != null && aQ2.beE()) {
                Comparable comparable;
                object = "none";
                if (afh2 instanceof afv && (comparable = (map = ((ama.a)adq2.p(cj2)).getHashProperties()).get(afv.a)) != null) {
                    object = ((zd)afv.a.b().cast(comparable)).l();
                }
                n5 = net.badlion.clientcommon.hooks.c.a(new aQt(new cj(cj2.n(), cj2.o(), cj2.p())), (String)object, ((jy)afh.c.c((Object)afh2)).a());
            }
            if (((ais)(object = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).aDe() && (alz2.c() instanceof agg || alz2.c() instanceof ajz)) {
                if (alz2.c() instanceof ajz) {
                    map = bY.a(alz2, "variant");
                    if (map != null && alz2.b(map) == ajz.a.c) {
                        n5 = W.c(((ais)object).cracakedStoneBrickColor.Ay());
                    }
                } else {
                    n5 = W.c(((ais)object).dispenserColor.Ay());
                }
            }
            if (bgg2.b() || n5 != -1) {
                float f2;
                float f3;
                float f4;
                int n6 = afh2.a(adq2, cj2, bgg2.c());
                if (bfk.a) {
                    n6 = bml.c(n6);
                }
                if (n5 != -1 && !bgg2.b()) {
                    n6 = n5;
                }
                if (R.applyBiomeBlockBlending(afh2, adq2, cj2, bfd2, f4 = (float)(n6 >> 16 & 0xFF) / 255.0f, f3 = (float)(n6 >> 8 & 0xFF) / 255.0f, f2 = (float)(n6 & 0xFF) / 255.0f, null)) {
                    bfd2.a(f4, f3, f2, 4);
                    bfd2.a(f4, f3, f2, 3);
                    bfd2.a(f4, f3, f2, 2);
                    bfd2.a(f4, f3, f2, 1);
                }
            }
            if (((ais)object).aDe() && afh2 instanceof aki && ((Boolean)alz2.b(amo2 = bY.a(alz2, "attached"))).booleanValue()) {
                long l3 = cj2.g();
                if (akC.aJz().get(l3) == null) {
                    akC.aJz().put(l3, new aQE(alz2));
                }
            }
            bfd2.a(d2, d3, d4);
        }
    }

    public void a(boq boq2, float f2, float f3, float f4, float f5) {
        for (cq cq2 : cq.values()) {
            this.a(f2, f3, f4, f5, boq2.a(cq2));
        }
        this.a(f2, f3, f4, f5, boq2.a());
    }

    public void a(boq boq2, alz alz2, float f2, boolean bl2) {
        afh afh2 = alz2.c();
        afh2.j();
        bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
        int n2 = afh2.h(afh2.b(alz2));
        if (bfk.a) {
            n2 = bml.c(n2);
        }
        float f3 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n2 & 0xFF) / 255.0f;
        if (!bl2) {
            bfl.c(f2, f2, f2, 1.0f);
        }
        this.a(boq2, f2, f3, f4, f5);
    }

    private void a(float f2, float f3, float f4, float f5, List<bgg> list) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        for (bgg bgg2 : list) {
            bfd2.a(7, bms.b);
            bfd2.a(bgg2.a());
            if (bgg2.b()) {
                bfd2.d(f3 * f2, f4 * f2, f5 * f2);
            } else {
                bfd2.d(f2, f2, f2);
            }
            df df2 = bgg2.d().m();
            bfd2.b(df2.n(), df2.o(), df2.p());
            bfx2.b();
        }
    }

    static enum c {
        a(0, 1, 2, 3),
        b(2, 3, 0, 1),
        c(3, 0, 1, 2),
        d(0, 1, 2, 3),
        e(3, 0, 1, 2),
        f(1, 2, 3, 0);

        private final int g;
        private final int h;
        private final int i;
        private final int j;
        private static final c[] k;

        private c(int n3, int n4, int n5, int n6) {
            this.g = n3;
            this.h = n4;
            this.i = n5;
            this.j = n6;
        }

        public static c a(cq cq2) {
            return k[cq2.a()];
        }

        static {
            k = new c[6];
            bgf$c.k[cq.a.a()] = a;
            bgf$c.k[cq.b.a()] = b;
            bgf$c.k[cq.c.a()] = c;
            bgf$c.k[cq.d.a()] = d;
            bgf$c.k[cq.e.a()] = e;
            bgf$c.k[cq.f.a()] = f;
        }
    }

    public static enum d {
        a(cq.a, false),
        b(cq.b, false),
        c(cq.c, false),
        d(cq.d, false),
        e(cq.e, false),
        f(cq.f, false),
        g(cq.a, true),
        h(cq.b, true),
        i(cq.c, true),
        j(cq.d, true),
        k(cq.e, true),
        l(cq.f, true);

        protected final int m;

        private d(cq cq2, boolean bl2) {
            this.m = cq2.a() + (bl2 ? cq.values().length : 0);
        }
    }

    public static enum a {
        a(new cq[]{cq.e, cq.f, cq.c, cq.d}, 0.5f, false, new d[0], new d[0], new d[0], new d[0]),
        b(new cq[]{cq.f, cq.e, cq.c, cq.d}, 1.0f, false, new d[0], new d[0], new d[0], new d[0]),
        c(new cq[]{cq.b, cq.a, cq.f, cq.e}, 0.8f, true, new d[]{bgf$d.b, bgf$d.k, bgf$d.b, bgf$d.e, bgf$d.h, bgf$d.e, bgf$d.h, bgf$d.k}, new d[]{bgf$d.b, bgf$d.l, bgf$d.b, bgf$d.f, bgf$d.h, bgf$d.f, bgf$d.h, bgf$d.l}, new d[]{bgf$d.a, bgf$d.l, bgf$d.a, bgf$d.f, bgf$d.g, bgf$d.f, bgf$d.g, bgf$d.l}, new d[]{bgf$d.a, bgf$d.k, bgf$d.a, bgf$d.e, bgf$d.g, bgf$d.e, bgf$d.g, bgf$d.k}),
        d(new cq[]{cq.e, cq.f, cq.a, cq.b}, 0.8f, true, new d[]{bgf$d.b, bgf$d.k, bgf$d.h, bgf$d.k, bgf$d.h, bgf$d.e, bgf$d.b, bgf$d.e}, new d[]{bgf$d.a, bgf$d.k, bgf$d.g, bgf$d.k, bgf$d.g, bgf$d.e, bgf$d.a, bgf$d.e}, new d[]{bgf$d.a, bgf$d.l, bgf$d.g, bgf$d.l, bgf$d.g, bgf$d.f, bgf$d.a, bgf$d.f}, new d[]{bgf$d.b, bgf$d.l, bgf$d.h, bgf$d.l, bgf$d.h, bgf$d.f, bgf$d.b, bgf$d.f}),
        e(new cq[]{cq.b, cq.a, cq.c, cq.d}, 0.6f, true, new d[]{bgf$d.b, bgf$d.d, bgf$d.b, bgf$d.j, bgf$d.h, bgf$d.j, bgf$d.h, bgf$d.d}, new d[]{bgf$d.b, bgf$d.c, bgf$d.b, bgf$d.i, bgf$d.h, bgf$d.i, bgf$d.h, bgf$d.c}, new d[]{bgf$d.a, bgf$d.c, bgf$d.a, bgf$d.i, bgf$d.g, bgf$d.i, bgf$d.g, bgf$d.c}, new d[]{bgf$d.a, bgf$d.d, bgf$d.a, bgf$d.j, bgf$d.g, bgf$d.j, bgf$d.g, bgf$d.d}),
        f(new cq[]{cq.a, cq.b, cq.c, cq.d}, 0.6f, true, new d[]{bgf$d.g, bgf$d.d, bgf$d.g, bgf$d.j, bgf$d.a, bgf$d.j, bgf$d.a, bgf$d.d}, new d[]{bgf$d.g, bgf$d.c, bgf$d.g, bgf$d.i, bgf$d.a, bgf$d.i, bgf$d.a, bgf$d.c}, new d[]{bgf$d.h, bgf$d.c, bgf$d.h, bgf$d.i, bgf$d.b, bgf$d.i, bgf$d.b, bgf$d.c}, new d[]{bgf$d.h, bgf$d.d, bgf$d.h, bgf$d.j, bgf$d.b, bgf$d.j, bgf$d.b, bgf$d.d});

        protected final cq[] g;
        protected final float h;
        protected final boolean i;
        protected final d[] j;
        protected final d[] k;
        protected final d[] l;
        protected final d[] m;
        private static final a[] n;

        private a(cq[] cqArray, float f2, boolean bl2, d[] dArray, d[] dArray2, d[] dArray3, d[] dArray4) {
            this.g = cqArray;
            this.h = f2;
            this.i = bl2;
            this.j = dArray;
            this.k = dArray2;
            this.l = dArray3;
            this.m = dArray4;
        }

        public static a a(cq cq2) {
            return n[cq2.a()];
        }

        static {
            n = new a[6];
            bgf$a.n[cq.a.a()] = a;
            bgf$a.n[cq.b.a()] = b;
            bgf$a.n[cq.c.a()] = c;
            bgf$a.n[cq.d.a()] = d;
            bgf$a.n[cq.e.a()] = e;
            bgf$a.n[cq.f.a()] = f;
        }
    }

    class b {
        private final float[] b = new float[4];
        private final int[] c = new int[4];

        b() {
        }

        public void a(adq adq2, afh afh2, cj cj2, cq cq2, float[] fArray, BitSet bitSet) {
            int n2;
            float f2;
            int n3;
            float f3;
            int n4;
            float f4;
            int n5;
            float f5;
            cj cj3 = bitSet.get(0) ? cj2.a(cq2) : cj2;
            a a2 = a.a(cq2);
            cj cj4 = cj3.a(a2.g[0]);
            cj cj5 = cj3.a(a2.g[1]);
            cj cj6 = cj3.a(a2.g[2]);
            cj cj7 = cj3.a(a2.g[3]);
            int n6 = afh2.c(adq2, cj4);
            int n7 = afh2.c(adq2, cj5);
            int n8 = afh2.c(adq2, cj6);
            int n9 = afh2.c(adq2, cj7);
            float f6 = adq2.p(cj4).c().h();
            float f7 = adq2.p(cj5).c().h();
            float f8 = adq2.p(cj6).c().h();
            float f9 = adq2.p(cj7).c().h();
            boolean bl2 = adq2.p(cj4.a(cq2)).c().q();
            boolean bl3 = adq2.p(cj5.a(cq2)).c().q();
            boolean bl4 = adq2.p(cj6.a(cq2)).c().q();
            boolean bl5 = adq2.p(cj7.a(cq2)).c().q();
            if (!bl4 && !bl2) {
                f5 = f6;
                n5 = n6;
            } else {
                cj cj8 = cj4.a(a2.g[2]);
                f5 = adq2.p(cj8).c().h();
                n5 = afh2.c(adq2, cj8);
            }
            if (!bl5 && !bl2) {
                f4 = f6;
                n4 = n6;
            } else {
                cj cj9 = cj4.a(a2.g[3]);
                f4 = adq2.p(cj9).c().h();
                n4 = afh2.c(adq2, cj9);
            }
            if (!bl4 && !bl3) {
                f3 = f7;
                n3 = n7;
            } else {
                cj cj10 = cj5.a(a2.g[2]);
                f3 = adq2.p(cj10).c().h();
                n3 = afh2.c(adq2, cj10);
            }
            if (!bl5 && !bl3) {
                f2 = f7;
                n2 = n7;
            } else {
                cj cj11 = cj5.a(a2.g[3]);
                f2 = adq2.p(cj11).c().h();
                n2 = afh2.c(adq2, cj11);
            }
            int n10 = afh2.c(adq2, cj2);
            if (bitSet.get(0) || !adq2.p(cj2.a(cq2)).c().c()) {
                n10 = afh2.c(adq2, cj2.a(cq2));
            }
            float f10 = bitSet.get(0) ? adq2.p(cj3).c().h() : adq2.p(cj2).c().h();
            c c2 = bgf$c.a(cq2);
            if (bitSet.get(1) && a2.i) {
                float f11 = (f9 + f6 + f4 + f10) * 0.25f;
                float f12 = (f8 + f6 + f5 + f10) * 0.25f;
                float f13 = (f8 + f7 + f3 + f10) * 0.25f;
                float f14 = (f9 + f7 + f2 + f10) * 0.25f;
                float f15 = fArray[a2.j[0].m] * fArray[a2.j[1].m];
                float f16 = fArray[a2.j[2].m] * fArray[a2.j[3].m];
                float f17 = fArray[a2.j[4].m] * fArray[a2.j[5].m];
                float f18 = fArray[a2.j[6].m] * fArray[a2.j[7].m];
                float f19 = fArray[a2.k[0].m] * fArray[a2.k[1].m];
                float f20 = fArray[a2.k[2].m] * fArray[a2.k[3].m];
                float f21 = fArray[a2.k[4].m] * fArray[a2.k[5].m];
                float f22 = fArray[a2.k[6].m] * fArray[a2.k[7].m];
                float f23 = fArray[a2.l[0].m] * fArray[a2.l[1].m];
                float f24 = fArray[a2.l[2].m] * fArray[a2.l[3].m];
                float f25 = fArray[a2.l[4].m] * fArray[a2.l[5].m];
                float f26 = fArray[a2.l[6].m] * fArray[a2.l[7].m];
                float f27 = fArray[a2.m[0].m] * fArray[a2.m[1].m];
                float f28 = fArray[a2.m[2].m] * fArray[a2.m[3].m];
                float f29 = fArray[a2.m[4].m] * fArray[a2.m[5].m];
                float f30 = fArray[a2.m[6].m] * fArray[a2.m[7].m];
                this.b[((c)c2).g] = f11 * f15 + f12 * f16 + f13 * f17 + f14 * f18;
                this.b[((c)c2).h] = f11 * f19 + f12 * f20 + f13 * f21 + f14 * f22;
                this.b[((c)c2).i] = f11 * f23 + f12 * f24 + f13 * f25 + f14 * f26;
                this.b[((c)c2).j] = f11 * f27 + f12 * f28 + f13 * f29 + f14 * f30;
                int n11 = this.a(n9, n6, n4, n10);
                int n12 = this.a(n8, n6, n5, n10);
                int n13 = this.a(n8, n7, n3, n10);
                int n14 = this.a(n9, n7, n2, n10);
                this.c[((c)c2).g] = this.a(n11, n12, n13, n14, f15, f16, f17, f18);
                this.c[((c)c2).h] = this.a(n11, n12, n13, n14, f19, f20, f21, f22);
                this.c[((c)c2).i] = this.a(n11, n12, n13, n14, f23, f24, f25, f26);
                this.c[((c)c2).j] = this.a(n11, n12, n13, n14, f27, f28, f29, f30);
            } else {
                float f31 = (f9 + f6 + f4 + f10) * 0.25f;
                float f32 = (f8 + f6 + f5 + f10) * 0.25f;
                float f33 = (f8 + f7 + f3 + f10) * 0.25f;
                float f34 = (f9 + f7 + f2 + f10) * 0.25f;
                this.c[((c)c2).g] = this.a(n9, n6, n4, n10);
                this.c[((c)c2).h] = this.a(n8, n6, n5, n10);
                this.c[((c)c2).i] = this.a(n8, n7, n3, n10);
                this.c[((c)c2).j] = this.a(n9, n7, n2, n10);
                this.b[((c)c2).g] = f31;
                this.b[((c)c2).h] = f32;
                this.b[((c)c2).i] = f33;
                this.b[((c)c2).j] = f34;
            }
        }

        private int a(int n2, int n3, int n4, int n5) {
            if (n2 == 0) {
                n2 = n5;
            }
            if (n3 == 0) {
                n3 = n5;
            }
            if (n4 == 0) {
                n4 = n5;
            }
            return n2 + n3 + n4 + n5 >> 2 & 0xFF00FF;
        }

        private int a(int n2, int n3, int n4, int n5, float f2, float f3, float f4, float f5) {
            int n6 = (int)((float)(n2 >> 16 & 0xFF) * f2 + (float)(n3 >> 16 & 0xFF) * f3 + (float)(n4 >> 16 & 0xFF) * f4 + (float)(n5 >> 16 & 0xFF) * f5) & 0xFF;
            int n7 = (int)((float)(n2 & 0xFF) * f2 + (float)(n3 & 0xFF) * f3 + (float)(n4 & 0xFF) * f4 + (float)(n5 & 0xFF) * f5) & 0xFF;
            return n6 << 16 | n7;
        }
    }
}

