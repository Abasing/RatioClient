import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.List;

public class aab extends yy {
   protected aab() {
      this.a(true);
   }

   public static atg a(int var0, adm var1) {
      String snowman = "map_" + snowman;
      atg snowmanx = (atg)snowman.a(atg.class, snowman);
      if (snowmanx == null) {
         snowmanx = new atg(snowman);
         snowman.a(snowman, snowmanx);
      }

      return snowmanx;
   }

   public atg a(zx var1, adm var2) {
      String snowman = "map_" + snowman.i();
      atg snowmanx = (atg)snowman.a(atg.class, snowman);
      if (snowmanx == null && !snowman.D) {
         snowman.b(snowman.b("map"));
         snowman = "map_" + snowman.i();
         snowmanx = new atg(snowman);
         snowmanx.e = 3;
         snowmanx.a(snowman.P().c(), snowman.P().e(), snowmanx.e);
         snowmanx.d = (byte)snowman.t.q();
         snowmanx.c();
         snowman.a(snowman, snowmanx);
      }

      return snowmanx;
   }

   public void a(adm var1, pk var2, atg var3) {
      if (snowman.t.q() == snowman.d && snowman instanceof wn) {
         int snowman = 1 << snowman.e;
         int snowmanx = snowman.b;
         int snowmanxx = snowman.c;
         int snowmanxxx = ns.c(snowman.s - snowmanx) / snowman + 64;
         int snowmanxxxx = ns.c(snowman.u - snowmanxx) / snowman + 64;
         int snowmanxxxxx = 128 / snowman;
         if (snowman.t.o()) {
            snowmanxxxxx /= 2;
         }

         atg.a snowmanxxxxxx = snowman.a((wn)snowman);
         snowmanxxxxxx.b++;
         boolean snowmanxxxxxxx = false;

         for (int snowmanxxxxxxxx = snowmanxxx - snowmanxxxxx + 1; snowmanxxxxxxxx < snowmanxxx + snowmanxxxxx; snowmanxxxxxxxx++) {
            if ((snowmanxxxxxxxx & 15) == (snowmanxxxxxx.b & 15) || snowmanxxxxxxx) {
               snowmanxxxxxxx = false;
               double snowmanxxxxxxxxx = 0.0;

               for (int snowmanxxxxxxxxxx = snowmanxxxx - snowmanxxxxx - 1; snowmanxxxxxxxxxx < snowmanxxxx + snowmanxxxxx; snowmanxxxxxxxxxx++) {
                  if (snowmanxxxxxxxx >= 0 && snowmanxxxxxxxxxx >= -1 && snowmanxxxxxxxx < 128 && snowmanxxxxxxxxxx < 128) {
                     int snowmanxxxxxxxxxxx = snowmanxxxxxxxx - snowmanxxx;
                     int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx - snowmanxxxx;
                     boolean snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx > (snowmanxxxxx - 2) * (snowmanxxxxx - 2);
                     int snowmanxxxxxxxxxxxxxx = (snowmanx / snowman + snowmanxxxxxxxx - 64) * snowman;
                     int snowmanxxxxxxxxxxxxxxx = (snowmanxx / snowman + snowmanxxxxxxxxxx - 64) * snowman;
                     Multiset<arn> snowmanxxxxxxxxxxxxxxxx = HashMultiset.create();
                     amy snowmanxxxxxxxxxxxxxxxxx = snowman.f(new cj(snowmanxxxxxxxxxxxxxx, 0, snowmanxxxxxxxxxxxxxxx));
                     if (!snowmanxxxxxxxxxxxxxxxxx.f()) {
                        int snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx & 15;
                        int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx & 15;
                        int snowmanxxxxxxxxxxxxxxxxxxxx = 0;
                        double snowmanxxxxxxxxxxxxxxxxxxxxx = 0.0;
                        if (snowman.t.o()) {
                           int snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx * 231871;
                           snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxx * 31287121 + snowmanxxxxxxxxxxxxxxxxxxxxxx * 11;
                           if ((snowmanxxxxxxxxxxxxxxxxxxxxxx >> 20 & 1) == 0) {
                              snowmanxxxxxxxxxxxxxxxx.add(afi.d.g(afi.d.Q().a(agf.a, agf.a.a)), 10);
                           } else {
                              snowmanxxxxxxxxxxxxxxxx.add(afi.b.g(afi.b.Q().a(ajy.a, ajy.a.a)), 100);
                           }

                           snowmanxxxxxxxxxxxxxxxxxxxxx = 100.0;
                        } else {
                           cj.a snowmanxxxxxxxxxxxxxxxxxxxxxx = new cj.a();

                           for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                              for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxxxxxxxxxxxxxx++) {
                                 int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx.b(
                                       snowmanxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx
                                    )
                                    + 1;
                                 alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = afi.a.Q();
                                 if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx > 1) {
                                    do {
                                       snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx.g(
                                          snowmanxxxxxxxxxxxxxxxxxxxxxx.c(
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx,
                                             --snowmanxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx
                                          )
                                       );
                                    } while (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.c().g(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx) == arn.b && snowmanxxxxxxxxxxxxxxxxxxxxxxxxx > 0);

                                    if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx > 0 && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.c().t().d()) {
                                       int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - 1;

                                       afh snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                       do {
                                          snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx.a(
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx--,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxx
                                          );
                                          snowmanxxxxxxxxxxxxxxxxxxxx++;
                                       } while (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx > 0 && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx.t().d());
                                    }
                                 }

                                 snowmanxxxxxxxxxxxxxxxxxxxxx += (double)snowmanxxxxxxxxxxxxxxxxxxxxxxxxx / (snowman * snowman);
                                 snowmanxxxxxxxxxxxxxxxx.add(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.c().g(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx));
                              }
                           }
                        }

                        snowmanxxxxxxxxxxxxxxxxxxxx /= snowman * snowman;
                        double snowmanxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxx) * 4.0 / (snowman + 4) + ((snowmanxxxxxxxx + snowmanxxxxxxxxxx & 1) - 0.5) * 0.4;
                        int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 1;
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxx > 0.6) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxx = 2;
                        }

