import java.util.Random;

public class afp extends afh {
   public static final amn a = amn.a("bites", 0, 6);

   protected afp() {
      super(arm.F);
      this.j(this.M.b().a(a, 0));
      this.a(true);
   }

   @Override
   public void a(adq var1, cj var2) {
      float ☃ = 0.0625F;
      float ☃x = (1 + ☃.p(☃).b(a) * 2) / 16.0F;
      float ☃xx = 0.5F;
      this.a(☃x, 0.0F, ☃, 1.0F - ☃, ☃xx, 1.0F - ☃);
   }

   @Override
   public void j() {
      float ☃ = 0.0625F;
      float ☃x = 0.5F;
      this.a(☃, 0.0F, ☃, 1.0F - ☃, ☃x, 1.0F - ☃);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      float ☃ = 0.0625F;
      float ☃x = (1 + ☃.b(a) * 2) / 16.0F;
      float ☃xx = 0.5F;
      return new aug(☃.n() + ☃x, ☃.o(), ☃.p() + ☃, ☃.n() + 1 - ☃, ☃.o() + ☃xx, ☃.p() + 1 - ☃);
   }

   @Override
   public aug b(adm var1, cj var2) {
      return this.a(☃, ☃, ☃.p(☃));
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
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      this.b(☃, ☃, ☃, ☃);
      return true;
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.b(☃, ☃, ☃.p(☃), ☃);
   }

   private void b(adm var1, cj var2, alz var3, wn var4) {
      if (☃.j(false)) {
         ☃.b(na.H);
         ☃.cl().a(2, 0.1F);
         int ☃ = ☃.b(a);
         if (☃ < 6) {
            ☃.a(☃, ☃.a(a, ☃ + 1), 3);
         } else {
            ☃.g(☃);
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(☃, ☃) ? this.e(☃, ☃) : false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(☃, ☃)) {
         ☃.g(☃);
      }
   }

   private boolean e(adm var1, cj var2) {
      return ☃.p(☃.b()).c().t().a();
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.aZ;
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

   @Override
   public int l(adm var1, cj var2) {
      return (7 - ☃.p(☃).b(a)) * 2;
   }

   @Override
   public boolean O() {
      return true;
   }
}
