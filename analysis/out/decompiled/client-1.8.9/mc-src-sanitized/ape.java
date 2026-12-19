import java.util.Random;

public class ape extends apg {
   public ape(boolean var1, int var2, int var3, alz var4, alz var5) {
      super(snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = this.a(snowman);
      if (!this.a(snowman, snowman, snowman, snowman)) {
         return false;
      } else {
         this.c(snowman, snowman.b(snowman), 2);

         for (int snowmanx = snowman.o() + snowman - 2 - snowman.nextInt(4); snowmanx > snowman.o() + snowman / 2; snowmanx -= 2 + snowman.nextInt(4)) {
            float snowmanxx = snowman.nextFloat() * (float) Math.PI * 2.0F;
            int snowmanxxx = snowman.n() + (int)(0.5F + ns.b(snowmanxx) * 4.0F);
            int snowmanxxxx = snowman.p() + (int)(0.5F + ns.a(snowmanxx) * 4.0F);

            for (int snowmanxxxxx = 0; snowmanxxxxx < 5; snowmanxxxxx++) {
               snowmanxxx = snowman.n() + (int)(1.5F + ns.b(snowmanxx) * snowmanxxxxx);
               snowmanxxxx = snowman.p() + (int)(1.5F + ns.a(snowmanxx) * snowmanxxxxx);
               this.a(snowman, new cj(snowmanxxx, snowmanx - 3 + snowmanxxxxx / 2, snowmanxxxx), this.b);
            }

            int snowmanxxxxx = 1 + snowman.nextInt(2);
            int snowmanxxxxxx = snowmanx;

            for (int snowmanxxxxxxx = snowmanx - snowmanxxxxx; snowmanxxxxxxx <= snowmanxxxxxx; snowmanxxxxxxx++) {
               int snowmanxxxxxxxx = snowmanxxxxxxx - snowmanxxxxxx;
               this.b(snowman, new cj(snowmanxxx, snowmanxxxxxxx, snowmanxxxx), 1 - snowmanxxxxxxxx);
            }
         }

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            cj snowmanxx = snowman.b(snowmanx);
            if (this.a(snowman.p(snowmanxx).c())) {
               this.a(snowman, snowmanxx, this.b);
               if (snowmanx > 0) {
                  this.a(snowman, snowman, snowmanxx.e(), akk.N);
                  this.a(snowman, snowman, snowmanxx.c(), akk.O);
               }
            }

            if (snowmanx < snowman - 1) {
               cj snowmanxxx = snowmanxx.f();
               if (this.a(snowman.p(snowmanxxx).c())) {
                  this.a(snowman, snowmanxxx, this.b);
                  if (snowmanx > 0) {
                     this.a(snowman, snowman, snowmanxxx.f(), akk.P);
                     this.a(snowman, snowman, snowmanxxx.c(), akk.O);
                  }
               }

               cj snowmanxxxx = snowmanxx.d().f();
               if (this.a(snowman.p(snowmanxxxx).c())) {
                  this.a(snowman, snowmanxxxx, this.b);
                  if (snowmanx > 0) {
                     this.a(snowman, snowman, snowmanxxxx.f(), akk.P);
                     this.a(snowman, snowman, snowmanxxxx.d(), akk.b);
                  }
               }

               cj snowmanxxxxx = snowmanxx.d();
               if (this.a(snowman.p(snowmanxxxxx).c())) {
                  this.a(snowman, snowmanxxxxx, this.b);
                  if (snowmanx > 0) {
                     this.a(snowman, snowman, snowmanxxxxx.e(), akk.N);
                     this.a(snowman, snowman, snowmanxxxxx.d(), akk.b);
                  }
               }
            }
         }

         return true;
      }
   }

   private void a(adm var1, Random var2, cj var3, amk var4) {
      if (snowman.nextInt(3) > 0 && snowman.d(snowman)) {
         this.a(snowman, snowman, afi.bn.Q().a(snowman, true));
      }
   }

   private void c(adm var1, cj var2, int var3) {
      int snowman = 2;

      for (int snowmanx = -snowman; snowmanx <= 0; snowmanx++) {
         this.a(snowman, snowman.b(snowmanx), snowman + 1 - snowmanx);
      }
   }
}
