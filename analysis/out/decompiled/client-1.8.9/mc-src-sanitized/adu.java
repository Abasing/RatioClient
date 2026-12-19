import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class adu {
   private final le a;
   private final Random b;
   private final nq<adu.a> c = new nq<>();
   private final List<Long> d = Lists.newArrayList();

   public adu(le var1) {
      this.a = snowman;
      this.b = new Random(snowman.J());
   }

   public void a(pk var1, float var2) {
      if (this.a.t.q() != 1) {
         if (!this.b(snowman, snowman)) {
            this.a(snowman);
            this.b(snowman, snowman);
         }
      } else {
         int snowman = ns.c(snowman.s);
         int snowmanx = ns.c(snowman.t) - 1;
         int snowmanxx = ns.c(snowman.u);
         int snowmanxxx = 1;
         int snowmanxxxx = 0;

         for (int snowmanxxxxx = -2; snowmanxxxxx <= 2; snowmanxxxxx++) {
            for (int snowmanxxxxxx = -2; snowmanxxxxxx <= 2; snowmanxxxxxx++) {
               for (int snowmanxxxxxxx = -1; snowmanxxxxxxx < 3; snowmanxxxxxxx++) {
                  int snowmanxxxxxxxx = snowman + snowmanxxxxxx * snowmanxxx + snowmanxxxxx * snowmanxxxx;
                  int snowmanxxxxxxxxx = snowmanx + snowmanxxxxxxx;
                  int snowmanxxxxxxxxxx = snowmanxx + snowmanxxxxxx * snowmanxxxx - snowmanxxxxx * snowmanxxx;
                  boolean snowmanxxxxxxxxxxx = snowmanxxxxxxx < 0;
                  this.a.a(new cj(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx), snowmanxxxxxxxxxxx ? afi.Z.Q() : afi.a.Q());
               }
            }
         }

         snowman.b(snowman, snowmanx, snowmanxx, snowman.y, 0.0F);
         snowman.v = snowman.w = snowman.x = 0.0;
      }
   }

   public boolean b(pk var1, float var2) {
      int snowman = 128;
      double snowmanx = -1.0;
      int snowmanxx = ns.c(snowman.s);
      int snowmanxxx = ns.c(snowman.u);
      boolean snowmanxxxx = true;
      cj snowmanxxxxx = cj.a;
      long snowmanxxxxxx = adg.a(snowmanxx, snowmanxxx);
      if (this.c.b(snowmanxxxxxx)) {
         adu.a snowmanxxxxxxx = this.c.a(snowmanxxxxxx);
         snowmanx = 0.0;
         snowmanxxxxx = snowmanxxxxxxx;
         snowmanxxxxxxx.c = this.a.K();
         snowmanxxxx = false;
      } else {
         cj snowmanxxxxxxx = new cj(snowman);

         for (int snowmanxxxxxxxx = -128; snowmanxxxxxxxx <= 128; snowmanxxxxxxxx++) {
            for (int snowmanxxxxxxxxx = -128; snowmanxxxxxxxxx <= 128; snowmanxxxxxxxxx++) {
               cj snowmanxxxxxxxxxx = snowmanxxxxxxx.a(snowmanxxxxxxxx, this.a.V() - 1 - snowmanxxxxxxx.o(), snowmanxxxxxxxxx);

               while (snowmanxxxxxxxxxx.o() >= 0) {
                  cj snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.b();
                  if (this.a.p(snowmanxxxxxxxxxx).c() == afi.aY) {
                     while (this.a.p(snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.b()).c() == afi.aY) {
                        snowmanxxxxxxxxxx = snowmanxxxxxxxxxxx;
                     }

                     double snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.i(snowmanxxxxxxx);
                     if (snowmanx < 0.0 || snowmanxxxxxxxxxxxx < snowmanx) {
                        snowmanx = snowmanxxxxxxxxxxxx;
                        snowmanxxxxx = snowmanxxxxxxxxxx;
                     }
                  }

                  snowmanxxxxxxxxxx = snowmanxxxxxxxxxxx;
               }
            }
         }
      }

      if (snowmanx >= 0.0) {
         if (snowmanxxxx) {
            this.c.a(snowmanxxxxxx, new adu.a(snowmanxxxxx, this.a.K()));
            this.d.add(snowmanxxxxxx);
         }

         double snowmanxxxxxxx = snowmanxxxxx.n() + 0.5;
         double snowmanxxxxxxxx = snowmanxxxxx.o() + 0.5;
         double snowmanxxxxxxxxx = snowmanxxxxx.p() + 0.5;
         amd.b snowmanxxxxxxxxxx = afi.aY.f(this.a, snowmanxxxxx);
         boolean snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.b().e().c() == cq.b.b;
         double snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.b().k() == cq.a.a ? snowmanxxxxxxxxxx.a().p() : snowmanxxxxxxxxxx.a().n();
         snowmanxxxxxxxx = snowmanxxxxxxxxxx.a().o() + 1 - snowman.aG().b * snowmanxxxxxxxxxx.e();
         if (snowmanxxxxxxxxxxx) {
            snowmanxxxxxxxxxxxx++;
         }

         if (snowmanxxxxxxxxxx.b().k() == cq.a.a) {
            snowmanxxxxxxxxx = snowmanxxxxxxxxxxxx + (1.0 - snowman.aG().a) * snowmanxxxxxxxxxx.d() * snowmanxxxxxxxxxx.b().e().c().a();
         } else {
            snowmanxxxxxxx = snowmanxxxxxxxxxxxx + (1.0 - snowman.aG().a) * snowmanxxxxxxxxxx.d() * snowmanxxxxxxxxxx.b().e().c().a();
         }

         float snowmanxxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxxxxx = 0.0F;
         if (snowmanxxxxxxxxxx.b().d() == snowman.aH()) {
            snowmanxxxxxxxxxxxxx = 1.0F;
            snowmanxxxxxxxxxxxxxx = 1.0F;
         } else if (snowmanxxxxxxxxxx.b().d() == snowman.aH().d()) {
            snowmanxxxxxxxxxxxxx = -1.0F;
            snowmanxxxxxxxxxxxxxx = -1.0F;
         } else if (snowmanxxxxxxxxxx.b().d() == snowman.aH().e()) {
            snowmanxxxxxxxxxxxxxxx = 1.0F;
            snowmanxxxxxxxxxxxxxxxx = -1.0F;
         } else {
            snowmanxxxxxxxxxxxxxxx = -1.0F;
            snowmanxxxxxxxxxxxxxxxx = 1.0F;
         }

         double snowmanxxxxxxxxxxxxxxxxx = snowman.v;
         double snowmanxxxxxxxxxxxxxxxxxx = snowman.x;
         snowman.v = snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
         snowman.x = snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
         snowman.y = snowman - snowman.aH().d().b() * 90 + snowmanxxxxxxxxxx.b().b() * 90;
         snowman.b(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman.y, snowman.z);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(pk var1) {
      int snowman = 16;
      double snowmanx = -1.0;
      int snowmanxx = ns.c(snowman.s);
      int snowmanxxx = ns.c(snowman.t);
      int snowmanxxxx = ns.c(snowman.u);
      int snowmanxxxxx = snowmanxx;
      int snowmanxxxxxx = snowmanxxx;
      int snowmanxxxxxxx = snowmanxxxx;
      int snowmanxxxxxxxx = 0;
      int snowmanxxxxxxxxx = this.b.nextInt(4);
      cj.a snowmanxxxxxxxxxx = new cj.a();

      for (int snowmanxxxxxxxxxxx = snowmanxx - snowman; snowmanxxxxxxxxxxx <= snowmanxx + snowman; snowmanxxxxxxxxxxx++) {
         double snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx + 0.5 - snowman.s;

         for (int snowmanxxxxxxxxxxxxx = snowmanxxxx - snowman; snowmanxxxxxxxxxxxxx <= snowmanxxxx + snowman; snowmanxxxxxxxxxxxxx++) {
            double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + 0.5 - snowman.u;

            label296:
            for (int snowmanxxxxxxxxxxxxxxx = this.a.V() - 1; snowmanxxxxxxxxxxxxxxx >= 0; snowmanxxxxxxxxxxxxxxx--) {
               if (this.a.d(snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx))) {
                  while (snowmanxxxxxxxxxxxxxxx > 0 && this.a.d(snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx - 1, snowmanxxxxxxxxxxxxx))) {
                     snowmanxxxxxxxxxxxxxxx--;
                  }

                  for (int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx; snowmanxxxxxxxxxxxxxxxx < snowmanxxxxxxxxx + 4; snowmanxxxxxxxxxxxxxxxx++) {
                     int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx % 2;
                     int snowmanxxxxxxxxxxxxxxxxxx = 1 - snowmanxxxxxxxxxxxxxxxxx;
                     if (snowmanxxxxxxxxxxxxxxxx % 4 >= 2) {
                        snowmanxxxxxxxxxxxxxxxxx = -snowmanxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxx = -snowmanxxxxxxxxxxxxxxxxxx;
                     }

                     for (int snowmanxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxx < 3; snowmanxxxxxxxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxx++) {
                           for (int snowmanxxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxx++) {
                              int snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx
                                 + (snowmanxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxx
                                 + snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx;
                              int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxx;
                              int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx
                                 + (snowmanxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxxx
                                 - snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx;
                              snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx);
                              if (snowmanxxxxxxxxxxxxxxxxxxxxx < 0 && !this.a.p(snowmanxxxxxxxxxx).c().t().a() || snowmanxxxxxxxxxxxxxxxxxxxxx >= 0 && !this.a.d(snowmanxxxxxxxxxx)) {
                                 continue label296;
                              }
                           }
                        }
                     }

                     double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx + 0.5 - snowman.t;
                     double snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx
                        + snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx
                        + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
                     if (snowmanx < 0.0 || snowmanxxxxxxxxxxxxxxxxxxxx < snowmanx) {
                        snowmanx = snowmanxxxxxxxxxxxxxxxxxxxx;
                        snowmanxxxxx = snowmanxxxxxxxxxxx;
                        snowmanxxxxxx = snowmanxxxxxxxxxxxxxxx;
                        snowmanxxxxxxx = snowmanxxxxxxxxxxxxx;
                        snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxx % 4;
                     }
                  }
               }
            }
         }
      }

      if (snowmanx < 0.0) {
         for (int snowmanxxxxxxxxxxx = snowmanxx - snowman; snowmanxxxxxxxxxxx <= snowmanxx + snowman; snowmanxxxxxxxxxxx++) {
            double snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx + 0.5 - snowman.s;

            for (int snowmanxxxxxxxxxxxxx = snowmanxxxx - snowman; snowmanxxxxxxxxxxxxx <= snowmanxxxx + snowman; snowmanxxxxxxxxxxxxx++) {
               double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + 0.5 - snowman.u;

               label233:
               for (int snowmanxxxxxxxxxxxxxxxx = this.a.V() - 1; snowmanxxxxxxxxxxxxxxxx >= 0; snowmanxxxxxxxxxxxxxxxx--) {
                  if (this.a.d(snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx))) {
                     while (snowmanxxxxxxxxxxxxxxxx > 0 && this.a.d(snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx - 1, snowmanxxxxxxxxxxxxx))) {
                        snowmanxxxxxxxxxxxxxxxx--;
                     }

                     for (int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxx + 2; snowmanxxxxxxxxxxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx % 2;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxx = 1 - snowmanxxxxxxxxxxxxxxxxxxxx;

                        for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                           for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxx++) {
                              int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxxxxx;
                              int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxx;
                              int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxxxxxxx;
                              snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                              if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 0 && !this.a.p(snowmanxxxxxxxxxx).c().t().a()
                                 || snowmanxxxxxxxxxxxxxxxxxxxxxxxx >= 0 && !this.a.d(snowmanxxxxxxxxxx)) {
                                 continue label233;
                              }
                           }
                        }

                        double snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + 0.5 - snowman.t;
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx
                           + snowmanxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxx
                           + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
                        if (snowmanx < 0.0 || snowmanxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanx) {
                           snowmanx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
                           snowmanxxxxx = snowmanxxxxxxxxxxx;
                           snowmanxxxxxx = snowmanxxxxxxxxxxxxxxxx;
                           snowmanxxxxxxx = snowmanxxxxxxxxxxxxx;
                           snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx % 2;
                        }
                     }
                  }
               }
            }
         }
      }

      int snowmanxxxxxxxxxxx = snowmanxxxxx;
      int snowmanxxxxxxxxxxxx = snowmanxxxxxx;
      int snowmanxxxxxxxxxxxxx = snowmanxxxxxxx;
      int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxx % 2;
      int snowmanxxxxxxxxxxxxxxxxxxx = 1 - snowmanxxxxxxxxxxxxxx;
      if (snowmanxxxxxxxx % 4 >= 2) {
         snowmanxxxxxxxxxxxxxx = -snowmanxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxxxxxxxxxx = -snowmanxxxxxxxxxxxxxxxxxxx;
      }

      if (snowmanx < 0.0) {
         snowmanxxxxxx = ns.a(snowmanxxxxxx, 70, this.a.V() - 10);
         snowmanxxxxxxxxxxxx = snowmanxxxxxx;

         for (int snowmanxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = 1; snowmanxxxxxxxxxxxxxxxxxxxxxx < 3; snowmanxxxxxxxxxxxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 3; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxx
                     + snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx;
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxx;
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx
                     + (snowmanxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxxxx
                     - snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
                  boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx < 0;
                  this.a
                     .a(
                        new cj(snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx),
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx ? afi.Z.Q() : afi.a.Q()
                     );
               }
            }
         }
      }

      alz snowmanxxxxxxxxxxxxxxxxxxxx = afi.aY.Q().a(aip.a, snowmanxxxxxxxxxxxxxx != 0 ? cq.a.a : cq.a.c);

      for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxx++) {
         for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxx;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxxxx;
               boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx == 0
                  || snowmanxxxxxxxxxxxxxxxxxxxxxxx == 3
                  || snowmanxxxxxxxxxxxxxxxxxxxxxxxxx == -1
                  || snowmanxxxxxxxxxxxxxxxxxxxxxxxxx == 3;
               this.a
                  .a(
                     new cj(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx),
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx ? afi.Z.Q() : snowmanxxxxxxxxxxxxxxxxxxxx,
                     2
                  );
            }
         }

         for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxx;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + (snowmanxxxxxxxxxxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxxxxxx;
               cj snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               this.a.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, this.a.p(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx).c());
            }
         }
      }

      return true;
   }

   public void a(long var1) {
      if (snowman % 100L == 0L) {
         Iterator<Long> snowman = this.d.iterator();
         long snowmanx = snowman - 300L;

         while (snowman.hasNext()) {
            Long snowmanxx = snowman.next();
            adu.a snowmanxxx = this.c.a(snowmanxx);
            if (snowmanxxx == null || snowmanxxx.c < snowmanx) {
               snowman.remove();
               this.c.d(snowmanxx);
            }
         }
      }
   }

   public class a extends cj {
      public long c;

      public a(cj var2, long var3) {
         super(snowman.n(), snowman.o(), snowman.p());
         this.c = snowman;
      }
   }
}
