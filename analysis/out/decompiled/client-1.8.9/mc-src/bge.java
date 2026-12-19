public class bge {
   private bmi[] a = new bmi[2];
   private bmi[] b = new bmi[2];

   public bge() {
      this.a();
   }

   protected void a() {
      bmh ☃ = ave.A().T();
      this.a[0] = ☃.a("minecraft:blocks/lava_still");
      this.a[1] = ☃.a("minecraft:blocks/lava_flow");
      this.b[0] = ☃.a("minecraft:blocks/water_still");
      this.b[1] = ☃.a("minecraft:blocks/water_flow");
   }

   public boolean a(adq var1, alz var2, cj var3, bfd var4) {
      ahv ☃ = (ahv)☃.c();
      ☃.a(☃, ☃);
      bmi[] ☃x = ☃.t() == arm.i ? this.a : this.b;
      int ☃xx = ☃.d(☃, ☃);
      float ☃xxx = (☃xx >> 16 & 0xFF) / 255.0F;
      float ☃xxxx = (☃xx >> 8 & 0xFF) / 255.0F;
      float ☃xxxxx = (☃xx & 0xFF) / 255.0F;
      boolean ☃xxxxxx = ☃.a(☃, ☃.a(), cq.b);
      boolean ☃xxxxxxx = ☃.a(☃, ☃.b(), cq.a);
      boolean[] ☃xxxxxxxx = new boolean[]{☃.a(☃, ☃.c(), cq.c), ☃.a(☃, ☃.d(), cq.d), ☃.a(☃, ☃.e(), cq.e), ☃.a(☃, ☃.f(), cq.f)};
      if (!☃xxxxxx && !☃xxxxxxx && !☃xxxxxxxx[0] && !☃xxxxxxxx[1] && !☃xxxxxxxx[2] && !☃xxxxxxxx[3]) {
         return false;
      } else {
         boolean ☃xxxxxxxxx = false;
         float ☃xxxxxxxxxx = 0.5F;
         float ☃xxxxxxxxxxx = 1.0F;
         float ☃xxxxxxxxxxxx = 0.8F;
         float ☃xxxxxxxxxxxxx = 0.6F;
         arm ☃xxxxxxxxxxxxxx = ☃.t();
         float ☃xxxxxxxxxxxxxxx = this.a(☃, ☃, ☃xxxxxxxxxxxxxx);
         float ☃xxxxxxxxxxxxxxxx = this.a(☃, ☃.d(), ☃xxxxxxxxxxxxxx);
         float ☃xxxxxxxxxxxxxxxxx = this.a(☃, ☃.f().d(), ☃xxxxxxxxxxxxxx);
         float ☃xxxxxxxxxxxxxxxxxx = this.a(☃, ☃.f(), ☃xxxxxxxxxxxxxx);
         double ☃xxxxxxxxxxxxxxxxxxx = ☃.n();
         double ☃xxxxxxxxxxxxxxxxxxxx = ☃.o();
         double ☃xxxxxxxxxxxxxxxxxxxxx = ☃.p();
         float ☃xxxxxxxxxxxxxxxxxxxxxx = 0.001F;
         if (☃xxxxxx) {
            ☃xxxxxxxxx = true;
            bmi ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃x[0];
            float ☃xxxxxxxxxxxxxxxxxxxxxxxx = (float)ahv.a(☃, ☃, ☃xxxxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxxxxxxxxxxxxx > -999.0F) {
               ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃x[1];
            }

            ☃xxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxxxx;
            ☃xxxxxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxx < -999.0F) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(0.0);
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b(0.0);
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b(16.0);
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(16.0);
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            } else {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxxxxxxxxxxxxxx) * 0.25F;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 8.0F;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(
                  (double)(8.0F + (-☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b(
                  (double)(8.0F + (-☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(
                  (double)(8.0F + (-☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b(
                  (double)(8.0F + (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(
                  (double)(8.0F + (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b(
                  (double)(8.0F + (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a(
                  (double)(8.0F + (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b(
                  (double)(8.0F + (-☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F)
               );
            }

            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxx;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxx;
            ☃.b(☃xxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 0.0)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃.b(☃xxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 1.0)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃.b(☃xxxxxxxxxxxxxxxxxxx + 1.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 1.0)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃.b(☃xxxxxxxxxxxxxxxxxxx + 1.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 0.0)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            if (☃.g(☃, ☃.a())) {
               ☃.b(☃xxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 0.0)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxx + 1.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 0.0)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxx + 1.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 1.0)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 1.0)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
            }
         }

         if (☃xxxxxxx) {
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃x[0].e();
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃x[0].f();
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃x[0].g();
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃x[0].h();
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃.b());
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
            ☃.b(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 1.0)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃.b(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃.b(☃xxxxxxxxxxxxxxxxxxx + 1.0, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃.b(☃xxxxxxxxxxxxxxxxxxx + 1.0, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx + 1.0)
               .a(☃xxxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxx, 1.0F)
               .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
               .d();
            ☃xxxxxxxxx = true;
         }

         for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 0) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx--;
            }

            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 1) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++;
            }

            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 2) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx--;
            }

            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 3) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++;
            }

            cj ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            bmi ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃x[1];
            if (☃xxxxxxxx[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx]) {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 0) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + 1.0;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx;
               } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 1) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + 1.0;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx + 1.0 - ☃xxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx + 1.0 - ☃xxxxxxxxxxxxxxxxxxxxxx;
               } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 2) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx + 1.0;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx;
               } else {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + 1.0 - ☃xxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + 1.0 - ☃xxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx + 1.0;
               }

               ☃xxxxxxxxx = true;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.a(0.0);
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.a(8.0);
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.b(
                  (double)((1.0F - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F * 0.5F)
               );
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.b(
                  (double)((1.0F - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * 16.0F * 0.5F)
               );
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.b(8.0);
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.c(☃, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx >> 16 & 65535;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx & 65535;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 2 ? ☃xxxxxxxxxxxx : ☃xxxxxxxxxxxxx;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxx;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxx;
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxx;
               ☃.b(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  )
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  )
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx + 0.0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  )
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
               ☃.b(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  )
                  .a(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     1.0F
                  )
                  .a((double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                  .d();
            }
         }

         return ☃xxxxxxxxx;
      }
   }

   private float a(adq var1, cj var2, arm var3) {
      int ☃ = 0;
      float ☃x = 0.0F;

      for (int ☃xx = 0; ☃xx < 4; ☃xx++) {
         cj ☃xxx = ☃.a(-(☃xx & 1), 0, -(☃xx >> 1 & 1));
         if (☃.p(☃xxx.a()).c().t() == ☃) {
            return 1.0F;
         }

         alz ☃xxxx = ☃.p(☃xxx);
         arm ☃xxxxx = ☃xxxx.c().t();
         if (☃xxxxx == ☃) {
            int ☃xxxxxx = ☃xxxx.b(ahv.b);
            if (☃xxxxxx >= 8 || ☃xxxxxx == 0) {
               ☃x += ahv.b(☃xxxxxx) * 10.0F;
               ☃ += 10;
            }

            ☃x += ahv.b(☃xxxxxx);
            ☃++;
         } else if (!☃xxxxx.a()) {
            ☃x++;
            ☃++;
         }
      }

      return 1.0F - ☃x / ☃;
   }
}
