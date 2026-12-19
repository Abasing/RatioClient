public class qq {
   protected ps a;
   protected double b;
   protected double c;
   protected double d;
   protected double e;
   protected boolean f;

   public qq(ps var1) {
      this.a = ☃;
      this.b = ☃.s;
      this.c = ☃.t;
      this.d = ☃.u;
   }

   public boolean a() {
      return this.f;
   }

   public double b() {
      return this.e;
   }

   public void a(double var1, double var3, double var5, double var7) {
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.f = true;
   }

   public void c() {
      this.a.n(0.0F);
      if (this.f) {
         this.f = false;
         int ☃ = ns.c(this.a.aR().b + 0.5);
         double ☃x = this.b - this.a.s;
         double ☃xx = this.d - this.a.u;
         double ☃xxx = this.c - ☃;
         double ☃xxxx = ☃x * ☃x + ☃xxx * ☃xxx + ☃xx * ☃xx;
         if (!(☃xxxx < 2.5000003E-7F)) {
            float ☃xxxxx = (float)(ns.b(☃xx, ☃x) * 180.0 / (float) Math.PI) - 90.0F;
            this.a.y = this.a(this.a.y, ☃xxxxx, 30.0F);
            this.a.k((float)(this.e * this.a.a(vy.d).e()));
            if (☃xxx > 0.0 && ☃x * ☃x + ☃xx * ☃xx < 1.0) {
               this.a.r().a();
            }
         }
      }
   }

   protected float a(float var1, float var2, float var3) {
      float ☃ = ns.g(☃ - ☃);
      if (☃ > ☃) {
         ☃ = ☃;
      }

      if (☃ < -☃) {
         ☃ = -☃;
      }

      float ☃x = ☃ + ☃;
      if (☃x < 0.0F) {
         ☃x += 360.0F;
      } else if (☃x > 360.0F) {
         ☃x -= 360.0F;
      }

      return ☃x;
   }

   public double d() {
      return this.b;
   }

   public double e() {
      return this.c;
   }

   public double f() {
      return this.d;
   }
}
