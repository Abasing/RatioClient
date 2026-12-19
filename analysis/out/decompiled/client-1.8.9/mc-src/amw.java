public class amw {
   private final byte[] a;

   public amw() {
      this.a = new byte[2048];
   }

   public amw(byte[] var1) {
      this.a = ☃;
      if (☃.length != 2048) {
         throw new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + ☃.length);
      }
   }

   public int a(int var1, int var2, int var3) {
      return this.a(this.b(☃, ☃, ☃));
   }

   public void a(int var1, int var2, int var3, int var4) {
      this.a(this.b(☃, ☃, ☃), ☃);
   }

   private int b(int var1, int var2, int var3) {
      return ☃ << 8 | ☃ << 4 | ☃;
   }

   public int a(int var1) {
      int ☃ = this.c(☃);
      return this.b(☃) ? this.a[☃] & 15 : this.a[☃] >> 4 & 15;
   }

   public void a(int var1, int var2) {
      int ☃ = this.c(☃);
      if (this.b(☃)) {
         this.a[☃] = (byte)(this.a[☃] & 240 | ☃ & 15);
      } else {
         this.a[☃] = (byte)(this.a[☃] & 15 | (☃ & 15) << 4);
      }
   }

   private boolean b(int var1) {
      return (☃ & 1) == 0;
   }

   private int c(int var1) {
      return ☃ >> 1;
   }

   public byte[] a() {
      return this.a;
   }
}
