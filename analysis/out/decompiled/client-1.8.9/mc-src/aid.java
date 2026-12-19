import java.util.Random;

public class aid extends afm {
   public static final amn a = amn.a("age", 0, 3);

   protected aid() {
      super(arm.k, arn.D);
      this.j(this.M.b().a(a, 0));
      this.a(true);
      float ☃ = 0.5F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 0.25F, 0.5F + ☃);
      this.a(null);
   }

   @Override
   protected boolean c(afh var1) {
      return ☃ == afi.aW;
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      return this.c(☃.p(☃.b()).c());
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      int ☃ = ☃.b(a);
      if (☃ < 3 && ☃.nextInt(10) == 0) {
         ☃ = ☃.a(a, ☃ + 1);
         ☃.a(☃, ☃, 2);
      }

      super.b(☃, ☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!☃.D) {
         int ☃ = 1;
         if (☃.b(a) >= 3) {
            ☃ = 2 + ☃.s.nextInt(3);
            if (☃ > 0) {
               ☃ += ☃.s.nextInt(☃ + 1);
            }
         }

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            a(☃, ☃, new zx(zy.by));
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.by;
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
