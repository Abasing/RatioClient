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
      float snowman = 0.0625F;
      float snowmanx = (1 + snowman.p(snowman).b(a) * 2) / 16.0F;
      float snowmanxx = 0.5F;
      this.a(snowmanx, 0.0F, snowman, 1.0F - snowman, snowmanxx, 1.0F - snowman);
   }

   @Override
   public void j() {
      float snowman = 0.0625F;
      float snowmanx = 0.5F;
      this.a(snowman, 0.0F, snowman, 1.0F - snowman, snowmanx, 1.0F - snowman);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      float snowman = 0.0625F;
      float snowmanx = (1 + snowman.b(a) * 2) / 16.0F;
      float snowmanxx = 0.5F;
      return new aug(snowman.n() + snowmanx, snowman.o(), snowman.p() + snowman, snowman.n() + 1 - snowman, snowman.o() + snowmanxx, snowman.p() + 1 - snowman);
   }

   @Override
   public aug b(adm var1, cj var2) {
      return this.a(snowman, snowman, snowman.p(snowman));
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
      this.b(snowman, snowman, snowman, snowman);
      return true;
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      this.b(snowman, snowman, snowman.p(snowman), snowman);
   }

   private void b(adm var1, cj var2, alz var3, wn var4) {
      if (snowman.j(false)) {
         snowman.b(na.H);
         snowman.cl().a(2, 0.1F);
         int snowman = snowman.b(a);
         if (snowman < 6) {
            snowman.a(snowman, snowman.a(a, snowman + 1), 3);
         } else {
            snowman.g(snowman);
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(snowman, snowman) ? this.e(snowman, snowman) : false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(snowman, snowman)) {
         snowman.g(snowman);
      }
   }

   private boolean e(adm var1, cj var2) {
      return snowman.p(snowman.b()).c().t().a();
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
      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public int l(adm var1, cj var2) {
      return (7 - snowman.p(snowman).b(a)) * 2;
   }

   @Override
   public boolean O() {
      return true;
   }
}
