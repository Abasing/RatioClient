public class ahr extends afh {
   public static final aml a = aml.a("facing", cq.c.a);

   protected ahr() {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c));
      this.a(yz.c);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman);
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(snowman, snowman);
      return super.b(snowman, snowman);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this) {
         float snowmanx = 0.125F;
         switch ((cq)snowman.b(a)) {
            case c:
               this.a(0.0F, 0.0F, 1.0F - snowmanx, 1.0F, 1.0F, 1.0F);
               break;
            case d:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, snowmanx);
               break;
            case e:
               this.a(1.0F - snowmanx, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
               break;
            case f:
            default:
               this.a(0.0F, 0.0F, 0.0F, snowmanx, 1.0F, 1.0F);
         }
      }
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
   public boolean d(adm var1, cj var2) {
      if (snowman.p(snowman.e()).c().v()) {
         return true;
      } else if (snowman.p(snowman.f()).c().v()) {
         return true;
      } else {
         return snowman.p(snowman.c()).c().v() ? true : snowman.p(snowman.d()).c().v();
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (snowman.k().c() && this.a(snowman, snowman, snowman)) {
         return this.Q().a(a, snowman);
      } else {
         for (cq snowman : cq.c.a) {
            if (this.a(snowman, snowman, snowman)) {
               return this.Q().a(a, snowman);
            }
         }

         return this.Q();
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq snowman = snowman.b(a);
      if (!this.a(snowman, snowman, snowman)) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }

      super.a(snowman, snowman, snowman, snowman);
   }

   protected boolean a(adm var1, cj var2, cq var3) {
      return snowman.p(snowman.a(snowman.d())).c().v();
   }

   @Override
   public adf m() {
      return adf.c;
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
