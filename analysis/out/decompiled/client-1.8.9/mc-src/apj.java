import com.google.common.base.Predicate;
import java.util.Random;

public class apj extends aot {
   private final alz a;
   private final int b;
   private final Predicate<alz> c;

   public apj(alz var1, int var2) {
      this(☃, ☃, amg.a(afi.b));
   }

   public apj(alz var1, int var2, Predicate<alz> var3) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      float ☃ = ☃.nextFloat() * (float) Math.PI;
      double ☃x = ☃.n() + 8 + ns.a(☃) * this.b / 8.0F;
      double ☃xx = ☃.n() + 8 - ns.a(☃) * this.b / 8.0F;
      double ☃xxx = ☃.p() + 8 + ns.b(☃) * this.b / 8.0F;
      double ☃xxxx = ☃.p() + 8 - ns.b(☃) * this.b / 8.0F;
      double ☃xxxxx = ☃.o() + ☃.nextInt(3) - 2;
      double ☃xxxxxx = ☃.o() + ☃.nextInt(3) - 2;

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < this.b; ☃xxxxxxx++) {
         float ☃xxxxxxxx = (float)☃xxxxxxx / this.b;
         double ☃xxxxxxxxx = ☃x + (☃xx - ☃x) * ☃xxxxxxxx;
         double ☃xxxxxxxxxx = ☃xxxxx + (☃xxxxxx - ☃xxxxx) * ☃xxxxxxxx;
         double ☃xxxxxxxxxxx = ☃xxx + (☃xxxx - ☃xxx) * ☃xxxxxxxx;
         double ☃xxxxxxxxxxxx = ☃.nextDouble() * this.b / 16.0;
         double ☃xxxxxxxxxxxxx = (ns.a((float) Math.PI * ☃xxxxxxxx) + 1.0F) * ☃xxxxxxxxxxxx + 1.0;
         double ☃xxxxxxxxxxxxxx = (ns.a((float) Math.PI * ☃xxxxxxxx) + 1.0F) * ☃xxxxxxxxxxxx + 1.0;
         int ☃xxxxxxxxxxxxxxx = ns.c(☃xxxxxxxxx - ☃xxxxxxxxxxxxx / 2.0);
         int ☃xxxxxxxxxxxxxxxx = ns.c(☃xxxxxxxxxx - ☃xxxxxxxxxxxxxx / 2.0);
         int ☃xxxxxxxxxxxxxxxxx = ns.c(☃xxxxxxxxxxx - ☃xxxxxxxxxxxxx / 2.0);
         int ☃xxxxxxxxxxxxxxxxxx = ns.c(☃xxxxxxxxx + ☃xxxxxxxxxxxxx / 2.0);
         int ☃xxxxxxxxxxxxxxxxxxx = ns.c(☃xxxxxxxxxx + ☃xxxxxxxxxxxxxx / 2.0);
         int ☃xxxxxxxxxxxxxxxxxxxx = ns.c(☃xxxxxxxxxxx + ☃xxxxxxxxxxxxx / 2.0);

         for (int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxx <= ☃xxxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxx++) {
            double ☃xxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxx + 0.5 - ☃xxxxxxxxx) / (☃xxxxxxxxxxxxx / 2.0);
            if (☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx < 1.0) {
               for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxx <= ☃xxxxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                  double ☃xxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxx + 0.5 - ☃xxxxxxxxxx) / (☃xxxxxxxxxxxxxx / 2.0);
                  if (☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxx < 1.0) {
                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxx <= ☃xxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxx + 0.5 - ☃xxxxxxxxxxx) / (☃xxxxxxxxxxxxx / 2.0);
                        if (☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx
                              + ☃xxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxx
                              + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                           < 1.0) {
                           cj ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx);
                           if (this.c.apply(☃.p(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx))) {
                              ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, this.a, 2);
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
