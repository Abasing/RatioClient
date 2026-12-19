import java.util.Random;

public class aje extends afh {
   public static final amn a = amn.a("age", 0, 15);

   protected aje() {
      super(arm.k);
      this.j(this.M.b().a(a, 0));
      float snowman = 0.375F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 1.0F, 0.5F + snowman);
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.p(snowman.b()).c() == afi.aM || this.e(snowman, snowman, snowman)) {
         if (snowman.d(snowman.a())) {
            int snowman = 1;

            while (snowman.p(snowman.c(snowman)).c() == this) {
               snowman++;
            }

            if (snowman < 3) {
               int snowmanx = snowman.b(a);
               if (snowmanx == 15) {
                  snowman.a(snowman.a(), this.Q());
                  snowman.a(snowman, snowman.a(a, 0), 4);
               } else {
                  snowman.a(snowman, snowman.a(a, snowmanx + 1), 4);
               }
            }
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      afh snowman = snowman.p(snowman.b()).c();
      if (snowman == this) {
         return true;
      } else if (snowman != afi.c && snowman != afi.d && snowman != afi.m) {
         return false;
      } else {
         for (cq snowmanx : cq.c.a) {
            if (snowman.p(snowman.a(snowmanx).b()).c().t() == arm.h) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
   }

   protected final boolean e(adm var1, cj var2, alz var3) {
      if (this.e(snowman, snowman)) {
         return true;
      } else {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
         return false;
      }
   }

   public boolean e(adm var1, cj var2) {
      return this.d(snowman, snowman);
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
      return snowman.b(snowman).b(snowman);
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
