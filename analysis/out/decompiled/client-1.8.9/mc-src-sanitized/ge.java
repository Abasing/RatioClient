import java.io.IOException;

public class ge implements ff<fj> {
   private int a;
   private int b;
   private int c;

   public ge() {
   }

   public ge(int var1, int var2, int var3) {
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
      this.c = snowman.readShort();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeShort(this.b);
      snowman.writeShort(this.c);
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
