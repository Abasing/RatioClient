public class sb extends rd {
   private py a;
   private te b;

   public sb(py var1) {
      this.a = ☃;
      if (!(☃.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob type for RestrictOpenDoorGoal");
      }
   }

   @Override
   public boolean a() {
      if (this.a.o.w()) {
         return false;
      } else {
         cj ☃ = new cj(this.a);
         tf ☃x = this.a.o.ae().a(☃, 16);
         if (☃x == null) {
            return false;
         } else {
            this.b = ☃x.b(☃);
            return this.b == null ? false : this.b.b(☃) < 2.25;
         }
      }
   }

   @Override
   public boolean b() {
      return this.a.o.w() ? false : !this.b.i() && this.b.c(new cj(this.a));
   }

   @Override
   public void c() {
      ((sv)this.a.s()).b(false);
      ((sv)this.a.s()).c(false);
   }

   @Override
   public void d() {
      ((sv)this.a.s()).b(true);
      ((sv)this.a.s()).c(true);
      this.b = null;
   }

   @Override
   public void e() {
      this.b.b();
   }
}
