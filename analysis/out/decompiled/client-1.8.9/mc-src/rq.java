public class rq extends rd {
   private py a;
   private pr b;
   private double c;
   private double d;
   private double e;
   private double f;
   private float g;

   public rq(py var1, double var2, float var4) {
      this.a = ☃;
      this.f = ☃;
      this.g = ☃;
      this.a(1);
   }

   @Override
   public boolean a() {
      this.b = this.a.u();
      if (this.b == null) {
         return false;
      } else if (this.b.h(this.a) > this.g * this.g) {
         return false;
      } else {
         aui ☃ = tc.a(this.a, 16, 7, new aui(this.b.s, this.b.t, this.b.u));
         if (☃ == null) {
            return false;
         } else {
            this.c = ☃.a;
            this.d = ☃.b;
            this.e = ☃.c;
            return true;
         }
      }
   }

   @Override
   public boolean b() {
      return !this.a.s().m() && this.b.ai() && this.b.h(this.a) < this.g * this.g;
   }

   @Override
   public void d() {
      this.b = null;
   }

   @Override
   public void c() {
      this.a.s().a(this.c, this.d, this.e, this.f);
   }
}
