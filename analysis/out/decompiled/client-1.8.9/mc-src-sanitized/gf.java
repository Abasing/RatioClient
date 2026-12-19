import java.io.IOException;

public class gf implements ff<fj> {
   private int a;
   private int b;
   private zx c;

   public gf() {
   }

   public gf(int var1, int var2, zx var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman == null ? null : snowman.k();
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readByte();
      this.b = snowman.readShort();
      this.c = snowman.i();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeShort(this.b);
      snowman.a(this.c);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public zx c() {
      return this.c;
   }
}
