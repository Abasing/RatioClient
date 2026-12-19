import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ob extends oa.a {
   private zx b;
   private int c;
   private int d;

   public ob(zw var1, int var2, int var3, int var4, int var5) {
      super(☃);
      this.b = new zx(☃, 1, ☃);
      this.c = ☃;
      this.d = ☃;
   }

   public ob(zx var1, int var2, int var3, int var4) {
      super(☃);
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   public static void a(Random var0, List<ob> var1, og var2, int var3) {
      for (int ☃ = 0; ☃ < ☃; ☃++) {
         ob ☃x = oa.a(☃, ☃);
         int ☃xx = ☃x.c + ☃.nextInt(☃x.d - ☃x.c + 1);
         if (☃x.b.c() >= ☃xx) {
            zx ☃xxx = ☃x.b.k();
            ☃xxx.b = ☃xx;
            ☃.a(☃.nextInt(☃.o_()), ☃xxx);
         } else {
            for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
               zx ☃xxxx = ☃x.b.k();
               ☃xxxx.b = 1;
               ☃.a(☃.nextInt(☃.o_()), ☃xxxx);
            }
         }
      }
   }

   public static void a(Random var0, List<ob> var1, alc var2, int var3) {
      for (int ☃ = 0; ☃ < ☃; ☃++) {
         ob ☃x = oa.a(☃, ☃);
         int ☃xx = ☃x.c + ☃.nextInt(☃x.d - ☃x.c + 1);
         if (☃x.b.c() >= ☃xx) {
            zx ☃xxx = ☃x.b.k();
            ☃xxx.b = ☃xx;
            ☃.a(☃.nextInt(☃.o_()), ☃xxx);
         } else {
            for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
               zx ☃xxxx = ☃x.b.k();
               ☃xxxx.b = 1;
               ☃.a(☃.nextInt(☃.o_()), ☃xxxx);
            }
         }
      }
   }

   public static List<ob> a(List<ob> var0, ob... var1) {
      List<ob> ☃ = Lists.newArrayList(☃);
      Collections.addAll(☃, ☃);
      return ☃;
   }
}
