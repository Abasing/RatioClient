import com.google.common.base.Predicate;

public class aiv extends age {
   private amd a;
   private amd b;
   private amd N;
   private amd P;
   private static final Predicate<alz> Q = new Predicate<alz>() {
      public boolean a(alz var1) {
         return snowman != null && (snowman.c() == afi.aU || snowman.c() == afi.aZ);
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
      super.c(snowman, snowman, snowman);
      this.f(snowman, snowman);
   }

   public boolean e(adm var1, cj var2) {
      return this.l().a(snowman, snowman) != null || this.T().a(snowman, snowman) != null;
   }

   private void f(adm var1, cj var2) {
      amd.b snowman;
      if ((snowman = this.n().a(snowman, snowman)) != null) {
         for (int snowmanx = 0; snowmanx < this.n().b(); snowmanx++) {
            amc snowmanxx = snowman.a(0, snowmanx, 0);
            snowman.a(snowmanxx.d(), afi.a.Q(), 2);
         }

         tw snowmanx = new tw(snowman);
         cj snowmanxx = snowman.a(0, 2, 0).d();
         snowmanx.b(snowmanxx.n() + 0.5, snowmanxx.o() + 0.05, snowmanxx.p() + 0.5, 0.0F, 0.0F);
         snowman.d(snowmanx);

         for (int snowmanxxx = 0; snowmanxxx < 120; snowmanxxx++) {
            snowman.a(cy.G, snowmanxx.n() + snowman.s.nextDouble(), snowmanxx.o() + snowman.s.nextDouble() * 2.5, snowmanxx.p() + snowman.s.nextDouble(), 0.0, 0.0, 0.0);
         }

         for (int snowmanxxx = 0; snowmanxxx < this.n().b(); snowmanxxx++) {
            amc snowmanxxxx = snowman.a(0, snowmanxxx, 0);
            snowman.b(snowmanxxxx.d(), afi.a);
         }
      } else if ((snowman = this.U().a(snowman, snowman)) != null) {
         for (int snowmanx = 0; snowmanx < this.U().c(); snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < this.U().b(); snowmanxx++) {
               snowman.a(snowman.a(snowmanx, snowmanxx, 0).d(), afi.a.Q(), 2);
            }
         }

         cj snowmanx = snowman.a(1, 2, 0).d();
         ty snowmanxx = new ty(snowman);
         snowmanxx.l(true);
         snowmanxx.b(snowmanx.n() + 0.5, snowmanx.o() + 0.05, snowmanx.p() + 0.5, 0.0F, 0.0F);
         snowman.d(snowmanxx);

         for (int snowmanxxx = 0; snowmanxxx < 120; snowmanxxx++) {
            snowman.a(cy.F, snowmanx.n() + snowman.s.nextDouble(), snowmanx.o() + snowman.s.nextDouble() * 3.9, snowmanx.p() + snowman.s.nextDouble(), 0.0, 0.0, 0.0);
         }

         for (int snowmanxxx = 0; snowmanxxx < this.U().c(); snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx < this.U().b(); snowmanxxxx++) {
               amc snowmanxxxxx = snowman.a(snowmanxxx, snowmanxxxx, 0);
               snowman.b(snowmanxxxxx.d(), afi.a);
            }
         }
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return snowman.p(snowman).c().J.j() && adm.a(snowman, snowman.b());
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, snowman.aP().d());
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(O).b();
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
