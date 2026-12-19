public class atf {
   private byte a;
   private byte b;
   private byte c;
   private byte d;

   public atf(byte var1, byte var2, byte var3, byte var4) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   public atf(atf var1) {
      this.a = ☃.a;
      this.b = ☃.b;
      this.c = ☃.c;
      this.d = ☃.d;
   }

   public byte a() {
      return this.a;
   }

   public byte b() {
      return this.b;
   }

   public byte c() {
      return this.c;
   }

   public byte d() {
      return this.d;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof atf)) {
         return false;
      } else {
         atf ☃ = (atf)☃;
         if (this.a != ☃.a) {
            return false;
         } else if (this.d != ☃.d) {
            return false;
         } else {
            return this.b != ☃.b ? false : this.c == ☃.c;
         }
      }
   }

   @Override
   public int hashCode() {
      int ☃ = this.a;
      ☃ = 31 * ☃ + this.b;
      ☃ = 31 * ☃ + this.c;
      return 31 * ☃ + this.d;
   }
}
