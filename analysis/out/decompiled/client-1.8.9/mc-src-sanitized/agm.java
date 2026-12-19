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
      super.c(snowman, snowman, snowman, snowman);

      for (int snowman = -2; snowman <= 2; snowman++) {
         for (int snowmanx = -2; snowmanx <= 2; snowmanx++) {
            if (snowman > -2 && snowman < 2 && snowmanx == -1) {
               snowmanx = 2;
            }

            if (snowman.nextInt(16) == 0) {
               for (int snowmanxx = 0; snowmanxx <= 1; snowmanxx++) {
                  cj snowmanxxx = snowman.a(snowman, snowmanxx, snowmanx);
                  if (snowman.p(snowmanxxx).c() == afi.X) {
                     if (!snowman.d(snowman.a(snowman / 2, 0, snowmanx / 2))) {
                        break;
                     }

                     snowman.a(cy.z, snowman.n() + 0.5, snowman.o() + 2.0, snowman.p() + 0.5, snowman + snowman.nextFloat() - 0.5, snowmanxx - snowman.nextFloat() - 1.0F, snowmanx + snowman.nextFloat() - 0.5);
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
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof ale) {
            snowman.a((ale)snowman);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      super.a(snowman, snowman, snowman, snowman, snowman);
      if (snowman.s()) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof ale) {
            ((ale)snowman).a(snowman.q());
         }
      }
   }
}
