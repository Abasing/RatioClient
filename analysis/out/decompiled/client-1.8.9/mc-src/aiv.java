import com.google.common.base.Predicate;

public class aiv extends age {
   private amd a;
   private amd b;
   private amd N;
   private amd P;
   private static final Predicate<alz> Q = new Predicate<alz>() {
      public boolean a(alz var1) {
         return ☃ != null && (☃.c() == afi.aU || ☃.c() == afi.aZ);
      }
   };

   protected aiv() {
      super(arm.C, arn.q);
      this.j(this.M.b().a(O, cq.c));
      this.a(true);
      this.a(yz.b);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(☃, ☃, ☃);
      this.f(☃, ☃);
   }

   public boolean e(adm var1, cj var2) {
      return this.l().a(☃, ☃) != null || this.T().a(☃, ☃) != null;
   }

   private void f(adm var1, cj var2) {
      amd.b ☃;
      if ((☃ = this.n().a(☃, ☃)) != null) {
         for (int ☃x = 0; ☃x < this.n().b(); ☃x++) {
            amc ☃xx = ☃.a(0, ☃x, 0);
            ☃.a(☃xx.d(), afi.a.Q(), 2);
         }

         tw ☃x = new tw(☃);
         cj ☃xx = ☃.a(0, 2, 0).d();
         ☃x.b(☃xx.n() + 0.5, ☃xx.o() + 0.05, ☃xx.p() + 0.5, 0.0F, 0.0F);
         ☃.d(☃x);

         for (int ☃xxx = 0; ☃xxx < 120; ☃xxx++) {
            ☃.a(cy.G, ☃xx.n() + ☃.s.nextDouble(), ☃xx.o() + ☃.s.nextDouble() * 2.5, ☃xx.p() + ☃.s.nextDouble(), 0.0, 0.0, 0.0);
         }

         for (int ☃xxx = 0; ☃xxx < this.n().b(); ☃xxx++) {
            amc ☃xxxx = ☃.a(0, ☃xxx, 0);
            ☃.b(☃xxxx.d(), afi.a);
         }
      } else if ((☃ = this.U().a(☃, ☃)) != null) {
         for (int ☃x = 0; ☃x < this.U().c(); ☃x++) {
            for (int ☃xx = 0; ☃xx < this.U().b(); ☃xx++) {
               ☃.a(☃.a(☃x, ☃xx, 0).d(), afi.a.Q(), 2);
            }
         }

         cj ☃x = ☃.a(1, 2, 0).d();
         ty ☃xx = new ty(☃);
         ☃xx.l(true);
         ☃xx.b(☃x.n() + 0.5, ☃x.o() + 0.05, ☃x.p() + 0.5, 0.0F, 0.0F);
         ☃.d(☃xx);

         for (int ☃xxx = 0; ☃xxx < 120; ☃xxx++) {
            ☃.a(cy.F, ☃x.n() + ☃.s.nextDouble(), ☃x.o() + ☃.s.nextDouble() * 3.9, ☃x.p() + ☃.s.nextDouble(), 0.0, 0.0, 0.0);
         }

         for (int ☃xxx = 0; ☃xxx < this.U().c(); ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx < this.U().b(); ☃xxxx++) {
               amc ☃xxxxx = ☃.a(☃xxx, ☃xxxx, 0);
               ☃.b(☃xxxxx.d(), afi.a);
            }
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return ☃.p(☃).c().J.j() && adm.a(☃, ☃.b());
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, ☃.aP().d());
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(☃));
   }

   @Override
   public int c(alz var1) {
      return ☃.b(O).b();
   }

   @Override
   protected ama e() {
      return new ama(this, O);
   }

   protected amd l() {
      if (this.a == null) {
         this.a = ame.a().a(" ", "#", "#").a('#', amc.a(amh.a(afi.aJ))).b();
      }

      return this.a;
   }

   protected amd n() {
      if (this.b == null) {
         this.b = ame.a().a("^", "#", "#").a('^', amc.a(Q)).a('#', amc.a(amh.a(afi.aJ))).b();
      }

      return this.b;
   }

   protected amd T() {
      if (this.N == null) {
         this.N = ame.a().a("~ ~", "###", "~#~").a('#', amc.a(amh.a(afi.S))).a('~', amc.a(amh.a(afi.a))).b();
      }

      return this.N;
   }

   protected amd U() {
      if (this.P == null) {
         this.P = ame.a().a("~^~", "###", "~#~").a('^', amc.a(Q)).a('#', amc.a(amh.a(afi.S))).a('~', amc.a(amh.a(afi.a))).b();
      }

      return this.P;
   }
}
