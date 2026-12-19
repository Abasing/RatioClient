import java.io.IOException;

public class ge implements ff<fj> {
   private int a;
   private int b;
   private int c;

   public ge() {
   }

   public ge(int var1, int var2, int var3) {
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
      this.c = ☃.readShort();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.a);
      ☃.writeShort(this.b);
      ☃.writeShort(this.c);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }
}
