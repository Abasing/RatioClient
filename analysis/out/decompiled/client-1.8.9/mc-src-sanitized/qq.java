public class qq {
   protected ps a;
   protected double b;
   protected double c;
   protected double d;
   protected double e;
   protected boolean f;

   public qq(ps var1) {
      this.a = snowman;
      this.b = snowman.s;
      this.c = snowman.t;
      this.d = snowman.u;
   }

   public boolean a() {
      return this.f;
   }

   public double b() {
      return this.e;
   }

   public void a(double var1, double var3, double var5, double var7) {
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = true;
   }

   public void c() {
      this.a.n(0.0F);
      if (this.f) {
         this.f = false;
         int snowman = ns.c(this.a.aR().b + 0.5);
         double snowmanx = this.b - this.a.s;
         double snowmanxx = this.d - this.a.u;
         double snowmanxxx = this.c - snowman;
         double snowmanxxxx = snowmanx * snowmanx + snowmanxxx * snowmanxxx + snowmanxx * snowmanxx;
         if (!(snowmanxxxx < 2.5000003E-7F)) {
            float snowmanxxxxx = (float)(ns.b(snowmanxx, snowmanx) * 180.0 / (float) Math.PI) - 90.0F;
            this.a.y = this.a(this.a.y, snowmanxxxxx, 30.0F);
            this.a.k((float)(this.e * this.a.a(vy.d).e()));
            if (snowmanxxx > 0.0 && snowmanx * snowmanx + snowmanxx * snowmanxx < 1.0) {
               this.a.r().a();
            }
         }
      }
   }

   protected float a(float var1, float var2, float var3) {
      float snowman = ns.g(snowman - snowman);
      if (snowman > snowman) {
         snowman = snowman;
      }

      if (snowman < -snowman) {
         snowman = -snowman;
      }

      float snowmanx = snowman + snowman;
      if (snowmanx < 0.0F) {
         snowmanx += 360.0F;
      } else if (snowmanx > 360.0F) {
         snowmanx -= 360.0F;
      }

      return snowmanx;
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
