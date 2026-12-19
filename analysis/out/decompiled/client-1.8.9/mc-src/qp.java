public class qp {
   private ps a;
   private float b;
   private float c;
   private boolean d;
   private double e;
   private double f;
   private double g;

   public qp(ps var1) {
      this.a = ☃;
   }

   public void a(pk var1, float var2, float var3) {
      this.e = ☃.s;
      if (☃ instanceof pr) {
         this.f = ☃.t + ☃.aS();
      } else {
         this.f = (☃.aR().b + ☃.aR().e) / 2.0;
      }

      this.g = ☃.u;
      this.b = ☃;
      this.c = ☃;
      this.d = true;
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.e = ☃;
      this.f = ☃;
      this.g = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = true;
   }

   public void a() {
      this.a.z = 0.0F;
      if (this.d) {
         this.d = false;
         double ☃ = this.e - this.a.s;
         double ☃x = this.f - (this.a.t + this.a.aS());
         double ☃xx = this.g - this.a.u;
         double ☃xxx = ns.a(☃ * ☃ + ☃xx * ☃xx);
         float ☃xxxx = (float)(ns.b(☃xx, ☃) * 180.0 / (float) Math.PI) - 90.0F;
         float ☃xxxxx = (float)(-(ns.b(☃x, ☃xxx) * 180.0 / (float) Math.PI));
         this.a.z = this.a(this.a.z, ☃xxxxx, this.c);
         this.a.aK = this.a(this.a.aK, ☃xxxx, this.b);
      } else {
         this.a.aK = this.a(this.a.aK, this.a.aI, 10.0F);
      }

      float ☃ = ns.g(this.a.aK - this.a.aI);
      if (!this.a.s().m()) {
         if (☃ < -75.0F) {
            this.a.aK = this.a.aI - 75.0F;
         }

         if (☃ > 75.0F) {
            this.a.aK = this.a.aI + 75.0F;
         }
      }
   }

   private float a(float var1, float var2, float var3) {
      float ☃ = ns.g(☃ - ☃);
      if (☃ > ☃) {
         ☃ = ☃;
      }

      if (☃ < -☃) {
         ☃ = -☃;
      }

      return ☃ + ☃;
   }

   public boolean b() {
      return this.d;
   }

   public double e() {
      return this.e;
   }

   public double f() {
      return this.f;
   }

   public double g() {
      return this.g;
   }
}
