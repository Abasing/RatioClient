import java.io.IOException;

public class ga implements ff<fj> {
   private int a;
   private short b;
   private boolean c;

   public ga() {
   }

   public ga(int var1, short var2, boolean var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readUnsignedByte();
      this.b = snowman.readShort();
      this.c = snowman.readBoolean();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeShort(this.b);
      snowman.writeBoolean(this.c);
   }

   public int a() {
      return this.a;
   }

   public short b() {
      return this.b;
   }

   public boolean c() {
      return this.c;
   }
}
