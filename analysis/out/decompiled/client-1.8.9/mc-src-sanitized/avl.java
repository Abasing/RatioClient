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
      this.a = snowman;
      this.g = ave.J();
      this.h = System.nanoTime() / 1000000L;
   }

   public void a() {
      long snowman = ave.J();
      long snowmanx = snowman - this.g;
      long snowmanxx = System.nanoTime() / 1000000L;
      double snowmanxxx = snowmanxx / 1000.0;
      if (snowmanx <= 1000L && snowmanx >= 0L) {
         this.i += snowmanx;
         if (this.i > 1000L) {
            long snowmanxxxx = snowmanxx - this.h;
            double snowmanxxxxx = (double)this.i / snowmanxxxx;
            this.j = this.j + (snowmanxxxxx - this.j) * 0.2F;
            this.h = snowmanxx;
            this.i = 0L;
         }

         if (this.i < 0L) {
            this.h = snowmanxx;
         }
      } else {
         this.f = snowmanxxx;
      }

      this.g = snowman;
      double snowmanxxxx = (snowmanxxx - this.f) * this.j;
      this.f = snowmanxxx;
      snowmanxxxx = ns.a(snowmanxxxx, 0.0, 1.0);
      this.e = (float)(this.e + snowmanxxxx * this.d * this.a);
      this.b = (int)this.e;
      this.e = this.e - this.b;
      if (this.b > 10) {
         this.b = 10;
      }

      this.c = this.e;
   }
}
