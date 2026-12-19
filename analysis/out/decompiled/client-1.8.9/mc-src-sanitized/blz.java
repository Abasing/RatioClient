import java.awt.image.BufferedImage;
import java.io.IOException;

public class blz extends bly {
   private final int[] f;
   private final int g;
   private final int h;

   public blz(BufferedImage var1) {
      this(snowman.getWidth(), snowman.getHeight());
      snowman.getRGB(0, 0, snowman.getWidth(), snowman.getHeight(), this.f, 0, snowman.getWidth());
      this.d();
   }

   public blz(int var1, int var2) {
      this.g = snowman;
      this.h = snowman;
      this.f = new int[snowman * snowman];
      bml.a(this.b(), snowman, snowman);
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
