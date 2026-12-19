public class asv {
   public final int a;
   public final int b;
   public final int c;
   private final int j;
   int d = -1;
   float e;
   float f;
   float g;
   asv h;
   public boolean i;

   public asv(int var1, int var2, int var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.j = a(snowman, snowman, snowman);
   }

   public static int a(int var0, int var1, int var2) {
      return snowman & 0xFF | (snowman & 32767) << 8 | (snowman & 32767) << 24 | (snowman < 0 ? Integer.MIN_VALUE : 0) | (snowman < 0 ? 32768 : 0);
   }

   public float a(asv var1) {
      float snowman = snowman.a - this.a;
      float snowmanx = snowman.b - this.b;
      float snowmanxx = snowman.c - this.c;
      return ns.c(snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx);
   }

   public float b(asv var1) {
      float snowman = snowman.a - this.a;
      float snowmanx = snowman.b - this.b;
      float snowmanxx = snowman.c - this.c;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(snowman instanceof asv)) {
         return false;
      } else {
         asv snowman = (asv)snowman;
         return this.j == snowman.j && this.a == snowman.a && this.b == snowman.b && this.c == snowman.c;
      }
   }

   @Override
   public int hashCode() {
      return this.j;
   }

   public boolean a() {
      return this.d >= 0;
   }

   @Override
   public String toString() {
      return this.a + ", " + this.b + ", " + this.c;
   }
}
