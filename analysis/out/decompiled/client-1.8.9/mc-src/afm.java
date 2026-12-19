import java.util.Random;

public class afm extends afh {
   protected afm() {
      this(arm.k);
   }

   protected afm(arm var1) {
      this(☃, ☃.r());
   }

   protected afm(arm var1, arn var2) {
      super(☃, ☃);
      this.a(true);
      float ☃ = 0.2F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, ☃ * 3.0F, 0.5F + ☃);
      this.a(yz.c);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(☃, ☃) && this.c(☃.p(☃.b()).c());
   }

   protected boolean c(afh var1) {
      return ☃ == afi.c || ☃ == afi.d || ☃ == afi.ak;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      super.a(☃, ☃, ☃, ☃);
      this.e(☃, ☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.e(☃, ☃, ☃);
   }

   protected void e(adm var1, cj var2, alz var3) {
      if (!this.f(☃, ☃, ☃)) {
         this.b(☃, ☃, ☃, 0);
         ☃.a(☃, afi.a.Q(), 3);
      }
   }

   public boolean f(adm var1, cj var2, alz var3) {
      return this.c(☃.p(☃.b()).c());
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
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
   public adf m() {
      return adf.c;
   }
}
