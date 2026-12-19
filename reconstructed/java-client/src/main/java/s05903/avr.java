package mc;
public class avr {
   private final double a;
   private final double b;
   private int c;
   private int d;
   private int e;

   public avr(ave var1) {
      this(var1, var1.d, var1.e, Integer.MIN_VALUE);
   }

   public avr(ave var1, int var2) {
      this(var1, var1.d, var1.e, var2);
   }

   public avr(ave var1, int var2, int var3, int var4) {
      this.c = var2;
      this.d = var3;
      this.e = 1;
      boolean var5 = var1.d();
      int var6 = var4 == Integer.MIN_VALUE ? var1.t.aL : var4;
      if (var6 == 0) {
         var6 = 1000;
      }

      while (this.e < var6 && this.c / (this.e + 1) >= 320 && this.d / (this.e + 1) >= 240) {
         this.e++;
      }

      if (var5 && this.e % 2 != 0 && this.e != 1) {
         this.e--;
      }

      this.a = (double)this.c / this.e;
      this.b = (double)this.d / this.e;
      this.c = ns.f(this.a);
      this.d = ns.f(this.b);
   }

   public int a() {
      return this.c;
   }

   public int b() {
      return this.d;
   }

   public double c() {
      return this.a;
   }

   public double d() {
      return this.b;
   }

   public int e() {
      return this.e;
   }
}
