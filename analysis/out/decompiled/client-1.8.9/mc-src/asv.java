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
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.j = a(☃, ☃, ☃);
   }

   public static int a(int var0, int var1, int var2) {
      return ☃ & 0xFF | (☃ & 32767) << 8 | (☃ & 32767) << 24 | (☃ < 0 ? Integer.MIN_VALUE : 0) | (☃ < 0 ? 32768 : 0);
   }

   public float a(asv var1) {
      float ☃ = ☃.a - this.a;
      float ☃x = ☃.b - this.b;
      float ☃xx = ☃.c - this.c;
      return ns.c(☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx);
   }

   public float b(asv var1) {
      float ☃ = ☃.a - this.a;
      float ☃x = ☃.b - this.b;
      float ☃xx = ☃.c - this.c;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(☃ instanceof asv)) {
         return false;
      } else {
         asv ☃ = (asv)☃;
         return this.j == ☃.j && this.a == ☃.a && this.b == ☃.b && this.c == ☃.c;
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
