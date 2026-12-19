public class asx {
   private final asv[] a;
   private int b;
   private int c;

   public asx(asv[] var1) {
      this.a = ☃;
      this.c = ☃.length;
   }

   public void a() {
      this.b++;
   }

   public boolean b() {
      return this.b >= this.c;
   }

   public asv c() {
      return this.c > 0 ? this.a[this.c - 1] : null;
   }

   public asv a(int var1) {
      return this.a[☃];
   }

   public int d() {
      return this.c;
   }

   public void b(int var1) {
      this.c = ☃;
   }

   public int e() {
      return this.b;
   }

   public void c(int var1) {
      this.b = ☃;
   }

   public aui a(pk var1, int var2) {
      double ☃ = this.a[☃].a + (int)(☃.J + 1.0F) * 0.5;
      double ☃x = this.a[☃].b;
      double ☃xx = this.a[☃].c + (int)(☃.J + 1.0F) * 0.5;
      return new aui(☃, ☃x, ☃xx);
   }

   public aui a(pk var1) {
      return this.a(☃, this.b);
   }

   public boolean a(asx var1) {
      if (☃ == null) {
         return false;
      } else if (☃.a.length != this.a.length) {
         return false;
      } else {
         for (int ☃ = 0; ☃ < this.a.length; ☃++) {
            if (this.a[☃].a != ☃.a[☃].a || this.a[☃].b != ☃.a[☃].b || this.a[☃].c != ☃.a[☃].c) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean b(aui var1) {
      asv ☃ = this.c();
      return ☃ == null ? false : ☃.a == (int)☃.a && ☃.c == (int)☃.c;
   }
}
