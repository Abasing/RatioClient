public class aea {
   private static final aea.a a = new aea.a() {
      @Override
      public int a(ady var1, cj var2) {
         return ☃.b(☃);
      }
   };
   private static final aea.a b = new aea.a() {
      @Override
      public int a(ady var1, cj var2) {
         return ☃.c(☃);
      }
   };
   private static final aea.a c = new aea.a() {
      @Override
      public int a(ady var1, cj var2) {
         return ☃.ar;
      }
   };

   private static int a(adq var0, cj var1, aea.a var2) {
      int ☃ = 0;
      int ☃x = 0;
      int ☃xx = 0;

      for (cj.a ☃xxx : cj.b(☃.a(-1, 0, -1), ☃.a(1, 0, 1))) {
         int ☃xxxx = ☃.a(☃.b(☃xxx), ☃xxx);
         ☃ += (☃xxxx & 0xFF0000) >> 16;
         ☃x += (☃xxxx & 0xFF00) >> 8;
         ☃xx += ☃xxxx & 0xFF;
      }

      return (☃ / 9 & 0xFF) << 16 | (☃x / 9 & 0xFF) << 8 | ☃xx / 9 & 0xFF;
   }

   public static int a(adq var0, cj var1) {
      return a(☃, ☃, a);
   }

   public static int b(adq var0, cj var1) {
      return a(☃, ☃, b);
   }

   public static int c(adq var0, cj var1) {
      return a(☃, ☃, c);
   }

   interface a {
      int a(ady var1, cj var2);
   }
}
