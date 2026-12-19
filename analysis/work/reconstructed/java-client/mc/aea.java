package mc;
import net.badlion.a.aQG;

public class aea {
   private static final aea.a a = new aea$1();
   private static final aea.a b = new aea$2();
   private static final aea.a c = new aea$3();

   private static int a(adq var0, cj var1, aea.a var2) {
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      cj.a var6 = aQG.av(0, 0, 0);
      int var7 = var1.n();
      int var8 = var1.o();
      int var9 = var1.p();
      int var10 = var7 - 1;

      for (int var11 = var7 + 1; var10 <= var11; var10++) {
         int var12 = var9 - 1;

         for (int var13 = var9 + 1; var12 <= var13; var12++) {
            var6.c(var10, var8, var12);
            int var14 = var2.a(var0.b(var6), var6);
            var3 += (var14 & 0xFF0000) >> 16;
            var4 += (var14 & 0xFF00) >> 8;
            var5 += var14 & 0xFF;
         }
      }

      return (var3 / 9 & 0xFF) << 16 | (var4 / 9 & 0xFF) << 8 | var5 / 9 & 0xFF;
   }

   public static int a(adq var0, cj var1) {
      return a(var0, var1, a);
   }

   public static int b(adq var0, cj var1) {
      return a(var0, var1, b);
   }

   public static int c(adq var0, cj var1) {
      return a(var0, var1, c);
   }

   interface a {
      int a(ady var1, cj var2);
   }
}
