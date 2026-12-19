public class ahr extends afh {
   public static final aml a = aml.a("facing", cq.c.a);

   protected ahr() {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c));
      this.a(yz.c);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃);
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(☃, ☃);
      return super.b(☃, ☃);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      if (☃.c() == this) {
         float ☃x = 0.125F;
         switch ((cq)☃.b(a)) {
            case c:
               this.a(0.0F, 0.0F, 1.0F - ☃x, 1.0F, 1.0F, 1.0F);
               break;
            case d:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, ☃x);
               break;
            case e:
               this.a(1.0F - ☃x, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
               break;
            case f:
            default:
               this.a(0.0F, 0.0F, 0.0F, ☃x, 1.0F, 1.0F);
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
      if (☃.p(☃.e()).c().v()) {
         return true;
      } else if (☃.p(☃.f()).c().v()) {
         return true;
      } else {
         return ☃.p(☃.c()).c().v() ? true : ☃.p(☃.d()).c().v();
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (☃.k().c() && this.a(☃, ☃, ☃)) {
         return this.Q().a(a, ☃);
      } else {
         for (cq ☃ : cq.c.a) {
            if (this.a(☃, ☃, ☃)) {
               return this.Q().a(a, ☃);
            }
         }

         return this.Q();
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq ☃ = ☃.b(a);
      if (!this.a(☃, ☃, ☃)) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }

      super.a(☃, ☃, ☃, ☃);
   }

   protected boolean a(adm var1, cj var2, cq var3) {
      return ☃.p(☃.a(☃.d())).c().v();
   }

   @Override
   public adf m() {
      return adf.c;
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
