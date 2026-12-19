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
      if (☃.length < 9) {
         throw new cf("commands.clone.usage");
      } else {
         ☃.a(n.a.b, 0);
         cj ☃ = a(☃, ☃, 0, false);
         cj ☃x = a(☃, ☃, 3, false);
         cj ☃xx = a(☃, ☃, 6, false);
         aqe ☃xxx = new aqe(☃, ☃x);
         aqe ☃xxxx = new aqe(☃xx, ☃xx.a(☃xxx.b()));
         int ☃xxxxx = ☃xxx.c() * ☃xxx.d() * ☃xxx.e();
         if (☃xxxxx > 32768) {
            throw new bz("commands.clone.tooManyBlocks", ☃xxxxx, 32768);
         } else {
            boolean ☃xxxxxx = false;
            afh ☃xxxxxxx = null;
            int ☃xxxxxxxx = -1;
            if ((☃.length < 11 || !☃[10].equals("force") && !☃[10].equals("move")) && ☃xxx.a(☃xxxx)) {
               throw new bz("commands.clone.noOverlap");
            } else {
               if (☃.length >= 11 && ☃[10].equals("move")) {
                  ☃xxxxxx = true;
               }

               if (☃xxx.b >= 0 && ☃xxx.e < 256 && ☃xxxx.b >= 0 && ☃xxxx.e < 256) {
                  adm ☃xxxxxxxxx = ☃.e();
                  if (☃xxxxxxxxx.a(☃xxx) && ☃xxxxxxxxx.a(☃xxxx)) {
                     boolean ☃xxxxxxxxxx = false;
                     if (☃.length >= 10) {
                        if (☃[9].equals("masked")) {
                           ☃xxxxxxxxxx = true;
                        } else if (☃[9].equals("filtered")) {
                           if (☃.length < 12) {
                              throw new cf("commands.clone.usage");
                           }

                           ☃xxxxxxx = g(☃, ☃[11]);
                           if (☃.length >= 13) {
                              ☃xxxxxxxx = a(☃[12], 0, 15);
                           }
                        }
                     }

                     List<u.a> ☃xxxxxxxxxxx = Lists.newArrayList();
                     List<u.a> ☃xxxxxxxxxxxx = Lists.newArrayList();
                     List<u.a> ☃xxxxxxxxxxxxx = Lists.newArrayList();
                     LinkedList<cj> ☃xxxxxxxxxxxxxx = Lists.newLinkedList();
                     cj ☃xxxxxxxxxxxxxxx = new cj(☃xxxx.a - ☃xxx.a, ☃xxxx.b - ☃xxx.b, ☃xxxx.c - ☃xxx.c);

                     for (int ☃xxxxxxxxxxxxxxxx = ☃xxx.c; ☃xxxxxxxxxxxxxxxx <= ☃xxx.f; ☃xxxxxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxxxxx = ☃xxx.b; ☃xxxxxxxxxxxxxxxxx <= ☃xxx.e; ☃xxxxxxxxxxxxxxxxx++) {
                           for (int ☃xxxxxxxxxxxxxxxxxx = ☃xxx.a; ☃xxxxxxxxxxxxxxxxxx <= ☃xxx.d; ☃xxxxxxxxxxxxxxxxxx++) {
                              cj ☃xxxxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
                              cj ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxx);
                              alz ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx.p(☃xxxxxxxxxxxxxxxxxxx);
                              if ((!☃xxxxxxxxxx || ☃xxxxxxxxxxxxxxxxxxxxx.c() != afi.a)
                                 && (
                                    ☃xxxxxxx == null
                                       || ☃xxxxxxxxxxxxxxxxxxxxx.c() == ☃xxxxxxx
                                          && (☃xxxxxxxx < 0 || ☃xxxxxxxxxxxxxxxxxxxxx.c().c(☃xxxxxxxxxxxxxxxxxxxxx) == ☃xxxxxxxx)
                                 )) {
                                 akw ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx.s(☃xxxxxxxxxxxxxxxxxxx);
                                 if (☃xxxxxxxxxxxxxxxxxxxxxx != null) {
                                    dn ☃xxxxxxxxxxxxxxxxxxxxxxx = new dn();
                                    ☃xxxxxxxxxxxxxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxxxxxxxxx);
                                    ☃xxxxxxxxxxxx.add(new u.a(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx));
                                    ☃xxxxxxxxxxxxxx.addLast(☃xxxxxxxxxxxxxxxxxxx);
                                 } else if (!☃xxxxxxxxxxxxxxxxxxxxx.c().o() && !☃xxxxxxxxxxxxxxxxxxxxx.c().d()) {
                                    ☃xxxxxxxxxxxxx.add(new u.a(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, null));
                                    ☃xxxxxxxxxxxxxx.addFirst(☃xxxxxxxxxxxxxxxxxxx);
                                 } else {
                                    ☃xxxxxxxxxxx.add(new u.a(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, null));
                                    ☃xxxxxxxxxxxxxx.addLast(☃xxxxxxxxxxxxxxxxxxx);
                                 }
                              }
                           }
                        }
                     }

                     if (☃xxxxxx) {
                        for (cj ☃xxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
                           akw ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxx.s(☃xxxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxxxxxx instanceof og) {
                              ((og)☃xxxxxxxxxxxxxxxxx).l();
                           }

                           ☃xxxxxxxxx.a(☃xxxxxxxxxxxxxxxx, afi.cv.Q(), 2);
                        }

                        for (cj ☃xxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxx) {
                           ☃xxxxxxxxx.a(☃xxxxxxxxxxxxxxxx, afi.a.Q(), 3);
                        }
                     }

                     List<u.a> ☃xxxxxxxxxxxxxxxx = Lists.newArrayList();
                     ☃xxxxxxxxxxxxxxxx.addAll(☃xxxxxxxxxxx);
                     ☃xxxxxxxxxxxxxxxx.addAll(☃xxxxxxxxxxxx);
                     ☃xxxxxxxxxxxxxxxx.addAll(☃xxxxxxxxxxxxx);
                     List<u.a> ☃xxxxxxxxxxxxxxxxx = Lists.reverse(☃xxxxxxxxxxxxxxxx);

                     for (u.a ☃xxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxxxx) {
                        akw ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx.s(☃xxxxxxxxxxxxxxxxxxx.a);
                        if (☃xxxxxxxxxxxxxxxxxxxx instanceof og) {
                           ((og)☃xxxxxxxxxxxxxxxxxxxx).l();
                        }

                        ☃xxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxx.a, afi.cv.Q(), 2);
                     }

                     ☃xxxxx = 0;

                     for (u.a ☃xxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxxx) {
                        if (☃xxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxx.a, ☃xxxxxxxxxxxxxxxxxxx.b, 2)) {
                           ☃xxxxx++;
                        }
                     }

                     for (u.a ☃xxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxx) {
                        akw ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx.s(☃xxxxxxxxxxxxxxxxxxxx.a);
                        if (☃xxxxxxxxxxxxxxxxxxxx.c != null && ☃xxxxxxxxxxxxxxxxxxxxx != null) {
                           ☃xxxxxxxxxxxxxxxxxxxx.c.a("x", ☃xxxxxxxxxxxxxxxxxxxx.a.n());
                           ☃xxxxxxxxxxxxxxxxxxxx.c.a("y", ☃xxxxxxxxxxxxxxxxxxxx.a.o());
                           ☃xxxxxxxxxxxxxxxxxxxx.c.a("z", ☃xxxxxxxxxxxxxxxxxxxx.a.p());
                           ☃xxxxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxxx.c);
                           ☃xxxxxxxxxxxxxxxxxxxxx.p_();
                        }

                        ☃xxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxxx.a, ☃xxxxxxxxxxxxxxxxxxxx.b, 2);
                     }

                     for (u.a ☃xxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxxxx) {
                        ☃xxxxxxxxx.b(☃xxxxxxxxxxxxxxxxxxxx.a, ☃xxxxxxxxxxxxxxxxxxxx.b.c());
                     }

                     List<adw> ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx.a(☃xxx, false);
                     if (☃xxxxxxxxxxxxxxxxxxxx != null) {
                        for (adw ☃xxxxxxxxxxxxxxxxxxxxx : ☃xxxxxxxxxxxxxxxxxxxx) {
                           if (☃xxx.b(☃xxxxxxxxxxxxxxxxxxxxx.a)) {
                              cj ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx.a.a(☃xxxxxxxxxxxxxxx);
                              ☃xxxxxxxxx.b(
                                 ☃xxxxxxxxxxxxxxxxxxxxxx,
                                 ☃xxxxxxxxxxxxxxxxxxxxx.a(),
                                 (int)(☃xxxxxxxxxxxxxxxxxxxxx.b - ☃xxxxxxxxx.P().f()),
                                 ☃xxxxxxxxxxxxxxxxxxxxx.c
                              );
                           }
                        }
                     }

                     if (☃xxxxx <= 0) {
                        throw new bz("commands.clone.failed");
                     } else {
                        ☃.a(n.a.b, ☃xxxxx);
                        a(☃, this, "commands.clone.success", new Object[]{☃xxxxx});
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
      if (☃.length > 0 && ☃.length <= 3) {
         return a(☃, 0, ☃);
      } else if (☃.length > 3 && ☃.length <= 6) {
         return a(☃, 3, ☃);
      } else if (☃.length > 6 && ☃.length <= 9) {
         return a(☃, 6, ☃);
      } else if (☃.length == 10) {
         return a(☃, new String[]{"replace", "masked", "filtered"});
      } else if (☃.length == 11) {
         return a(☃, new String[]{"normal", "force", "move"});
      } else {
         return ☃.length == 12 && "filtered".equals(☃[9]) ? a(☃, afh.c.c()) : null;
      }
   }

   static class a {
      public final cj a;
      public final alz b;
      public final dn c;

      public a(cj var1, alz var2, dn var3) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
      }
   }
}
