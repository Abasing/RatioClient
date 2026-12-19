import java.util.Random;

public class aia extends afm implements afj {
   protected aia() {
      float snowman = 0.2F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, snowman * 2.0F, 0.5F + snowman);
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.nextInt(25) == 0) {
         int snowman = 5;
         int snowmanx = 4;

         for (cj snowmanxx : cj.b(snowman.a(-4, -1, -4), snowman.a(4, 1, 4))) {
            if (snowman.p(snowmanxx).c() == this) {
               if (--snowman <= 0) {
                  return;
               }
            }
         }

         cj snowmanxxx = snowman.a(snowman.nextInt(3) - 1, snowman.nextInt(2) - snowman.nextInt(2), snowman.nextInt(3) - 1);

         for (int snowmanxxxx = 0; snowmanxxxx < 4; snowmanxxxx++) {
            if (snowman.d(snowmanxxx) && this.f(snowman, snowmanxxx, this.Q())) {
               snowman = snowmanxxx;
            }

            snowmanxxx = snowman.a(snowman.nextInt(3) - 1, snowman.nextInt(2) - snowman.nextInt(2), snowman.nextInt(3) - 1);
         }

         if (snowman.d(snowmanxxx) && this.f(snowman, snowmanxxx, this.Q())) {
            snowman.a(snowmanxxx, this.Q(), 2);
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(snowman, snowman) && this.f(snowman, snowman, this.Q());
   }

   @Override
   protected boolean c(afh var1) {
      return snowman.o();
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      if (snowman.o() >= 0 && snowman.o() < 256) {
         alz snowman = snowman.p(snowman.b());
         if (snowman.c() == afi.bw) {
            return true;
         } else {
            return snowman.c() == afi.d && snowman.b(agf.a) == agf.a.c ? true : snowman.k(snowman) < 13 && this.c(snowman.c());
         }
      } else {
         return false;
      }
   }

   public boolean d(adm var1, cj var2, alz var3, Random var4) {
      snowman.g(snowman);
      aot snowman = null;
      if (this == afi.P) {
         snowman = new aoz(afi.bg);
      } else if (this == afi.Q) {
         snowman = new aoz(afi.bh);
      }

      if (snowman != null && snowman.b(snowman, snowman, snowman)) {
         return true;
      } else {
         snowman.a(snowman, snowman, 3);
         return false;
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return snowman.nextFloat() < 0.4;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.d(snowman, snowman, snowman, snowman);
   }
}
