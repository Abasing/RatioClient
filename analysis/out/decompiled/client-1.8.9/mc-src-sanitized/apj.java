import com.google.common.base.Predicate;
import java.util.Random;

public class apj extends aot {
   private final alz a;
   private final int b;
   private final Predicate<alz> c;

   public apj(alz var1, int var2) {
      this(snowman, snowman, amg.a(afi.b));
   }

   public apj(alz var1, int var2, Predicate<alz> var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      float snowman = snowman.nextFloat() * (float) Math.PI;
      double snowmanx = snowman.n() + 8 + ns.a(snowman) * this.b / 8.0F;
      double snowmanxx = snowman.n() + 8 - ns.a(snowman) * this.b / 8.0F;
      double snowmanxxx = snowman.p() + 8 + ns.b(snowman) * this.b / 8.0F;
      double snowmanxxxx = snowman.p() + 8 - ns.b(snowman) * this.b / 8.0F;
      double snowmanxxxxx = snowman.o() + snowman.nextInt(3) - 2;
      double snowmanxxxxxx = snowman.o() + snowman.nextInt(3) - 2;

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < this.b; snowmanxxxxxxx++) {
         float snowmanxxxxxxxx = (float)snowmanxxxxxxx / this.b;
         double snowmanxxxxxxxxx = snowmanx + (snowmanxx - snowmanx) * snowmanxxxxxxxx;
         double snowmanxxxxxxxxxx = snowmanxxxxx + (snowmanxxxxxx - snowmanxxxxx) * snowmanxxxxxxxx;
         double snowmanxxxxxxxxxxx = snowmanxxx + (snowmanxxxx - snowmanxxx) * snowmanxxxxxxxx;
         double snowmanxxxxxxxxxxxx = snowman.nextDouble() * this.b / 16.0;
         double snowmanxxxxxxxxxxxxx = (ns.a((float) Math.PI * snowmanxxxxxxxx) + 1.0F) * snowmanxxxxxxxxxxxx + 1.0;
         double snowmanxxxxxxxxxxxxxx = (ns.a((float) Math.PI * snowmanxxxxxxxx) + 1.0F) * snowmanxxxxxxxxxxxx + 1.0;
         int snowmanxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxx - snowmanxxxxxxxxxxxxx / 2.0);
         int snowmanxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxxx / 2.0);
         int snowmanxxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxx / 2.0);
         int snowmanxxxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxx / 2.0);
         int snowmanxxxxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxx / 2.0);
         int snowmanxxxxxxxxxxxxxxxxxxxx = ns.c(snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxx / 2.0);

         for (int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxx <= snowmanxxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxx++) {
            double snowmanxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxx + 0.5 - snowmanxxxxxxxxx) / (snowmanxxxxxxxxxxxxx / 2.0);
            if (snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx < 1.0) {
               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxxxx <= snowmanxxxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxx + 0.5 - snowmanxxxxxxxxxx) / (snowmanxxxxxxxxxxxxxx / 2.0);
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 1.0) {
                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxx <= snowmanxxxxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5 - snowmanxxxxxxxxxxx) / (snowmanxxxxxxxxxxxxx / 2.0);
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx
                              + snowmanxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxx
                              + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                           < 1.0) {
                           cj snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx);
                           if (this.c.apply(snowman.p(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx))) {
                              snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, this.a, 2);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
