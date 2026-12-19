import java.util.List;

public class be extends i {
   @Override
   public String c() {
      return "setblock";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.setblock.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 4) {
         throw new cf("commands.setblock.usage");
      } else {
         snowman.a(n.a.b, 0);
         cj snowman = a(snowman, snowman, 0, false);
         afh snowmanx = i.g(snowman, snowman[3]);
         int snowmanxx = 0;
         if (snowman.length >= 5) {
            snowmanxx = a(snowman[4], 0, 15);
         }

         adm snowmanxxx = snowman.e();
         if (!snowmanxxx.e(snowman)) {
            throw new bz("commands.setblock.outOfWorld");
         } else {
            dn snowmanxxxx = new dn();
            boolean snowmanxxxxx = false;
            if (snowman.length >= 7 && snowmanx.z()) {
               String snowmanxxxxxx = a(snowman, snowman, 6).c();

               try {
                  snowmanxxxx = ed.a(snowmanxxxxxx);
                  snowmanxxxxx = true;
               } catch (ec var12) {
                  throw new bz("commands.setblock.tagError", var12.getMessage());
               }
            }

            if (snowman.length >= 6) {
               if (snowman[5].equals("destroy")) {
                  snowmanxxx.b(snowman, true);
                  if (snowmanx == afi.a) {
                     a(snowman, this, "commands.setblock.success", new Object[0]);
                     return;
                  }
               } else if (snowman[5].equals("keep") && !snowmanxxx.d(snowman)) {
                  throw new bz("commands.setblock.noChange");
               }
            }

            akw snowmanxxxxxx = snowmanxxx.s(snowman);
            if (snowmanxxxxxx != null) {
               if (snowmanxxxxxx instanceof og) {
                  ((og)snowmanxxxxxx).l();
               }

               snowmanxxx.a(snowman, afi.a.Q(), snowmanx == afi.a ? 2 : 4);
            }

            alz snowmanxxxxxxx = snowmanx.a(snowmanxx);
            if (!snowmanxxx.a(snowman, snowmanxxxxxxx, 2)) {
               throw new bz("commands.setblock.noChange");
            } else {
               if (snowmanxxxxx) {
                  akw snowmanxxxxxxxx = snowmanxxx.s(snowman);
                  if (snowmanxxxxxxxx != null) {
                     snowmanxxxx.a("x", snowman.n());
                     snowmanxxxx.a("y", snowman.o());
                     snowmanxxxx.a("z", snowman.p());
                     snowmanxxxxxxxx.a(snowmanxxxx);
                  }
               }

               snowmanxxx.b(snowman, snowmanxxxxxxx.c());
               snowman.a(n.a.b, 1);
               a(snowman, this, "commands.setblock.success", new Object[0]);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length > 0 && snowman.length <= 3) {
         return a(snowman, 0, snowman);
      } else if (snowman.length == 4) {
         return a(snowman, afh.c.c());
      } else {
         return snowman.length == 6 ? a(snowman, new String[]{"replace", "destroy", "keep"}) : null;
      }
   }
}
