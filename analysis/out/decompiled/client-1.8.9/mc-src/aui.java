public class aui {
   public final double a;
   public final double b;
   public final double c;

   public aui(double var1, double var3, double var5) {
      if (☃ == -0.0) {
         ☃ = 0.0;
      }

      if (☃ == -0.0) {
         ☃ = 0.0;
      }

      if (☃ == -0.0) {
         ☃ = 0.0;
      }

      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   public aui(df var1) {
      this(☃.n(), ☃.o(), ☃.p());
   }

   public aui a(aui var1) {
      return new aui(☃.a - this.a, ☃.b - this.b, ☃.c - this.c);
   }

   public aui a() {
      double ☃ = ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
      return ☃ < 1.0E-4 ? new aui(0.0, 0.0, 0.0) : new aui(this.a / ☃, this.b / ☃, this.c / ☃);
   }

   public double b(aui var1) {
      return this.a * ☃.a + this.b * ☃.b + this.c * ☃.c;
   }

   public aui c(aui var1) {
      return new aui(this.b * ☃.c - this.c * ☃.b, this.c * ☃.a - this.a * ☃.c, this.a * ☃.b - this.b * ☃.a);
   }

   public aui d(aui var1) {
      return this.a(☃.a, ☃.b, ☃.c);
   }

   public aui a(double var1, double var3, double var5) {
      return this.b(-☃, -☃, -☃);
   }

   public aui e(aui var1) {
      return this.b(☃.a, ☃.b, ☃.c);
   }

   public aui b(double var1, double var3, double var5) {
      return new aui(this.a + ☃, this.b + ☃, this.c + ☃);
   }

   public double f(aui var1) {
      double ☃ = ☃.a - this.a;
      double ☃x = ☃.b - this.b;
      double ☃xx = ☃.c - this.c;
      return ns.a(☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx);
   }

   public double g(aui var1) {
      double ☃ = ☃.a - this.a;
      double ☃x = ☃.b - this.b;
      double ☃xx = ☃.c - this.c;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   public double b() {
      return ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
   }

   public aui a(aui var1, double var2) {
      double ☃ = ☃.a - this.a;
      double ☃x = ☃.b - this.b;
      double ☃xx = ☃.c - this.c;
      if (☃ * ☃ < 1.0E-7F) {
         return null;
      } else {
         double ☃xxx = (☃ - this.a) / ☃;
         return !(☃xxx < 0.0) && !(☃xxx > 1.0) ? new aui(this.a + ☃ * ☃xxx, this.b + ☃x * ☃xxx, this.c + ☃xx * ☃xxx) : null;
      }
   }

   public aui b(aui var1, double var2) {
      double ☃ = ☃.a - this.a;
      double ☃x = ☃.b - this.b;
      double ☃xx = ☃.c - this.c;
      if (☃x * ☃x < 1.0E-7F) {
         return null;
      } else {
         double ☃xxx = (☃ - this.b) / ☃x;
         return !(☃xxx < 0.0) && !(☃xxx > 1.0) ? new aui(this.a + ☃ * ☃xxx, this.b + ☃x * ☃xxx, this.c + ☃xx * ☃xxx) : null;
      }
   }

   public aui c(aui var1, double var2) {
      double ☃ = ☃.a - this.a;
      double ☃x = ☃.b - this.b;
      double ☃xx = ☃.c - this.c;
      if (☃xx * ☃xx < 1.0E-7F) {
         return null;
      } else {
         double ☃xxx = (☃ - this.c) / ☃xx;
         return !(☃xxx < 0.0) && !(☃xxx > 1.0) ? new aui(this.a + ☃ * ☃xxx, this.b + ☃x * ☃xxx, this.c + ☃xx * ☃xxx) : null;
      }
   }

   @Override
   public String toString() {
      return "(" + this.a + ", " + this.b + ", " + this.c + ")";
   }

   public aui a(float var1) {
      float ☃ = ns.b(☃);
      float ☃x = ns.a(☃);
      double ☃xx = this.a;
      double ☃xxx = this.b * ☃ + this.c * ☃x;
      double ☃xxxx = this.c * ☃ - this.b * ☃x;
      return new aui(☃xx, ☃xxx, ☃xxxx);
   }

   public aui b(float var1) {
      float ☃ = ns.b(☃);
      float ☃x = ns.a(☃);
      double ☃xx = this.a * ☃ + this.c * ☃x;
      double ☃xxx = this.b;
      double ☃xxxx = this.c * ☃ - this.a * ☃x;
      return new aui(☃xx, ☃xxx, ☃xxxx);
   }
}
