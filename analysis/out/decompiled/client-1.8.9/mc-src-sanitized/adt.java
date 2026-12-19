import com.google.common.collect.Sets;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class adt {
   private static final int a = (int)Math.pow(17.0, 2.0);
   private final Set<adg> b = Sets.newHashSet();

   public int a(le var1, boolean var2, boolean var3, boolean var4) {
      if (!snowman && !snowman) {
         return 0;
      } else {
         this.b.clear();
         int snowman = 0;

         for (wn snowmanx : snowman.j) {
            if (!snowmanx.v()) {
               int snowmanxx = ns.c(snowmanx.s / 16.0);
               int snowmanxxx = ns.c(snowmanx.u / 16.0);
               int snowmanxxxx = 8;

               for (int snowmanxxxxx = -snowmanxxxx; snowmanxxxxx <= snowmanxxxx; snowmanxxxxx++) {
                  for (int snowmanxxxxxx = -snowmanxxxx; snowmanxxxxxx <= snowmanxxxx; snowmanxxxxxx++) {
                     boolean snowmanxxxxxxx = snowmanxxxxx == -snowmanxxxx || snowmanxxxxx == snowmanxxxx || snowmanxxxxxx == -snowmanxxxx || snowmanxxxxxx == snowmanxxxx;
                     adg snowmanxxxxxxxx = new adg(snowmanxxxxx + snowmanxx, snowmanxxxxxx + snowmanxxx);
                     if (!this.b.contains(snowmanxxxxxxxx)) {
                        snowman++;
                        if (!snowmanxxxxxxx && snowman.af().a(snowmanxxxxxxxx)) {
                           this.b.add(snowmanxxxxxxxx);
                        }
                     }
                  }
               }
            }
         }

         int snowmanxx = 0;
         cj snowmanxxx = snowman.M();

         for (pt snowmanxxxx : pt.values()) {
            if ((!snowmanxxxx.d() || snowman) && (snowmanxxxx.d() || snowman) && (!snowmanxxxx.e() || snowman)) {
               int snowmanxxxxx = snowman.a(snowmanxxxx.a());
               int snowmanxxxxxxx = snowmanxxxx.b() * snowman / a;
               if (snowmanxxxxx <= snowmanxxxxxxx) {
                  label129:
                  for (adg snowmanxxxxxxxx : this.b) {
                     cj snowmanxxxxxxxxx = a(snowman, snowmanxxxxxxxx.a, snowmanxxxxxxxx.b);
                     int snowmanxxxxxxxxxx = snowmanxxxxxxxxx.n();
                     int snowmanxxxxxxxxxxx = snowmanxxxxxxxxx.o();
                     int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx.p();
                     afh snowmanxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxx).c();
                     if (!snowmanxxxxxxxxxxxxx.v()) {
                        int snowmanxxxxxxxxxxxxxx = 0;

                        for (int snowmanxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxx < 3; snowmanxxxxxxxxxxxxxxx++) {
                           int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
                           int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
                           int snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx;
                           int snowmanxxxxxxxxxxxxxxxxxxx = 6;
                           ady.c snowmanxxxxxxxxxxxxxxxxxxxx = null;
                           pu snowmanxxxxxxxxxxxxxxxxxxxxx = null;

                           for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxx < 4; snowmanxxxxxxxxxxxxxxxxxxxxxx++) {
                              snowmanxxxxxxxxxxxxxxxx += snowman.s.nextInt(snowmanxxxxxxxxxxxxxxxxxxx) - snowman.s.nextInt(snowmanxxxxxxxxxxxxxxxxxxx);
                              snowmanxxxxxxxxxxxxxxxxx += snowman.s.nextInt(1) - snowman.s.nextInt(1);
                              snowmanxxxxxxxxxxxxxxxxxx += snowman.s.nextInt(snowmanxxxxxxxxxxxxxxxxxxx) - snowman.s.nextInt(snowmanxxxxxxxxxxxxxxxxxxx);
                              cj snowmanxxxxxxxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
                              float snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx + 0.5F;
                              float snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx + 0.5F;
                              if (!snowman.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, 24.0)
                                 && !(snowmanxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) < 576.0)) {
                                 if (snowmanxxxxxxxxxxxxxxxxxxxx == null) {
                                    snowmanxxxxxxxxxxxxxxxxxxxx = snowman.a(snowmanxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx);
                                    if (snowmanxxxxxxxxxxxxxxxxxxxx == null) {
                                       break;
                                    }
                                 }

                                 if (snowman.a(snowmanxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx)
                                    && a(pv.a(snowmanxxxxxxxxxxxxxxxxxxxx.b), snowman, snowmanxxxxxxxxxxxxxxxxxxxxxxx)) {
                                    ps snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                                    try {
                                       snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx.b.getConstructor(adm.class).newInstance(snowman);
                                    } catch (Exception var35) {
                                       var35.printStackTrace();
                                       return snowmanxx;
                                    }

                                    snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.b(
                                       snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowman.s.nextFloat() * 360.0F, 0.0F
                                    );
                                    if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.bR() && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.bS()) {
                                       snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.a(snowman.E(new cj(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx)), snowmanxxxxxxxxxxxxxxxxxxxxx);
                                       if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.bS()) {
                                          snowmanxxxxxxxxxxxxxx++;
                                          snowman.d(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
                                       }

                                       if (snowmanxxxxxxxxxxxxxx >= snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.bV()) {
                                          continue label129;
                                       }
                                    }

                                    snowmanxx += snowmanxxxxxxxxxxxxxx;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return snowmanxx;
      }
   }

   protected static cj a(adm var0, int var1, int var2) {
      amy snowman = snowman.a(snowman, snowman);
      int snowmanx = snowman * 16 + snowman.s.nextInt(16);
      int snowmanxx = snowman * 16 + snowman.s.nextInt(16);
      int snowmanxxx = ns.c(snowman.f(new cj(snowmanx, 0, snowmanxx)) + 1, 16);
      int snowmanxxxx = snowman.s.nextInt(snowmanxxx > 0 ? snowmanxxx : snowman.g() + 16 - 1);
      return new cj(snowmanx, snowmanxxxx, snowmanxx);
   }

   public static boolean a(ps.a var0, adm var1, cj var2) {
      if (!snowman.af().a(snowman)) {
         return false;
      } else {
         afh snowman = snowman.p(snowman).c();
         if (snowman == ps.a.c) {
            return snowman.t().d() && snowman.p(snowman.b()).c().t().d() && !snowman.p(snowman.a()).c().v();
         } else {
            cj snowmanx = snowman.b();
            if (!adm.a(snowman, snowmanx)) {
               return false;
            } else {
               afh snowmanxx = snowman.p(snowmanx).c();
               boolean snowmanxxx = snowmanxx != afi.h && snowmanxx != afi.cv;
               return snowmanxxx && !snowman.v() && !snowman.t().d() && !snowman.p(snowman.a()).c().v();
            }
         }
      }
   }

   public static void a(adm var0, ady var1, int var2, int var3, int var4, int var5, Random var6) {
      List<ady.c> snowman = snowman.a(pt.b);
      if (!snowman.isEmpty()) {
         while (snowman.nextFloat() < snowman.g()) {
            ady.c snowmanx = oa.a(snowman.s, snowman);
            int snowmanxx = snowmanx.c + snowman.nextInt(1 + snowmanx.d - snowmanx.c);
            pu snowmanxxx = null;
            int snowmanxxxx = snowman + snowman.nextInt(snowman);
            int snowmanxxxxx = snowman + snowman.nextInt(snowman);
            int snowmanxxxxxx = snowmanxxxx;
            int snowmanxxxxxxx = snowmanxxxxx;

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxx; snowmanxxxxxxxx++) {
               boolean snowmanxxxxxxxxx = false;

               for (int snowmanxxxxxxxxxx = 0; !snowmanxxxxxxxxx && snowmanxxxxxxxxxx < 4; snowmanxxxxxxxxxx++) {
                  cj snowmanxxxxxxxxxxx = snowman.r(new cj(snowmanxxxx, 0, snowmanxxxxx));
                  if (a(ps.a.a, snowman, snowmanxxxxxxxxxxx)) {
                     ps snowmanxxxxxxxxxxxx;
                     try {
                        snowmanxxxxxxxxxxxx = snowmanx.b.getConstructor(adm.class).newInstance(snowman);
                     } catch (Exception var21) {
                        var21.printStackTrace();
                        continue;
                     }

                     snowmanxxxxxxxxxxxx.b(snowmanxxxx + 0.5F, snowmanxxxxxxxxxxx.o(), snowmanxxxxx + 0.5F, snowman.nextFloat() * 360.0F, 0.0F);
                     snowman.d(snowmanxxxxxxxxxxxx);
                     snowmanxxx = snowmanxxxxxxxxxxxx.a(snowman.E(new cj(snowmanxxxxxxxxxxxx)), snowmanxxx);
                     snowmanxxxxxxxxx = true;
                  }

                  snowmanxxxx += snowman.nextInt(5) - snowman.nextInt(5);

                  for (snowmanxxxxx += snowman.nextInt(5) - snowman.nextInt(5);
                     snowmanxxxx < snowman || snowmanxxxx >= snowman + snowman || snowmanxxxxx < snowman || snowmanxxxxx >= snowman + snowman;
                     snowmanxxxxx = snowmanxxxxxxx + snowman.nextInt(5) - snowman.nextInt(5)
                  ) {
                     snowmanxxxx = snowmanxxxxxx + snowman.nextInt(5) - snowman.nextInt(5);
                  }
               }
            }
         }
      }
   }
}
