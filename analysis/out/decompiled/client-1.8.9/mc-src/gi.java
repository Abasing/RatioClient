import java.io.IOException;

public class gi implements ff<fj> {
   private int a;
   private byte b;

   public gi() {
   }

   public gi(pk var1, byte var2) {
      this.a = ☃.F();
      this.b = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readInt();
      this.b = ☃.readByte();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeInt(this.a);
      ☃.writeByte(this.b);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public pk a(adm var1) {
      return ☃.a(this.a);
   }

   public byte a() {
      return this.b;
   }
}
