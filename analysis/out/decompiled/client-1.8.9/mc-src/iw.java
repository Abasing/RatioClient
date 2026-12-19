import java.io.IOException;

public class iw implements ff<ic> {
   private int a;
   private zx b;

   public iw() {
   }

   public iw(int var1, zx var2) {
      this.a = ☃;
      this.b = ☃ != null ? ☃.k() : null;
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readShort();
      this.b = ☃.i();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeShort(this.a);
      ☃.a(this.b);
   }

   public int a() {
      return this.a;
   }

   public zx b() {
      return this.b;
   }
}
