import java.util.Random;

public class oi {
   private static final Random a = new Random();

   public static void a(adm var0, cj var1, og var2) {
      a(snowman, (double)snowman.n(), (double)snowman.o(), (double)snowman.p(), snowman);
   }

   public static void a(adm var0, pk var1, og var2) {
      a(snowman, snowman.s, snowman.t, snowman.u, snowman);
   }

   private static void a(adm var0, double var1, double var3, double var5, og var7) {
      for (int snowman = 0; snowman < snowman.o_(); snowman++) {
         zx snowmanx = snowman.a(snowman);
         if (snowmanx != null) {
            a(snowman, snowman, snowman, snowman, snowmanx);
         }
      }
   }

   private static void a(adm var0, double var1, double var3, double var5, zx var7) {
      float snowman = a.nextFloat() * 0.8F + 0.1F;
      float snowmanx = a.nextFloat() * 0.8F + 0.1F;
      float snowmanxx = a.nextFloat() * 0.8F + 0.1F;

      while (snowman.b > 0) {
         int snowmanxxx = a.nextInt(21) + 10;
         if (snowmanxxx > snowman.b) {
            snowmanxxx = snowman.b;
         }

         snowman.b -= snowmanxxx;
         uz snowmanxxxx = new uz(snowman, snowman + snowman, snowman + snowmanx, snowman + snowmanxx, new zx(snowman.b(), snowmanxxx, snowman.i()));
         if (snowman.n()) {
            snowmanxxxx.l().d((dn)snowman.o().b());
         }

         float snowmanxxxxx = 0.05F;
         snowmanxxxx.v = a.nextGaussian() * snowmanxxxxx;
         snowmanxxxx.w = a.nextGaussian() * snowmanxxxxx + 0.2F;
         snowmanxxxx.x = a.nextGaussian() * snowmanxxxxx;
         snowman.d(snowmanxxxx);
      }
   }
}
