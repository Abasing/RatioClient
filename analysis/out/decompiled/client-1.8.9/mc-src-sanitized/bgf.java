import java.util.BitSet;
import java.util.List;

public class bgf {
   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5) {
      afh snowman = snowman.c();
      snowman.a(snowman, snowman);
      return this.a(snowman, snowman, snowman, snowman, snowman, true);
   }

   public boolean a(adq var1, boq var2, alz var3, cj var4, bfd var5, boolean var6) {
      boolean snowman = ave.x() && snowman.c().r() == 0 && snowman.b();

      try {
         afh snowmanx = snowman.c();
         return snowman ? this.a(snowman, snowman, snowmanx, snowman, snowman, snowman) : this.b(snowman, snowman, snowmanx, snowman, snowman, snowman);
      } catch (Throwable var11) {
         b snowmanxx = b.a(var11, "Tesselating block model");
         c snowmanxxx = snowmanxx.a("Block model being tesselated");
         c.a(snowmanxxx, snowman, snowman);
         snowmanxxx.a("Using AO", snowman);
         throw new e(snowmanxx);
      }
   }

   public boolean a(adq var1, boq var2, afh var3, cj var4, bfd var5, boolean var6) {
      boolean snowman = false;
      float[] snowmanx = new float[cq.values().length * 2];
      BitSet snowmanxx = new BitSet(3);
      bgf.b snowmanxxx = new bgf.b();

      for (cq snowmanxxxx : cq.values()) {
         List<bgg> snowmanxxxxx = snowman.a(snowmanxxxx);
         if (!snowmanxxxxx.isEmpty()) {
            cj snowmanxxxxxx = snowman.a(snowmanxxxx);
            if (!snowman || snowman.a(snowman, snowmanxxxxxx, snowmanxxxx)) {
               this.a(snowman, snowman, snowman, snowman, snowmanxxxxx, snowmanx, snowmanxx, snowmanxxx);
               snowman = true;
            }
         }
      }

      List<bgg> snowmanxxxxx = snowman.a();
      if (snowmanxxxxx.size() > 0) {
         this.a(snowman, snowman, snowman, snowman, snowmanxxxxx, snowmanx, snowmanxx, snowmanxxx);
         snowman = true;
      }

      return snowman;
   }

   public boolean b(adq var1, boq var2, afh var3, cj var4, bfd var5, boolean var6) {
      boolean snowman = false;
      BitSet snowmanx = new BitSet(3);

      for (cq snowmanxx : cq.values()) {
         List<bgg> snowmanxxx = snowman.a(snowmanxx);
         if (!snowmanxxx.isEmpty()) {
            cj snowmanxxxx = snowman.a(snowmanxx);
            if (!snowman || snowman.a(snowman, snowmanxxxx, snowmanxx)) {
               int snowmanxxxxx = snowman.c(snowman, snowmanxxxx);
               this.a(snowman, snowman, snowman, snowmanxx, snowmanxxxxx, false, snowman, snowmanxxx, snowmanx);
               snowman = true;
            }
         }
      }

      List<bgg> snowmanxxx = snowman.a();
      if (snowmanxxx.size() > 0) {
         this.a(snowman, snowman, snowman, null, -1, true, snowman, snowmanxxx, snowmanx);
         snowman = true;
      }

      return snowman;
   }

   private void a(adq var1, afh var2, cj var3, bfd var4, List<bgg> var5, float[] var6, BitSet var7, bgf.b var8) {
      double snowman = snowman.n();
      double snowmanx = snowman.o();
      double snowmanxx = snowman.p();
      afh.a snowmanxxx = snowman.R();
      if (snowmanxxx != afh.a.a) {
         long snowmanxxxx = ns.a(snowman);
         snowman += ((float)(snowmanxxxx >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         snowmanxx += ((float)(snowmanxxxx >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (snowmanxxx == afh.a.c) {
            snowmanx += ((float)(snowmanxxxx >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (bgg snowmanxxxx : snowman) {
         this.a(snowman, snowmanxxxx.a(), snowmanxxxx.d(), snowman, snowman);
         snowman.a(snowman, snowman, snowman, snowmanxxxx.d(), snowman, snowman);
         snowman.a(snowmanxxxx.a());
         snowman.a(snowman.c[0], snowman.c[1], snowman.c[2], snowman.c[3]);
         if (snowmanxxxx.b()) {
            int snowmanxxxxx = snowman.a(snowman, snowman, snowmanxxxx.c());
            if (bfk.a) {
               snowmanxxxxx = bml.c(snowmanxxxxx);
            }

            float snowmanxxxxxx = (snowmanxxxxx >> 16 & 0xFF) / 255.0F;
            float snowmanxxxxxxx = (snowmanxxxxx >> 8 & 0xFF) / 255.0F;
            float snowmanxxxxxxxx = (snowmanxxxxx & 0xFF) / 255.0F;
            snowman.a(snowman.b[0] * snowmanxxxxxx, snowman.b[0] * snowmanxxxxxxx, snowman.b[0] * snowmanxxxxxxxx, 4);
            snowman.a(snowman.b[1] * snowmanxxxxxx, snowman.b[1] * snowmanxxxxxxx, snowman.b[1] * snowmanxxxxxxxx, 3);
            snowman.a(snowman.b[2] * snowmanxxxxxx, snowman.b[2] * snowmanxxxxxxx, snowman.b[2] * snowmanxxxxxxxx, 2);
            snowman.a(snowman.b[3] * snowmanxxxxxx, snowman.b[3] * snowmanxxxxxxx, snowman.b[3] * snowmanxxxxxxxx, 1);
         } else {
            snowman.a(snowman.b[0], snowman.b[0], snowman.b[0], 4);
            snowman.a(snowman.b[1], snowman.b[1], snowman.b[1], 3);
            snowman.a(snowman.b[2], snowman.b[2], snowman.b[2], 2);
            snowman.a(snowman.b[3], snowman.b[3], snowman.b[3], 1);
         }

         snowman.a(snowman, snowmanx, snowmanxx);
      }
   }

   private void a(afh var1, int[] var2, cq var3, float[] var4, BitSet var5) {
      float snowman = 32.0F;
      float snowmanx = 32.0F;
      float snowmanxx = 32.0F;
      float snowmanxxx = -32.0F;
      float snowmanxxxx = -32.0F;
      float snowmanxxxxx = -32.0F;

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < 4; snowmanxxxxxx++) {
         float snowmanxxxxxxx = Float.intBitsToFloat(snowman[snowmanxxxxxx * 7]);
         float snowmanxxxxxxxx = Float.intBitsToFloat(snowman[snowmanxxxxxx * 7 + 1]);
         float snowmanxxxxxxxxx = Float.intBitsToFloat(snowman[snowmanxxxxxx * 7 + 2]);
         snowman = Math.min(snowman, snowmanxxxxxxx);
         snowmanx = Math.min(snowmanx, snowmanxxxxxxxx);
         snowmanxx = Math.min(snowmanxx, snowmanxxxxxxxxx);
         snowmanxxx = Math.max(snowmanxxx, snowmanxxxxxxx);
         snowmanxxxx = Math.max(snowmanxxxx, snowmanxxxxxxxx);
         snowmanxxxxx = Math.max(snowmanxxxxx, snowmanxxxxxxxxx);
      }

      if (snowman != null) {
         snowman[cq.e.a()] = snowman;
         snowman[cq.f.a()] = snowmanxxx;
         snowman[cq.a.a()] = snowmanx;
         snowman[cq.b.a()] = snowmanxxxx;
         snowman[cq.c.a()] = snowmanxx;
         snowman[cq.d.a()] = snowmanxxxxx;
         snowman[cq.e.a() + cq.values().length] = 1.0F - snowman;
         snowman[cq.f.a() + cq.values().length] = 1.0F - snowmanxxx;
         snowman[cq.a.a() + cq.values().length] = 1.0F - snowmanx;
         snowman[cq.b.a() + cq.values().length] = 1.0F - snowmanxxxx;
         snowman[cq.c.a() + cq.values().length] = 1.0F - snowmanxx;
         snowman[cq.d.a() + cq.values().length] = 1.0F - snowmanxxxxx;
      }

      float snowmanxxxxxx = 1.0E-4F;
      float snowmanxxxxxxx = 0.9999F;
      switch (snowman) {
         case a:
            snowman.set(1, snowman >= 1.0E-4F || snowmanxx >= 1.0E-4F || snowmanxxx <= 0.9999F || snowmanxxxxx <= 0.9999F);
            snowman.set(0, (snowmanx < 1.0E-4F || snowman.d()) && snowmanx == snowmanxxxx);
            break;
         case b:
            snowman.set(1, snowman >= 1.0E-4F || snowmanxx >= 1.0E-4F || snowmanxxx <= 0.9999F || snowmanxxxxx <= 0.9999F);
            snowman.set(0, (snowmanxxxx > 0.9999F || snowman.d()) && snowmanx == snowmanxxxx);
            break;
         case c:
            snowman.set(1, snowman >= 1.0E-4F || snowmanx >= 1.0E-4F || snowmanxxx <= 0.9999F || snowmanxxxx <= 0.9999F);
            snowman.set(0, (snowmanxx < 1.0E-4F || snowman.d()) && snowmanxx == snowmanxxxxx);
            break;
         case d:
            snowman.set(1, snowman >= 1.0E-4F || snowmanx >= 1.0E-4F || snowmanxxx <= 0.9999F || snowmanxxxx <= 0.9999F);
            snowman.set(0, (snowmanxxxxx > 0.9999F || snowman.d()) && snowmanxx == snowmanxxxxx);
            break;
         case e:
            snowman.set(1, snowmanx >= 1.0E-4F || snowmanxx >= 1.0E-4F || snowmanxxxx <= 0.9999F || snowmanxxxxx <= 0.9999F);
            snowman.set(0, (snowman < 1.0E-4F || snowman.d()) && snowman == snowmanxxx);
            break;
         case f:
            snowman.set(1, snowmanx >= 1.0E-4F || snowmanxx >= 1.0E-4F || snowmanxxxx <= 0.9999F || snowmanxxxxx <= 0.9999F);
            snowman.set(0, (snowmanxxx > 0.9999F || snowman.d()) && snowman == snowmanxxx);
      }
   }

   private void a(adq var1, afh var2, cj var3, cq var4, int var5, boolean var6, bfd var7, List<bgg> var8, BitSet var9) {
      double snowman = snowman.n();
      double snowmanx = snowman.o();
      double snowmanxx = snowman.p();
      afh.a snowmanxxx = snowman.R();
      if (snowmanxxx != afh.a.a) {
         int snowmanxxxx = snowman.n();
         int snowmanxxxxx = snowman.p();
         long snowmanxxxxxx = snowmanxxxx * 3129871 ^ snowmanxxxxx * 116129781L;
         snowmanxxxxxx = snowmanxxxxxx * snowmanxxxxxx * 42317861L + snowmanxxxxxx * 11L;
         snowman += ((float)(snowmanxxxxxx >> 16 & 15L) / 15.0F - 0.5) * 0.5;
         snowmanxx += ((float)(snowmanxxxxxx >> 24 & 15L) / 15.0F - 0.5) * 0.5;
         if (snowmanxxx == afh.a.c) {
            snowmanx += ((float)(snowmanxxxxxx >> 20 & 15L) / 15.0F - 1.0) * 0.2;
         }
      }

      for (bgg snowmanxxxx : snowman) {
         if (snowman) {
            this.a(snowman, snowmanxxxx.a(), snowmanxxxx.d(), null, snowman);
            snowman = snowman.get(0) ? snowman.c(snowman, snowman.a(snowmanxxxx.d())) : snowman.c(snowman, snowman);
         }

         snowman.a(snowmanxxxx.a());
         snowman.a(snowman, snowman, snowman, snowman);
         if (snowmanxxxx.b()) {
            int snowmanxxxxx = snowman.a(snowman, snowman, snowmanxxxx.c());
            if (bfk.a) {
               snowmanxxxxx = bml.c(snowmanxxxxx);
            }

            float snowmanxxxxxx = (snowmanxxxxx >> 16 & 0xFF) / 255.0F;
            float snowmanxxxxxxx = (snowmanxxxxx >> 8 & 0xFF) / 255.0F;
            float snowmanxxxxxxxx = (snowmanxxxxx & 0xFF) / 255.0F;
            snowman.a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 4);
            snowman.a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 3);
            snowman.a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 2);
            snowman.a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 1);
         }

         snowman.a(snowman, snowmanx, snowmanxx);
      }
   }

   public void a(boq var1, float var2, float var3, float var4, float var5) {
      for (cq snowman : cq.values()) {
         this.a(snowman, snowman, snowman, snowman, snowman.a(snowman));
      }

      this.a(snowman, snowman, snowman, snowman, snowman.a());
   }

   public void a(boq var1, alz var2, float var3, boolean var4) {
      afh snowman = snowman.c();
      snowman.j();
      bfl.b(90.0F, 0.0F, 1.0F, 0.0F);
      int snowmanx = snowman.h(snowman.b(snowman));
      if (bfk.a) {
         snowmanx = bml.c(snowmanx);
      }

      float snowmanxx = (snowmanx >> 16 & 0xFF) / 255.0F;
      float snowmanxxx = (snowmanx >> 8 & 0xFF) / 255.0F;
      float snowmanxxxx = (snowmanx & 0xFF) / 255.0F;
      if (!snowman) {
         bfl.c(snowman, snowman, snowman, 1.0F);
      }

      this.a(snowman, snowman, snowmanxx, snowmanxxx, snowmanxxxx);
   }

   private void a(float var1, float var2, float var3, float var4, List<bgg> var5) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();

      for (bgg snowmanxx : snowman) {
         snowmanx.a(7, bms.b);
         snowmanx.a(snowmanxx.a());
         if (snowmanxx.b()) {
            snowmanx.d(snowman * snowman, snowman * snowman, snowman * snowman);
         } else {
            snowmanx.d(snowman, snowman, snowman);
         }

         df snowmanxxx = snowmanxx.d().m();
         snowmanx.b((float)snowmanxxx.n(), (float)snowmanxxx.o(), (float)snowmanxxx.p());
         snowman.b();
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
         this.g = snowman;
         this.h = snowman;
         this.i = snowman;
         this.j = snowman;
         this.k = snowman;
         this.l = snowman;
         this.m = snowman;
      }

      public static bgf.a a(cq var0) {
         return n[snowman.a()];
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
         cj snowman = snowman.get(0) ? snowman.a(snowman) : snowman;
         bgf.a snowmanx = bgf.a.a(snowman);
         cj snowmanxx = snowman.a(snowmanx.g[0]);
         cj snowmanxxx = snowman.a(snowmanx.g[1]);
         cj snowmanxxxx = snowman.a(snowmanx.g[2]);
         cj snowmanxxxxx = snowman.a(snowmanx.g[3]);
         int snowmanxxxxxx = snowman.c(snowman, snowmanxx);
         int snowmanxxxxxxx = snowman.c(snowman, snowmanxxx);
         int snowmanxxxxxxxx = snowman.c(snowman, snowmanxxxx);
         int snowmanxxxxxxxxx = snowman.c(snowman, snowmanxxxxx);
         float snowmanxxxxxxxxxx = snowman.p(snowmanxx).c().h();
         float snowmanxxxxxxxxxxx = snowman.p(snowmanxxx).c().h();
         float snowmanxxxxxxxxxxxx = snowman.p(snowmanxxxx).c().h();
         float snowmanxxxxxxxxxxxxx = snowman.p(snowmanxxxxx).c().h();
         boolean snowmanxxxxxxxxxxxxxx = snowman.p(snowmanxx.a(snowman)).c().q();
         boolean snowmanxxxxxxxxxxxxxxx = snowman.p(snowmanxxx.a(snowman)).c().q();
         boolean snowmanxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxx.a(snowman)).c().q();
         boolean snowmanxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxx.a(snowman)).c().q();
         float snowmanxxxxxxxxxxxxxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxxx;
         if (!snowmanxxxxxxxxxxxxxxxx && !snowmanxxxxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
            snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxx;
         } else {
            cj snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxx.a(snowmanx.g[2]);
            snowmanxxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxxxxxxxx).c().h();
            snowmanxxxxxxxxxxxxxxxxxxx = snowman.c(snowman, snowmanxxxxxxxxxxxxxxxxxxxx);
         }

         float snowmanxxxxxxxxxxxxxxxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxxxxx;
         if (!snowmanxxxxxxxxxxxxxxxxx && !snowmanxxxxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
            snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxx;
         } else {
            cj snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxx.a(snowmanx.g[3]);
            snowmanxxxxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxxxxxxxxxx).c().h();
            snowmanxxxxxxxxxxxxxxxxxxxxx = snowman.c(snowman, snowmanxxxxxxxxxxxxxxxxxxxxxx);
         }

         float snowmanxxxxxxxxxxxxxxxxxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxxxxxxx;
         if (!snowmanxxxxxxxxxxxxxxxx && !snowmanxxxxxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
            snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxx;
         } else {
            cj snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxx.a(snowmanx.g[2]);
            snowmanxxxxxxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxxxxxxxxxxxx).c().h();
            snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowman.c(snowman, snowmanxxxxxxxxxxxxxxxxxxxxxxxx);
         }

         float snowmanxxxxxxxxxxxxxxxxxxxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
         if (!snowmanxxxxxxxxxxxxxxxxx && !snowmanxxxxxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxx;
         } else {
            cj snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxx.a(snowmanx.g[3]);
            snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx).c().h();
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.c(snowman, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
         }

         int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.c(snowman, snowman);
         if (snowman.get(0) || !snowman.p(snowman.a(snowman)).c().c()) {
            snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.c(snowman, snowman.a(snowman));
         }

         float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.get(0) ? snowman.p(snowman).c().h() : snowman.p(snowman).c().h();
         bgf.c snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = bgf.c.a(snowman);
         if (snowman.get(1) && snowmanx.i) {
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.j[0].m] * snowman[snowmanx.j[1].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.j[2].m] * snowman[snowmanx.j[3].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.j[4].m] * snowman[snowmanx.j[5].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.j[6].m] * snowman[snowmanx.j[7].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.k[0].m] * snowman[snowmanx.k[1].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.k[2].m] * snowman[snowmanx.k[3].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.k[4].m] * snowman[snowmanx.k[5].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.k[6].m] * snowman[snowmanx.k[7].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.l[0].m] * snowman[snowmanx.l[1].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.l[2].m] * snowman[snowmanx.l[3].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.l[4].m] * snowman[snowmanx.l[5].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.l[6].m] * snowman[snowmanx.l[7].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.m[0].m] * snowman[snowmanx.m[1].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.m[2].m] * snowman[snowmanx.m[3].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.m[4].m] * snowman[snowmanx.m[5].m];
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman[snowmanx.m[6].m] * snowman[snowmanx.m[7].m];
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
               + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxxx, snowmanxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxx, snowmanxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
            );
         } else {
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = this.a(snowmanxxxxxxxxx, snowmanxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = this.a(snowmanxxxxxxxx, snowmanxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = this.a(snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.c[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = this.a(snowmanxxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.g] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.h] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.i] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            this.b[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.j] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
         }
      }

      private int a(int var1, int var2, int var3, int var4) {
         if (snowman == 0) {
            snowman = snowman;
         }

         if (snowman == 0) {
            snowman = snowman;
         }

         if (snowman == 0) {
            snowman = snowman;
         }

         return snowman + snowman + snowman + snowman >> 2 & 16711935;
      }

      private int a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
         int snowman = (int)((snowman >> 16 & 0xFF) * snowman + (snowman >> 16 & 0xFF) * snowman + (snowman >> 16 & 0xFF) * snowman + (snowman >> 16 & 0xFF) * snowman) & 0xFF;
         int snowmanx = (int)((snowman & 0xFF) * snowman + (snowman & 0xFF) * snowman + (snowman & 0xFF) * snowman + (snowman & 0xFF) * snowman) & 0xFF;
         return snowman << 16 | snowmanx;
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
         this.g = snowman;
         this.h = snowman;
         this.i = snowman;
         this.j = snowman;
      }

      public static bgf.c a(cq var0) {
         return k[snowman.a()];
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
         this.m = snowman.a() + (snowman ? cq.values().length : 0);
      }
   }
}
