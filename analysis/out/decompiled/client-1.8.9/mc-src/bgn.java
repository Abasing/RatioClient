import java.util.Arrays;

public class bgn extends bgg {
   private final bmi d;

   public bgn(bgg var1, bmi var2) {
      super(Arrays.copyOf(☃.a(), ☃.a().length), ☃.b, bgo.a(☃.a()));
      this.d = ☃;
      this.e();
   }

   private void e() {
      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.a(☃);
      }
   }

   private void a(int var1) {
      int ☃ = 7 * ☃;
      float ☃x = Float.intBitsToFloat(this.a[☃]);
      float ☃xx = Float.intBitsToFloat(this.a[☃ + 1]);
      float ☃xxx = Float.intBitsToFloat(this.a[☃ + 2]);
      float ☃xxxx = 0.0F;
      float ☃xxxxx = 0.0F;
      switch (this.c) {
         case a:
            ☃xxxx = ☃x * 16.0F;
            ☃xxxxx = (1.0F - ☃xxx) * 16.0F;
            break;
         case b:
            ☃xxxx = ☃x * 16.0F;
            ☃xxxxx = ☃xxx * 16.0F;
            break;
         case c:
            ☃xxxx = (1.0F - ☃x) * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
            break;
         case d:
            ☃xxxx = ☃x * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
            break;
         case e:
            ☃xxxx = ☃xxx * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
            break;
         case f:
            ☃xxxx = (1.0F - ☃xxx) * 16.0F;
            ☃xxxxx = (1.0F - ☃xx) * 16.0F;
      }

      this.a[☃ + 4] = Float.floatToRawIntBits(this.d.a((double)☃xxxx));
      this.a[☃ + 4 + 1] = Float.floatToRawIntBits(this.d.b((double)☃xxxxx));
   }
}