                        if (snowmanxxxxxxxxxxxxxxxxxxxxxx < -0.6) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0;
                        }

                        arn snowmanxxxxxxxxxxxxxxxxxxxxxxxx = (arn)Iterables.getFirst(Multisets.copyHighestCountFirst(snowmanxxxxxxxxxxxxxxxx), arn.b);
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx == arn.n) {
                           snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx * 0.1 + (snowmanxxxxxxxx + snowmanxxxxxxxxxx & 1) * 0.2;
                           snowmanxxxxxxxxxxxxxxxxxxxxxxx = 1;
                           if (snowmanxxxxxxxxxxxxxxxxxxxxxx < 0.5) {
                              snowmanxxxxxxxxxxxxxxxxxxxxxxx = 2;
                           }

                           if (snowmanxxxxxxxxxxxxxxxxxxxxxx > 0.9) {
                              snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0;
                           }
                        }

                        snowmanxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx;
                        if (snowmanxxxxxxxxxx >= 0
                           && snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx < snowmanxxxxx * snowmanxxxxx
                           && (!snowmanxxxxxxxxxxxxx || (snowmanxxxxxxxx + snowmanxxxxxxxxxx & 1) != 0)) {
                           byte snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.f[snowmanxxxxxxxx + snowmanxxxxxxxxxx * 128];
                           byte snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (byte)(snowmanxxxxxxxxxxxxxxxxxxxxxxxx.M * 4 + snowmanxxxxxxxxxxxxxxxxxxxxxxx);
                           if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                              snowman.f[snowmanxxxxxxxx + snowmanxxxxxxxxxx * 128] = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                              snowman.a(snowmanxxxxxxxx, snowmanxxxxxxxxxx);
                              snowmanxxxxxxx = true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void a(zx var1, adm var2, pk var3, int var4, boolean var5) {
      if (!snowman.D) {
         atg snowman = this.a(snowman, snowman);
         if (snowman instanceof wn) {
            wn snowmanx = (wn)snowman;
            snowman.a(snowmanx, snowman);
         }

         if (snowman) {
            this.a(snowman, snowman, snowman);
         }
      }
   }

   @Override
   public ff c(zx var1, adm var2, wn var3) {
      return this.a(snowman, snowman).a(snowman, snowman, snowman);
   }

   @Override
   public void d(zx var1, adm var2, wn var3) {
      if (snowman.n() && snowman.o().n("map_is_scaling")) {
         atg snowman = zy.bd.a(snowman, snowman);
         snowman.b(snowman.b("map"));
         atg snowmanx = new atg("map_" + snowman.i());
         snowmanx.e = (byte)(snowman.e + 1);
         if (snowmanx.e > 4) {
            snowmanx.e = 4;
         }

         snowmanx.a(snowman.b, snowman.c, snowmanx.e);
         snowmanx.d = snowman.d;
         snowmanx.c();
         snowman.a("map_" + snowman.i(), snowmanx);
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      atg snowman = this.a(snowman, snowman.o);
      if (snowman) {
         if (snowman == null) {
            snowman.add("Unknown map");
         } else {
            snowman.add("Scaling at 1:" + (1 << snowman.e));
            snowman.add("(Level " + snowman.e + "/" + 4 + ")");
         }
      }
   }
}
