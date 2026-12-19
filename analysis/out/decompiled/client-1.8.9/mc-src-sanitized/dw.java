public class dw {
   public static final dw a = new dw(0L) {
      @Override
      public void a(long var1) {
      }
   };
   private final long b;
   private long c;

   public dw(long var1) {
      this.b = snowman;
   }

   public void a(long var1) {
      this.c += snowman / 8L;
      if (this.c > this.b) {
         throw new RuntimeException("Tried to read NBT tag that was too big; tried to allocate: " + this.c + "bytes where max allowed: " + this.b);
      }
   }
}
