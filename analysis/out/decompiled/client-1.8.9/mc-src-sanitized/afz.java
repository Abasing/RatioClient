import java.util.Random;

public class afz extends afm implements afj {
   public static final amn a = amn.a("age", 0, 7);

   protected afz() {
      this.j(this.M.b().a(a, 0));
      this.a(true);
      float snowman = 0.5F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.25F, 0.5F + snowman);
      this.a(null);
      this.c(0.0F);
      this.a(h);
      this.K();
   }

   @Override
   protected boolean c(afh var1) {
      return snowman == afi.ak;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(snowman, snowman, snowman, snowman);
      if (snowman.l(snowman.a()) >= 9) {
         int snowman = snowman.b(a);
         if (snowman < 7) {
            float snowmanx = a(this, snowman, snowman);
            if (snowman.nextInt((int)(25.0F / snowmanx) + 1) == 0) {
               snowman.a(snowman, snowman.a(a, snowman + 1), 2);
            }
         }
      }
   }

   public void g(adm var1, cj var2, alz var3) {
      int snowman = snowman.b(a) + ns.a(snowman.s, 2, 5);
      if (snowman > 7) {
         snowman = 7;
      }

      snowman.a(snowman, snowman.a(a, snowman), 2);
   }

   protected static float a(afh var0, adm var1, cj var2) {
      float snowman = 1.0F;
      cj snowmanx = snowman.b();

      for (int snowmanxx = -1; snowmanxx <= 1; snowmanxx++) {
         for (int snowmanxxx = -1; snowmanxxx <= 1; snowmanxxx++) {
            float snowmanxxxx = 0.0F;
            alz snowmanxxxxx = snowman.p(snowmanx.a(snowmanxx, 0, snowmanxxx));
            if (snowmanxxxxx.c() == afi.ak) {
               snowmanxxxx = 1.0F;
               if (snowmanxxxxx.b(ags.a) > 0) {
                  snowmanxxxx = 3.0F;
               }
            }

            if (snowmanxx != 0 || snowmanxxx != 0) {
               snowmanxxxx /= 4.0F;
            }

            snowman += snowmanxxxx;
         }
      }

      cj snowmanxx = snowman.c();
      cj snowmanxxx = snowman.d();
      cj snowmanxxxxxx = snowman.e();
      cj snowmanxxxxxxx = snowman.f();
      boolean snowmanxxxxxxxx = snowman == snowman.p(snowmanxxxxxx).c() || snowman == snowman.p(snowmanxxxxxxx).c();
      boolean snowmanxxxxxxxxx = snowman == snowman.p(snowmanxx).c() || snowman == snowman.p(snowmanxxx).c();
      if (snowmanxxxxxxxx && snowmanxxxxxxxxx) {
         snowman /= 2.0F;
      } else {
         boolean snowmanxxxxxxxxxx = snowman == snowman.p(snowmanxxxxxx.c()).c() || snowman == snowman.p(snowmanxxxxxxx.c()).c() || snowman == snowman.p(snowmanxxxxxxx.d()).c() || snowman == snowman.p(snowmanxxxxxx.d()).c();
         if (snowmanxxxxxxxxxx) {
            snowman /= 2.0F;
         }
      }

      return snowman;
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      return (snowman.k(snowman) >= 8 || snowman.i(snowman)) && this.c(snowman.p(snowman.b()).c());
   }

   protected zw l() {
      return zy.N;
   }

   protected zw n() {
      return zy.O;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(snowman, snowman, snowman, snowman, 0);
      if (!snowman.D) {
         int snowman = snowman.b(a);
         if (snowman >= 7) {
            int snowmanx = 3 + snowman;

            for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
               if (snowman.s.nextInt(15) <= snowman) {
                  a(snowman, snowman, new zx(this.l(), 1, 0));
               }
            }
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return snowman.b(a) == 7 ? this.n() : this.l();
   }

   @Override
   public zw c(adm var1, cj var2) {
      return this.l();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return snowman.b(a) < 7;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.g(snowman, snowman, snowman);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
