import java.io.IOException;

public class ga implements ff<fj> {
   private int a;
   private short b;
   private boolean c;

   public ga() {
   }

   public ga(int var1, short var2, boolean var3) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readUnsignedByte();
      this.b = ☃.readShort();
      this.c = ☃.readBoolean();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.a);
      ☃.writeShort(this.b);
      ☃.writeBoolean(this.c);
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
