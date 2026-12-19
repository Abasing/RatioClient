import com.google.common.collect.Sets;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class adt {
   private static final int a = (int)Math.pow(17.0, 2.0);
   private final Set<adg> b = Sets.newHashSet();

   public int a(le var1, boolean var2, boolean var3, boolean var4) {
      if (!☃ && !☃) {
         return 0;
      } else {
         this.b.clear();
         int ☃ = 0;

         for (wn ☃x : ☃.j) {
            if (!☃x.v()) {
               int ☃xx = ns.c(☃x.s / 16.0);
               int ☃xxx = ns.c(☃x.u / 16.0);
               int ☃xxxx = 8;

               for (int ☃xxxxx = -☃xxxx; ☃xxxxx <= ☃xxxx; ☃xxxxx++) {
                  for (int ☃xxxxxx = -☃xxxx; ☃xxxxxx <= ☃xxxx; ☃xxxxxx++) {
                     boolean ☃xxxxxxx = ☃xxxxx == -☃xxxx || ☃xxxxx == ☃xxxx || ☃xxxxxx == -☃xxxx || ☃xxxxxx == ☃xxxx;
                     adg ☃xxxxxxxx = new adg(☃xxxxx + ☃xx, ☃xxxxxx + ☃xxx);
                     if (!this.b.contains(☃xxxxxxxx)) {
                        ☃++;
                        if (!☃xxxxxxx && ☃.af().a(☃xxxxxxxx)) {
                           this.b.add(☃xxxxxxxx);
                        }
                     }
                  }
               }
            }
         }

         int ☃xx = 0;
         cj ☃xxx = ☃.M();

         for (pt ☃xxxx : pt.values()) {
            if ((!☃xxxx.d() || ☃) && (☃xxxx.d() || ☃) && (!☃xxxx.e() || ☃)) {
               int ☃xxxxx = ☃.a(☃xxxx.a());
               int ☃xxxxxxx = ☃xxxx.b() * ☃ / a;
               if (☃xxxxx <= ☃xxxxxxx) {
                  label129:
                  for (adg ☃xxxxxxxx : this.b) {
                     cj ☃xxxxxxxxx = a(☃, ☃xxxxxxxx.a, ☃xxxxxxxx.b);
                     int ☃xxxxxxxxxx = ☃xxxxxxxxx.n();
                     int ☃xxxxxxxxxxx = ☃xxxxxxxxx.o();
                     int ☃xxxxxxxxxxxx = ☃xxxxxxxxx.p();
                     afh ☃xxxxxxxxxxxxx = ☃.p(☃xxxxxxxxx).c();
                     if (!☃xxxxxxxxxxxxx.v()) {
                        int ☃xxxxxxxxxxxxxx = 0;

                        for (int ☃xxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxx < 3; ☃xxxxxxxxxxxxxxx++) {
                           int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxx;
                           int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
                           int ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx;
                           int ☃xxxxxxxxxxxxxxxxxxx = 6;
                           ady.c ☃xxxxxxxxxxxxxxxxxxxx = null;
                           pu ☃xxxxxxxxxxxxxxxxxxxxx = null;

                           for (int ☃xxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxx < 4; ☃xxxxxxxxxxxxxxxxxxxxxx++) {
                              ☃xxxxxxxxxxxxxxxx += ☃.s.nextInt(☃xxxxxxxxxxxxxxxxxxx) - ☃.s.nextInt(☃xxxxxxxxxxxxxxxxxxx);
                              ☃xxxxxxxxxxxxxxxxx += ☃.s.nextInt(1) - ☃.s.nextInt(1);
                              ☃xxxxxxxxxxxxxxxxxx += ☃.s.nextInt(☃xxxxxxxxxxxxxxxxxxx) - ☃.s.nextInt(☃xxxxxxxxxxxxxxxxxxx);
                              cj ☃xxxxxxxxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
                              float ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx + 0.5F;
                              float ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx + 0.5F;
                              if (!☃.b(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, 24.0)
                                 && !(☃xxx.c(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx) < 576.0)) {
                                 if (☃xxxxxxxxxxxxxxxxxxxx == null) {
                                    ☃xxxxxxxxxxxxxxxxxxxx = ☃.a(☃xxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx);
                                    if (☃xxxxxxxxxxxxxxxxxxxx == null) {
                                       break;
                                    }
                                 }

                                 if (☃.a(☃xxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx)
                                    && a(pv.a(☃xxxxxxxxxxxxxxxxxxxx.b), ☃, ☃xxxxxxxxxxxxxxxxxxxxxxx)) {
                                    ps ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    try {
                                       ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx.b.getConstructor(adm.class).newInstance(☃);
                                    } catch (Exception var35) {
                                       var35.printStackTrace();
                                       return ☃xx;
                                    }

                                    ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.b(
                                       ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃.s.nextFloat() * 360.0F, 0.0F
                                    );
                                    if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx.bR() && ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.bS()) {
                                       ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.a(☃.E(new cj(☃xxxxxxxxxxxxxxxxxxxxxxxxxx)), ☃xxxxxxxxxxxxxxxxxxxxx);
                                       if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx.bS()) {
                                          ☃xxxxxxxxxxxxxx++;
                                          ☃.d(☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
                                       }

                                       if (☃xxxxxxxxxxxxxx >= ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.bV()) {
                                          continue label129;
                                       }
                                    }

                                    ☃xx += ☃xxxxxxxxxxxxxx;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return ☃xx;
      }
   }

   protected static cj a(adm var0, int var1, int var2) {
      amy ☃ = ☃.a(☃, ☃);
      int ☃x = ☃ * 16 + ☃.s.nextInt(16);
      int ☃xx = ☃ * 16 + ☃.s.nextInt(16);
      int ☃xxx = ns.c(☃.f(new cj(☃x, 0, ☃xx)) + 1, 16);
      int ☃xxxx = ☃.s.nextInt(☃xxx > 0 ? ☃xxx : ☃.g() + 16 - 1);
      return new cj(☃x, ☃xxxx, ☃xx);
   }

   public static boolean a(ps.a var0, adm var1, cj var2) {
      if (!☃.af().a(☃)) {
         return false;
      } else {
         afh ☃ = ☃.p(☃).c();
         if (☃ == ps.a.c) {
            return ☃.t().d() && ☃.p(☃.b()).c().t().d() && !☃.p(☃.a()).c().v();
         } else {
            cj ☃x = ☃.b();
            if (!adm.a(☃, ☃x)) {
               return false;
            } else {
               afh ☃xx = ☃.p(☃x).c();
               boolean ☃xxx = ☃xx != afi.h && ☃xx != afi.cv;
               return ☃xxx && !☃.v() && !☃.t().d() && !☃.p(☃.a()).c().v();
            }
         }
      }
   }

   public static void a(adm var0, ady var1, int var2, int var3, int var4, int var5, Random var6) {
      List<ady.c> ☃ = ☃.a(pt.b);
      if (!☃.isEmpty()) {
         while (☃.nextFloat() < ☃.g()) {
            ady.c ☃x = oa.a(☃.s, ☃);
            int ☃xx = ☃x.c + ☃.nextInt(1 + ☃x.d - ☃x.c);
            pu ☃xxx = null;
            int ☃xxxx = ☃ + ☃.nextInt(☃);
            int ☃xxxxx = ☃ + ☃.nextInt(☃);
            int ☃xxxxxx = ☃xxxx;
            int ☃xxxxxxx = ☃xxxxx;

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xx; ☃xxxxxxxx++) {
               boolean ☃xxxxxxxxx = false;

               for (int ☃xxxxxxxxxx = 0; !☃xxxxxxxxx && ☃xxxxxxxxxx < 4; ☃xxxxxxxxxx++) {
                  cj ☃xxxxxxxxxxx = ☃.r(new cj(☃xxxx, 0, ☃xxxxx));
                  if (a(ps.a.a, ☃, ☃xxxxxxxxxxx)) {
                     ps ☃xxxxxxxxxxxx;
                     try {
                        ☃xxxxxxxxxxxx = ☃x.b.getConstructor(adm.class).newInstance(☃);
                     } catch (Exception var21) {
                        var21.printStackTrace();
                        continue;
                     }

                     ☃xxxxxxxxxxxx.b(☃xxxx + 0.5F, ☃xxxxxxxxxxx.o(), ☃xxxxx + 0.5F, ☃.nextFloat() * 360.0F, 0.0F);
                     ☃.d(☃xxxxxxxxxxxx);
                     ☃xxx = ☃xxxxxxxxxxxx.a(☃.E(new cj(☃xxxxxxxxxxxx)), ☃xxx);
                     ☃xxxxxxxxx = true;
                  }

                  ☃xxxx += ☃.nextInt(5) - ☃.nextInt(5);

                  for (☃xxxxx += ☃.nextInt(5) - ☃.nextInt(5);
                     ☃xxxx < ☃ || ☃xxxx >= ☃ + ☃ || ☃xxxxx < ☃ || ☃xxxxx >= ☃ + ☃;
                     ☃xxxxx = ☃xxxxxxx + ☃.nextInt(5) - ☃.nextInt(5)
                  ) {
                     ☃xxxx = ☃xxxxxx + ☃.nextInt(5) - ☃.nextInt(5);
                  }
               }
            }
         }
      }
   }
}
