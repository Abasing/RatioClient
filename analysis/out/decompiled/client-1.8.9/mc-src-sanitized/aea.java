public class aea {
   private static final aea.a a = new aea.a() {
      @Override
      public int a(ady var1, cj var2) {
         return snowman.b(snowman);
      }
   };
   private static final aea.a b = new aea.a() {
      @Override
      public int a(ady var1, cj var2) {
         return snowman.c(snowman);
      }
   };
   private static final aea.a c = new aea.a() {
      @Override
      public int a(ady var1, cj var2) {
         return snowman.ar;
      }
   };

   private static int a(adq var0, cj var1, aea.a var2) {
      int snowman = 0;
      int snowmanx = 0;
      int snowmanxx = 0;

      for (cj.a snowmanxxx : cj.b(snowman.a(-1, 0, -1), snowman.a(1, 0, 1))) {
         int snowmanxxxx = snowman.a(snowman.b(snowmanxxx), snowmanxxx);
         snowman += (snowmanxxxx & 0xFF0000) >> 16;
         snowmanx += (snowmanxxxx & 0xFF00) >> 8;
         snowmanxx += snowmanxxxx & 0xFF;
      }

      return (snowman / 9 & 0xFF) << 16 | (snowmanx / 9 & 0xFF) << 8 | snowmanxx / 9 & 0xFF;
   }

   public static int a(adq var0, cj var1) {
      return a(snowman, snowman, a);
   }

   public static int b(adq var0, cj var1) {
      return a(snowman, snowman, b);
   }

   public static int c(adq var0, cj var1) {
      return a(snowman, snowman, c);
   }

   interface a {
      int a(ady var1, cj var2);
   }
}
