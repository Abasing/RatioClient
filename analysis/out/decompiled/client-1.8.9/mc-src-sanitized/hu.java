import java.io.IOException;

public class hu implements ff<fj> {
   private long a;
   private long b;

   public hu() {
   }

   public hu(long var1, long var3, boolean var5) {
      this.a = snowman;
      this.b = snowman;
      if (!snowman) {
         this.b = -this.b;
         if (this.b == 0L) {
            this.b = -1L;
         }
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readLong();
      this.b = snowman.readLong();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeLong(this.a);
      snowman.writeLong(this.b);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public long a() {
      return this.a;
   }

   public long b() {
      return this.b;
   }
}
