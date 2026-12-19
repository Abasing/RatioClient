import java.io.IOException;

public class ii implements ff<ic> {
   private int a;
   private short b;
   private boolean c;

   public ii() {
   }

   public ii(int var1, short var2, boolean var3) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readByte();
      this.b = ☃.readShort();
      this.c = ☃.readByte() != 0;
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.a);
      ☃.writeShort(this.b);
      ☃.writeByte(this.c ? 1 : 0);
   }

   public int a() {
      return this.a;
   }

   public short b() {
      return this.b;
   }
}
