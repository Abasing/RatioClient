import java.util.Random;

public class agj extends afh {
   public agj() {
      super(arm.D, arn.E);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 1.0F, 0.9375F);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      ☃.a(☃, this, this.a(☃));
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      ☃.a(☃, this, this.a(☃));
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.e(☃, ☃);
   }

   private void e(adm var1, cj var2) {
      if (agr.e(☃, ☃.b()) && ☃.o() >= 0) {
         int ☃ = 32;
         if (!agr.N && ☃.a(☃.a(-☃, -☃, -☃), ☃.a(☃, ☃, ☃))) {
            ☃.d(new uy(☃, ☃.n() + 0.5F, ☃.o(), ☃.p() + 0.5F, this.Q()));
         } else {
            ☃.g(☃);
            cj ☃x = ☃;

            while (agr.e(☃, ☃x) && ☃x.o() > 0) {
               ☃x = ☃x.b();
            }

            if (☃x.o() > 0) {
               ☃.a(☃x, this.Q(), 2);
            }
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      this.f(☃, ☃);
      return true;
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.f(☃, ☃);
   }

   private void f(adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      if (☃.c() == this) {
         for (int ☃x = 0; ☃x < 1000; ☃x++) {
            cj ☃xx = ☃.a(☃.s.nextInt(16) - ☃.s.nextInt(16), ☃.s.nextInt(8) - ☃.s.nextInt(8), ☃.s.nextInt(16) - ☃.s.nextInt(16));
            if (☃.p(☃xx).c().J == arm.a) {
               if (☃.D) {
                  for (int ☃xxx = 0; ☃xxx < 128; ☃xxx++) {
                     double ☃xxxx = ☃.s.nextDouble();
                     float ☃xxxxx = (☃.s.nextFloat() - 0.5F) * 0.2F;
                     float ☃xxxxxx = (☃.s.nextFloat() - 0.5F) * 0.2F;
                     float ☃xxxxxxx = (☃.s.nextFloat() - 0.5F) * 0.2F;
                     double ☃xxxxxxxx = ☃xx.n() + (☃.n() - ☃xx.n()) * ☃xxxx + (☃.s.nextDouble() - 0.5) * 1.0 + 0.5;
                     double ☃xxxxxxxxx = ☃xx.o() + (☃.o() - ☃xx.o()) * ☃xxxx + ☃.s.nextDouble() * 1.0 - 0.5;
                     double ☃xxxxxxxxxx = ☃xx.p() + (☃.p() - ☃xx.p()) * ☃xxxx + (☃.s.nextDouble() - 0.5) * 1.0 + 0.5;
                     ☃.a(cy.y, ☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
                  }
               } else {
                  ☃.a(☃xx, ☃, 2);
                  ☃.g(☃);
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
