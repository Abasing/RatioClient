import java.util.Random;

public class afo extends afh {
   public static final amn a = amn.a("age", 0, 15);

   protected afo() {
      super(arm.A);
      this.j(this.M.b().a(a, 0));
      this.a(true);
      this.a(yz.c);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      cj ☃ = ☃.a();
      if (☃.d(☃)) {
         int ☃x = 1;

         while (☃.p(☃.c(☃x)).c() == this) {
            ☃x++;
         }

         if (☃x < 3) {
            int ☃xx = ☃.b(a);
            if (☃xx == 15) {
               ☃.a(☃, this.Q());
               alz ☃xxx = ☃.a(a, 0);
               ☃.a(☃, ☃xxx, 4);
               this.a(☃, ☃, ☃xxx, this);
            } else {
               ☃.a(☃, ☃.a(a, ☃xx + 1), 4);
            }
         }
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      float ☃ = 0.0625F;
      return new aug(☃.n() + ☃, ☃.o(), ☃.p() + ☃, ☃.n() + 1 - ☃, ☃.o() + 1 - ☃, ☃.p() + 1 - ☃);
   }

   @Override
   public aug b(adm var1, cj var2) {
      float ☃ = 0.0625F;
      return new aug(☃.n() + ☃, ☃.o(), ☃.p() + ☃, ☃.n() + 1 - ☃, ☃.o() + 1, ☃.p() + 1 - ☃);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(☃, ☃) ? this.e(☃, ☃) : false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(☃, ☃)) {
         ☃.b(☃, true);
      }
   }

   public boolean e(adm var1, cj var2) {
      for (cq ☃ : cq.c.a) {
         if (☃.p(☃.a(☃)).c().t().a()) {
            return false;
         }
      }

      afh ☃x = ☃.p(☃.b()).c();
      return ☃x == afi.aK || ☃x == afi.m;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      ☃.a(ow.h, 1.0F);
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
