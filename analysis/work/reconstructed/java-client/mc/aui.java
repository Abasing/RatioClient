package mc;
public class aui {
   public double a;
   public double b;
   public double c;

   public aui(double var1, double var3, double var5) {
      if (var1 == -0.0) {
         var1 = 0.0;
      }

      if (var3 == -0.0) {
         var3 = 0.0;
      }

      if (var5 == -0.0) {
         var5 = 0.0;
      }

      this.a = var1;
      this.b = var3;
      this.c = var5;
   }

   public aui(df var1) {
      this(var1.n(), var1.o(), var1.p());
   }

   public aui a(aui var1) {
      return new aui(var1.a - this.a, var1.b - this.b, var1.c - this.c);
   }

   public aui a() {
      double var1 = ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
      return var1 < 1.0E-4 ? new aui(0.0, 0.0, 0.0) : new aui(this.a / var1, this.b / var1, this.c / var1);
   }

   public double b(aui var1) {
      return this.a * var1.a + this.b * var1.b + this.c * var1.c;
   }

   public aui c(aui var1) {
      return new aui(this.b * var1.c - this.c * var1.b, this.c * var1.a - this.a * var1.c, this.a * var1.b - this.b * var1.a);
   }

   public aui d(aui var1) {
      return this.a(var1.a, var1.b, var1.c);
   }

   public aui a(double var1, double var3, double var5) {
      return this.b(-var1, -var3, -var5);
   }

   public aui e(aui var1) {
      return this.b(var1.a, var1.b, var1.c);
   }

   public aui b(double var1, double var3, double var5) {
      return new aui(this.a + var1, this.b + var3, this.c + var5);
   }

   public double f(aui var1) {
      double var2 = var1.a - this.a;
      double var4 = var1.b - this.b;
      double var6 = var1.c - this.c;
      return ns.a(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public double g(aui var1) {
      double var2 = var1.a - this.a;
      double var4 = var1.b - this.b;
      double var6 = var1.c - this.c;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public double b() {
      return ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
   }

   public aui a(aui var1, double var2) {
      double var4 = var1.a - this.a;
      double var6 = var1.b - this.b;
      double var8 = var1.c - this.c;
      if (var4 * var4 < 1.0E-7F) {
         return null;
      } else {
         double var10 = (var2 - this.a) / var4;
         return var10 >= 0.0 && var10 <= 1.0 ? new aui(this.a + var4 * var10, this.b + var6 * var10, this.c + var8 * var10) : null;
      }
   }

   public aui b(aui var1, double var2) {
      double var4 = var1.a - this.a;
      double var6 = var1.b - this.b;
      double var8 = var1.c - this.c;
      if (var6 * var6 < 1.0E-7F) {
         return null;
      } else {
         double var10 = (var2 - this.b) / var6;
         return var10 >= 0.0 && var10 <= 1.0 ? new aui(this.a + var4 * var10, this.b + var6 * var10, this.c + var8 * var10) : null;
      }
   }

   public aui c(aui var1, double var2) {
      double var4 = var1.a - this.a;
      double var6 = var1.b - this.b;
      double var8 = var1.c - this.c;
      if (var8 * var8 < 1.0E-7F) {
         return null;
      } else {
         double var10 = (var2 - this.c) / var8;
         return var10 >= 0.0 && var10 <= 1.0 ? new aui(this.a + var4 * var10, this.b + var6 * var10, this.c + var8 * var10) : null;
      }
   }

   @Override
   public String toString() {
      return "(" + this.a + ", " + this.b + ", " + this.c + ")";
   }

   public aui a(float var1) {
      float var2 = ns.b(var1);
      float var3 = ns.a(var1);
      double var4 = this.a;
      double var6 = this.b * var2 + this.c * var3;
      double var8 = this.c * var2 - this.b * var3;
      return new aui(var4, var6, var8);
   }

   public aui b(float var1) {
      float var2 = ns.b(var1);
      float var3 = ns.a(var1);
      double var4 = this.a * var2 + this.c * var3;
      double var6 = this.b;
      double var8 = this.c * var2 - this.a * var3;
      return new aui(var4, var6, var8);
   }

   public aui set(double var1, double var3, double var5) {
      this.a = var1;
      this.b = var3;
      this.c = var5;
      return this;
   }

   public aui addThis(double var1, double var3, double var5) {
      this.a += var1;
      this.b += var3;
      this.c += var5;
      return this;
   }

   public aui normalizeThis() {
      double var1 = ns.a(this.a * this.a + this.b * this.b + this.c * this.c);
      return var1 < 1.0E-4 ? this.set(0.0, 0.0, 0.0) : this.set(this.a / var1, this.b / var1, this.c / var1);
   }
}
