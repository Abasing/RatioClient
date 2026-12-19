public class rs extends ro {
   private final ts c;

   public rs(ts var1, double var2) {
      super(☃, ☃, 8);
      this.c = ☃;
   }

   @Override
   public boolean a() {
      return this.c.cl() && !this.c.cn() && super.a();
   }

   @Override
   public boolean b() {
      return super.b();
   }

   @Override
   public void c() {
      super.c();
      this.c.cp().a(false);
   }

   @Override
   public void d() {
      super.d();
      this.c.n(false);
   }

   @Override
   public void e() {
      super.e();
      this.c.cp().a(false);
      if (!this.f()) {
         this.c.n(false);
      } else if (!this.c.cn()) {
         this.c.n(true);
      }
   }

   @Override
   protected boolean a(adm var1, cj var2) {
      if (!☃.d(☃.a())) {
         return false;
      } else {
         alz ☃ = ☃.p(☃);
         afh ☃x = ☃.c();
         if (☃x == afi.ae) {
            akw ☃xx = ☃.s(☃);
            if (☃xx instanceof aky && ((aky)☃xx).l < 1) {
               return true;
            }
         } else {
            if (☃x == afi.am) {
               return true;
            }

            if (☃x == afi.C && ☃.b(afg.a) != afg.a.a) {
               return true;
            }
         }

         return false;
      }
   }
}
