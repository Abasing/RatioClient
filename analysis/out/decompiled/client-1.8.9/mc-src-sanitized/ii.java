import java.io.IOException;

public class ii implements ff<ic> {
   private int a;
   private short b;
   private boolean c;

   public ii() {
   }

   public ii(int var1, short var2, boolean var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readByte();
      this.b = snowman.readShort();
      this.c = snowman.readByte() != 0;
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeShort(this.b);
      snowman.writeByte(this.c ? 1 : 0);
   }

   public int a() {
      return this.a;
   }

   public short b() {
      return this.b;
   }
}
