public class xv extends yg {
   private wn a;
   private int b;

   public xv(wn var1, og var2, int var3, int var4, int var5) {
      super(☃, ☃, ☃, ☃);
      this.a = ☃;
   }

   @Override
   public boolean a(zx var1) {
      return false;
   }

   @Override
   public zx a(int var1) {
      if (this.e()) {
         this.b = this.b + Math.min(☃, this.d().b);
      }

      return super.a(☃);
   }

   @Override
   public void a(wn var1, zx var2) {
      this.c(☃);
      super.a(☃, ☃);
   }

   @Override
   protected void a(zx var1, int var2) {
      this.b += ☃;
      this.c(☃);
   }

   @Override
   protected void c(zx var1) {
      ☃.a(this.a.o, this.a, this.b);
      if (!this.a.o.D) {
         int ☃ = this.b;
         float ☃x = abo.a().b(☃);
         if (☃x == 0.0F) {
            ☃ = 0;
         } else if (☃x < 1.0F) {
            int ☃xx = ns.d(☃ * ☃x);
            if (☃xx < ns.f(☃ * ☃x) && Math.random() < ☃ * ☃x - ☃xx) {
               ☃xx++;
            }

            ☃ = ☃xx;
         }

         while (☃ > 0) {
            int ☃xx = pp.a(☃);
            ☃ -= ☃xx;
            this.a.o.d(new pp(this.a.o, this.a.s, this.a.t + 0.5, this.a.u + 0.5, ☃xx));
         }
      }

      this.b = 0;
      if (☃.b() == zy.j) {
         this.a.b(mr.k);
      }

      if (☃.b() == zy.aV) {
         this.a.b(mr.p);
      }
   }
}
