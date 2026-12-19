import java.util.Random;

public class aja extends afh {
   private final boolean a;

   public aja(boolean var1) {
      super(arm.e);
      if (☃) {
         this.a(true);
      }

      this.a = ☃;
   }

   @Override
   public int a(adm var1) {
      return 30;
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.e(☃, ☃);
      super.a(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, pk var3) {
      this.e(☃, ☃);
      super.a(☃, ☃, ☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      this.e(☃, ☃);
      return super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   private void e(adm var1, cj var2) {
      this.f(☃, ☃);
      if (this == afi.aC) {
         ☃.a(☃, afi.aD.Q());
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (this == afi.aD) {
         ☃.a(☃, afi.aC.Q());
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.aC;
   }

   @Override
   public int a(int var1, Random var2) {
      return this.a(☃) + ☃.nextInt(☃ + 1);
   }

   @Override
   public int a(Random var1) {
      return 4 + ☃.nextInt(2);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      if (this.a(☃, ☃.s, ☃) != zw.a(this)) {
         int ☃ = 1 + ☃.s.nextInt(5);
         this.b(☃, ☃, ☃);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.a) {
         this.f(☃, ☃);
      }
   }

   private void f(adm var1, cj var2) {
      Random ☃ = ☃.s;
      double ☃x = 0.0625;

      for (int ☃xx = 0; ☃xx < 6; ☃xx++) {
         double ☃xxx = ☃.n() + ☃.nextFloat();
         double ☃xxxx = ☃.o() + ☃.nextFloat();
         double ☃xxxxx = ☃.p() + ☃.nextFloat();
         if (☃xx == 0 && !☃.p(☃.a()).c().c()) {
            ☃xxxx = ☃.o() + ☃x + 1.0;
         }

         if (☃xx == 1 && !☃.p(☃.b()).c().c()) {
            ☃xxxx = ☃.o() - ☃x;
         }

         if (☃xx == 2 && !☃.p(☃.d()).c().c()) {
            ☃xxxxx = ☃.p() + ☃x + 1.0;
         }

         if (☃xx == 3 && !☃.p(☃.c()).c().c()) {
            ☃xxxxx = ☃.p() - ☃x;
         }

         if (☃xx == 4 && !☃.p(☃.f()).c().c()) {
            ☃xxx = ☃.n() + ☃x + 1.0;
         }

         if (☃xx == 5 && !☃.p(☃.e()).c().c()) {
            ☃xxx = ☃.n() - ☃x;
         }

         if (☃xxx < ☃.n() || ☃xxx > ☃.n() + 1 || ☃xxxx < 0.0 || ☃xxxx > ☃.o() + 1 || ☃xxxxx < ☃.p() || ☃xxxxx > ☃.p() + 1) {
            ☃.a(cy.E, ☃xxx, ☃xxxx, ☃xxxxx, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   protected zx i(alz var1) {
      return new zx(afi.aC);
   }
}
