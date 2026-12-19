public class qm {
   private pr a;
   private int b;
   private float c;

   public qm(pr var1) {
      this.a = snowman;
   }

   public void a() {
      double snowman = this.a.s - this.a.p;
      double snowmanx = this.a.u - this.a.r;
      if (snowman * snowman + snowmanx * snowmanx > 2.5000003E-7F) {
         this.a.aI = this.a.y;
         this.a.aK = this.a(this.a.aI, this.a.aK, 75.0F);
         this.c = this.a.aK;
         this.b = 0;
      } else {
         float snowmanxx = 75.0F;
         if (Math.abs(this.a.aK - this.c) > 15.0F) {
            this.b = 0;
            this.c = this.a.aK;
         } else {
            this.b++;
            int snowmanxxx = 10;
            if (this.b > 10) {
               snowmanxx = Math.max(1.0F - (this.b - 10) / 10.0F, 0.0F) * 75.0F;
            }
         }

         this.a.aI = this.a(this.a.aK, this.a.aI, snowmanxx);
      }
   }

   private float a(float var1, float var2, float var3) {
      float snowman = ns.g(snowman - snowman);
      if (snowman < -snowman) {
         snowman = -snowman;
      }

      if (snowman >= snowman) {
         snowman = snowman;
      }

      return snowman - snowman;
   }
}
