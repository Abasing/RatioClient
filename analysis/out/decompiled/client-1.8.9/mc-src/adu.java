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
      this.a = ☃;
      this.b = new Random(☃.J());
   }

   public void a(pk var1, float var2) {
      if (this.a.t.q() != 1) {
         if (!this.b(☃, ☃)) {
            this.a(☃);
            this.b(☃, ☃);
         }
      } else {
         int ☃ = ns.c(☃.s);
         int ☃x = ns.c(☃.t) - 1;
         int ☃xx = ns.c(☃.u);
         int ☃xxx = 1;
         int ☃xxxx = 0;

         for (int ☃xxxxx = -2; ☃xxxxx <= 2; ☃xxxxx++) {
            for (int ☃xxxxxx = -2; ☃xxxxxx <= 2; ☃xxxxxx++) {
               for (int ☃xxxxxxx = -1; ☃xxxxxxx < 3; ☃xxxxxxx++) {
                  int ☃xxxxxxxx = ☃ + ☃xxxxxx * ☃xxx + ☃xxxxx * ☃xxxx;
                  int ☃xxxxxxxxx = ☃x + ☃xxxxxxx;
                  int ☃xxxxxxxxxx = ☃xx + ☃xxxxxx * ☃xxxx - ☃xxxxx * ☃xxx;
                  boolean ☃xxxxxxxxxxx = ☃xxxxxxx < 0;
                  this.a.a(new cj(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx), ☃xxxxxxxxxxx ? afi.Z.Q() : afi.a.Q());
               }
            }
         }

         ☃.b(☃, ☃x, ☃xx, ☃.y, 0.0F);
         ☃.v = ☃.w = ☃.x = 0.0;
      }
   }

   public boolean b(pk var1, float var2) {
      int ☃ = 128;
      double ☃x = -1.0;
      int ☃xx = ns.c(☃.s);
      int ☃xxx = ns.c(☃.u);
      boolean ☃xxxx = true;
      cj ☃xxxxx = cj.a;
      long ☃xxxxxx = adg.a(☃xx, ☃xxx);
      if (this.c.b(☃xxxxxx)) {
         adu.a ☃xxxxxxx = this.c.a(☃xxxxxx);
         ☃x = 0.0;
         ☃xxxxx = ☃xxxxxxx;
         ☃xxxxxxx.c = this.a.K();
         ☃xxxx = false;
      } else {
         cj ☃xxxxxxx = new cj(☃);

         for (int ☃xxxxxxxx = -128; ☃xxxxxxxx <= 128; ☃xxxxxxxx++) {
            for (int ☃xxxxxxxxx = -128; ☃xxxxxxxxx <= 128; ☃xxxxxxxxx++) {
               cj ☃xxxxxxxxxx = ☃xxxxxxx.a(☃xxxxxxxx, this.a.V() - 1 - ☃xxxxxxx.o(), ☃xxxxxxxxx);

               while (☃xxxxxxxxxx.o() >= 0) {
                  cj ☃xxxxxxxxxxx = ☃xxxxxxxxxx.b();
                  if (this.a.p(☃xxxxxxxxxx).c() == afi.aY) {
                     while (this.a.p(☃xxxxxxxxxxx = ☃xxxxxxxxxx.b()).c() == afi.aY) {
                        ☃xxxxxxxxxx = ☃xxxxxxxxxxx;
                     }

                     double ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.i(☃xxxxxxx);
                     if (☃x < 0.0 || ☃xxxxxxxxxxxx < ☃x) {
                        ☃x = ☃xxxxxxxxxxxx;
                        ☃xxxxx = ☃xxxxxxxxxx;
                     }
                  }

                  ☃xxxxxxxxxx = ☃xxxxxxxxxxx;
               }
            }
         }
      }

      if (☃x >= 0.0) {
         if (☃xxxx) {
            this.c.a(☃xxxxxx, new adu.a(☃xxxxx, this.a.K()));
            this.d.add(☃xxxxxx);
         }

         double ☃xxxxxxx = ☃xxxxx.n() + 0.5;
         double ☃xxxxxxxx = ☃xxxxx.o() + 0.5;
         double ☃xxxxxxxxx = ☃xxxxx.p() + 0.5;
         amd.b ☃xxxxxxxxxx = afi.aY.f(this.a, ☃xxxxx);
         boolean ☃xxxxxxxxxxx = ☃xxxxxxxxxx.b().e().c() == cq.b.b;
         double ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.b().k() == cq.a.a ? ☃xxxxxxxxxx.a().p() : ☃xxxxxxxxxx.a().n();
         ☃xxxxxxxx = ☃xxxxxxxxxx.a().o() + 1 - ☃.aG().b * ☃xxxxxxxxxx.e();
         if (☃xxxxxxxxxxx) {
            ☃xxxxxxxxxxxx++;
         }

         if (☃xxxxxxxxxx.b().k() == cq.a.a) {
            ☃xxxxxxxxx = ☃xxxxxxxxxxxx + (1.0 - ☃.aG().a) * ☃xxxxxxxxxx.d() * ☃xxxxxxxxxx.b().e().c().a();
         } else {
            ☃xxxxxxx = ☃xxxxxxxxxxxx + (1.0 - ☃.aG().a) * ☃xxxxxxxxxx.d() * ☃xxxxxxxxxx.b().e().c().a();
         }

         float ☃xxxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxxxxx = 0.0F;
         if (☃xxxxxxxxxx.b().d() == ☃.aH()) {
            ☃xxxxxxxxxxxxx = 1.0F;
            ☃xxxxxxxxxxxxxx = 1.0F;
         } else if (☃xxxxxxxxxx.b().d() == ☃.aH().d()) {
            ☃xxxxxxxxxxxxx = -1.0F;
            ☃xxxxxxxxxxxxxx = -1.0F;
         } else if (☃xxxxxxxxxx.b().d() == ☃.aH().e()) {
            ☃xxxxxxxxxxxxxxx = 1.0F;
            ☃xxxxxxxxxxxxxxxx = -1.0F;
         } else {
            ☃xxxxxxxxxxxxxxx = -1.0F;
            ☃xxxxxxxxxxxxxxxx = 1.0F;
         }

         double ☃xxxxxxxxxxxxxxxxx = ☃.v;
         double ☃xxxxxxxxxxxxxxxxxx = ☃.x;
         ☃.v = ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
         ☃.x = ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
         ☃.y = ☃ - ☃.aH().d().b() * 90 + ☃xxxxxxxxxx.b().b() * 90;
         ☃.b(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃.y, ☃.z);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(pk var1) {
      int ☃ = 16;
      double ☃x = -1.0;
      int ☃xx = ns.c(☃.s);
      int ☃xxx = ns.c(☃.t);
      int ☃xxxx = ns.c(☃.u);
      int ☃xxxxx = ☃xx;
      int ☃xxxxxx = ☃xxx;
      int ☃xxxxxxx = ☃xxxx;
      int ☃xxxxxxxx = 0;
      int ☃xxxxxxxxx = this.b.nextInt(4);
      cj.a ☃xxxxxxxxxx = new cj.a();

      for (int ☃xxxxxxxxxxx = ☃xx - ☃; ☃xxxxxxxxxxx <= ☃xx + ☃; ☃xxxxxxxxxxx++) {
         double ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx + 0.5 - ☃.s;

         for (int ☃xxxxxxxxxxxxx = ☃xxxx - ☃; ☃xxxxxxxxxxxxx <= ☃xxxx + ☃; ☃xxxxxxxxxxxxx++) {
            double ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + 0.5 - ☃.u;

            label296:
            for (int ☃xxxxxxxxxxxxxxx = this.a.V() - 1; ☃xxxxxxxxxxxxxxx >= 0; ☃xxxxxxxxxxxxxxx--) {
               if (this.a.d(☃xxxxxxxxxx.c(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx))) {
                  while (☃xxxxxxxxxxxxxxx > 0 && this.a.d(☃xxxxxxxxxx.c(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxx - 1, ☃xxxxxxxxxxxxx))) {
                     ☃xxxxxxxxxxxxxxx--;
                  }

                  for (int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxx; ☃xxxxxxxxxxxxxxxx < ☃xxxxxxxxx + 4; ☃xxxxxxxxxxxxxxxx++) {
                     int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx % 2;
                     int ☃xxxxxxxxxxxxxxxxxx = 1 - ☃xxxxxxxxxxxxxxxxx;
                     if (☃xxxxxxxxxxxxxxxx % 4 >= 2) {
                        ☃xxxxxxxxxxxxxxxxx = -☃xxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxx = -☃xxxxxxxxxxxxxxxxxx;
                     }

                     for (int ☃xxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxx < 3; ☃xxxxxxxxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxx++) {
                           for (int ☃xxxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxx++) {
                              int ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx
                                 + (☃xxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxx
                                 + ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx;
                              int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxx;
                              int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx
                                 + (☃xxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxxx
                                 - ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx;
                              ☃xxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx);
                              if (☃xxxxxxxxxxxxxxxxxxxxx < 0 && !this.a.p(☃xxxxxxxxxx).c().t().a() || ☃xxxxxxxxxxxxxxxxxxxxx >= 0 && !this.a.d(☃xxxxxxxxxx)) {
                                 continue label296;
                              }
                           }
                        }
                     }

                     double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx + 0.5 - ☃.t;
                     double ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx
                        + ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx
                        + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
                     if (☃x < 0.0 || ☃xxxxxxxxxxxxxxxxxxxx < ☃x) {
                        ☃x = ☃xxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxx = ☃xxxxxxxxxxx;
                        ☃xxxxxx = ☃xxxxxxxxxxxxxxx;
                        ☃xxxxxxx = ☃xxxxxxxxxxxxx;
                        ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxx % 4;
                     }
                  }
               }
            }
         }
      }

      if (☃x < 0.0) {
         for (int ☃xxxxxxxxxxx = ☃xx - ☃; ☃xxxxxxxxxxx <= ☃xx + ☃; ☃xxxxxxxxxxx++) {
            double ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx + 0.5 - ☃.s;

            for (int ☃xxxxxxxxxxxxx = ☃xxxx - ☃; ☃xxxxxxxxxxxxx <= ☃xxxx + ☃; ☃xxxxxxxxxxxxx++) {
               double ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + 0.5 - ☃.u;

               label233:
               for (int ☃xxxxxxxxxxxxxxxx = this.a.V() - 1; ☃xxxxxxxxxxxxxxxx >= 0; ☃xxxxxxxxxxxxxxxx--) {
                  if (this.a.d(☃xxxxxxxxxx.c(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx))) {
                     while (☃xxxxxxxxxxxxxxxx > 0 && this.a.d(☃xxxxxxxxxx.c(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx - 1, ☃xxxxxxxxxxxxx))) {
                        ☃xxxxxxxxxxxxxxxx--;
                     }

                     for (int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxx + 2; ☃xxxxxxxxxxxxxxxxxxx++) {
                        int ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx % 2;
                        int ☃xxxxxxxxxxxxxxxxxxxxxx = 1 - ☃xxxxxxxxxxxxxxxxxxxx;

                        for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                           for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxx++) {
                              int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx + (☃xxxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxxxxx;
                              int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxx;
                              int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + (☃xxxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxxxxxxx;
                              ☃xxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
                              if (☃xxxxxxxxxxxxxxxxxxxxxxxx < 0 && !this.a.p(☃xxxxxxxxxx).c().t().a()
                                 || ☃xxxxxxxxxxxxxxxxxxxxxxxx >= 0 && !this.a.d(☃xxxxxxxxxx)) {
                                 continue label233;
                              }
                           }
                        }

                        double ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + 0.5 - ☃.t;
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx
                           + ☃xxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxx
                           + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
                        if (☃x < 0.0 || ☃xxxxxxxxxxxxxxxxxxxxxxxxx < ☃x) {
                           ☃x = ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
                           ☃xxxxx = ☃xxxxxxxxxxx;
                           ☃xxxxxx = ☃xxxxxxxxxxxxxxxx;
                           ☃xxxxxxx = ☃xxxxxxxxxxxxx;
                           ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx % 2;
                        }
                     }
                  }
               }
            }
         }
      }

      int ☃xxxxxxxxxxx = ☃xxxxx;
      int ☃xxxxxxxxxxxx = ☃xxxxxx;
      int ☃xxxxxxxxxxxxx = ☃xxxxxxx;
      int ☃xxxxxxxxxxxxxx = ☃xxxxxxxx % 2;
      int ☃xxxxxxxxxxxxxxxxxxx = 1 - ☃xxxxxxxxxxxxxx;
      if (☃xxxxxxxx % 4 >= 2) {
         ☃xxxxxxxxxxxxxx = -☃xxxxxxxxxxxxxx;
         ☃xxxxxxxxxxxxxxxxxxx = -☃xxxxxxxxxxxxxxxxxxx;
      }

      if (☃x < 0.0) {
         ☃xxxxxx = ns.a(☃xxxxxx, 70, this.a.V() - 10);
         ☃xxxxxxxxxxxx = ☃xxxxxx;

         for (int ☃xxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxxxxxxxxxxxxx = 1; ☃xxxxxxxxxxxxxxxxxxxxxx < 3; ☃xxxxxxxxxxxxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxxxxx < 3; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx
                     + (☃xxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxx
                     + ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx;
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxx;
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx
                     + (☃xxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxxxx
                     - ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
                  boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx < 0;
                  this.a
                     .a(
                        new cj(☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx),
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx ? afi.Z.Q() : afi.a.Q()
                     );
               }
            }
         }
      }

      alz ☃xxxxxxxxxxxxxxxxxxxx = afi.aY.Q().a(aip.a, ☃xxxxxxxxxxxxxx != 0 ? cq.a.a : cq.a.c);

      for (int ☃xxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxx++) {
         for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxx++) {
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx + (☃xxxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxx;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + (☃xxxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxxxx;
               boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx == 0
                  || ☃xxxxxxxxxxxxxxxxxxxxxxx == 3
                  || ☃xxxxxxxxxxxxxxxxxxxxxxxxx == -1
                  || ☃xxxxxxxxxxxxxxxxxxxxxxxxx == 3;
               this.a
                  .a(
                     new cj(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx),
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx ? afi.Z.Q() : ☃xxxxxxxxxxxxxxxxxxxx,
                     2
                  );
            }
         }

         for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxxxxx++) {
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx + (☃xxxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxx;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx + (☃xxxxxxxxxxxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxxxxxx;
               cj ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               this.a.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, this.a.p(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx).c());
            }
         }
      }

      return true;
   }

   public void a(long var1) {
      if (☃ % 100L == 0L) {
         Iterator<Long> ☃ = this.d.iterator();
         long ☃x = ☃ - 300L;

         while (☃.hasNext()) {
            Long ☃xx = ☃.next();
            adu.a ☃xxx = this.c.a(☃xx);
            if (☃xxx == null || ☃xxx.c < ☃x) {
               ☃.remove();
               this.c.d(☃xx);
            }
         }
      }
   }

   public class a extends cj {
      public long c;

      public a(cj var2, long var3) {
         super(☃.n(), ☃.o(), ☃.p());
         this.c = ☃;
      }
   }
}
