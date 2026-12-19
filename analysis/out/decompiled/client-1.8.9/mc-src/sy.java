public class sy extends sw {
   public sy(ps var1, adm var2) {
      super(☃, ☃);
   }

   @Override
   protected asy a() {
      return new asy(new asz());
   }

   @Override
   protected boolean b() {
      return this.o();
   }

   @Override
   protected aui c() {
      return new aui(this.b.s, this.b.t + this.b.K * 0.5, this.b.u);
   }

   @Override
   protected void l() {
      aui ☃ = this.c();
      float ☃x = this.b.J * this.b.J;
      int ☃xx = 6;
      if (☃.g(this.d.a(this.b, this.d.e())) < ☃x) {
         this.d.a();
      }

      for (int ☃xxx = Math.min(this.d.e() + ☃xx, this.d.d() - 1); ☃xxx > this.d.e(); ☃xxx--) {
         aui ☃xxxx = this.d.a(this.b, ☃xxx);
         if (!(☃xxxx.g(☃) > 36.0) && this.a(☃, ☃xxxx, 0, 0, 0)) {
            this.d.c(☃xxx);
            break;
         }
      }

      this.a(☃);
   }

   @Override
   protected void d() {
      super.d();
   }

   @Override
   protected boolean a(aui var1, aui var2, int var3, int var4, int var5) {
      auh ☃ = this.c.a(☃, new aui(☃.a, ☃.b + this.b.K * 0.5, ☃.c), false, true, false);
      return ☃ == null || ☃.a == auh.a.a;
   }
}
