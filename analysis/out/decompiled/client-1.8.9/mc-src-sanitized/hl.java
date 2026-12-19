import java.io.IOException;

public class hl implements ff<fj> {
   private int a;
   private int b;
   private int c;

   public hl() {
   }

   public hl(int var1, pk var2, pk var3) {
      this.a = snowman;
      this.b = snowman.F();
      this.c = snowman != null ? snowman.F() : -1;
   }

   @Override
   public void a(em var1) throws IOException {
      this.b = snowman.readInt();
      this.c = snowman.readInt();
      this.a = snowman.readUnsignedByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.b);
      snowman.writeInt(this.c);
      snowman.writeByte(this.a);
   }

   public void a(fj var1) {
      snowman.a(this);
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
