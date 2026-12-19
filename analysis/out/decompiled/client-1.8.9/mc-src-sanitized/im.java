import java.io.IOException;

public class im implements ff<ic> {
   private String a;
   private em b;

   public im() {
   }

   public im(String var1, em var2) {
      this.a = snowman;
      this.b = snowman;
      if (snowman.writerIndex() > 32767) {
         throw new IllegalArgumentException("Payload may not be larger than 32767 bytes");
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(20);
      int snowman = snowman.readableBytes();
      if (snowman >= 0 && snowman <= 32767) {
         this.b = new em(snowman.readBytes(snowman));
      } else {
         throw new IOException("Payload may not be larger than 32767 bytes");
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeBytes(this.b);
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   public String a() {
      return this.a;
   }

   public em b() {
      return this.b;
   }
}
