import java.util.List;

public class bp extends i {
   @Override
   public String c() {
      return "testforblock";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.testforblock.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 4) {
         throw new cf("commands.testforblock.usage");
      } else {
         snowman.a(n.a.b, 0);
         cj snowman = a(snowman, snowman, 0, false);
         afh snowmanx = afh.b(snowman[3]);
         if (snowmanx == null) {
            throw new cb("commands.setblock.notFound", snowman[3]);
         } else {
            int snowmanxx = -1;
            if (snowman.length >= 5) {
               snowmanxx = a(snowman[4], -1, 15);
            }

            adm snowmanxxx = snowman.e();
            if (!snowmanxxx.e(snowman)) {
               throw new bz("commands.testforblock.outOfWorld");
            } else {
               dn snowmanxxxx = new dn();
               boolean snowmanxxxxx = false;
               if (snowman.length >= 6 && snowmanx.z()) {
                  String snowmanxxxxxx = a(snowman, snowman, 5).c();

                  try {
                     snowmanxxxx = ed.a(snowmanxxxxxx);
                     snowmanxxxxx = true;
                  } catch (ec var13) {
                     throw new bz("commands.setblock.tagError", var13.getMessage());
                  }
               }

               alz snowmanxxxxxx = snowmanxxx.p(snowman);
               afh snowmanxxxxxxx = snowmanxxxxxx.c();
               if (snowmanxxxxxxx != snowmanx) {
                  throw new bz("commands.testforblock.failed.tile", snowman.n(), snowman.o(), snowman.p(), snowmanxxxxxxx.f(), snowmanx.f());
               } else {
                  if (snowmanxx > -1) {
                     int snowmanxxxxxxxx = snowmanxxxxxx.c().c(snowmanxxxxxx);
                     if (snowmanxxxxxxxx != snowmanxx) {
                        throw new bz("commands.testforblock.failed.data", snowman.n(), snowman.o(), snowman.p(), snowmanxxxxxxxx, snowmanxx);
                     }
                  }

                  if (snowmanxxxxx) {
                     akw snowmanxxxxxxxx = snowmanxxx.s(snowman);
                     if (snowmanxxxxxxxx == null) {
                        throw new bz("commands.testforblock.failed.tileEntity", snowman.n(), snowman.o(), snowman.p());
                     }

                     dn snowmanxxxxxxxxx = new dn();
                     snowmanxxxxxxxx.b(snowmanxxxxxxxxx);
                     if (!dy.a(snowmanxxxx, snowmanxxxxxxxxx, true)) {
                        throw new bz("commands.testforblock.failed.nbt", snowman.n(), snowman.o(), snowman.p());
                     }
                  }

                  snowman.a(n.a.b, 1);
                  a(snowman, this, "commands.testforblock.success", new Object[]{snowman.n(), snowman.o(), snowman.p()});
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length > 0 && snowman.length <= 3) {
         return a(snowman, 0, snowman);
      } else {
         return snowman.length == 4 ? a(snowman, afh.c.c()) : null;
      }
   }
}
