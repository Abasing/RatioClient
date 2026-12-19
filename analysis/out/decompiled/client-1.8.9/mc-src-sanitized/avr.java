public class avr {
   private final double a;
   private final double b;
   private int c;
   private int d;
   private int e;

   public avr(ave var1) {
      this.c = snowman.d;
      this.d = snowman.e;
      this.e = 1;
      boolean snowman = snowman.d();
      int snowmanx = snowman.t.aL;
      if (snowmanx == 0) {
         snowmanx = 1000;
      }

      while (this.e < snowmanx && this.c / (this.e + 1) >= 320 && this.d / (this.e + 1) >= 240) {
         this.e++;
      }

      if (snowman && this.e % 2 != 0 && this.e != 1) {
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
