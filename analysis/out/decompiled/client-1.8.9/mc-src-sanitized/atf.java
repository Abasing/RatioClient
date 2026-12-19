public class atf {
   private byte a;
   private byte b;
   private byte c;
   private byte d;

   public atf(byte var1, byte var2, byte var3, byte var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   public atf(atf var1) {
      this.a = snowman.a;
      this.b = snowman.b;
      this.c = snowman.c;
      this.d = snowman.d;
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
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof atf)) {
         return false;
      } else {
         atf snowman = (atf)snowman;
         if (this.a != snowman.a) {
            return false;
         } else if (this.d != snowman.d) {
            return false;
         } else {
            return this.b != snowman.b ? false : this.c == snowman.c;
         }
      }
   }

   @Override
   public int hashCode() {
      int snowman = this.a;
      snowman = 31 * snowman + this.b;
      snowman = 31 * snowman + this.c;
      return 31 * snowman + this.d;
   }
}
