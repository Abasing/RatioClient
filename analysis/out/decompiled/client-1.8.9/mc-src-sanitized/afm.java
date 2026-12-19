import java.util.Random;

public class afm extends afh {
   protected afm() {
      this(arm.k);
   }

   protected afm(arm var1) {
      this(snowman, snowman.r());
   }

   protected afm(arm var1, arn var2) {
      super(snowman, snowman);
      this.a(true);
      float snowman = 0.2F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, snowman * 3.0F, 0.5F + snowman);
      this.a(yz.c);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(snowman, snowman) && this.c(snowman.p(snowman.b()).c());
   }

   protected boolean c(afh var1) {
      return snowman == afi.c || snowman == afi.d || snowman == afi.ak;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      super.a(snowman, snowman, snowman, snowman);
      this.e(snowman, snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      this.e(snowman, snowman, snowman);
   }

   protected void e(adm var1, cj var2, alz var3) {
      if (!this.f(snowman, snowman, snowman)) {
         this.b(snowman, snowman, snowman, 0);
         snowman.a(snowman, afi.a.Q(), 3);
      }
   }

   public boolean f(adm var1, cj var2, alz var3) {
      return this.c(snowman.p(snowman.b()).c());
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
