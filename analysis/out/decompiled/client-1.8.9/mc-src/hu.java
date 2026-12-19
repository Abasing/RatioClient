import java.io.IOException;

public class hu implements ff<fj> {
   private long a;
   private long b;

   public hu() {
   }

   public hu(long var1, long var3, boolean var5) {
      this.a = ☃;
      this.b = ☃;
      if (!☃) {
         this.b = -this.b;
         if (this.b == 0L) {
            this.b = -1L;
         }
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readLong();
      this.b = ☃.readLong();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeLong(this.a);
      ☃.writeLong(this.b);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public long a() {
      return this.a;
   }

   public long b() {
      return this.b;
   }
}
