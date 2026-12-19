import java.io.IOException;

public class gg implements ff<fj> {
   private String a;
   private em b;

   public gg() {
   }

   public gg(String var1, em var2) {
      this.a = snowman;
      this.b = snowman;
      if (snowman.writerIndex() > 1048576) {
         throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(20);
      int snowman = snowman.readableBytes();
      if (snowman >= 0 && snowman <= 1048576) {
         this.b = new em(snowman.readBytes(snowman));
      } else {
         throw new IOException("Payload may not be larger than 1048576 bytes");
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeBytes(this.b);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public String a() {
      return this.a;
   }

   public em b() {
      return this.b;
   }
}
