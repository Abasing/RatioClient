public class akm extends ajl {
   public static final aml a = aml.a("facing", cq.c.a);

   public akm() {
      this.j(this.M.b().a(a, cq.c));
   }

   @Override
   public void a(adq var1, cj var2) {
      cq ☃ = ☃.p(☃).b(a);
      float ☃x = 0.28125F;
      float ☃xx = 0.78125F;
      float ☃xxx = 0.0F;
      float ☃xxxx = 1.0F;
      float ☃xxxxx = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      switch (☃) {
         case c:
            this.a(☃xxx, ☃x, 1.0F - ☃xxxxx, ☃xxxx, ☃xx, 1.0F);
            break;
         case d:
            this.a(☃xxx, ☃x, 0.0F, ☃xxxx, ☃xx, ☃xxxxx);
            break;
         case e:
            this.a(1.0F - ☃xxxxx, ☃x, ☃xxx, 1.0F, ☃xx, ☃xxxx);
            break;
         case f:
            this.a(0.0F, ☃x, ☃xxx, ☃xxxxx, ☃xx, ☃xxxx);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq ☃ = ☃.b(a);
      if (!☃.p(☃.a(☃.d())).c().t().a()) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }

      super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public alz a(int var1) {
      cq ☃ = cq.a(☃);
      if (☃.k() == cq.a.b) {
         ☃ = cq.c;
      }

      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
