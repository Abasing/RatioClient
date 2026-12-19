import java.util.Arrays;

public class bgn extends bgg {
   private final bmi d;

   public bgn(bgg var1, bmi var2) {
      super(Arrays.copyOf(snowman.a(), snowman.a().length), snowman.b, bgo.a(snowman.a()));
      this.d = snowman;
      this.e();
   }

   private void e() {
      for (int snowman = 0; snowman < 4; snowman++) {
         this.a(snowman);
      }
   }

   private void a(int var1) {
      int snowman = 7 * snowman;
      float snowmanx = Float.intBitsToFloat(this.a[snowman]);
      float snowmanxx = Float.intBitsToFloat(this.a[snowman + 1]);
      float snowmanxxx = Float.intBitsToFloat(this.a[snowman + 2]);
      float snowmanxxxx = 0.0F;
      float snowmanxxxxx = 0.0F;
      switch (this.c) {
         case a:
            snowmanxxxx = snowmanx * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxxx) * 16.0F;
            break;
         case b:
            snowmanxxxx = snowmanx * 16.0F;
            snowmanxxxxx = snowmanxxx * 16.0F;
            break;
         case c:
            snowmanxxxx = (1.0F - snowmanx) * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
            break;
         case d:
            snowmanxxxx = snowmanx * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
            break;
         case e:
            snowmanxxxx = snowmanxxx * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
            break;
         case f:
            snowmanxxxx = (1.0F - snowmanxxx) * 16.0F;
            snowmanxxxxx = (1.0F - snowmanxx) * 16.0F;
      }

      this.a[snowman + 4] = Float.floatToRawIntBits(this.d.a((double)snowmanxxxx));
      this.a[snowman + 4 + 1] = Float.floatToRawIntBits(this.d.b((double)snowmanxxxxx));
   }
}
