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
      afh ☃ = ☃.p(☃.a()).c();
      return ☃.a(a, ☃ == afi.aJ || ☃ == afi.aH);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         if (☃.l(☃.a()) < 4 && ☃.p(☃.a()).c().p() > 2) {
            ☃.a(☃, afi.d.Q().a(agf.a, agf.a.a));
         } else {
            if (☃.l(☃.a()) >= 9) {
               for (int ☃ = 0; ☃ < 4; ☃++) {
                  cj ☃x = ☃.a(☃.nextInt(3) - 1, ☃.nextInt(5) - 3, ☃.nextInt(3) - 1);
                  alz ☃xx = ☃.p(☃x);
                  afh ☃xxx = ☃.p(☃x.a()).c();
                  if (☃xx.c() == afi.d && ☃xx.b(agf.a) == agf.a.a && ☃.l(☃x.a()) >= 4 && ☃xxx.p() <= 2) {
                     ☃.a(☃x, this.Q());
                  }
               }
            }
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      super.c(☃, ☃, ☃, ☃);
      if (☃.nextInt(10) == 0) {
         ☃.a(cy.w, ☃.n() + ☃.nextFloat(), ☃.o() + 1.1F, ☃.p() + ☃.nextFloat(), 0.0, 0.0, 0.0);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return afi.d.a(afi.d.Q().a(agf.a, agf.a.a), ☃, ☃);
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
