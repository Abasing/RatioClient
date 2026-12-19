import com.google.common.collect.Lists;
import java.util.List;

public class af extends i {
   @Override
   public String c() {
      return "fill";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.fill.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 7) {
         throw new cf("commands.fill.usage");
      } else {
         snowman.a(n.a.b, 0);
         cj snowman = a(snowman, snowman, 0, false);
         cj snowmanx = a(snowman, snowman, 3, false);
         afh snowmanxx = i.g(snowman, snowman[6]);
         int snowmanxxx = 0;
         if (snowman.length >= 8) {
            snowmanxxx = a(snowman[7], 0, 15);
         }

         cj snowmanxxxx = new cj(Math.min(snowman.n(), snowmanx.n()), Math.min(snowman.o(), snowmanx.o()), Math.min(snowman.p(), snowmanx.p()));
         cj snowmanxxxxx = new cj(Math.max(snowman.n(), snowmanx.n()), Math.max(snowman.o(), snowmanx.o()), Math.max(snowman.p(), snowmanx.p()));
         int snowmanxxxxxx = (snowmanxxxxx.n() - snowmanxxxx.n() + 1) * (snowmanxxxxx.o() - snowmanxxxx.o() + 1) * (snowmanxxxxx.p() - snowmanxxxx.p() + 1);
         if (snowmanxxxxxx > 32768) {
            throw new bz("commands.fill.tooManyBlocks", snowmanxxxxxx, 32768);
         } else if (snowmanxxxx.o() >= 0 && snowmanxxxxx.o() < 256) {
            adm snowmanxxxxxxx = snowman.e();

            for (int snowmanxxxxxxxx = snowmanxxxx.p(); snowmanxxxxxxxx < snowmanxxxxx.p() + 16; snowmanxxxxxxxx += 16) {
               for (int snowmanxxxxxxxxx = snowmanxxxx.n(); snowmanxxxxxxxxx < snowmanxxxxx.n() + 16; snowmanxxxxxxxxx += 16) {
                  if (!snowmanxxxxxxx.e(new cj(snowmanxxxxxxxxx, snowmanxxxxx.o() - snowmanxxxx.o(), snowmanxxxxxxxx))) {
                     throw new bz("commands.fill.outOfWorld");
                  }
               }
            }

            dn snowmanxxxxxxxx = new dn();
            boolean snowmanxxxxxxxxxx = false;
            if (snowman.length >= 10 && snowmanxx.z()) {
               String snowmanxxxxxxxxxxx = a(snowman, snowman, 9).c();

               try {
                  snowmanxxxxxxxx = ed.a(snowmanxxxxxxxxxxx);
                  snowmanxxxxxxxxxx = true;
               } catch (ec var21) {
                  throw new bz("commands.fill.tagError", var21.getMessage());
               }
            }

            List<cj> snowmanxxxxxxxxxxx = Lists.newArrayList();
            snowmanxxxxxx = 0;

            for (int snowmanxxxxxxxxxxxx = snowmanxxxx.p(); snowmanxxxxxxxxxxxx <= snowmanxxxxx.p(); snowmanxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxx = snowmanxxxx.o(); snowmanxxxxxxxxxxxxx <= snowmanxxxxx.o(); snowmanxxxxxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxxxxxx = snowmanxxxx.n(); snowmanxxxxxxxxxxxxxx <= snowmanxxxxx.n(); snowmanxxxxxxxxxxxxxx++) {
                     cj snowmanxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
                     if (snowman.length >= 9) {
                        if (!snowman[8].equals("outline") && !snowman[8].equals("hollow")) {
                           if (snowman[8].equals("destroy")) {
                              snowmanxxxxxxx.b(snowmanxxxxxxxxxxxxxxx, true);
                           } else if (snowman[8].equals("keep")) {
                              if (!snowmanxxxxxxx.d(snowmanxxxxxxxxxxxxxxx)) {
                                 continue;
                              }
                           } else if (snowman[8].equals("replace") && !snowmanxx.z()) {
                              if (snowman.length > 9) {
                                 afh snowmanxxxxxxxxxxxxxxxx = i.g(snowman, snowman[9]);
                                 if (snowmanxxxxxxx.p(snowmanxxxxxxxxxxxxxxx).c() != snowmanxxxxxxxxxxxxxxxx) {
                                    continue;
                                 }
                              }

                              if (snowman.length > 10) {
                                 int snowmanxxxxxxxxxxxxxxxx = i.a(snowman[10]);
                                 alz snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxx.p(snowmanxxxxxxxxxxxxxxx);
                                 if (snowmanxxxxxxxxxxxxxxxxx.c().c(snowmanxxxxxxxxxxxxxxxxx) != snowmanxxxxxxxxxxxxxxxx) {
                                    continue;
                                 }
                              }
                           }
                        } else if (snowmanxxxxxxxxxxxxxx != snowmanxxxx.n()
                           && snowmanxxxxxxxxxxxxxx != snowmanxxxxx.n()
                           && snowmanxxxxxxxxxxxxx != snowmanxxxx.o()
                           && snowmanxxxxxxxxxxxxx != snowmanxxxxx.o()
                           && snowmanxxxxxxxxxxxx != snowmanxxxx.p()
                           && snowmanxxxxxxxxxxxx != snowmanxxxxx.p()) {
                           if (snowman[8].equals("hollow")) {
                              snowmanxxxxxxx.a(snowmanxxxxxxxxxxxxxxx, afi.a.Q(), 2);
                              snowmanxxxxxxxxxxx.add(snowmanxxxxxxxxxxxxxxx);
                           }
                           continue;
                        }
                     }

                     akw snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxx.s(snowmanxxxxxxxxxxxxxxx);
                     if (snowmanxxxxxxxxxxxxxxxx != null) {
                        if (snowmanxxxxxxxxxxxxxxxx instanceof og) {
                           ((og)snowmanxxxxxxxxxxxxxxxx).l();
                        }

                        snowmanxxxxxxx.a(snowmanxxxxxxxxxxxxxxx, afi.cv.Q(), snowmanxx == afi.cv ? 2 : 4);
                     }

                     alz snowmanxxxxxxxxxxxxxxxxx = snowmanxx.a(snowmanxxx);
                     if (snowmanxxxxxxx.a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, 2)) {
                        snowmanxxxxxxxxxxx.add(snowmanxxxxxxxxxxxxxxx);
                        snowmanxxxxxx++;
                        if (snowmanxxxxxxxxxx) {
                           akw snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxx.s(snowmanxxxxxxxxxxxxxxx);
                           if (snowmanxxxxxxxxxxxxxxxxxx != null) {
                              snowmanxxxxxxxx.a("x", snowmanxxxxxxxxxxxxxxx.n());
                              snowmanxxxxxxxx.a("y", snowmanxxxxxxxxxxxxxxx.o());
                              snowmanxxxxxxxx.a("z", snowmanxxxxxxxxxxxxxxx.p());
                              snowmanxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxx);
                           }
                        }
                     }
                  }
               }
            }

            for (cj snowmanxxxxxxxxxxxx : snowmanxxxxxxxxxxx) {
               afh snowmanxxxxxxxxxxxxx = snowmanxxxxxxx.p(snowmanxxxxxxxxxxxx).c();
               snowmanxxxxxxx.b(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx);
            }

            if (snowmanxxxxxx <= 0) {
               throw new bz("commands.fill.failed");
            } else {
               snowman.a(n.a.b, snowmanxxxxxx);
               a(snowman, this, "commands.fill.success", new Object[]{snowmanxxxxxx});
            }
         } else {
            throw new bz("commands.fill.outOfWorld");
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length > 0 && snowman.length <= 3) {
         return a(snowman, 0, snowman);
      } else if (snowman.length > 3 && snowman.length <= 6) {
         return a(snowman, 3, snowman);
      } else if (snowman.length == 7) {
         return a(snowman, afh.c.c());
      } else if (snowman.length == 9) {
         return a(snowman, new String[]{"replace", "destroy", "keep", "hollow", "outline"});
      } else {
         return snowman.length == 10 && "replace".equals(snowman[8]) ? a(snowman, afh.c.c()) : null;
      }
   }
}
