import java.util.Random;

public class ape extends apg {
   public ape(boolean var1, int var2, int var3, alz var4, alz var5) {
      super(☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = this.a(☃);
      if (!this.a(☃, ☃, ☃, ☃)) {
         return false;
      } else {
         this.c(☃, ☃.b(☃), 2);

         for (int ☃x = ☃.o() + ☃ - 2 - ☃.nextInt(4); ☃x > ☃.o() + ☃ / 2; ☃x -= 2 + ☃.nextInt(4)) {
            float ☃xx = ☃.nextFloat() * (float) Math.PI * 2.0F;
            int ☃xxx = ☃.n() + (int)(0.5F + ns.b(☃xx) * 4.0F);
            int ☃xxxx = ☃.p() + (int)(0.5F + ns.a(☃xx) * 4.0F);

            for (int ☃xxxxx = 0; ☃xxxxx < 5; ☃xxxxx++) {
               ☃xxx = ☃.n() + (int)(1.5F + ns.b(☃xx) * ☃xxxxx);
               ☃xxxx = ☃.p() + (int)(1.5F + ns.a(☃xx) * ☃xxxxx);
               this.a(☃, new cj(☃xxx, ☃x - 3 + ☃xxxxx / 2, ☃xxxx), this.b);
            }

            int ☃xxxxx = 1 + ☃.nextInt(2);
            int ☃xxxxxx = ☃x;

            for (int ☃xxxxxxx = ☃x - ☃xxxxx; ☃xxxxxxx <= ☃xxxxxx; ☃xxxxxxx++) {
               int ☃xxxxxxxx = ☃xxxxxxx - ☃xxxxxx;
               this.b(☃, new cj(☃xxx, ☃xxxxxxx, ☃xxxx), 1 - ☃xxxxxxxx);
            }
         }

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            cj ☃xx = ☃.b(☃x);
            if (this.a(☃.p(☃xx).c())) {
               this.a(☃, ☃xx, this.b);
               if (☃x > 0) {
                  this.a(☃, ☃, ☃xx.e(), akk.N);
                  this.a(☃, ☃, ☃xx.c(), akk.O);
               }
            }

            if (☃x < ☃ - 1) {
               cj ☃xxx = ☃xx.f();
               if (this.a(☃.p(☃xxx).c())) {
                  this.a(☃, ☃xxx, this.b);
                  if (☃x > 0) {
                     this.a(☃, ☃, ☃xxx.f(), akk.P);
                     this.a(☃, ☃, ☃xxx.c(), akk.O);
                  }
               }

               cj ☃xxxx = ☃xx.d().f();
               if (this.a(☃.p(☃xxxx).c())) {
                  this.a(☃, ☃xxxx, this.b);
                  if (☃x > 0) {
                     this.a(☃, ☃, ☃xxxx.f(), akk.P);
                     this.a(☃, ☃, ☃xxxx.d(), akk.b);
                  }
               }

               cj ☃xxxxx = ☃xx.d();
               if (this.a(☃.p(☃xxxxx).c())) {
                  this.a(☃, ☃xxxxx, this.b);
                  if (☃x > 0) {
                     this.a(☃, ☃, ☃xxxxx.e(), akk.N);
                     this.a(☃, ☃, ☃xxxxx.d(), akk.b);
                  }
               }
            }
         }

         return true;
      }
   }

   private void a(adm var1, Random var2, cj var3, amk var4) {
      if (☃.nextInt(3) > 0 && ☃.d(☃)) {
         this.a(☃, ☃, afi.bn.Q().a(☃, true));
      }
   }

   private void c(adm var1, cj var2, int var3) {
      int ☃ = 2;

      for (int ☃x = -☃; ☃x <= 0; ☃x++) {
         this.a(☃, ☃.b(☃x), ☃ + 1 - ☃x);
      }
   }
}
