import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ob extends oa.a {
   private zx b;
   private int c;
   private int d;

   public ob(zw var1, int var2, int var3, int var4, int var5) {
      super(snowman);
      this.b = new zx(snowman, 1, snowman);
      this.c = snowman;
      this.d = snowman;
   }

   public ob(zx var1, int var2, int var3, int var4) {
      super(snowman);
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   public static void a(Random var0, List<ob> var1, og var2, int var3) {
      for (int snowman = 0; snowman < snowman; snowman++) {
         ob snowmanx = oa.a(snowman, snowman);
         int snowmanxx = snowmanx.c + snowman.nextInt(snowmanx.d - snowmanx.c + 1);
         if (snowmanx.b.c() >= snowmanxx) {
            zx snowmanxxx = snowmanx.b.k();
            snowmanxxx.b = snowmanxx;
            snowman.a(snowman.nextInt(snowman.o_()), snowmanxxx);
         } else {
            for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
               zx snowmanxxxx = snowmanx.b.k();
               snowmanxxxx.b = 1;
               snowman.a(snowman.nextInt(snowman.o_()), snowmanxxxx);
            }
         }
      }
   }

   public static void a(Random var0, List<ob> var1, alc var2, int var3) {
      for (int snowman = 0; snowman < snowman; snowman++) {
         ob snowmanx = oa.a(snowman, snowman);
         int snowmanxx = snowmanx.c + snowman.nextInt(snowmanx.d - snowmanx.c + 1);
         if (snowmanx.b.c() >= snowmanxx) {
            zx snowmanxxx = snowmanx.b.k();
            snowmanxxx.b = snowmanxx;
            snowman.a(snowman.nextInt(snowman.o_()), snowmanxxx);
         } else {
            for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
               zx snowmanxxxx = snowmanx.b.k();
               snowmanxxxx.b = 1;
               snowman.a(snowman.nextInt(snowman.o_()), snowmanxxxx);
            }
         }
      }
   }

   public static List<ob> a(List<ob> var0, ob... var1) {
      List<ob> snowman = Lists.newArrayList(snowman);
      Collections.addAll(snowman, snowman);
      return snowman;
   }
}
