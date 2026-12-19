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
      if (snowman.length < 9) {
         throw new cf("commands.compare.usage");
      } else {
         snowman.a(n.a.b, 0);
         cj snowman = a(snowman, snowman, 0, false);
         cj snowmanx = a(snowman, snowman, 3, false);
         cj snowmanxx = a(snowman, snowman, 6, false);
         aqe snowmanxxx = new aqe(snowman, snowmanx);
         aqe snowmanxxxx = new aqe(snowmanxx, snowmanxx.a(snowmanxxx.b()));
         int snowmanxxxxx = snowmanxxx.c() * snowmanxxx.d() * snowmanxxx.e();
         if (snowmanxxxxx > 524288) {
            throw new bz("commands.compare.tooManyBlocks", snowmanxxxxx, 524288);
         } else if (snowmanxxx.b >= 0 && snowmanxxx.e < 256 && snowmanxxxx.b >= 0 && snowmanxxxx.e < 256) {
            adm snowmanxxxxxx = snowman.e();
            if (snowmanxxxxxx.a(snowmanxxx) && snowmanxxxxxx.a(snowmanxxxx)) {
               boolean snowmanxxxxxxx = false;
               if (snowman.length > 9 && snowman[9].equals("masked")) {
                  snowmanxxxxxxx = true;
               }

               snowmanxxxxx = 0;
               cj snowmanxxxxxxxx = new cj(snowmanxxxx.a - snowmanxxx.a, snowmanxxxx.b - snowmanxxx.b, snowmanxxxx.c - snowmanxxx.c);
               cj.a snowmanxxxxxxxxx = new cj.a();
               cj.a snowmanxxxxxxxxxx = new cj.a();

               for (int snowmanxxxxxxxxxxx = snowmanxxx.c; snowmanxxxxxxxxxxx <= snowmanxxx.f; snowmanxxxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxxxx = snowmanxxx.b; snowmanxxxxxxxxxxxx <= snowmanxxx.e; snowmanxxxxxxxxxxxx++) {
                     for (int snowmanxxxxxxxxxxxxx = snowmanxxx.a; snowmanxxxxxxxxxxxxx <= snowmanxxx.d; snowmanxxxxxxxxxxxxx++) {
                        snowmanxxxxxxxxx.c(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx);
                        snowmanxxxxxxxxxx.c(snowmanxxxxxxxxxxxxx + snowmanxxxxxxxx.n(), snowmanxxxxxxxxxxxx + snowmanxxxxxxxx.o(), snowmanxxxxxxxxxxx + snowmanxxxxxxxx.p());
                        boolean snowmanxxxxxxxxxxxxxx = false;
                        alz snowmanxxxxxxxxxxxxxxx = snowmanxxxxxx.p(snowmanxxxxxxxxx);
                        if (!snowmanxxxxxxx || snowmanxxxxxxxxxxxxxxx.c() != afi.a) {
                           if (snowmanxxxxxxxxxxxxxxx == snowmanxxxxxx.p(snowmanxxxxxxxxxx)) {
                              akw snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxx.s(snowmanxxxxxxxxx);
                              akw snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxx.s(snowmanxxxxxxxxxx);
                              if (snowmanxxxxxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxxxxxx != null) {
                                 dn snowmanxxxxxxxxxxxxxxxxxx = new dn();
                                 snowmanxxxxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxxx);
                                 snowmanxxxxxxxxxxxxxxxxxx.o("x");
                                 snowmanxxxxxxxxxxxxxxxxxx.o("y");
                                 snowmanxxxxxxxxxxxxxxxxxx.o("z");
                                 dn snowmanxxxxxxxxxxxxxxxxxxx = new dn();
                                 snowmanxxxxxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxxxxxxx);
                                 snowmanxxxxxxxxxxxxxxxxxxx.o("x");
                                 snowmanxxxxxxxxxxxxxxxxxxx.o("y");
                                 snowmanxxxxxxxxxxxxxxxxxxx.o("z");
                                 if (!snowmanxxxxxxxxxxxxxxxxxx.equals(snowmanxxxxxxxxxxxxxxxxxxx)) {
                                    snowmanxxxxxxxxxxxxxx = true;
                                 }
                              } else if (snowmanxxxxxxxxxxxxxxxx != null) {
                                 snowmanxxxxxxxxxxxxxx = true;
                              }
                           } else {
                              snowmanxxxxxxxxxxxxxx = true;
                           }

                           snowmanxxxxx++;
                           if (snowmanxxxxxxxxxxxxxx) {
                              throw new bz("commands.compare.failed");
                           }
                        }
                     }
                  }
               }

               snowman.a(n.a.b, snowmanxxxxx);
               a(snowman, this, "commands.compare.success", new Object[]{snowmanxxxxx});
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
      if (snowman.length > 0 && snowman.length <= 3) {
         return a(snowman, 0, snowman);
      } else if (snowman.length > 3 && snowman.length <= 6) {
         return a(snowman, 3, snowman);
      } else if (snowman.length > 6 && snowman.length <= 9) {
         return a(snowman, 6, snowman);
      } else {
         return snowman.length == 10 ? a(snowman, new String[]{"masked", "all"}) : null;
      }
   }
}
