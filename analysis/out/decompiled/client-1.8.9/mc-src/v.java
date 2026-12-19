import java.util.List;

public class v extends i {
   @Override
   public String c() {
      return "testforblocks";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.compare.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 9) {
         throw new cf("commands.compare.usage");
      } else {
         ☃.a(n.a.b, 0);
         cj ☃ = a(☃, ☃, 0, false);
         cj ☃x = a(☃, ☃, 3, false);
         cj ☃xx = a(☃, ☃, 6, false);
         aqe ☃xxx = new aqe(☃, ☃x);
         aqe ☃xxxx = new aqe(☃xx, ☃xx.a(☃xxx.b()));
         int ☃xxxxx = ☃xxx.c() * ☃xxx.d() * ☃xxx.e();
         if (☃xxxxx > 524288) {
            throw new bz("commands.compare.tooManyBlocks", ☃xxxxx, 524288);
         } else if (☃xxx.b >= 0 && ☃xxx.e < 256 && ☃xxxx.b >= 0 && ☃xxxx.e < 256) {
            adm ☃xxxxxx = ☃.e();
            if (☃xxxxxx.a(☃xxx) && ☃xxxxxx.a(☃xxxx)) {
               boolean ☃xxxxxxx = false;
               if (☃.length > 9 && ☃[9].equals("masked")) {
                  ☃xxxxxxx = true;
               }

               ☃xxxxx = 0;
               cj ☃xxxxxxxx = new cj(☃xxxx.a - ☃xxx.a, ☃xxxx.b - ☃xxx.b, ☃xxxx.c - ☃xxx.c);
               cj.a ☃xxxxxxxxx = new cj.a();
               cj.a ☃xxxxxxxxxx = new cj.a();

               for (int ☃xxxxxxxxxxx = ☃xxx.c; ☃xxxxxxxxxxx <= ☃xxx.f; ☃xxxxxxxxxxx++) {
                  for (int ☃xxxxxxxxxxxx = ☃xxx.b; ☃xxxxxxxxxxxx <= ☃xxx.e; ☃xxxxxxxxxxxx++) {
                     for (int ☃xxxxxxxxxxxxx = ☃xxx.a; ☃xxxxxxxxxxxxx <= ☃xxx.d; ☃xxxxxxxxxxxxx++) {
                        ☃xxxxxxxxx.c(☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx);
                        ☃xxxxxxxxxx.c(☃xxxxxxxxxxxxx + ☃xxxxxxxx.n(), ☃xxxxxxxxxxxx + ☃xxxxxxxx.o(), ☃xxxxxxxxxxx + ☃xxxxxxxx.p());
                        boolean ☃xxxxxxxxxxxxxx = false;
                        alz ☃xxxxxxxxxxxxxxx = ☃xxxxxx.p(☃xxxxxxxxx);
                        if (!☃xxxxxxx || ☃xxxxxxxxxxxxxxx.c() != afi.a) {
                           if (☃xxxxxxxxxxxxxxx == ☃xxxxxx.p(☃xxxxxxxxxx)) {
                              akw ☃xxxxxxxxxxxxxxxx = ☃xxxxxx.s(☃xxxxxxxxx);
                              akw ☃xxxxxxxxxxxxxxxxx = ☃xxxxxx.s(☃xxxxxxxxxx);
                              if (☃xxxxxxxxxxxxxxxx != null && ☃xxxxxxxxxxxxxxxxx != null) {
                                 dn ☃xxxxxxxxxxxxxxxxxx = new dn();
                                 ☃xxxxxxxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxxxx);
                                 ☃xxxxxxxxxxxxxxxxxx.o("x");
                                 ☃xxxxxxxxxxxxxxxxxx.o("y");
                                 ☃xxxxxxxxxxxxxxxxxx.o("z");
                                 dn ☃xxxxxxxxxxxxxxxxxxx = new dn();
                                 ☃xxxxxxxxxxxxxxxxx.b(☃xxxxxxxxxxxxxxxxxxx);
                                 ☃xxxxxxxxxxxxxxxxxxx.o("x");
                                 ☃xxxxxxxxxxxxxxxxxxx.o("y");
                                 ☃xxxxxxxxxxxxxxxxxxx.o("z");
                                 if (!☃xxxxxxxxxxxxxxxxxx.equals(☃xxxxxxxxxxxxxxxxxxx)) {
                                    ☃xxxxxxxxxxxxxx = true;
                                 }
                              } else if (☃xxxxxxxxxxxxxxxx != null) {
                                 ☃xxxxxxxxxxxxxx = true;
                              }
                           } else {
                              ☃xxxxxxxxxxxxxx = true;
                           }

                           ☃xxxxx++;
                           if (☃xxxxxxxxxxxxxx) {
                              throw new bz("commands.compare.failed");
                           }
                        }
                     }
                  }
               }

               ☃.a(n.a.b, ☃xxxxx);
               a(☃, this, "commands.compare.success", new Object[]{☃xxxxx});
            } else {
               throw new bz("commands.compare.outOfWorld");
            }
         } else {
            throw new bz("commands.compare.outOfWorld");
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
      } else {
         return ☃.length == 10 ? a(☃, new String[]{"masked", "all"}) : null;
      }
   }
}
