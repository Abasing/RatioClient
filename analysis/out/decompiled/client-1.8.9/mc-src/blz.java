import java.awt.image.BufferedImage;
import java.io.IOException;

public class blz extends bly {
   private final int[] f;
   private final int g;
   private final int h;

   public blz(BufferedImage var1) {
      this(☃.getWidth(), ☃.getHeight());
      ☃.getRGB(0, 0, ☃.getWidth(), ☃.getHeight(), this.f, 0, ☃.getWidth());
      this.d();
   }

   public blz(int var1, int var2) {
      this.g = ☃;
      this.h = ☃;
      this.f = new int[☃ * ☃];
      bml.a(this.b(), ☃, ☃);
   }

   @Override
   public void a(bni var1) throws IOException {
   }

   public void d() {
      bml.a(this.b(), this.f, this.g, this.h);
   }

   public int[] e() {
      return this.f;
   }
}
