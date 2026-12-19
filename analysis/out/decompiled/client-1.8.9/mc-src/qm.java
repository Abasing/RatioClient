public class qm {
   private pr a;
   private int b;
   private float c;

   public qm(pr var1) {
      this.a = ☃;
   }

   public void a() {
      double ☃ = this.a.s - this.a.p;
      double ☃x = this.a.u - this.a.r;
      if (☃ * ☃ + ☃x * ☃x > 2.5000003E-7F) {
         this.a.aI = this.a.y;
         this.a.aK = this.a(this.a.aI, this.a.aK, 75.0F);
         this.c = this.a.aK;
         this.b = 0;
      } else {
         float ☃xx = 75.0F;
         if (Math.abs(this.a.aK - this.c) > 15.0F) {
            this.b = 0;
            this.c = this.a.aK;
         } else {
            this.b++;
            int ☃xxx = 10;
            if (this.b > 10) {
               ☃xx = Math.max(1.0F - (this.b - 10) / 10.0F, 0.0F) * 75.0F;
            }
         }

         this.a.aI = this.a(this.a.aK, this.a.aI, ☃xx);
      }
   }

   private float a(float var1, float var2, float var3) {
      float ☃ = ns.g(☃ - ☃);
      if (☃ < -☃) {
         ☃ = -☃;
      }

      if (☃ >= ☃) {
         ☃ = ☃;
      }

      return ☃ - ☃;
   }
}
