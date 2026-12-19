public class rr extends rd {
   adm a;
   ps b;
   pr c;
   int d;

   public rr(ps var1) {
      this.b = ☃;
      this.a = ☃.o;
      this.a(3);
   }

   @Override
   public boolean a() {
      pr ☃ = this.b.u();
      if (☃ == null) {
         return false;
      } else {
         this.c = ☃;
         return true;
      }
   }

   @Override
   public boolean b() {
      if (!this.c.ai()) {
         return false;
      } else {
         return this.b.h(this.c) > 225.0 ? false : !this.b.s().m() || this.a();
      }
   }

   @Override
   public void d() {
      this.c = null;
      this.b.s().n();
   }

   @Override
   public void e() {
      this.b.p().a(this.c, 30.0F, 30.0F);
      double ☃ = this.b.J * 2.0F * (this.b.J * 2.0F);
      double ☃x = this.b.e(this.c.s, this.c.aR().b, this.c.u);
      double ☃xx = 0.8;
      if (☃x > ☃ && ☃x < 16.0) {
         ☃xx = 1.33;
      } else if (☃x < 225.0) {
         ☃xx = 0.6;
      }

      this.b.s().a(this.c, ☃xx);
      this.d = Math.max(this.d - 1, 0);
      if (!(☃x > ☃)) {
         if (this.d <= 0) {
            this.d = 20;
            this.b.r(this.c);
         }
      }
   }
}
