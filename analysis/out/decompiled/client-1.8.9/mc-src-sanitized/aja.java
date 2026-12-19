import java.util.Random;

public class aja extends afh {
   private final boolean a;

   public aja(boolean var1) {
      super(arm.e);
      if (snowman) {
         this.a(true);
      }

      this.a = snowman;
   }

   @Override
   public int a(adm var1) {
      return 30;
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.e(snowman, snowman);
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, pk var3) {
      this.e(snowman, snowman);
      super.a(snowman, snowman, snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      this.e(snowman, snowman);
      return super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   private void e(adm var1, cj var2) {
      this.f(snowman, snowman);
      if (this == afi.aC) {
         snowman.a(snowman, afi.aD.Q());
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (this == afi.aD) {
         snowman.a(snowman, afi.aC.Q());
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.aC;
   }

   @Override
   public int a(int var1, Random var2) {
      return this.a(snowman) + snowman.nextInt(snowman + 1);
   }

   @Override
   public int a(Random var1) {
      return 4 + snowman.nextInt(2);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(snowman, snowman, snowman, snowman, snowman);
      if (this.a(snowman, snowman.s, snowman) != zw.a(this)) {
         int snowman = 1 + snowman.s.nextInt(5);
         this.b(snowman, snowman, snowman);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.a) {
         this.f(snowman, snowman);
      }
   }

   private void f(adm var1, cj var2) {
      Random snowman = snowman.s;
      double snowmanx = 0.0625;

      for (int snowmanxx = 0; snowmanxx < 6; snowmanxx++) {
         double snowmanxxx = snowman.n() + snowman.nextFloat();
         double snowmanxxxx = snowman.o() + snowman.nextFloat();
         double snowmanxxxxx = snowman.p() + snowman.nextFloat();
         if (snowmanxx == 0 && !snowman.p(snowman.a()).c().c()) {
            snowmanxxxx = snowman.o() + snowmanx + 1.0;
         }

         if (snowmanxx == 1 && !snowman.p(snowman.b()).c().c()) {
            snowmanxxxx = snowman.o() - snowmanx;
         }

         if (snowmanxx == 2 && !snowman.p(snowman.d()).c().c()) {
            snowmanxxxxx = snowman.p() + snowmanx + 1.0;
         }

         if (snowmanxx == 3 && !snowman.p(snowman.c()).c().c()) {
            snowmanxxxxx = snowman.p() - snowmanx;
         }

         if (snowmanxx == 4 && !snowman.p(snowman.f()).c().c()) {
            snowmanxxx = snowman.n() + snowmanx + 1.0;
         }

         if (snowmanxx == 5 && !snowman.p(snowman.e()).c().c()) {
            snowmanxxx = snowman.n() - snowmanx;
         }

         if (snowmanxxx < snowman.n() || snowmanxxx > snowman.n() + 1 || snowmanxxxx < 0.0 || snowmanxxxx > snowman.o() + 1 || snowmanxxxxx < snowman.p() || snowmanxxxxx > snowman.p() + 1) {
            snowman.a(cy.E, snowmanxxx, snowmanxxxx, snowmanxxxxx, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   protected zx i(alz var1) {
      return new zx(afi.aC);
   }
}
