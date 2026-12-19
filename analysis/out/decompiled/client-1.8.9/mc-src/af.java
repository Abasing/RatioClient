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
      if (☃.length < 7) {
         throw new cf("commands.fill.usage");
      } else {
         ☃.a(n.a.b, 0);
         cj ☃ = a(☃, ☃, 0, false);
         cj ☃x = a(☃, ☃, 3, false);
         afh ☃xx = i.g(☃, ☃[6]);
         int ☃xxx = 0;
         if (☃.length >= 8) {
            ☃xxx = a(☃[7], 0, 15);
         }

         cj ☃xxxx = new cj(Math.min(☃.n(), ☃x.n()), Math.min(☃.o(), ☃x.o()), Math.min(☃.p(), ☃x.p()));
         cj ☃xxxxx = new cj(Math.max(☃.n(), ☃x.n()), Math.max(☃.o(), ☃x.o()), Math.max(☃.p(), ☃x.p()));
         int ☃xxxxxx = (☃xxxxx.n() - ☃xxxx.n() + 1) * (☃xxxxx.o() - ☃xxxx.o() + 1) * (☃xxxxx.p() - ☃xxxx.p() + 1);
         if (☃xxxxxx > 32768) {
            throw new bz("commands.fill.tooManyBlocks", ☃xxxxxx, 32768);
         } else if (☃xxxx.o() >= 0 && ☃xxxxx.o() < 256) {
            adm ☃xxxxxxx = ☃.e();

            for (int ☃xxxxxxxx = ☃xxxx.p(); ☃xxxxxxxx < ☃xxxxx.p() + 16; ☃xxxxxxxx += 16) {
               for (int ☃xxxxxxxxx = ☃xxxx.n(); ☃xxxxxxxxx < ☃xxxxx.n() + 16; ☃xxxxxxxxx += 16) {
                  if (!☃xxxxxxx.e(new cj(☃xxxxxxxxx, ☃xxxxx.o() - ☃xxxx.o(), ☃xxxxxxxx))) {
                     throw new bz("commands.fill.outOfWorld");
                  }
               }
            }

            dn ☃xxxxxxxx = new dn();
            boolean ☃xxxxxxxxxx = false;
            if (☃.length >= 10 && ☃xx.z()) {
               String ☃xxxxxxxxxxx = a(☃, ☃, 9).c();

               try {
                  ☃xxxxxxxx = ed.a(☃xxxxxxxxxxx);
                  ☃xxxxxxxxxx = true;
               } catch (ec var21) {
                  throw new bz("commands.fill.tagError", var21.getMessage());
               }
            }

            List<cj> ☃xxxxxxxxxxx = Lists.newArrayList();
            ☃xxxxxx = 0;

            for (int ☃xxxxxxxxxxxx = ☃xxxx.p(); ☃xxxxxxxxxxxx <= ☃xxxxx.p(); ☃xxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxx = ☃xxxx.o(); ☃xxxxxxxxxxxxx <= ☃xxxxx.o(); ☃xxxxxxxxxxxxx++) {
                  for (int ☃xxxxxxxxxxxxxx = ☃xxxx.n(); ☃xxxxxxxxxxxxxx <= ☃xxxxx.n(); ☃xxxxxxxxxxxxxx++) {
                     cj ☃xxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxx);
                     if (☃.length >= 9) {
                        if (!☃[8].equals("outline") && !☃[8].equals("hollow")) {
                           if (☃[8].equals("destroy")) {
                              ☃xxxxxxx.b(☃xxxxxxxxxxxxxxx, true);
                           } else if (☃[8].equals("keep")) {
                              if (!☃xxxxxxx.d(☃xxxxxxxxxxxxxxx)) {
                                 continue;
                              }
                           } else if (☃[8].equals("replace") && !☃xx.z()) {
                              if (☃.length > 9) {
                                 afh ☃xxxxxxxxxxxxxxxx = i.g(☃, ☃[9]);
                                 if (☃xxxxxxx.p(☃xxxxxxxxxxxxxxx).c() != ☃xxxxxxxxxxxxxxxx) {
                                    continue;
                                 }
                              }

                              if (☃.length > 10) {
                                 int ☃xxxxxxxxxxxxxxxx = i.a(☃[10]);
                                 alz ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxx.p(☃xxxxxxxxxxxxxxx);
                                 if (☃xxxxxxxxxxxxxxxxx.c().c(☃xxxxxxxxxxxxxxxxx) != ☃xxxxxxxxxxxxxxxx) {
                                    continue;
                                 }
                              }
                           }
                        } else if (☃xxxxxxxxxxxxxx != ☃xxxx.n()
                           && ☃xxxxxxxxxxxxxx != ☃xxxxx.n()
                           && ☃xxxxxxxxxxxxx != ☃xxxx.o()
                           && ☃xxxxxxxxxxxxx != ☃xxxxx.o()
                           && ☃xxxxxxxxxxxx != ☃xxxx.p()
                           && ☃xxxxxxxxxxxx != ☃xxxxx.p()) {
                           if (☃[8].equals("hollow")) {
                              ☃xxxxxxx.a(☃xxxxxxxxxxxxxxx, afi.a.Q(), 2);
                              ☃xxxxxxxxxxx.add(☃xxxxxxxxxxxxxxx);
                           }
                           continue;
                        }
                     }

                     akw ☃xxxxxxxxxxxxxxxx = ☃xxxxxxx.s(☃xxxxxxxxxxxxxxx);
                     if (☃xxxxxxxxxxxxxxxx != null) {
                        if (☃xxxxxxxxxxxxxxxx instanceof og) {
                           ((og)☃xxxxxxxxxxxxxxxx).l();
                        }

                        ☃xxxxxxx.a(☃xxxxxxxxxxxxxxx, afi.cv.Q(), ☃xx == afi.cv ? 2 : 4);
                     }

                     alz ☃xxxxxxxxxxxxxxxxx = ☃xx.a(☃xxx);
                     if (☃xxxxxxx.a(☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, 2)) {
                        ☃xxxxxxxxxxx.add(☃xxxxxxxxxxxxxxx);
                        ☃xxxxxx++;
                        if (☃xxxxxxxxxx) {
                           akw ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxx.s(☃xxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxxxxxxx != null) {
                              ☃xxxxxxxx.a("x", ☃xxxxxxxxxxxxxxx.n());
                              ☃xxxxxxxx.a("y", ☃xxxxxxxxxxxxxxx.o());
                              ☃xxxxxxxx.a("z", ☃xxxxxxxxxxxxxxx.p());
                              ☃xxxxxxxxxxxxxxxxxx.a(☃xxxxxxxx);
                           }
                        }
                     }
                  }
               }
            }

            for (cj ☃xxxxxxxxxxxx : ☃xxxxxxxxxxx) {
               afh ☃xxxxxxxxxxxxx = ☃xxxxxxx.p(☃xxxxxxxxxxxx).c();
               ☃xxxxxxx.b(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx);
            }

            if (☃xxxxxx <= 0) {
               throw new bz("commands.fill.failed");
            } else {
               ☃.a(n.a.b, ☃xxxxxx);
               a(☃, this, "commands.fill.success", new Object[]{☃xxxxxx});
            }
         } else {
            throw new bz("commands.fill.outOfWorld");
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length > 0 && ☃.length <= 3) {
         return a(☃, 0, ☃);
      } else if (☃.length > 3 && ☃.length <= 6) {
         return a(☃, 3, ☃);
      } else if (☃.length == 7) {
         return a(☃, afh.c.c());
      } else if (☃.length == 9) {
         return a(☃, new String[]{"replace", "destroy", "keep", "hollow", "outline"});
      } else {
         return ☃.length == 10 && "replace".equals(☃[8]) ? a(☃, afh.c.c()) : null;
      }
   }
}
