import java.util.BitSet;
import java.util.List;

public class bgf {
   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5) {
      afh ☃ = ☃.c();
      ☃.a(☃, ☃);
      return this.a(☃, ☃, ☃, ☃, ☃, true);
   }

   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6) {
      boolean ☃ = ave.x() && ☃.c().r() == 0 && ☃.b();

      try {
         afh ☃x = ☃.c();
         return ☃ ? this.a(☃, ☃, ☃x, ☃, ☃, ☃) : this.b(☃, ☃, ☃x, ☃, ☃, ☃);
      } catch (Throwable var11) {
         b ☃xx = b.a(var11, "Tesselating block model");
         c ☃xxx = ☃xx.a("Block model being tesselated");
         c.a(☃xxx, ☃, ☃);
         ☃xxx.a("Using AO", ☃);
         throw new e(☃xx);
      }
   }

   public boolean a(adq var1, boq var2, afh var3, cj var4, bfd var5, boolean var6) {
      boolean ☃ = false;
      float[] ☃x = new float[cq.values().length * 2];
      BitSet ☃xx = new BitSet(3);
      bgf.b ☃xxx = new bgf.b();

      for (cq ☃xxxx : cq.values()) {
         List<bgg> ☃xxxxx = ☃.a(☃xxxx);
         if (!☃xxxxx.isEmpty()) {
            cj ☃xxxxxx = ☃.a(☃xxxx);
            if (!☃ || ☃.a(☃, ☃xxxxxx, ☃xxxx)) {
               this.a(☃, ☃, ☃, ☃, ☃xxxxx, ☃x, ☃xx, ☃xxx);
               ☃ = true;
            }
         }
      }

      List<bgg> ☃xxxxx = ☃.a();
      if (☃xxxxx.size() > 0) {
         this.a(☃, ☃, ☃, ☃, ☃xxxxx, ☃x, ☃xx, ☃xxx);
         ☃ = true;
      }

      return ☃;
   }

   public boolean b(adq var1, boq var2, afh var3, cj var4, bfd var5, boolean var6) {
      boolean ☃ = false;
      BitSet ☃x = new BitSet(3);

      for (cq ☃xx : cq.values()) {
         List<bgg> ☃xxx = ☃.a(☃xx);
         if (!☃xxx.isEmpty()) {
            cj ☃xxxx = ☃.a(☃xx);
            if (!☃ || ☃.a(☃, ☃xxxx, ☃xx)) {
               int ☃xxxxx = ☃.c(☃, ☃xxxx);
               this.a(☃, ☃, ☃, ☃xx, ☃xxxxx, false, ☃, ☃xxx, ☃x);
               ☃ = true;
            }
         }
      }

      List<bgg> ☃xxx = ☃.a();
      if (☃xxx.size() > 0) {
         this.a(☃, ☃, ☃, null, -1, true, ☃, ☃xxx, ☃x);
         ☃ = true;
      }

      return ☃;
   }

   private void a(adq var1, afh var2, cj var3, bfd var4, List<bgg> var5, float[] var6, BitSet var7, bgf.b var8) {
      double ☃ = ☃.n();
      double ☃x = ☃.o();
      double ☃xx = ☃.p();
      afh.a ☃xxx = ☃.R();
      if (☃xxx != afh.a.a) {
         long ☃xxxx = ns.a(☃);
         ☃ += ((float)(☃xxxx >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         ☃xx += ((float)(☃xxxx >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (☃xxx == afh.a.c) {
            ☃x += ((float)(☃xxxx >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (bgg ☃xxxx : ☃) {
         this.a(☃, ☃xxxx.a(), ☃xxxx.d(), ☃, ☃);
         ☃.a(☃, ☃, ☃, ☃xxxx.d(), ☃, ☃);
         ☃.a(☃xxxx.a());
         ☃.a(☃.c[0], ☃.c[1], ☃.c[2], ☃.c[3]);
         if (☃xxxx.b()) {
            int ☃xxxxx = ☃.a(☃, ☃, ☃xxxx.c());
            if (bfk.a) {
               ☃xxxxx = bml.c(☃xxxxx);
            }

            float ☃xxxxxx = (☃xxxxx >> 16 & 0xFF) / 255.0F;
            float ☃xxxxxxx = (☃xxxxx >> 8 & 0xFF) / 255.0F;
            float ☃xxxxxxxx = (☃xxxxx & 0xFF) / 255.0F;
            ☃.a(☃.b[0] * ☃xxxxxx, ☃.b[0] * ☃xxxxxxx, ☃.b[0] * ☃xxxxxxxx, 4);
            ☃.a(☃.b[1] * ☃xxxxxx, ☃.b[1] * ☃xxxxxxx, ☃.b[1] * ☃xxxxxxxx, 3);
            ☃.a(☃.b[2] * ☃xxxxxx, ☃.b[2] * ☃xxxxxxx, ☃.b[2] * ☃xxxxxxxx, 2);
            ☃.a(☃.b[3] * ☃xxxxxx, ☃.b[3] * ☃xxxxxxx, ☃.b[3] * ☃xxxxxxxx, 1);
         } else {
            ☃.a(☃.b[0], ☃.b[0], ☃.b[0], 4);
            ☃.a(☃.b[1], ☃.b[1], ☃.b[1], 3);
            ☃.a(☃.b[2], ☃.b[2], ☃.b[2], 2);
            ☃.a(☃.b[3], ☃.b[3], ☃.b[3], 1);
         }

         ☃.a(☃, ☃x, ☃xx);
      }
   }

   private void a(afh var1, int[] var2, cq var3, float[] var4, BitSet var5) {
      float ☃ = 32.0F;
      float ☃x = 32.0F;
      float ☃xx = 32.0F;
      float ☃xxx = -32.0F;
      float ☃xxxx = -32.0F;
      float ☃xxxxx = -32.0F;

      for (int ☃xxxxxx = 0; ☃xxxxxx < 4; ☃xxxxxx++) {
         float ☃xxxxxxx = Float.intBitsToFloat(☃[☃xxxxxx * 7]);
         float ☃xxxxxxxx = Float.intBitsToFloat(☃[☃xxxxxx * 7 + 1]);
         float ☃xxxxxxxxx = Float.intBitsToFloat(☃[☃xxxxxx * 7 + 2]);
         ☃ = Math.min(☃, ☃xxxxxxx);
         ☃x = Math.min(☃x, ☃xxxxxxxx);
         ☃xx = Math.min(☃xx, ☃xxxxxxxxx);
         ☃xxx = Math.max(☃xxx, ☃xxxxxxx);
         ☃xxxx = Math.max(☃xxxx, ☃xxxxxxxx);
         ☃xxxxx = Math.max(☃xxxxx, ☃xxxxxxxxx);
      }

      if (☃ != null) {
         ☃[cq.e.a()] = ☃;
         ☃[cq.f.a()] = ☃xxx;
         ☃[cq.a.a()] = ☃x;
         ☃[cq.b.a()] = ☃xxxx;
         ☃[cq.c.a()] = ☃xx;
         ☃[cq.d.a()] = ☃xxxxx;
         ☃[cq.e.a() + cq.values().length] = 1.0F - ☃;
         ☃[cq.f.a() + cq.values().length] = 1.0F - ☃xxx;
         ☃[cq.a.a() + cq.values().length] = 1.0F - ☃x;
         ☃[cq.b.a() + cq.values().length] = 1.0F - ☃xxxx;
         ☃[cq.c.a() + cq.values().length] = 1.0F - ☃xx;
         ☃[cq.d.a() + cq.values().length] = 1.0F - ☃xxxxx;
      }

      float ☃xxxxxx = 1.0E-4F;
      float ☃xxxxxxx = 0.9999F;
      switch (☃) {
         case a:
            ☃.set(1, ☃ >= 1.0E-4F || ☃xx >= 1.0E-4F || ☃xxx <= 0.9999F || ☃xxxxx <= 0.9999F);
            ☃.set(0, (☃x < 1.0E-4F || ☃.d()) && ☃x == ☃xxxx);
            break;
         case b:
            ☃.set(1, ☃ >= 1.0E-4F || ☃xx >= 1.0E-4F || ☃xxx <= 0.9999F || ☃xxxxx <= 0.9999F);
            ☃.set(0, (☃xxxx > 0.9999F || ☃.d()) && ☃x == ☃xxxx);
            break;
         case c:
            ☃.set(1, ☃ >= 1.0E-4F || ☃x >= 1.0E-4F || ☃xxx <= 0.9999F || ☃xxxx <= 0.9999F);
            ☃.set(0, (☃xx < 1.0E-4F || ☃.d()) && ☃xx == ☃xxxxx);
            break;
         case d:
            ☃.set(1, ☃ >= 1.0E-4F || ☃x >= 1.0E-4F || ☃xxx <= 0.9999F || ☃xxxx <= 0.9999F);
            ☃.set(0, (☃xxxxx > 0.9999F || ☃.d()) && ☃xx == ☃xxxxx);
            break;
         case e:
            ☃.set(1, ☃x >= 1.0E-4F || ☃xx >= 1.0E-4F || ☃xxxx <= 0.9999F || ☃xxxxx <= 0.9999F);
            ☃.set(0, (☃ < 1.0E-4F || ☃.d()) && ☃ == ☃xxx);
            break;
         case f:
            ☃.set(1, ☃x >= 1.0E-4F || ☃xx >= 1.0E-4F || ☃xxxx <= 0.9999F || ☃xxxxx <= 0.9999F);
            ☃.set(0, (☃xxx > 0.9999F || ☃.d()) && ☃ == ☃xxx);
      }
   }

   private void a(adq var1, afh var2, cj var3, cq var4, int var5, boolean var6, bfd var7, List<bgg> var8, BitSet var9) {
      double ☃ = ☃.n();
      double ☃x = ☃.o();
      double ☃xx = ☃.p();
      afh.a ☃xxx = ☃.R();
      if (☃xxx != afh.a.a) {
         int ☃xxxx = ☃.n();
         int ☃xxxxx = ☃.p();
         long ☃xxxxxx = ☃xxxx * 3129871 ^ ☃xxxxx * 116129781L;
         ☃xxxxxx = ☃xxxxxx * ☃xxxxxx * 42317861L + ☃xxxxxx * 11L;
         ☃ += ((float)(☃xxxxxx >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         ☃xx += ((float)(☃xxxxxx >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (☃xxx == afh.a.c) {
            ☃x += ((float)(☃xxxxxx >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (bgg ☃xxxx : ☃) {
         if (☃) {
            this.a(☃, ☃xxxx.a(), ☃xxxx.d(), null, ☃);
            ☃ = ☃.get(0) ? ☃.c(☃, ☃.a(☃xxxx.d())) : ☃.c(☃, ☃);
         }

         ☃.a(☃xxxx.a());
         ☃.a(☃, ☃, ☃, ☃);
         if (☃xxxx.b()) {
            int ☃xxxxx = ☃.a(☃, ☃, ☃xxxx.c());
            if (bfk.a) {
               ☃xxxxx = bml.c(☃xxxxx);
            }

            float ☃xxxxxx = (☃xxxxx >> 16 & 0xFF) / 255.0F;
            float ☃xxxxxxx = (☃xxxxx >> 8 & 0xFF) / 255.0F;
            float ☃xxxxxxxx = (☃xxxxx & 0xFF) / 255.0F;
            ☃.a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 4);
            ☃.a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 3);
            ☃.a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 2);
            ☃.a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 1);
         }

         ☃.a(☃, ☃x, ☃xx);
      }
   }

   public void a(boq var1, float var2, float var3, float var4, float var5) {
      for (cq ☃ : cq.values()) {
         this.a(☃, ☃, ☃, ☃, ☃.a(☃));
      }

      this.a(☃, ☃, ☃, ☃, ☃.a());
   }

   public void a(boq var1, alz var2, float var3, boolean var4) {
      afh ☃ = ☃.c();
      ☃.j();
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      int ☃x = ☃.h(☃.b(☃));
      if (bfk.a) {
         ☃x = bml.c(☃x);
      }

      float ☃xx = (☃x >> 16 & 0xFF) / 255.0F;
      float ☃xxx = (☃x >> 8 & 0xFF) / 255.0F;
      float ☃xxxx = (☃x & 0xFF) / 255.0F;
      if (!☃) {
         bfl.c(☃, ☃, ☃, 1.0F);
      }

      this.a(☃, ☃, ☃xx, ☃xxx, ☃xxxx);
   }

   private void a(float var1, float var2, float var3, float var4, List<bgg> var5) {
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();

      for (bgg ☃xx : ☃) {
         ☃x.a(7, bms.b);
         ☃x.a(☃xx.a());
         if (☃xx.b()) {
            ☃x.d(☃ * ☃, ☃ * ☃, ☃ * ☃);
         } else {
            ☃x.d(☃, ☃, ☃);
         }

         df ☃xxx = ☃xx.d().m();
         ☃x.b((float)☃xxx.n(), (float)☃xxx.o(), (float)☃xxx.p());
         ☃.b();
      }
   }

   public static enum a {
      a(new cq[]{cq.e, cq.f, cq.c, cq.d}, 0.5F, false, new bgf.d[0], new bgf.d[0], new bgf.d[0], new bgf.d[0]),
      b(new cq[]{cq.f, cq.e, cq.c, cq.d}, 1.0F, false, new bgf.d[0], new bgf.d[0], new bgf.d[0], new bgf.d[0]),
      c(
         new cq[]{cq.b, cq.a, cq.f, cq.e},
         0.8F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.k, bgf.d.b, bgf.d.e, bgf.d.h, bgf.d.e, bgf.d.h, bgf.d.k},
         new bgf.d[]{bgf.d.b, bgf.d.l, bgf.d.b, bgf.d.f, bgf.d.h, bgf.d.f, bgf.d.h, bgf.d.l},
         new bgf.d[]{bgf.d.a, bgf.d.l, bgf.d.a, bgf.d.f, bgf.d.g, bgf.d.f, bgf.d.g, bgf.d.l},
         new bgf.d[]{bgf.d.a, bgf.d.k, bgf.d.a, bgf.d.e, bgf.d.g, bgf.d.e, bgf.d.g, bgf.d.k}
      ),
      d(
         new cq[]{cq.e, cq.f, cq.a, cq.b},
         0.8F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.k, bgf.d.h, bgf.d.k, bgf.d.h, bgf.d.e, bgf.d.b, bgf.d.e},
         new bgf.d[]{bgf.d.a, bgf.d.k, bgf.d.g, bgf.d.k, bgf.d.g, bgf.d.e, bgf.d.a, bgf.d.e},
         new bgf.d[]{bgf.d.a, bgf.d.l, bgf.d.g, bgf.d.l, bgf.d.g, bgf.d.f, bgf.d.a, bgf.d.f},
         new bgf.d[]{bgf.d.b, bgf.d.l, bgf.d.h, bgf.d.l, bgf.d.h, bgf.d.f, bgf.d.b, bgf.d.f}
      ),
      e(
         new cq[]{cq.b, cq.a, cq.c, cq.d},
         0.6F,
         true,
         new bgf.d[]{bgf.d.b, bgf.d.d, bgf.d.b, bgf.d.j, bgf.d.h, bgf.d.j, bgf.d.h, bgf.d.d},
         new bgf.d[]{bgf.d.b, bgf.d.c, bgf.d.b, bgf.d.i, bgf.d.h, bgf.d.i, bgf.d.h, bgf.d.c},
         new bgf.d[]{bgf.d.a, bgf.d.c, bgf.d.a, bgf.d.i, bgf.d.g, bgf.d.i, bgf.d.g, bgf.d.c},
         new bgf.d[]{bgf.d.a, bgf.d.d, bgf.d.a, bgf.d.j, bgf.d.g, bgf.d.j, bgf.d.g, bgf.d.d}
      ),
      f(
         new cq[]{cq.a, cq.b, cq.c, cq.d},
         0.6F,
         true,
         new bgf.d[]{bgf.d.g, bgf.d.d, bgf.d.g, bgf.d.j, bgf.d.a, bgf.d.j, bgf.d.a, bgf.d.d},
         new bgf.d[]{bgf.d.g, bgf.d.c, bgf.d.g, bgf.d.i, bgf.d.a, bgf.d.i, bgf.d.a, bgf.d.c},
         new bgf.d[]{bgf.d.h, bgf.d.c, bgf.d.h, bgf.d.i, bgf.d.b, bgf.d.i, bgf.d.b, bgf.d.c},
         new bgf.d[]{bgf.d.h, bgf.d.d, bgf.d.h, bgf.d.j, bgf.d.b, bgf.d.j, bgf.d.b, bgf.d.d}
      );

      protected final cq[] g;
      protected final float h;
      protected final boolean i;
      protected final bgf.d[] j;
      protected final bgf.d[] k;
      protected final bgf.d[] l;
      protected final bgf.d[] m;
      private static final bgf.a[] n = new bgf.a[6];

      private a(cq[] var3, float var4, boolean var5, bgf.d[] var6, bgf.d[] var7, bgf.d[] var8, bgf.d[] var9) {
         this.g = ☃;
         this.h = ☃;
         this.i = ☃;
         this.j = ☃;
         this.k = ☃;
         this.l = ☃;
         this.m = ☃;
      }

      public static bgf.a a(cq var0) {
         return n[☃.a()];
      }

      static {
         n[cq.a.a()] = a;
         n[cq.b.a()] = b;
         n[cq.c.a()] = c;
         n[cq.d.a()] = d;
         n[cq.e.a()] = e;
         n[cq.f.a()] = f;
      }
   }

   class b {
      private final float[] b = new float[4];
      private final int[] c = new int[4];

      public b() {
      }

      public void a(adq var1, afh var2, cj var3, cq var4, float[] var5, BitSet var6) {
         cj ☃ = ☃.get(0) ? ☃.a(☃) : ☃;
         bgf.a ☃x = bgf.a.a(☃);
         cj ☃xx = ☃.a(☃x.g[0]);
         cj ☃xxx = ☃.a(☃x.g[1]);
         cj ☃xxxx = ☃.a(☃x.g[2]);
         cj ☃xxxxx = ☃.a(☃x.g[3]);
         int ☃xxxxxx = ☃.c(☃, ☃xx);
         int ☃xxxxxxx = ☃.c(☃, ☃xxx);
         int ☃xxxxxxxx = ☃.c(☃, ☃xxxx);
         int ☃xxxxxxxxx = ☃.c(☃, ☃xxxxx);
         float ☃xxxxxxxxxx = ☃.p(☃xx).c().h();
         float ☃xxxxxxxxxxx = ☃.p(☃xxx).c().h();
         float ☃xxxxxxxxxxxx = ☃.p(☃xxxx).c().h();
         float ☃xxxxxxxxxxxxx = ☃.p(☃xxxxx).c().h();
         boolean ☃xxxxxxxxxxxxxx = ☃.p(☃xx.a(☃)).c().q();
         boolean ☃xxxxxxxxxxxxxxx = ☃.p(☃xxx.a(☃)).c().q();
         boolean ☃xxxxxxxxxxxxxxxx = ☃.p(☃xxxx.a(☃)).c().q();
         boolean ☃xxxxxxxxxxxxxxxxx = ☃.p(☃xxxxx.a(☃)).c().q();
         float ☃xxxxxxxxxxxxxxxxxx;
         int ☃xxxxxxxxxxxxxxxxxxx;
         if (!☃xxxxxxxxxxxxxxxx && !☃xxxxxxxxxxxxxx) {
            ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxx;
         } else {
            cj ☃xxxxxxxxxxxxxxxxxxxx = ☃xx.a(☃x.g[2]);
            ☃xxxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxxxxxxxx).c().h();
            ☃xxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃xxxxxxxxxxxxxxxxxxxx);
         }

         float ☃xxxxxxxxxxxxxxxxxxxx;
         int ☃xxxxxxxxxxxxxxxxxxxxx;
         if (!☃xxxxxxxxxxxxxxxxx && !☃xxxxxxxxxxxxxx) {
            ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxx;
         } else {
            cj ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xx.a(☃x.g[3]);
            ☃xxxxxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxxxxxxxxxx).c().h();
            ☃xxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃xxxxxxxxxxxxxxxxxxxxxx);
         }

         float ☃xxxxxxxxxxxxxxxxxxxxxx;
         int ☃xxxxxxxxxxxxxxxxxxxxxxx;
         if (!☃xxxxxxxxxxxxxxxx && !☃xxxxxxxxxxxxxxx) {
            ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxx;
         } else {
            cj ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxx.a(☃x.g[2]);
            ☃xxxxxxxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxxxxxxxxxxxx).c().h();
            ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃xxxxxxxxxxxxxxxxxxxxxxxx);
         }

         float ☃xxxxxxxxxxxxxxxxxxxxxxxx;
         int ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
         if (!☃xxxxxxxxxxxxxxxxx && !☃xxxxxxxxxxxxxxx) {
            ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxx;
         } else {
            cj ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxx.a(☃x.g[3]);
            ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxxxxxxxxxxxxxx).c().h();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
         }

         int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃);
         if (☃.get(0) || !☃.p(☃.a(☃)).c().c()) {
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃.a(☃));
         }

         float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.get(0) ? ☃.p(☃).c().h() : ☃.p(☃).c().h();
         bgf.c ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = bgf.c.a(☃);
         if (☃.get(1) && ☃x.i) {
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxx + ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx + ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx + ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxx + ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.j[0].m] * ☃[☃x.j[1].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.j[2].m] * ☃[☃x.j[3].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.j[4].m] * ☃[☃x.j[5].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.j[6].m] * ☃[☃x.j[7].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.k[0].m] * ☃[☃x.k[1].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.k[2].m] * ☃[☃x.k[3].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.k[4].m] * ☃[☃x.k[5].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.k[6].m] * ☃[☃x.k[7].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.l[0].m] * ☃[☃x.l[1].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.l[2].m] * ☃[☃x.l[3].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.l[4].m] * ☃[☃x.l[5].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.l[6].m] * ☃[☃x.l[7].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.m[0].m] * ☃[☃x.m[1].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.m[2].m] * ☃[☃x.m[3].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.m[4].m] * ☃[☃x.m[5].m];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃[☃x.m[6].m] * ☃[☃x.m[7].m];
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxxx, ☃xxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxx, ☃xxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
         } else {
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxx + ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx + ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxx + ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxx + ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = this.a(☃xxxxxxxxx, ☃xxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = this.a(☃xxxxxxxx, ☃xxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = this.a(☃xxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = this.a(☃xxxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
         }
      }

      private int a(int var1, int var2, int var3, int var4) {
         if (☃ == 0) {
            ☃ = ☃;
         }

         if (☃ == 0) {
            ☃ = ☃;
         }

         if (☃ == 0) {
            ☃ = ☃;
         }

         return ☃ + ☃ + ☃ + ☃ >> 2 & 16711935;
      }

      private int a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
         int ☃ = (int)((☃ >> 16 & 0xFF) * ☃ + (☃ >> 16 & 0xFF) * ☃ + (☃ >> 16 & 0xFF) * ☃ + (☃ >> 16 & 0xFF) * ☃) & 0xFF;
         int ☃x = (int)((☃ & 0xFF) * ☃ + (☃ & 0xFF) * ☃ + (☃ & 0xFF) * ☃ + (☃ & 0xFF) * ☃) & 0xFF;
         return ☃ << 16 | ☃x;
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
      private static final bgf.c[] k = new bgf.c[6];

      private c(int var3, int var4, int var5, int var6) {
         this.g = ☃;
         this.h = ☃;
         this.i = ☃;
         this.j = ☃;
      }

      public static bgf.c a(cq var0) {
         return k[☃.a()];
      }

      static {
         k[cq.a.a()] = a;
         k[cq.b.a()] = b;
         k[cq.c.a()] = c;
         k[cq.d.a()] = d;
         k[cq.e.a()] = e;
         k[cq.f.a()] = f;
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

      private d(cq var3, boolean var4) {
         this.m = ☃.a() + (☃ ? cq.values().length : 0);
      }
   }
}
