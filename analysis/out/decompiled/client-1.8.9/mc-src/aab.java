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
      String ☃ = "map_" + ☃;
      atg ☃x = (atg)☃.a(atg.class, ☃);
      if (☃x == null) {
         ☃x = new atg(☃);
         ☃.a(☃, ☃x);
      }

      return ☃x;
   }

   public atg a(zx var1, adm var2) {
      String ☃ = "map_" + ☃.i();
      atg ☃x = (atg)☃.a(atg.class, ☃);
      if (☃x == null && !☃.D) {
         ☃.b(☃.b("map"));
         ☃ = "map_" + ☃.i();
         ☃x = new atg(☃);
         ☃x.e = 3;
         ☃x.a(☃.P().c(), ☃.P().e(), ☃x.e);
         ☃x.d = (byte)☃.t.q();
         ☃x.c();
         ☃.a(☃, ☃x);
      }

      return ☃x;
   }

   public void a(adm var1, pk var2, atg var3) {
      if (☃.t.q() == ☃.d && ☃ instanceof wn) {
         int ☃ = 1 << ☃.e;
         int ☃x = ☃.b;
         int ☃xx = ☃.c;
         int ☃xxx = ns.c(☃.s - ☃x) / ☃ + 64;
         int ☃xxxx = ns.c(☃.u - ☃xx) / ☃ + 64;
         int ☃xxxxx = 128 / ☃;
         if (☃.t.o()) {
            ☃xxxxx /= 2;
         }

         atg.a ☃xxxxxx = ☃.a((wn)☃);
         ☃xxxxxx.b++;
         boolean ☃xxxxxxx = false;

         for (int ☃xxxxxxxx = ☃xxx - ☃xxxxx + 1; ☃xxxxxxxx < ☃xxx + ☃xxxxx; ☃xxxxxxxx++) {
            if ((☃xxxxxxxx & 15) == (☃xxxxxx.b & 15) || ☃xxxxxxx) {
               ☃xxxxxxx = false;
               double ☃xxxxxxxxx = 0.0;

               for (int ☃xxxxxxxxxx = ☃xxxx - ☃xxxxx - 1; ☃xxxxxxxxxx < ☃xxxx + ☃xxxxx; ☃xxxxxxxxxx++) {
                  if (☃xxxxxxxx >= 0 && ☃xxxxxxxxxx >= -1 && ☃xxxxxxxx < 128 && ☃xxxxxxxxxx < 128) {
                     int ☃xxxxxxxxxxx = ☃xxxxxxxx - ☃xxx;
                     int ☃xxxxxxxxxxxx = ☃xxxxxxxxxx - ☃xxxx;
                     boolean ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxxxxxxxx + ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx > (☃xxxxx - 2) * (☃xxxxx - 2);
                     int ☃xxxxxxxxxxxxxx = (☃x / ☃ + ☃xxxxxxxx - 64) * ☃;
                     int ☃xxxxxxxxxxxxxxx = (☃xx / ☃ + ☃xxxxxxxxxx - 64) * ☃;
                     Multiset<arn> ☃xxxxxxxxxxxxxxxx = HashMultiset.create();
                     amy ☃xxxxxxxxxxxxxxxxx = ☃.f(new cj(☃xxxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxxx));
                     if (!☃xxxxxxxxxxxxxxxxx.f()) {
                        int ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx & 15;
                        int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx & 15;
                        int ☃xxxxxxxxxxxxxxxxxxxx = 0;
                        double ☃xxxxxxxxxxxxxxxxxxxxx = 0.0;
                        if (☃.t.o()) {
                           int ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx * 231871;
                           ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxx * 31287121 + ☃xxxxxxxxxxxxxxxxxxxxxx * 11;
                           if ((☃xxxxxxxxxxxxxxxxxxxxxx >> 20 & 1) == 0) {
                              ☃xxxxxxxxxxxxxxxx.add(afi.d.g(afi.d.Q().a(agf.a, agf.a.a)), 10);
                           } else {
                              ☃xxxxxxxxxxxxxxxx.add(afi.b.g(afi.b.Q().a(ajy.a, ajy.a.a)), 100);
                           }

                           ☃xxxxxxxxxxxxxxxxxxxxx = 100.0;
                        } else {
                           cj.a ☃xxxxxxxxxxxxxxxxxxxxxx = new cj.a();

                           for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                              for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxxxxxxxxxxxxxx++) {
                                 int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx.b(
                                       ☃xxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx
                                    )
                                    + 1;
                                 alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = afi.a.Q();
                                 if (☃xxxxxxxxxxxxxxxxxxxxxxxxx > 1) {
                                    do {
                                       ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx.g(
                                          ☃xxxxxxxxxxxxxxxxxxxxxx.c(
                                             ☃xxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx,
                                             --☃xxxxxxxxxxxxxxxxxxxxxxxxx,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx
                                          )
                                       );
                                    } while (☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c().g(☃xxxxxxxxxxxxxxxxxxxxxxxxxx) == arn.b && ☃xxxxxxxxxxxxxxxxxxxxxxxxx > 0);

                                    if (☃xxxxxxxxxxxxxxxxxxxxxxxxx > 0 && ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c().t().d()) {
                                       int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx - 1;

                                       afh ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                       do {
                                          ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx.a(
                                             ☃xxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx--,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxx
                                          );
                                          ☃xxxxxxxxxxxxxxxxxxxx++;
                                       } while (☃xxxxxxxxxxxxxxxxxxxxxxxxxxx > 0 && ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx.t().d());
                                    }
                                 }

                                 ☃xxxxxxxxxxxxxxxxxxxxx += (double)☃xxxxxxxxxxxxxxxxxxxxxxxxx / (☃ * ☃);
                                 ☃xxxxxxxxxxxxxxxx.add(☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c().g(☃xxxxxxxxxxxxxxxxxxxxxxxxxx));
                              }
                           }
                        }

                        ☃xxxxxxxxxxxxxxxxxxxx /= ☃ * ☃;
                        double ☃xxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxx) * 4.0 / (☃ + 4) + ((☃xxxxxxxx + ☃xxxxxxxxxx & 1) - 0.5) * 0.4;
                        int ☃xxxxxxxxxxxxxxxxxxxxxxx = 1;
                        if (☃xxxxxxxxxxxxxxxxxxxxxx > 0.6) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxx = 2;
                        }

                        if (☃xxxxxxxxxxxxxxxxxxxxxx < -0.6) {
                           ☃xxxxxxxxxxxxxxxxxxxxxxx = 0;
                        }

                        arn ☃xxxxxxxxxxxxxxxxxxxxxxxx = (arn)Iterables.getFirst(Multisets.copyHighestCountFirst(☃xxxxxxxxxxxxxxxx), arn.b);
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxx == arn.n) {
                           ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx * 0.1 + (☃xxxxxxxx + ☃xxxxxxxxxx & 1) * 0.2;
                           ☃xxxxxxxxxxxxxxxxxxxxxxx = 1;
                           if (☃xxxxxxxxxxxxxxxxxxxxxx < 0.5) {
                              ☃xxxxxxxxxxxxxxxxxxxxxxx = 2;
                           }

                           if (☃xxxxxxxxxxxxxxxxxxxxxx > 0.9) {
                              ☃xxxxxxxxxxxxxxxxxxxxxxx = 0;
                           }
                        }

                        ☃xxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx;
                        if (☃xxxxxxxxxx >= 0
                           && ☃xxxxxxxxxxx * ☃xxxxxxxxxxx + ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx < ☃xxxxx * ☃xxxxx
                           && (!☃xxxxxxxxxxxxx || (☃xxxxxxxx + ☃xxxxxxxxxx & 1) != 0)) {
                           byte ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃.f[☃xxxxxxxx + ☃xxxxxxxxxx * 128];
                           byte ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = (byte)(☃xxxxxxxxxxxxxxxxxxxxxxxx.M * 4 + ☃xxxxxxxxxxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxxxxxxxxx) {
                              ☃.f[☃xxxxxxxx + ☃xxxxxxxxxx * 128] = ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                              ☃.a(☃xxxxxxxx, ☃xxxxxxxxxx);
                              ☃xxxxxxx = true;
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
      if (!☃.D) {
         atg ☃ = this.a(☃, ☃);
         if (☃ instanceof wn) {
            wn ☃x = (wn)☃;
            ☃.a(☃x, ☃);
         }

         if (☃) {
            this.a(☃, ☃, ☃);
         }
      }
   }

   @Override
   public ff c(zx var1, adm var2, wn var3) {
      return this.a(☃, ☃).a(☃, ☃, ☃);
   }

   @Override
   public void d(zx var1, adm var2, wn var3) {
      if (☃.n() && ☃.o().n("map_is_scaling")) {
         atg ☃ = zy.bd.a(☃, ☃);
         ☃.b(☃.b("map"));
         atg ☃x = new atg("map_" + ☃.i());
         ☃x.e = (byte)(☃.e + 1);
         if (☃x.e > 4) {
            ☃x.e = 4;
         }

         ☃x.a(☃.b, ☃.c, ☃x.e);
         ☃x.d = ☃.d;
         ☃x.c();
         ☃.a("map_" + ☃.i(), ☃x);
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      atg ☃ = this.a(☃, ☃.o);
      if (☃) {
         if (☃ == null) {
            ☃.add("Unknown map");
         } else {
            ☃.add("Scaling at 1:" + (1 << ☃.e));
            ☃.add("(Level " + ☃.e + "/" + 4 + ")");
         }
      }
   }
}
