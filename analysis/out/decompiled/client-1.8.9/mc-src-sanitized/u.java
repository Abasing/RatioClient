import com.google.common.collect.Lists;
import java.util.LinkedList;
import java.util.List;

public class u extends i {
   @Override
   public String c() {
      return "clone";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.clone.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 9) {
         throw new cf("commands.clone.usage");
      } else {
         snowman.a(n.a.b, 0);
         cj snowman = a(snowman, snowman, 0, false);
         cj snowmanx = a(snowman, snowman, 3, false);
         cj snowmanxx = a(snowman, snowman, 6, false);
         aqe snowmanxxx = new aqe(snowman, snowmanx);
         aqe snowmanxxxx = new aqe(snowmanxx, snowmanxx.a(snowmanxxx.b()));
         int snowmanxxxxx = snowmanxxx.c() * snowmanxxx.d() * snowmanxxx.e();
         if (snowmanxxxxx > 32768) {
            throw new bz("commands.clone.tooManyBlocks", snowmanxxxxx, 32768);
         } else {
            boolean snowmanxxxxxx = false;
            afh snowmanxxxxxxx = null;
            int snowmanxxxxxxxx = -1;
            if ((snowman.length < 11 || !snowman[10].equals("force") && !snowman[10].equals("move")) && snowmanxxx.a(snowmanxxxx)) {
               throw new bz("commands.clone.noOverlap");
            } else {
               if (snowman.length >= 11 && snowman[10].equals("move")) {
                  snowmanxxxxxx = true;
               }

               if (snowmanxxx.b >= 0 && snowmanxxx.e < 256 && snowmanxxxx.b >= 0 && snowmanxxxx.e < 256) {
                  adm snowmanxxxxxxxxx = snowman.e();
                  if (snowmanxxxxxxxxx.a(snowmanxxx) && snowmanxxxxxxxxx.a(snowmanxxxx)) {
                     boolean snowmanxxxxxxxxxx = false;
                     if (snowman.length >= 10) {
                        if (snowman[9].equals("masked")) {
                           snowmanxxxxxxxxxx = true;
                        } else if (snowman[9].equals("filtered")) {
                           if (snowman.length < 12) {
                              throw new cf("commands.clone.usage");
                           }

                           snowmanxxxxxxx = g(snowman, snowman[11]);
                           if (snowman.length >= 13) {
                              snowmanxxxxxxxx = a(snowman[12], 0, 15);
                           }
                        }
                     }

                     List<u.a> snowmanxxxxxxxxxxx = Lists.newArrayList();
                     List<u.a> snowmanxxxxxxxxxxxx = Lists.newArrayList();
                     List<u.a> snowmanxxxxxxxxxxxxx = Lists.newArrayList();
                     LinkedList<cj> snowmanxxxxxxxxxxxxxx = Lists.newLinkedList();
                     cj snowmanxxxxxxxxxxxxxxx = new cj(snowmanxxxx.a - snowmanxxx.a, snowmanxxxx.b - snowmanxxx.b, snowmanxxxx.c - snowmanxxx.c);

                     for (int snowmanxxxxxxxxxxxxxxxx = snowmanxxx.c; snowmanxxxxxxxxxxxxxxxx <= snowmanxxx.f; snowmanxxxxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxxxxx = snowmanxxx.b; snowmanxxxxxxxxxxxxxxxxx <= snowmanxxx.e; snowmanxxxxxxxxxxxxxxxxx++) {
                           for (int snowmanxxxxxxxxxxxxxxxxxx = snowmanxxx.a; snowmanxxxxxxxxxxxxxxxxxx <= snowmanxxx.d; snowmanxxxxxxxxxxxxxxxxxx++) {
                              cj snowmanxxxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
                              cj snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxx);
                              alz snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.p(snowmanxxxxxxxxxxxxxxxxxxx);
                              if ((!snowmanxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxxxxxxx.c() != afi.a)
                                 && (
                                    snowmanxxxxxxx == null
                                       || snowmanxxxxxxxxxxxxxxxxxxxxx.c() == snowmanxxxxxxx
                                          && (snowmanxxxxxxxx < 0 || snowmanxxxxxxxxxxxxxxxxxxxxx.c().c(snowmanxxxxxxxxxxxxxxxxxxxxx) == snowmanxxxxxxxx)
                                 )) {
                                 akw snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.s(snowmanxxxxxxxxxxxxxxxxxxx);
                                 if (snowmanxxxxxxxxxxxxxxxxxxxxxx != null) {
                                    dn snowmanxxxxxxxxxxxxxxxxxxxxxxx = new dn();
                                    snowmanxxxxxxxxxxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx);
                                    snowmanxxxxxxxxxxxx.add(new u.a(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx));
                                    snowmanxxxxxxxxxxxxxx.addLast(snowmanxxxxxxxxxxxxxxxxxxx);
                                 } else if (!snowmanxxxxxxxxxxxxxxxxxxxxx.c().o() && !snowmanxxxxxxxxxxxxxxxxxxxxx.c().d()) {
                                    snowmanxxxxxxxxxxxxx.add(new u.a(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, null));
                                    snowmanxxxxxxxxxxxxxx.addFirst(snowmanxxxxxxxxxxxxxxxxxxx);
                                 } else {
                                    snowmanxxxxxxxxxxx.add(new u.a(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, null));
                                    snowmanxxxxxxxxxxxxxx.addLast(snowmanxxxxxxxxxxxxxxxxxxx);
                                 }
                              }
                           }
                        }
                     }

                     if (snowmanxxxxxx) {
                        for (cj snowmanxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
                           akw snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.s(snowmanxxxxxxxxxxxxxxxx);
                           if (snowmanxxxxxxxxxxxxxxxxx instanceof og) {
                              ((og)snowmanxxxxxxxxxxxxxxxxx).l();
                           }

                           snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxx, afi.cv.Q(), 2);
                        }

                        for (cj snowmanxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx) {
                           snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxx, afi.a.Q(), 3);
                        }
                     }

