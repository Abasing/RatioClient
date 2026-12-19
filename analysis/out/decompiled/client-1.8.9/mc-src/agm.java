import java.util.Random;

public class agm extends afc {
   protected agm() {
      super(arm.e, arn.D);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.75F, 1.0F);
      this.e(0);
      this.a(yz.c);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      super.c(☃, ☃, ☃, ☃);

      for (int ☃ = -2; ☃ <= 2; ☃++) {
         for (int ☃x = -2; ☃x <= 2; ☃x++) {
            if (☃ > -2 && ☃ < 2 && ☃x == -1) {
               ☃x = 2;
            }

            if (☃.nextInt(16) == 0) {
               for (int ☃xx = 0; ☃xx <= 1; ☃xx++) {
                  cj ☃xxx = ☃.a(☃, ☃xx, ☃x);
                  if (☃.p(☃xxx).c() == afi.X) {
                     if (!☃.d(☃.a(☃ / 2, 0, ☃x / 2))) {
                        break;
                     }

                     ☃.a(cy.z, ☃.n() + 0.5, ☃.o() + 2.0, ☃.p() + 0.5, ☃ + ☃.nextFloat() - 0.5, ☃xx - ☃.nextFloat() - 1.0F, ☃x + ☃.nextFloat() - 0.5);
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public akw a(adm var1, int var2) {
      return new ale();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof ale) {
            ☃.a((ale)☃);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      if (☃.s()) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof ale) {
            ((ale)☃).a(☃.q());
         }
      }
   }
}
