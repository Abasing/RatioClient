public class adg {
   public final int a;
   public final int b;

   public adg(int var1, int var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public static long a(int var0, int var1) {
      return snowman & 4294967295L | (snowman & 4294967295L) << 32;
   }

   @Override
   public int hashCode() {
      int snowman = 1664525 * this.a + 1013904223;
      int snowmanx = 1664525 * (this.b ^ -559038737) + 1013904223;
      return snowman ^ snowmanx;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof adg)) {
         return false;
      } else {
         adg snowman = (adg)snowman;
         return this.a == snowman.a && this.b == snowman.b;
      }
   }

   public int a() {
      return (this.a << 4) + 8;
   }

   public int b() {
      return (this.b << 4) + 8;
   }

   public int c() {
      return this.a << 4;
   }

   public int d() {
      return this.b << 4;
   }

   public int e() {
      return (this.a << 4) + 15;
   }

   public int f() {
      return (this.b << 4) + 15;
   }

   public cj a(int var1, int var2, int var3) {
      return new cj((this.a << 4) + snowman, snowman, (this.b << 4) + snowman);
   }

   public cj a(int var1) {
      return new cj(this.a(), snowman, this.b());
   }

   @Override
   public String toString() {
      return "[" + this.a + ", " + this.b + "]";
   }
}
