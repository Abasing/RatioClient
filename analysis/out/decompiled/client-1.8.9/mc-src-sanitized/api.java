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
      int snowman = 3;
      int snowmanx = snowman.nextInt(2) + 2;
      int snowmanxx = -snowmanx - 1;
      int snowmanxxx = snowmanx + 1;
      int snowmanxxxx = -1;
      int snowmanxxxxx = 4;
      int snowmanxxxxxx = snowman.nextInt(2) + 2;
      int snowmanxxxxxxx = -snowmanxxxxxx - 1;
      int snowmanxxxxxxxx = snowmanxxxxxx + 1;
      int snowmanxxxxxxxxx = 0;

      for (int snowmanxxxxxxxxxx = snowmanxx; snowmanxxxxxxxxxx <= snowmanxxx; snowmanxxxxxxxxxx++) {
         for (int snowmanxxxxxxxxxxx = -1; snowmanxxxxxxxxxxx <= 4; snowmanxxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxxx = snowmanxxxxxxx; snowmanxxxxxxxxxxxx <= snowmanxxxxxxxx; snowmanxxxxxxxxxxxx++) {
               cj snowmanxxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
               arm snowmanxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxx).c().t();
               boolean snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx.a();
               if (snowmanxxxxxxxxxxx == -1 && !snowmanxxxxxxxxxxxxxxx) {
                  return false;
               }

               if (snowmanxxxxxxxxxxx == 4 && !snowmanxxxxxxxxxxxxxxx) {
                  return false;
               }

               if ((snowmanxxxxxxxxxx == snowmanxx || snowmanxxxxxxxxxx == snowmanxxx || snowmanxxxxxxxxxxxx == snowmanxxxxxxx || snowmanxxxxxxxxxxxx == snowmanxxxxxxxx)
                  && snowmanxxxxxxxxxxx == 0
                  && snowman.d(snowmanxxxxxxxxxxxxx)
                  && snowman.d(snowmanxxxxxxxxxxxxx.a())) {
                  snowmanxxxxxxxxx++;
               }
            }
         }
      }

      if (snowmanxxxxxxxxx >= 1 && snowmanxxxxxxxxx <= 5) {
         for (int snowmanxxxxxxxxxx = snowmanxx; snowmanxxxxxxxxxx <= snowmanxxx; snowmanxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxx = 3; snowmanxxxxxxxxxxx >= -1; snowmanxxxxxxxxxxx--) {
               for (int snowmanxxxxxxxxxxxx = snowmanxxxxxxx; snowmanxxxxxxxxxxxx <= snowmanxxxxxxxx; snowmanxxxxxxxxxxxx++) {
                  cj snowmanxxxxxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxx != snowmanxx
                     && snowmanxxxxxxxxxxx != -1
                     && snowmanxxxxxxxxxxxx != snowmanxxxxxxx
                     && snowmanxxxxxxxxxx != snowmanxxx
                     && snowmanxxxxxxxxxxx != 4
                     && snowmanxxxxxxxxxxxx != snowmanxxxxxxxx) {
                     if (snowman.p(snowmanxxxxxxxxxxxxxxxx).c() != afi.ae) {
                        snowman.g(snowmanxxxxxxxxxxxxxxxx);
                     }
                  } else if (snowmanxxxxxxxxxxxxxxxx.o() >= 0 && !snowman.p(snowmanxxxxxxxxxxxxxxxx.b()).c().t().a()) {
                     snowman.g(snowmanxxxxxxxxxxxxxxxx);
                  } else if (snowman.p(snowmanxxxxxxxxxxxxxxxx).c().t().a() && snowman.p(snowmanxxxxxxxxxxxxxxxx).c() != afi.ae) {
                     if (snowmanxxxxxxxxxxx == -1 && snowman.nextInt(4) != 0) {
                        snowman.a(snowmanxxxxxxxxxxxxxxxx, afi.Y.Q(), 2);
                     } else {
                        snowman.a(snowmanxxxxxxxxxxxxxxxx, afi.e.Q(), 2);
                     }
                  }
               }
            }
         }

         for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < 2; snowmanxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < 3; snowmanxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxxx = snowman.n() + snowman.nextInt(snowmanx * 2 + 1) - snowmanx;
               int snowmanxxxxxxxxxxxxxxxxx = snowman.o();
               int snowmanxxxxxxxxxxxxxxxxxx = snowman.p() + snowman.nextInt(snowmanxxxxxx * 2 + 1) - snowmanxxxxxx;
               cj snowmanxxxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
               if (snowman.d(snowmanxxxxxxxxxxxxxxxxxxx)) {
                  int snowmanxxxxxxxxxxxxxxxxxxxx = 0;

                  for (cq snowmanxxxxxxxxxxxxxxxxxxxxx : cq.c.a) {
                     if (snowman.p(snowmanxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxxxx)).c().t().a()) {
                        snowmanxxxxxxxxxxxxxxxxxxxx++;
                     }
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxx == 1) {
                     snowman.a(snowmanxxxxxxxxxxxxxxxxxxx, afi.ae.f(snowman, snowmanxxxxxxxxxxxxxxxxxxx, afi.ae.Q()), 2);
                     List<ob> snowmanxxxxxxxxxxxxxxxxxxxxxx = ob.a(c, zy.cd.b(snowman));
                     akw snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowman.s(snowmanxxxxxxxxxxxxxxxxxxx);
                     if (snowmanxxxxxxxxxxxxxxxxxxxxxxx instanceof aky) {
                        ob.a(snowman, snowmanxxxxxxxxxxxxxxxxxxxxxx, (aky)snowmanxxxxxxxxxxxxxxxxxxxxxxx, 8);
                     }
                     break;
                  }
               }
            }
         }

         snowman.a(snowman, afi.ac.Q(), 2);
         akw snowmanxxxxxxxxxx = snowman.s(snowman);
         if (snowmanxxxxxxxxxx instanceof all) {
            ((all)snowmanxxxxxxxxxx).b().a(this.a(snowman));
         } else {
            a.error("Failed to fetch mob spawner entity at (" + snowman.n() + ", " + snowman.o() + ", " + snowman.p() + ")");
         }

         return true;
      } else {
         return false;
      }
   }

   private String a(Random var1) {
      return b[snowman.nextInt(b.length)];
   }
}
