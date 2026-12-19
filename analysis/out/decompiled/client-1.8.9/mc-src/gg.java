import java.io.IOException;

public class gg implements ff<fj> {
   private String a;
   private em b;

   public gg() {
   }

   public gg(String var1, em var2) {
      this.a = ☃;
      this.b = ☃;
      if (☃.writerIndex() > 1048576) {
         throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.c(20);
      int ☃ = ☃.readableBytes();
      if (☃ >= 0 && ☃ <= 1048576) {
         this.b = new em(☃.readBytes(☃));
      } else {
         throw new IOException("Payload may not be larger than 1048576 bytes");
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.writeBytes(this.b);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public String a() {
      return this.a;
   }

   public em b() {
      return this.b;
   }
}
