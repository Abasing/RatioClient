import java.io.IOException;

public class fy implements ff<fj> {
   private eu a;
   private byte b;

   public fy() {
   }

   public fy(eu var1) {
      this(☃, (byte)1);
   }

   public fy(eu var1, byte var2) {
      this.a = ☃;
      this.b = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.d();
      this.b = ☃.readByte();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.writeByte(this.b);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public eu a() {
      return this.a;
   }

   public boolean b() {
      return this.b == 1 || this.b == 2;
   }

   public byte c() {
      return this.b;
   }
}
