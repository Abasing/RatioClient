import java.io.IOException;

public class im implements ff<ic> {
   private String a;
   private em b;

   public im() {
   }

   public im(String var1, em var2) {
      this.a = ☃;
      this.b = ☃;
      if (☃.writerIndex() > 32767) {
         throw new IllegalArgumentException("Payload may not be larger than 32767 bytes");
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.c(20);
      int ☃ = ☃.readableBytes();
      if (☃ >= 0 && ☃ <= 32767) {
         this.b = new em(☃.readBytes(☃));
      } else {
         throw new IOException("Payload may not be larger than 32767 bytes");
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.writeBytes(this.b);
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   public String a() {
      return this.a;
   }

   public em b() {
      return this.b;
   }
}
