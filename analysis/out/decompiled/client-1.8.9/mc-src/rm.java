public class rm extends rd {
   private py a;
   private te b;
   private int c = -1;
   private int d = -1;

   public rm(py var1) {
      this.a = ☃;
      this.a(1);
   }

   @Override
   public boolean a() {
      cj ☃ = new cj(this.a);
      if ((!this.a.o.w() || this.a.o.S() && !this.a.o.b(☃).e()) && !this.a.o.t.o()) {
         if (this.a.bc().nextInt(50) != 0) {
            return false;
         } else if (this.c != -1 && this.a.e(this.c, this.a.t, this.d) < 4.0) {
            return false;
         } else {
            tf ☃x = this.a.o.ae().a(☃, 14);
            if (☃x == null) {
               return false;
            } else {
               this.b = ☃x.c(☃);
               return this.b != null;
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean b() {
      return !this.a.s().m();
   }

   @Override
   public void c() {
      this.c = -1;
      cj ☃ = this.b.e();
      int ☃x = ☃.n();
      int ☃xx = ☃.o();
      int ☃xxx = ☃.p();
      if (this.a.b(☃) > 256.0) {
         aui ☃xxxx = tc.a(this.a, 14, 3, new aui(☃x + 0.5, ☃xx, ☃xxx + 0.5));
         if (☃xxxx != null) {
            this.a.s().a(☃xxxx.a, ☃xxxx.b, ☃xxxx.c, 1.0);
         }
      } else {
         this.a.s().a(☃x + 0.5, ☃xx, ☃xxx + 0.5, 1.0);
      }
   }

   @Override
   public void d() {
      this.c = this.b.e().n();
      this.d = this.b.e().p();
      this.b = null;
   }
}
