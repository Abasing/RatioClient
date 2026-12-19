public class bjr extends biv<uq> {
   private static final jy a = new jy("textures/painting/paintings_kristoffer_zetterstrand.png");

   public bjr(biu var1) {
      super(☃);
   }

   public void a(uq var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b(☃, ☃, ☃);
      bfl.b(180.0F - ☃, 0.0F, 1.0F, 0.0F);
      bfl.B();
      this.c(☃);
      uq.a ☃ = ☃.c;
      float ☃x = 0.0625F;
      bfl.a(☃x, ☃x, ☃x);
      this.a(☃, ☃.C, ☃.D, ☃.E, ☃.F);
      bfl.C();
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(uq var1) {
      return a;
   }

   private void a(uq var1, int var2, int var3, int var4, int var5) {
      float ☃ = -☃ / 2.0F;
      float ☃x = -☃ / 2.0F;
      float ☃xx = 0.5F;
      float ☃xxx = 0.75F;
      float ☃xxxx = 0.8125F;
      float ☃xxxxx = 0.0F;
      float ☃xxxxxx = 0.0625F;
      float ☃xxxxxxx = 0.75F;
      float ☃xxxxxxxx = 0.8125F;
      float ☃xxxxxxxxx = 0.001953125F;
      float ☃xxxxxxxxxx = 0.001953125F;
      float ☃xxxxxxxxxxx = 0.7519531F;
      float ☃xxxxxxxxxxxx = 0.7519531F;
      float ☃xxxxxxxxxxxxx = 0.0F;
      float ☃xxxxxxxxxxxxxx = 0.0625F;

      for (int ☃xxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxx < ☃ / 16; ☃xxxxxxxxxxxxxxx++) {
         for (int ☃xxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxx < ☃ / 16; ☃xxxxxxxxxxxxxxxx++) {
            float ☃xxxxxxxxxxxxxxxxx = ☃ + (☃xxxxxxxxxxxxxxx + 1) * 16;
            float ☃xxxxxxxxxxxxxxxxxx = ☃ + ☃xxxxxxxxxxxxxxx * 16;
            float ☃xxxxxxxxxxxxxxxxxxx = ☃x + (☃xxxxxxxxxxxxxxxx + 1) * 16;
            float ☃xxxxxxxxxxxxxxxxxxxx = ☃x + ☃xxxxxxxxxxxxxxxx * 16;
            this.a(☃, (☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx) / 2.0F, (☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx) / 2.0F);
            float ☃xxxxxxxxxxxxxxxxxxxxx = (☃ + ☃ - ☃xxxxxxxxxxxxxxx * 16) / 256.0F;
            float ☃xxxxxxxxxxxxxxxxxxxxxx = (☃ + ☃ - (☃xxxxxxxxxxxxxxx + 1) * 16) / 256.0F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxx = (☃ + ☃ - ☃xxxxxxxxxxxxxxxx * 16) / 256.0F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxx = (☃ + ☃ - (☃xxxxxxxxxxxxxxxx + 1) * 16) / 256.0F;
            bfx ☃xxxxxxxxxxxxxxxxxxxxxxxxx = bfx.a();
            bfd ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx.c();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.a(7, bms.j);
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxx)
               .c(0.0F, 0.0F, -1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxx)
               .c(0.0F, 0.0F, -1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxx)
               .c(0.0F, 0.0F, -1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxx)
               .c(0.0F, 0.0F, -1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxx, (double)☃xxxxx)
               .c(0.0F, 0.0F, 1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxx, (double)☃xxxxx)
               .c(0.0F, 0.0F, 1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxx, (double)☃xxxxxx)
               .c(0.0F, 0.0F, 1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxx, (double)☃xxxxxx)
               .c(0.0F, 0.0F, 1.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxx, (double)☃xxxxxxxxx)
               .c(0.0F, 1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxx, (double)☃xxxxxxxxx)
               .c(0.0F, 1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxxx, (double)☃xxxxxxxxxx)
               .c(0.0F, 1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxx, (double)☃xxxxxxxxxx)
               .c(0.0F, 1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxx, (double)☃xxxxxxxxx)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxxx, (double)☃xxxxxxxxx)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxx, (double)☃xxxxxxxxxx)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxx, (double)☃xxxxxxxxxx)
               .c(0.0F, -1.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxx)
               .c(-1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx)
               .c(-1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx)
               .c(-1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxx, (double)☃xxxxxxxxxxxxx)
               .c(-1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxx)
               .c(1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)(-☃xx))
               .a((double)☃xxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx)
               .c(1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx)
               .c(1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b((double)☃xxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxx, (double)☃xx)
               .a((double)☃xxxxxxxxxxx, (double)☃xxxxxxxxxxxxx)
               .c(1.0F, 0.0F, 0.0F)
               .d();
            ☃xxxxxxxxxxxxxxxxxxxxxxxxx.b();
         }
      }
   }

   private void a(uq var1, float var2, float var3) {
      int ☃ = ns.c(☃.s);
      int ☃x = ns.c(☃.t + ☃ / 16.0F);
      int ☃xx = ns.c(☃.u);
      cq ☃xxx = ☃.b;
      if (☃xxx == cq.c) {
         ☃ = ns.c(☃.s + ☃ / 16.0F);
      }

      if (☃xxx == cq.e) {
         ☃xx = ns.c(☃.u - ☃ / 16.0F);
      }

      if (☃xxx == cq.d) {
         ☃ = ns.c(☃.s - ☃ / 16.0F);
      }

      if (☃xxx == cq.f) {
         ☃xx = ns.c(☃.u + ☃ / 16.0F);
      }

      int ☃xxxx = this.b.b.b(new cj(☃, ☃x, ☃xx), 0);
      int ☃xxxxx = ☃xxxx % 65536;
      int ☃xxxxxx = ☃xxxx / 65536;
      bqs.a(bqs.r, ☃xxxxx, ☃xxxxxx);
      bfl.c(1.0F, 1.0F, 1.0F);
   }
}
