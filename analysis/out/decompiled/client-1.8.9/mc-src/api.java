import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class api extends aot {
   private static final Logger a = LogManager.getLogger();
   private static final String[] b = new String[]{"Skeleton", "Zombie", "Zombie", "Spider"};
   private static final List<ob> c = Lists.newArrayList(
      new ob[]{
         new ob(zy.aA, 0, 1, 1, 10),
         new ob(zy.j, 0, 1, 4, 10),
         new ob(zy.P, 0, 1, 1, 10),
         new ob(zy.O, 0, 1, 4, 10),
         new ob(zy.H, 0, 1, 4, 10),
         new ob(zy.F, 0, 1, 4, 10),
         new ob(zy.aw, 0, 1, 1, 10),
         new ob(zy.ao, 0, 1, 1, 1),
         new ob(zy.aC, 0, 1, 4, 10),
         new ob(zy.cq, 0, 1, 1, 4),
         new ob(zy.cr, 0, 1, 1, 4),
         new ob(zy.co, 0, 1, 1, 10),
         new ob(zy.cl, 0, 1, 1, 2),
         new ob(zy.ck, 0, 1, 1, 5),
         new ob(zy.cm, 0, 1, 1, 1)
      }
   );

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = 3;
      int ☃x = ☃.nextInt(2) + 2;
      int ☃xx = -☃x - 1;
      int ☃xxx = ☃x + 1;
      int ☃xxxx = -1;
      int ☃xxxxx = 4;
      int ☃xxxxxx = ☃.nextInt(2) + 2;
      int ☃xxxxxxx = -☃xxxxxx - 1;
      int ☃xxxxxxxx = ☃xxxxxx + 1;
      int ☃xxxxxxxxx = 0;

      for (int ☃xxxxxxxxxx = ☃xx; ☃xxxxxxxxxx <= ☃xxx; ☃xxxxxxxxxx++) {
         for (int ☃xxxxxxxxxxx = -1; ☃xxxxxxxxxxx <= 4; ☃xxxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxxx = ☃xxxxxxx; ☃xxxxxxxxxxxx <= ☃xxxxxxxx; ☃xxxxxxxxxxxx++) {
               cj ☃xxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
               arm ☃xxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxx).c().t();
               boolean ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx.a();
               if (☃xxxxxxxxxxx == -1 && !☃xxxxxxxxxxxxxxx) {
                  return false;
               }

               if (☃xxxxxxxxxxx == 4 && !☃xxxxxxxxxxxxxxx) {
                  return false;
               }

               if ((☃xxxxxxxxxx == ☃xx || ☃xxxxxxxxxx == ☃xxx || ☃xxxxxxxxxxxx == ☃xxxxxxx || ☃xxxxxxxxxxxx == ☃xxxxxxxx)
                  && ☃xxxxxxxxxxx == 0
                  && ☃.d(☃xxxxxxxxxxxxx)
                  && ☃.d(☃xxxxxxxxxxxxx.a())) {
                  ☃xxxxxxxxx++;
               }
            }
         }
      }

      if (☃xxxxxxxxx >= 1 && ☃xxxxxxxxx <= 5) {
         for (int ☃xxxxxxxxxx = ☃xx; ☃xxxxxxxxxx <= ☃xxx; ☃xxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxx = 3; ☃xxxxxxxxxxx >= -1; ☃xxxxxxxxxxx--) {
               for (int ☃xxxxxxxxxxxx = ☃xxxxxxx; ☃xxxxxxxxxxxx <= ☃xxxxxxxx; ☃xxxxxxxxxxxx++) {
                  cj ☃xxxxxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
                  if (☃xxxxxxxxxx != ☃xx
                     && ☃xxxxxxxxxxx != -1
                     && ☃xxxxxxxxxxxx != ☃xxxxxxx
                     && ☃xxxxxxxxxx != ☃xxx
                     && ☃xxxxxxxxxxx != 4
                     && ☃xxxxxxxxxxxx != ☃xxxxxxxx) {
                     if (☃.p(☃xxxxxxxxxxxxxxxx).c() != afi.ae) {
                        ☃.g(☃xxxxxxxxxxxxxxxx);
                     }
                  } else if (☃xxxxxxxxxxxxxxxx.o() >= 0 && !☃.p(☃xxxxxxxxxxxxxxxx.b()).c().t().a()) {
                     ☃.g(☃xxxxxxxxxxxxxxxx);
                  } else if (☃.p(☃xxxxxxxxxxxxxxxx).c().t().a() && ☃.p(☃xxxxxxxxxxxxxxxx).c() != afi.ae) {
                     if (☃xxxxxxxxxxx == -1 && ☃.nextInt(4) != 0) {
                        ☃.a(☃xxxxxxxxxxxxxxxx, afi.Y.Q(), 2);
                     } else {
                        ☃.a(☃xxxxxxxxxxxxxxxx, afi.e.Q(), 2);
                     }
                  }
               }
            }
         }

         for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < 2; ☃xxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < 3; ☃xxxxxxxxxxx++) {
               int ☃xxxxxxxxxxxxxxxx = ☃.n() + ☃.nextInt(☃x * 2 + 1) - ☃x;
               int ☃xxxxxxxxxxxxxxxxx = ☃.o();
               int ☃xxxxxxxxxxxxxxxxxx = ☃.p() + ☃.nextInt(☃xxxxxx * 2 + 1) - ☃xxxxxx;
               cj ☃xxxxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
               if (☃.d(☃xxxxxxxxxxxxxxxxxxx)) {
                  int ☃xxxxxxxxxxxxxxxxxxxx = 0;

                  for (cq ☃xxxxxxxxxxxxxxxxxxxxx : cq.c.a) {
                     if (☃.p(☃xxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxxxx)).c().t().a()) {
                        ☃xxxxxxxxxxxxxxxxxxxx++;
                     }
                  }

                  if (☃xxxxxxxxxxxxxxxxxxxx == 1) {
                     ☃.a(☃xxxxxxxxxxxxxxxxxxx, afi.ae.f(☃, ☃xxxxxxxxxxxxxxxxxxx, afi.ae.Q()), 2);
                     List<ob> ☃xxxxxxxxxxxxxxxxxxxxxx = ob.a(c, zy.cd.b(☃));
                     akw ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃.s(☃xxxxxxxxxxxxxxxxxxx);
                     if (☃xxxxxxxxxxxxxxxxxxxxxxx instanceof aky) {
                        ob.a(☃, ☃xxxxxxxxxxxxxxxxxxxxxx, (aky)☃xxxxxxxxxxxxxxxxxxxxxxx, 8);
                     }
                     break;
                  }
               }
            }
         }

         ☃.a(☃, afi.ac.Q(), 2);
         akw ☃xxxxxxxxxx = ☃.s(☃);
         if (☃xxxxxxxxxx instanceof all) {
            ((all)☃xxxxxxxxxx).b().a(this.a(☃));
         } else {
            a.error("Failed to fetch mob spawner entity at (" + ☃.n() + ", " + ☃.o() + ", " + ☃.p() + ")");
         }

         return true;
      } else {
         return false;
      }
   }

   private String a(Random var1) {
      return b[☃.nextInt(b.length)];
   }
}
