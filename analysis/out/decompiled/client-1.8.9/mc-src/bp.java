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
      if (☃.length < 4) {
         throw new cf("commands.testforblock.usage");
      } else {
         ☃.a(n.a.b, 0);
         cj ☃ = a(☃, ☃, 0, false);
         afh ☃x = afh.b(☃[3]);
         if (☃x == null) {
            throw new cb("commands.setblock.notFound", ☃[3]);
         } else {
            int ☃xx = -1;
            if (☃.length >= 5) {
               ☃xx = a(☃[4], -1, 15);
            }

            adm ☃xxx = ☃.e();
            if (!☃xxx.e(☃)) {
               throw new bz("commands.testforblock.outOfWorld");
            } else {
               dn ☃xxxx = new dn();
               boolean ☃xxxxx = false;
               if (☃.length >= 6 && ☃x.z()) {
                  String ☃xxxxxx = a(☃, ☃, 5).c();

                  try {
                     ☃xxxx = ed.a(☃xxxxxx);
                     ☃xxxxx = true;
                  } catch (ec var13) {
                     throw new bz("commands.setblock.tagError", var13.getMessage());
                  }
               }

               alz ☃xxxxxx = ☃xxx.p(☃);
               afh ☃xxxxxxx = ☃xxxxxx.c();
               if (☃xxxxxxx != ☃x) {
                  throw new bz("commands.testforblock.failed.tile", ☃.n(), ☃.o(), ☃.p(), ☃xxxxxxx.f(), ☃x.f());
               } else {
                  if (☃xx > -1) {
                     int ☃xxxxxxxx = ☃xxxxxx.c().c(☃xxxxxx);
                     if (☃xxxxxxxx != ☃xx) {
                        throw new bz("commands.testforblock.failed.data", ☃.n(), ☃.o(), ☃.p(), ☃xxxxxxxx, ☃xx);
                     }
                  }

                  if (☃xxxxx) {
                     akw ☃xxxxxxxx = ☃xxx.s(☃);
                     if (☃xxxxxxxx == null) {
                        throw new bz("commands.testforblock.failed.tileEntity", ☃.n(), ☃.o(), ☃.p());
                     }

                     dn ☃xxxxxxxxx = new dn();
                     ☃xxxxxxxx.b(☃xxxxxxxxx);
                     if (!dy.a(☃xxxx, ☃xxxxxxxxx, true)) {
                        throw new bz("commands.testforblock.failed.nbt", ☃.n(), ☃.o(), ☃.p());
                     }
                  }

                  ☃.a(n.a.b, 1);
                  a(☃, this, "commands.testforblock.success", new Object[]{☃.n(), ☃.o(), ☃.p()});
               }
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length > 0 && ☃.length <= 3) {
         return a(☃, 0, ☃);
      } else {
         return ☃.length == 4 ? a(☃, afh.c.c()) : null;
      }
   }
}
