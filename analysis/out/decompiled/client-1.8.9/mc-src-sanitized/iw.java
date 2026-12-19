import java.io.IOException;

public class iw implements ff<ic> {
   private int a;
   private zx b;

   public iw() {
   }

   public iw(int var1, zx var2) {
      this.a = snowman;
      this.b = snowman != null ? snowman.k() : null;
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readShort();
      this.b = snowman.i();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeShort(this.a);
      snowman.a(this.b);
   }

   public int a() {
      return this.a;
   }

   public zx b() {
      return this.b;
   }
}
