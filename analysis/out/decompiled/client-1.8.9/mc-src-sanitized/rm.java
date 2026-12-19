public class rm extends rd {
   private py a;
   private te b;
   private int c = -1;
   private int d = -1;

   public rm(py var1) {
      this.a = snowman;
      this.a(1);
   }

   @Override
   public boolean a() {
      cj snowman = new cj(this.a);
      if ((!this.a.o.w() || this.a.o.S() && !this.a.o.b(snowman).e()) && !this.a.o.t.o()) {
         if (this.a.bc().nextInt(50) != 0) {
            return false;
         } else if (this.c != -1 && this.a.e(this.c, this.a.t, this.d) < 4.0) {
            return false;
         } else {
            tf snowmanx = this.a.o.ae().a(snowman, 14);
            if (snowmanx == null) {
               return false;
            } else {
               this.b = snowmanx.c(snowman);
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
      cj snowman = this.b.e();
      int snowmanx = snowman.n();
      int snowmanxx = snowman.o();
      int snowmanxxx = snowman.p();
      if (this.a.b(snowman) > 256.0) {
         aui snowmanxxxx = tc.a(this.a, 14, 3, new aui(snowmanx + 0.5, snowmanxx, snowmanxxx + 0.5));
         if (snowmanxxxx != null) {
            this.a.s().a(snowmanxxxx.a, snowmanxxxx.b, snowmanxxxx.c, 1.0);
         }
      } else {
         this.a.s().a(snowmanx + 0.5, snowmanxx, snowmanxxx + 0.5, 1.0);
      }
   }

   @Override
   public void d() {
      this.c = this.b.e().n();
      this.d = this.b.e().p();
      this.b = null;
   }
}
