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
      cj snowman = snowman.a();
      if (snowman.d(snowman)) {
         int snowmanx = 1;

         while (snowman.p(snowman.c(snowmanx)).c() == this) {
            snowmanx++;
         }

         if (snowmanx < 3) {
            int snowmanxx = snowman.b(a);
            if (snowmanxx == 15) {
               snowman.a(snowman, this.Q());
               alz snowmanxxx = snowman.a(a, 0);
               snowman.a(snowman, snowmanxxx, 4);
               this.a(snowman, snowman, snowmanxxx, this);
            } else {
               snowman.a(snowman, snowman.a(a, snowmanxx + 1), 4);
            }
         }
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      float snowman = 0.0625F;
      return new aug(snowman.n() + snowman, snowman.o(), snowman.p() + snowman, snowman.n() + 1 - snowman, snowman.o() + 1 - snowman, snowman.p() + 1 - snowman);
   }

   @Override
   public aug b(adm var1, cj var2) {
      float snowman = 0.0625F;
      return new aug(snowman.n() + snowman, snowman.o(), snowman.p() + snowman, snowman.n() + 1 - snowman, snowman.o() + 1, snowman.p() + 1 - snowman);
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
      return super.d(snowman, snowman) ? this.e(snowman, snowman) : false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(snowman, snowman)) {
         snowman.b(snowman, true);
      }
   }

   public boolean e(adm var1, cj var2) {
      for (cq snowman : cq.c.a) {
         if (snowman.p(snowman.a(snowman)).c().t().a()) {
            return false;
         }
      }

      afh snowmanx = snowman.p(snowman.b()).c();
      return snowmanx == afi.aK || snowmanx == afi.m;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      snowman.a(ow.h, 1.0F);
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
}
