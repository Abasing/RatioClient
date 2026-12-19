public abstract class bjo<T extends ps> extends bjl<T> {
   public bjo(biu var1, bbo var2, float var3) {
      super(snowman, snowman, snowman);
   }

   protected boolean b(T var1) {
      return super.a(snowman) && (snowman.aO() || snowman.l_() && snowman == this.b.d);
   }

   public boolean a(T var1, bia var2, double var3, double var5, double var7) {
      if (super.a(snowman, snowman, snowman, snowman, snowman)) {
         return true;
      } else if (snowman.cc() && snowman.cd() != null) {
         pk snowman = snowman.cd();
         return snowman.a(snowman.aR());
      } else {
         return false;
      }
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.b(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void a(T var1, float var2) {
      int snowman = snowman.b(snowman);
      int snowmanx = snowman % 65536;
      int snowmanxx = snowman / 65536;
      bqs.a(bqs.r, snowmanx / 1.0F, snowmanxx / 1.0F);
   }

   private double a(double var1, double var3, double var5) {
      return snowman + (snowman - snowman) * snowman;
   }

   protected void b(T var1, double var2, double var4, double var6, float var8, float var9) {
      pk snowman = snowman.cd();
      if (snowman != null) {
         snowman -= (1.6 - snowman.K) * 0.5;
         bfx snowmanx = bfx.a();
         bfd snowmanxx = snowmanx.c();
         double snowmanxxx = this.a(snowman.A, snowman.y, snowman * 0.5F) * (float) (Math.PI / 180.0);
         double snowmanxxxx = this.a(snowman.B, snowman.z, snowman * 0.5F) * (float) (Math.PI / 180.0);
         double snowmanxxxxx = Math.cos(snowmanxxx);
         double snowmanxxxxxx = Math.sin(snowmanxxx);
         double snowmanxxxxxxx = Math.sin(snowmanxxxx);
         if (snowman instanceof un) {
            snowmanxxxxx = 0.0;
            snowmanxxxxxx = 0.0;
            snowmanxxxxxxx = -1.0;
         }

         double snowmanxxxxxxxx = Math.cos(snowmanxxxx);
         double snowmanxxxxxxxxx = this.a(snowman.p, snowman.s, snowman) - snowmanxxxxx * 0.7 - snowmanxxxxxx * 0.5 * snowmanxxxxxxxx;
         double snowmanxxxxxxxxxx = this.a(snowman.q + snowman.aS() * 0.7, snowman.t + snowman.aS() * 0.7, snowman) - snowmanxxxxxxx * 0.5 - 0.25;
         double snowmanxxxxxxxxxxx = this.a(snowman.r, snowman.u, snowman) - snowmanxxxxxx * 0.7 + snowmanxxxxx * 0.5 * snowmanxxxxxxxx;
         double snowmanxxxxxxxxxxxx = this.a(snowman.aJ, snowman.aI, snowman) * (float) (Math.PI / 180.0) + (Math.PI / 2);
         snowmanxxxxx = Math.cos(snowmanxxxxxxxxxxxx) * snowman.J * 0.4;
         snowmanxxxxxx = Math.sin(snowmanxxxxxxxxxxxx) * snowman.J * 0.4;
         double snowmanxxxxxxxxxxxxx = this.a(snowman.p, snowman.s, snowman) + snowmanxxxxx;
         double snowmanxxxxxxxxxxxxxx = this.a(snowman.q, snowman.t, snowman);
         double snowmanxxxxxxxxxxxxxxx = this.a(snowman.r, snowman.u, snowman) + snowmanxxxxxx;
         snowman += snowmanxxxxx;
         snowman += snowmanxxxxxx;
         double snowmanxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxx - snowmanxxxxxxxxxxxxx);
         double snowmanxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxxx);
         double snowmanxxxxxxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxx);
         bfl.x();
         bfl.f();
         bfl.p();
         int snowmanxxxxxxxxxxxxxxxxxxx = 24;
         double snowmanxxxxxxxxxxxxxxxxxxxx = 0.025;
         snowmanxx.a(5, bms.f);

         for (int snowmanxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxx <= 24; snowmanxxxxxxxxxxxxxxxxxxxxx++) {
            float snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.5F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.4F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.3F;
            if (snowmanxxxxxxxxxxxxxxxxxxxxx % 2 == 0) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               snowmanxxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
            }

            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx / 24.0F;
            snowmanxx.b(
                  snowman + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0,
                  snowman
                     + snowmanxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - snowmanxxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F),
                  snowman + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .a(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(
                  snowman + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 0.025,
                  snowman
                     + snowmanxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - snowmanxxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F)
                     + 0.025,
                  snowman + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .a(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
         }

         snowmanx.b();
         snowmanxx.a(5, bms.f);

         for (int snowmanxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxx <= 24; snowmanxxxxxxxxxxxxxxxxxxxxx++) {
            float snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.5F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.4F;
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.3F;
            if (snowmanxxxxxxxxxxxxxxxxxxxxx % 2 == 0) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               snowmanxxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxx *= 0.7F;
            }

            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx / 24.0F;
            snowmanxx.b(
                  snowman + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 0.0,
                  snowman
                     + snowmanxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - snowmanxxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F)
                     + 0.025,
                  snowman + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
               )
               .a(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
            snowmanxx.b(
                  snowman + snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 0.025,
                  snowman
                     + snowmanxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) * 0.5
                     + ((24.0F - snowmanxxxxxxxxxxxxxxxxxxxxx) / 18.0F + 0.125F),
                  snowman + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 0.025
               )
               .a(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F)
               .d();
         }

         snowmanx.b();
         bfl.e();
         bfl.w();
         bfl.o();
      }
   }
}
