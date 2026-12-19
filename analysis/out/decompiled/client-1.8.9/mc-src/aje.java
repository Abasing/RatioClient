import java.util.Random;

public class aje extends afh {
   public static final amn a = amn.a("age", 0, 15);

   protected aje() {
      super(arm.k);
      this.j(this.M.b().a(a, 0));
      float ☃ = 0.375F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 1.0F, 0.5F + ☃);
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (☃.p(☃.b()).c() == afi.aM || this.e(☃, ☃, ☃)) {
         if (☃.d(☃.a())) {
            int ☃ = 1;

            while (☃.p(☃.c(☃)).c() == this) {
               ☃++;
            }

            if (☃ < 3) {
               int ☃x = ☃.b(a);
               if (☃x == 15) {
                  ☃.a(☃.a(), this.Q());
                  ☃.a(☃, ☃.a(a, 0), 4);
               } else {
                  ☃.a(☃, ☃.a(a, ☃x + 1), 4);
               }
            }
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      afh ☃ = ☃.p(☃.b()).c();
      if (☃ == this) {
         return true;
      } else if (☃ != afi.c && ☃ != afi.d && ☃ != afi.m) {
         return false;
      } else {
         for (cq ☃x : cq.c.a) {
            if (☃.p(☃.a(☃x).b()).c().t() == arm.h) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(☃, ☃, ☃);
   }

   protected final boolean e(adm var1, cj var2, alz var3) {
      if (this.e(☃, ☃)) {
         return true;
      } else {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
         return false;
      }
   }

   public boolean e(adm var1, cj var2) {
      return this.d(☃, ☃);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.aJ;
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
   public zw c(adm var1, cj var2) {
      return zy.aJ;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return ☃.b(☃).b(☃);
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
