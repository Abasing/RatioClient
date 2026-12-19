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
      if (☃.length < 4) {
         throw new cf("commands.setblock.usage");
      } else {
         ☃.a(n.a.b, 0);
         cj ☃ = a(☃, ☃, 0, false);
         afh ☃x = i.g(☃, ☃[3]);
         int ☃xx = 0;
         if (☃.length >= 5) {
            ☃xx = a(☃[4], 0, 15);
         }

         adm ☃xxx = ☃.e();
         if (!☃xxx.e(☃)) {
            throw new bz("commands.setblock.outOfWorld");
         } else {
            dn ☃xxxx = new dn();
            boolean ☃xxxxx = false;
            if (☃.length >= 7 && ☃x.z()) {
               String ☃xxxxxx = a(☃, ☃, 6).c();

               try {
                  ☃xxxx = ed.a(☃xxxxxx);
                  ☃xxxxx = true;
               } catch (ec var12) {
                  throw new bz("commands.setblock.tagError", var12.getMessage());
               }
            }

            if (☃.length >= 6) {
               if (☃[5].equals("destroy")) {
                  ☃xxx.b(☃, true);
                  if (☃x == afi.a) {
                     a(☃, this, "commands.setblock.success", new Object[0]);
                     return;
                  }
               } else if (☃[5].equals("keep") && !☃xxx.d(☃)) {
                  throw new bz("commands.setblock.noChange");
               }
            }

            akw ☃xxxxxx = ☃xxx.s(☃);
            if (☃xxxxxx != null) {
               if (☃xxxxxx instanceof og) {
                  ((og)☃xxxxxx).l();
               }

               ☃xxx.a(☃, afi.a.Q(), ☃x == afi.a ? 2 : 4);
            }

            alz ☃xxxxxxx = ☃x.a(☃xx);
            if (!☃xxx.a(☃, ☃xxxxxxx, 2)) {
               throw new bz("commands.setblock.noChange");
            } else {
               if (☃xxxxx) {
                  akw ☃xxxxxxxx = ☃xxx.s(☃);
                  if (☃xxxxxxxx != null) {
                     ☃xxxx.a("x", ☃.n());
                     ☃xxxx.a("y", ☃.o());
                     ☃xxxx.a("z", ☃.p());
                     ☃xxxxxxxx.a(☃xxxx);
                  }
               }

               ☃xxx.b(☃, ☃xxxxxxx.c());
               ☃.a(n.a.b, 1);
               a(☃, this, "commands.setblock.success", new Object[0]);
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length > 0 && ☃.length <= 3) {
         return a(☃, 0, ☃);
      } else if (☃.length == 4) {
         return a(☃, afh.c.c());
      } else {
         return ☃.length == 6 ? a(☃, new String[]{"replace", "destroy", "keep"}) : null;
      }
   }
}
