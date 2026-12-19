public class amw {
   private final byte[] a;

   public amw() {
      this.a = new byte[2048];
   }

   public amw(byte[] var1) {
      this.a = snowman;
      if (snowman.length != 2048) {
         throw new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + snowman.length);
      }
   }

   public int a(int var1, int var2, int var3) {
      return this.a(this.b(snowman, snowman, snowman));
   }

   public void a(int var1, int var2, int var3, int var4) {
      this.a(this.b(snowman, snowman, snowman), snowman);
   }

   private int b(int var1, int var2, int var3) {
      return snowman << 8 | snowman << 4 | snowman;
   }

   public int a(int var1) {
      int snowman = this.c(snowman);
      return this.b(snowman) ? this.a[snowman] & 15 : this.a[snowman] >> 4 & 15;
   }

   public void a(int var1, int var2) {
      int snowman = this.c(snowman);
      if (this.b(snowman)) {
         this.a[snowman] = (byte)(this.a[snowman] & 240 | snowman & 15);
      } else {
         this.a[snowman] = (byte)(this.a[snowman] & 15 | (snowman & 15) << 4);
      }
   }

   private boolean b(int var1) {
      return (snowman & 1) == 0;
   }

   private int c(int var1) {
      return snowman >> 1;
   }

   public byte[] a() {
      return this.a;
   }
}
