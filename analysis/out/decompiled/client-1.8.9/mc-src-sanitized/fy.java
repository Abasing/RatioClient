import java.io.IOException;

public class fy implements ff<fj> {
   private eu a;
   private byte b;

   public fy() {
   }

   public fy(eu var1) {
      this(snowman, (byte)1);
   }

   public fy(eu var1, byte var2) {
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.d();
      this.b = snowman.readByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeByte(this.b);
   }

   public void a(fj var1) {
      snowman.a(this);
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
