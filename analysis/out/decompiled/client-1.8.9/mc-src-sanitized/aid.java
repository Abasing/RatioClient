import java.util.Random;

public class aid extends afm {
   public static final amn a = amn.a("age", 0, 3);

   protected aid() {
      super(arm.k, arn.D);
      this.j(this.M.b().a(a, 0));
      this.a(true);
      float snowman = 0.5F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.25F, 0.5F + snowman);
      this.a(null);
   }

   @Override
   protected boolean c(afh var1) {
      return snowman == afi.aW;
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      return this.c(snowman.p(snowman.b()).c());
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      int snowman = snowman.b(a);
      if (snowman < 3 && snowman.nextInt(10) == 0) {
         snowman = snowman.a(a, snowman + 1);
         snowman.a(snowman, snowman, 2);
      }

      super.b(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!snowman.D) {
         int snowman = 1;
         if (snowman.b(a) >= 3) {
            snowman = 2 + snowman.s.nextInt(3);
            if (snowman > 0) {
               snowman += snowman.s.nextInt(snowman + 1);
            }
         }

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            a(snowman, snowman, new zx(zy.by));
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
