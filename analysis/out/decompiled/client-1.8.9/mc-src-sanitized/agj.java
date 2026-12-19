import java.util.Random;

public class agj extends afh {
   public agj() {
      super(arm.D, arn.E);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 1.0F, 0.9375F);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      snowman.a(snowman, this, this.a(snowman));
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      snowman.a(snowman, this, this.a(snowman));
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.e(snowman, snowman);
   }

   private void e(adm var1, cj var2) {
      if (agr.e(snowman, snowman.b()) && snowman.o() >= 0) {
         int snowman = 32;
         if (!agr.N && snowman.a(snowman.a(-snowman, -snowman, -snowman), snowman.a(snowman, snowman, snowman))) {
            snowman.d(new uy(snowman, snowman.n() + 0.5F, snowman.o(), snowman.p() + 0.5F, this.Q()));
         } else {
            snowman.g(snowman);
            cj snowmanx = snowman;

            while (agr.e(snowman, snowmanx) && snowmanx.o() > 0) {
               snowmanx = snowmanx.b();
            }

            if (snowmanx.o() > 0) {
               snowman.a(snowmanx, this.Q(), 2);
            }
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      this.f(snowman, snowman);
      return true;
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.f(snowman, snowman);
   }

   private void f(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this) {
         for (int snowmanx = 0; snowmanx < 1000; snowmanx++) {
            cj snowmanxx = snowman.a(snowman.s.nextInt(16) - snowman.s.nextInt(16), snowman.s.nextInt(8) - snowman.s.nextInt(8), snowman.s.nextInt(16) - snowman.s.nextInt(16));
            if (snowman.p(snowmanxx).c().J == arm.a) {
               if (snowman.D) {
                  for (int snowmanxxx = 0; snowmanxxx < 128; snowmanxxx++) {
                     double snowmanxxxx = snowman.s.nextDouble();
                     float snowmanxxxxx = (snowman.s.nextFloat() - 0.5F) * 0.2F;
                     float snowmanxxxxxx = (snowman.s.nextFloat() - 0.5F) * 0.2F;
                     float snowmanxxxxxxx = (snowman.s.nextFloat() - 0.5F) * 0.2F;
                     double snowmanxxxxxxxx = snowmanxx.n() + (snowman.n() - snowmanxx.n()) * snowmanxxxx + (snowman.s.nextDouble() - 0.5) * 1.0 + 0.5;
                     double snowmanxxxxxxxxx = snowmanxx.o() + (snowman.o() - snowmanxx.o()) * snowmanxxxx + snowman.s.nextDouble() * 1.0 - 0.5;
                     double snowmanxxxxxxxxxx = snowmanxx.p() + (snowman.p() - snowmanxx.p()) * snowmanxxxx + (snowman.s.nextDouble() - 0.5) * 1.0 + 0.5;
                     snowman.a(cy.y, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
                  }
               } else {
                  snowman.a(snowmanxx, snowman, 2);
                  snowman.g(snowman);
               }

               return;
            }
         }
      }
   }

   @Override
   public int a(adm var1) {
      return 5;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return null;
   }
}
