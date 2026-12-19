public class akm extends ajl {
   public static final aml a = aml.a("facing", cq.c.a);

   public akm() {
      this.j(this.M.b().a(a, cq.c));
   }

   @Override
   public void a(adq var1, cj var2) {
      cq snowman = snowman.p(snowman).b(a);
      float snowmanx = 0.28125F;
      float snowmanxx = 0.78125F;
      float snowmanxxx = 0.0F;
      float snowmanxxxx = 1.0F;
      float snowmanxxxxx = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      switch (snowman) {
         case c:
            this.a(snowmanxxx, snowmanx, 1.0F - snowmanxxxxx, snowmanxxxx, snowmanxx, 1.0F);
            break;
         case d:
            this.a(snowmanxxx, snowmanx, 0.0F, snowmanxxxx, snowmanxx, snowmanxxxxx);
            break;
         case e:
            this.a(1.0F - snowmanxxxxx, snowmanx, snowmanxxx, 1.0F, snowmanxx, snowmanxxxx);
            break;
         case f:
            this.a(0.0F, snowmanx, snowmanxxx, snowmanxxxxx, snowmanxx, snowmanxxxx);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq snowman = snowman.b(a);
      if (!snowman.p(snowman.a(snowman.d())).c().t().a()) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }

      super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public alz a(int var1) {
      cq snowman = cq.a(snowman);
      if (snowman.k() == cq.a.b) {
         snowman = cq.c;
      }

      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
