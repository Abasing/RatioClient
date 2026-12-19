import java.io.IOException;

public class gi implements ff<fj> {
   private int a;
   private byte b;

   public gi() {
   }

   public gi(pk var1, byte var2) {
      this.a = snowman.F();
      this.b = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readInt();
      this.b = snowman.readByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a);
      snowman.writeByte(this.b);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public pk a(adm var1) {
      return snowman.a(this.a);
   }

   public byte a() {
      return this.b;
   }
}
