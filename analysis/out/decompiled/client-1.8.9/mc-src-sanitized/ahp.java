import java.util.Random;

public class ahp extends ahj {
   public ahp() {
      super(arm.w, false);
      this.L = 0.98F;
      this.a(true);
      this.a(yz.b);
   }

   @Override
   public adf m() {
      return adf.d;
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      snowman.b(na.ab[afh.a(this)]);
      snowman.a(0.025F);
      if (this.I() && ack.e(snowman)) {
         zx snowman = this.i(snowman);
         if (snowman != null) {
            a(snowman, snowman, snowman);
         }
      } else {
         if (snowman.t.n()) {
            snowman.g(snowman);
            return;
         }

         int snowman = ack.f(snowman);
         this.b(snowman, snowman, snowman, snowman);
         arm snowmanx = snowman.p(snowman.b()).c().t();
         if (snowmanx.c() || snowmanx.d()) {
            snowman.a(snowman, afi.i.Q());
         }
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.b(ads.b, snowman) > 11 - this.p()) {
         if (snowman.t.n()) {
            snowman.g(snowman);
         } else {
            this.b(snowman, snowman, snowman.p(snowman), 0);
            snowman.a(snowman, afi.j.Q());
         }
      }
   }

   @Override
   public int k() {
      return 0;
   }
}
