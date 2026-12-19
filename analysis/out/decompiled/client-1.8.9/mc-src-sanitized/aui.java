public class aui {
   public final double a;
   public final double b;
   public final double c;

   public aui(double var1, double var3, double var5) {
      if (snowman == -0.0) {
         snowman = 0.0;
      }

      if (snowman == -0.0) {
         snowman = 0.0;
      }

      if (snowman == -0.0) {
         snowman = 0.0;
      }

      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   public aui(df var1) {
      this(snowman.n(), snowman.o(), snowman.p());
   }

   public aui a(aui var1) {
      return new aui(snowman.a - this.a, snowman.b - this.b, snowman.c - this.c);
   }

   public aui a() {
      double snowman = ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
      return snowman < 1.0E-4 ? new aui(0.0, 0.0, 0.0) : new aui(this.a / snowman, this.b / snowman, this.c / snowman);
   }

   public double b(aui var1) {
      return this.a * snowman.a + this.b * snowman.b + this.c * snowman.c;
   }

   public aui c(aui var1) {
      return new aui(this.b * snowman.c - this.c * snowman.b, this.c * snowman.a - this.a * snowman.c, this.a * snowman.b - this.b * snowman.a);
   }

   public aui d(aui var1) {
      return this.a(snowman.a, snowman.b, snowman.c);
   }

   public aui a(double var1, double var3, double var5) {
      return this.b(-snowman, -snowman, -snowman);
   }

   public aui e(aui var1) {
      return this.b(snowman.a, snowman.b, snowman.c);
   }

   public aui b(double var1, double var3, double var5) {
      return new aui(this.a + snowman, this.b + snowman, this.c + snowman);
   }

   public double f(aui var1) {
      double snowman = snowman.a - this.a;
      double snowmanx = snowman.b - this.b;
      double snowmanxx = snowman.c - this.c;
      return ns.a(snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx);
   }

   public double g(aui var1) {
      double snowman = snowman.a - this.a;
      double snowmanx = snowman.b - this.b;
      double snowmanxx = snowman.c - this.c;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public double b() {
      return ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
   }

   public aui a(aui var1, double var2) {
      double snowman = snowman.a - this.a;
      double snowmanx = snowman.b - this.b;
      double snowmanxx = snowman.c - this.c;
      if (snowman * snowman < 1.0E-7F) {
         return null;
      } else {
         double snowmanxxx = (snowman - this.a) / snowman;
         return !(snowmanxxx < 0.0) && !(snowmanxxx > 1.0) ? new aui(this.a + snowman * snowmanxxx, this.b + snowmanx * snowmanxxx, this.c + snowmanxx * snowmanxxx) : null;
      }
   }

   public aui b(aui var1, double var2) {
      double snowman = snowman.a - this.a;
      double snowmanx = snowman.b - this.b;
      double snowmanxx = snowman.c - this.c;
      if (snowmanx * snowmanx < 1.0E-7F) {
         return null;
      } else {
         double snowmanxxx = (snowman - this.b) / snowmanx;
         return !(snowmanxxx < 0.0) && !(snowmanxxx > 1.0) ? new aui(this.a + snowman * snowmanxxx, this.b + snowmanx * snowmanxxx, this.c + snowmanxx * snowmanxxx) : null;
      }
   }

   public aui c(aui var1, double var2) {
      double snowman = snowman.a - this.a;
      double snowmanx = snowman.b - this.b;
      double snowmanxx = snowman.c - this.c;
      if (snowmanxx * snowmanxx < 1.0E-7F) {
         return null;
      } else {
         double snowmanxxx = (snowman - this.c) / snowmanxx;
         return !(snowmanxxx < 0.0) && !(snowmanxxx > 1.0) ? new aui(this.a + snowman * snowmanxxx, this.b + snowmanx * snowmanxxx, this.c + snowmanxx * snowmanxxx) : null;
      }
   }

   @Override
   public String toString() {
      return "(" + this.a + ", " + this.b + ", " + this.c + ")";
   }

   public aui a(float var1) {
      float snowman = ns.b(snowman);
      float snowmanx = ns.a(snowman);
      double snowmanxx = this.a;
      double snowmanxxx = this.b * snowman + this.c * snowmanx;
      double snowmanxxxx = this.c * snowman - this.b * snowmanx;
      return new aui(snowmanxx, snowmanxxx, snowmanxxxx);
   }

   public aui b(float var1) {
      float snowman = ns.b(snowman);
      float snowmanx = ns.a(snowman);
      double snowmanxx = this.a * snowman + this.c * snowmanx;
      double snowmanxxx = this.b;
      double snowmanxxxx = this.c * snowman - this.a * snowmanx;
      return new aui(snowmanxx, snowmanxxx, snowmanxxxx);
   }
}