                     List<u.a> snowmanxxxxxxxxxxxxxxxx = Lists.newArrayList();
                     snowmanxxxxxxxxxxxxxxxx.addAll(snowmanxxxxxxxxxxx);
                     snowmanxxxxxxxxxxxxxxxx.addAll(snowmanxxxxxxxxxxxx);
                     snowmanxxxxxxxxxxxxxxxx.addAll(snowmanxxxxxxxxxxxxx);
                     List<u.a> snowmanxxxxxxxxxxxxxxxxx = Lists.reverse(snowmanxxxxxxxxxxxxxxxx);

                     for (u.a snowmanxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxxxx) {
                        akw snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.s(snowmanxxxxxxxxxxxxxxxxxxx.a);
                        if (snowmanxxxxxxxxxxxxxxxxxxxx instanceof og) {
                           ((og)snowmanxxxxxxxxxxxxxxxxxxxx).l();
                        }

                        snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxx.a, afi.cv.Q(), 2);
                     }

                     snowmanxxxxx = 0;

                     for (u.a snowmanxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxxx) {
                        if (snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxx.a, snowmanxxxxxxxxxxxxxxxxxxx.b, 2)) {
                           snowmanxxxxx++;
                        }
                     }

                     for (u.a snowmanxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxx) {
                        akw snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.s(snowmanxxxxxxxxxxxxxxxxxxxx.a);
                        if (snowmanxxxxxxxxxxxxxxxxxxxx.c != null && snowmanxxxxxxxxxxxxxxxxxxxxx != null) {
                           snowmanxxxxxxxxxxxxxxxxxxxx.c.a("x", snowmanxxxxxxxxxxxxxxxxxxxx.a.n());
                           snowmanxxxxxxxxxxxxxxxxxxxx.c.a("y", snowmanxxxxxxxxxxxxxxxxxxxx.a.o());
                           snowmanxxxxxxxxxxxxxxxxxxxx.c.a("z", snowmanxxxxxxxxxxxxxxxxxxxx.a.p());
                           snowmanxxxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxxx.c);
                           snowmanxxxxxxxxxxxxxxxxxxxxx.p_();
                        }

                        snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxxx.a, snowmanxxxxxxxxxxxxxxxxxxxx.b, 2);
                     }

                     for (u.a snowmanxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxxxx) {
                        snowmanxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxxxxx.a, snowmanxxxxxxxxxxxxxxxxxxxx.b.c());
                     }

                     List<adw> snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.a(snowmanxxx, false);
                     if (snowmanxxxxxxxxxxxxxxxxxxxx != null) {
                        for (adw snowmanxxxxxxxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxxxxxxxx) {
                           if (snowmanxxx.b(snowmanxxxxxxxxxxxxxxxxxxxxx.a)) {
                              cj snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx.a.a(snowmanxxxxxxxxxxxxxxx);
                              snowmanxxxxxxxxx.b(
                                 snowmanxxxxxxxxxxxxxxxxxxxxxx,
                                 snowmanxxxxxxxxxxxxxxxxxxxxx.a(),
                                 (int)(snowmanxxxxxxxxxxxxxxxxxxxxx.b - snowmanxxxxxxxxx.P().f()),
                                 snowmanxxxxxxxxxxxxxxxxxxxxx.c
                              );
                           }
                        }
                     }

                     if (snowmanxxxxx <= 0) {
                        throw new bz("commands.clone.failed");
                     } else {
                        snowman.a(n.a.b, snowmanxxxxx);
                        a(snowman, this, "commands.clone.success", new Object[]{snowmanxxxxx});
                     }
                  } else {
                     throw new bz("commands.clone.outOfWorld");
                  }
               } else {
                  throw new bz("commands.clone.outOfWorld");
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length > 0 && snowman.length <= 3) {
         return a(snowman, 0, snowman);
      } else if (snowman.length > 3 && snowman.length <= 6) {
         return a(snowman, 3, snowman);
      } else if (snowman.length > 6 && snowman.length <= 9) {
         return a(snowman, 6, snowman);
      } else if (snowman.length == 10) {
         return a(snowman, new String[]{"replace", "masked", "filtered"});
      } else if (snowman.length == 11) {
         return a(snowman, new String[]{"normal", "force", "move"});
      } else {
         return snowman.length == 12 && "filtered".equals(snowman[9]) ? a(snowman, afh.c.c()) : null;
      }
   }

   static class a {
      public final cj a;
      public final alz b;
      public final dn c;

      public a(cj var1, alz var2, dn var3) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
      }
   }
}
