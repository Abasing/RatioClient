public class avl {
   float a;
   private double f;
   public int b;
   public float c;
   public float d = 1.0F;
   public float e;
   private long g;
   private long h;
   private long i;
   private double j = 1.0;

   public avl(float var1) {
      this.a = ☃;
      this.g = ave.J();
      this.h = System.nanoTime() / 1000000L;
   }

   public void a() {
      long ☃ = ave.J();
      long ☃x = ☃ - this.g;
      long ☃xx = System.nanoTime() / 1000000L;
      double ☃xxx = ☃xx / 1000.0;
      if (☃x <= 1000L && ☃x >= 0L) {
         this.i += ☃x;
         if (this.i > 1000L) {
            long ☃xxxx = ☃xx - this.h;
            double ☃xxxxx = (double)this.i / ☃xxxx;
            this.j = this.j + (☃xxxxx - this.j) * 0.2F;
            this.h = ☃xx;
            this.i = 0L;
         }

         if (this.i < 0L) {
            this.h = ☃xx;
         }
      } else {
         this.f = ☃xxx;
      }

      this.g = ☃;
      double ☃xxxx = (☃xxx - this.f) * this.j;
      this.f = ☃xxx;
      ☃xxxx = ns.a(☃xxxx, 0.0, 1.0);
      this.e = (float)(this.e + ☃xxxx * this.d * this.a);
      this.b = (int)this.e;
      this.e = this.e - this.b;
      if (this.b > 10) {
         this.b = 10;
      }

      this.c = this.e;
   }
}
