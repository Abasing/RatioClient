import java.util.Random;

public class aib extends afh {
   public static final amk a = amk.a("snowy");

   protected aib() {
      super(arm.b, arn.z);
      this.j(this.M.b().a(a, false));
      this.a(true);
      this.a(yz.b);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      afh snowman = snowman.p(snowman.a()).c();
      return snowman.a(a, snowman == afi.aJ || snowman == afi.aH);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (snowman.l(snowman.a()) < 4 && snowman.p(snowman.a()).c().p() > 2) {
            snowman.a(snowman, afi.d.Q().a(agf.a, agf.a.a));
         } else {
            if (snowman.l(snowman.a()) >= 9) {
               for (int snowman = 0; snowman < 4; snowman++) {
                  cj snowmanx = snowman.a(snowman.nextInt(3) - 1, snowman.nextInt(5) - 3, snowman.nextInt(3) - 1);
                  alz snowmanxx = snowman.p(snowmanx);
                  afh snowmanxxx = snowman.p(snowmanx.a()).c();
                  if (snowmanxx.c() == afi.d && snowmanxx.b(agf.a) == agf.a.a && snowman.l(snowmanx.a()) >= 4 && snowmanxxx.p() <= 2) {
                     snowman.a(snowmanx, this.Q());
                  }
               }
            }
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      super.c(snowman, snowman, snowman, snowman);
      if (snowman.nextInt(10) == 0) {
         snowman.a(cy.w, snowman.n() + snowman.nextFloat(), snowman.o() + 1.1F, snowman.p() + snowman.nextFloat(), 0.0, 0.0, 0.0);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return afi.d.a(afi.d.Q().a(agf.a, agf.a.a), snowman, snowman);
   }

   @Override
   public int c(alz var1) {
      return 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
