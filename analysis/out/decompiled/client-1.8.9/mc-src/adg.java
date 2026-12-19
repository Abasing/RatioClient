public class adg {
   public final int a;
   public final int b;

   public adg(int var1, int var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public static long a(int var0, int var1) {
      return ☃ & 4294967295L | (☃ & 4294967295L) << 32;
   }

   @Override
   public int hashCode() {
      int ☃ = 1664525 * this.a + 1013904223;
      int ☃x = 1664525 * (this.b ^ -559038737) + 1013904223;
      return ☃ ^ ☃x;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof adg)) {
         return false;
      } else {
         adg ☃ = (adg)☃;
         return this.a == ☃.a && this.b == ☃.b;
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
      return new cj((this.a << 4) + ☃, ☃, (this.b << 4) + ☃);
   }

   public cj a(int var1) {
      return new cj(this.a(), ☃, this.b());
   }

   @Override
   public String toString() {
      return "[" + this.a + ", " + this.b + "]";
   }
}
