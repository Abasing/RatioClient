import java.util.Random;

public class aia extends afm implements afj {
   protected aia() {
      float ☃ = 0.2F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, ☃ * 2.0F, 0.5F + ☃);
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (☃.nextInt(25) == 0) {
         int ☃ = 5;
         int ☃x = 4;

         for (cj ☃xx : cj.b(☃.a(-4, -1, -4), ☃.a(4, 1, 4))) {
            if (☃.p(☃xx).c() == this) {
               if (--☃ <= 0) {
                  return;
               }
            }
         }

         cj ☃xxx = ☃.a(☃.nextInt(3) - 1, ☃.nextInt(2) - ☃.nextInt(2), ☃.nextInt(3) - 1);

         for (int ☃xxxx = 0; ☃xxxx < 4; ☃xxxx++) {
            if (☃.d(☃xxx) && this.f(☃, ☃xxx, this.Q())) {
               ☃ = ☃xxx;
            }

            ☃xxx = ☃.a(☃.nextInt(3) - 1, ☃.nextInt(2) - ☃.nextInt(2), ☃.nextInt(3) - 1);
         }

         if (☃.d(☃xxx) && this.f(☃, ☃xxx, this.Q())) {
            ☃.a(☃xxx, this.Q(), 2);
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(☃, ☃) && this.f(☃, ☃, this.Q());
   }

   @Override
   protected boolean c(afh var1) {
      return ☃.o();
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      if (☃.o() >= 0 && ☃.o() < 256) {
         alz ☃ = ☃.p(☃.b());
         if (☃.c() == afi.bw) {
            return true;
         } else {
            return ☃.c() == afi.d && ☃.b(agf.a) == agf.a.c ? true : ☃.k(☃) < 13 && this.c(☃.c());
         }
      } else {
         return false;
      }
   }

   public boolean d(adm var1, cj var2, alz var3, Random var4) {
      ☃.g(☃);
      aot ☃ = null;
      if (this == afi.P) {
         ☃ = new aoz(afi.bg);
      } else if (this == afi.Q) {
         ☃ = new aoz(afi.bh);
      }

      if (☃ != null && ☃.b(☃, ☃, ☃)) {
         return true;
      } else {
         ☃.a(☃, ☃, 3);
         return false;
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return ☃.nextFloat() < 0.4;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      this.d(☃, ☃, ☃, ☃);
   }
}
