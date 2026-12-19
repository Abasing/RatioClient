public abstract class bjo<T extends ps> extends bjl<T> {
   public bjo(biu var1, bbo var2, float var3) {
      super(☃, ☃, ☃);
   }

   protected boolean b(T var1) {
      return super.a(☃) && (☃.aO() || ☃.l_() && ☃ == this.b.d);
   }

   public boolean a(T var1, bia var2, double var3, double var5, double var7) {
      if (super.a(☃, ☃, ☃, ☃, ☃)) {
         return true;
      } else if (☃.cc() && ☃.cd() != null) {
         pk ☃ = ☃.cd();
         return ☃.a(☃.aR());
      } else {
         return false;
      }
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.b(☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void a(T var1, float var2) {
      int ☃ = ☃.b(☃);
      int ☃x = ☃ % 65536;
      int ☃xx = ☃ / 65536;
      bqs.a(bqs.r, ☃x / 1.0F, ☃xx / 1.0F);
   }

   private double a(double var1, double var3, double var5) {
      return ☃ + (☃ - ☃) * ☃;
   }

   protected void b(T var1, double var2, double var4, double var6, float var8, float var9) {
      pk ☃ = ☃.cd();
      if (☃ != null) {
         ☃ -= (1.6 - ☃.K) * 0.5;
         bfx ☃x = bfx.a();
         bfd ☃xx = ☃x.c();
         double ☃xxx = this.a(☃.A, ☃.y, ☃ * 0.5F) * (float) (Math.PI / 180.0);
         double ☃xxxx = this.a(☃.B, ☃.z, ☃ * 0.5F) * (float) (Math.PI / 180.0);
         double ☃xxxxx = Math.cos(☃xxx);
         double ☃xxxxxx = Math.sin(☃xxx);
         double ☃xxxxxxx = Math.sin(☃xxxx);
         if (☃ instanceof un) {
            ☃xxxxx = 0.0;
            ☃xxxxxx = 0.0;
            ☃xxxxxxx = -1.0;
         }

         double ☃xxxxxxxx = Math.cos(☃xxxx);
         double ☃xxxxxxxxx = this.a(☃.p, ☃.s, ☃) - ☃xxxxx * 0.7 - ☃xxxxxx * 0.5 * ☃xxxxxxxx;
         double ☃xxxxxxxxxx = this.a(☃.q + ☃.aS() * 0.7, ☃.t + ☃.aS() * 0.7, ☃) - ☃xxxxxxx * 0.5 - 0.25;
         double ☃xxxxxxxxxxx = this.a(☃.r, ☃.u, ☃) - ☃xxxxxx * 0.7 + ☃xxxxx * 0.5 * ☃xxxxxxxx;
         double ☃xxxxxxxxxxxx = this.a(☃.aJ, ☃.aI, ☃) * (float) (Math.PI / 180.0) + (Math.PI / 2);
         ☃xxxxx = Math.cos(☃xxxxxxxxxxxx) * ☃.J * 0.4;
         ☃xxxxxx = Math.sin(☃xxxxxxxxxxxx) * ☃.J * 0.4;
         double ☃xxxxxxxxxxxxx = this.a(☃.p, ☃.s, ☃) + ☃xxxxx;
         double ☃xxxxxxxxxxxxxx = this.a(☃.q, ☃.t, ☃);
         double ☃xxxxxxxxxxxxxxx = this.a(☃.r, ☃.u, ☃) + ☃xxxxxx;
         ☃ += ☃xxxxx;
         ☃ += ☃xxxxxx;
         double ☃xxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxx - ☃xxxxxxxxxxxxx);
         double ☃xxxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxx - ☃xxxxxxxxxxxxxx);
         double ☃xxxxxxxxxxxxxxxxxx = (float)(☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxxx);
         bfl.x();
         bfl.f();
         bfl.p();
         int ☃xxxxxxxxxxxxxxxxxxx = 24;
         double ☃xxxxxxxxxxxxxxxxxxxx = 0.025;
         ☃xx.a(5, bms.f);

         for (int ☃xxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxx <= 24; ☃xxxxxxxxxxxxxxxxxxxxx++) {
            float ☃xxxxxxxxxxxxxxxxxxxxxx = 0.5F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.4F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.3F;
            if (☃xxxxxxxxxxxxxxxxxxxxx % 2 == 0) {
               ☃xxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               ☃xxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               ☃xxxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
            }

            float ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx / 24.0F;
            ☃xx.b(
                  ☃ + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 0.0,
                  ☃
                     + ☃xxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - ☃xxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F),
                  ☃ + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .a(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(
                  ☃ + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 0.025,
                  ☃
                     + ☃xxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - ☃xxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F)
                     + 0.025,
                  ☃ + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .a(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
         }

         ☃x.b();
         ☃xx.a(5, bms.f);

         for (int ☃xxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxx <= 24; ☃xxxxxxxxxxxxxxxxxxxxx++) {
            float ☃xxxxxxxxxxxxxxxxxxxxxx = 0.5F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.4F;
            float ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.3F;
            if (☃xxxxxxxxxxxxxxxxxxxxx % 2 == 0) {
               ☃xxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               ☃xxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               ☃xxxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
            }

            float ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx / 24.0F;
            ☃xx.b(
                  ☃ + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 0.0,
                  ☃
                     + ☃xxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - ☃xxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F)
                     + 0.025,
                  ☃ + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .a(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
            ☃xx.b(
                  ☃ + ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 0.025,
                  ☃
                     + ☃xxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - ☃xxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F),
                  ☃ + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 0.025
               )
               .a(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
         }

         ☃x.b();
         bfl.e();
         bfl.w();
         bfl.o();
      }
   }
}
