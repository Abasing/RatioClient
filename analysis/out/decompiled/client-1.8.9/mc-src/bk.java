import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bk extends i {
   @Override
   public String c() {
      return "stats";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.stats.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 1) {
         throw new cf("commands.stats.usage");
      } else {
         boolean ☃;
         if (☃[0].equals("entity")) {
            ☃ = false;
         } else {
            if (!☃[0].equals("block")) {
               throw new cf("commands.stats.usage");
            }

            ☃ = true;
         }

         int ☃x;
         if (☃) {
            if (☃.length < 5) {
               throw new cf("commands.stats.block.usage");
            }

            ☃x = 4;
         } else {
            if (☃.length < 3) {
               throw new cf("commands.stats.entity.usage");
            }

            ☃x = 2;
         }

         String ☃xx = ☃[☃x++];
         if ("set".equals(☃xx)) {
            if (☃.length < ☃x + 3) {
               if (☃x == 5) {
                  throw new cf("commands.stats.block.set.usage");
               }

               throw new cf("commands.stats.entity.set.usage");
            }
         } else {
            if (!"clear".equals(☃xx)) {
               throw new cf("commands.stats.usage");
            }

            if (☃.length < ☃x + 1) {
               if (☃x == 5) {
                  throw new cf("commands.stats.block.clear.usage");
               }

               throw new cf("commands.stats.entity.clear.usage");
            }
         }

         n.a ☃xxx = n.a.a(☃[☃x++]);
         if (☃xxx == null) {
            throw new bz("commands.stats.failed");
         } else {
            adm ☃xxxx = ☃.e();
            n ☃xxxxx;
            if (☃) {
               cj ☃xxxxxx = a(☃, ☃, 1, false);
               akw ☃xxxxxxx = ☃xxxx.s(☃xxxxxx);
               if (☃xxxxxxx == null) {
                  throw new bz("commands.stats.noCompatibleBlock", ☃xxxxxx.n(), ☃xxxxxx.o(), ☃xxxxxx.p());
               }

               if (☃xxxxxxx instanceof akz) {
                  ☃xxxxx = ((akz)☃xxxxxxx).c();
               } else {
                  if (!(☃xxxxxxx instanceof aln)) {
                     throw new bz("commands.stats.noCompatibleBlock", ☃xxxxxx.n(), ☃xxxxxx.o(), ☃xxxxxx.p());
                  }

                  ☃xxxxx = ((aln)☃xxxxxxx).d();
               }
            } else {
               pk ☃xxxxxxxx = b(☃, ☃[1]);
               ☃xxxxx = ☃xxxxxxxx.aU();
            }

            if ("set".equals(☃xx)) {
               String ☃xxxxxxxx = ☃[☃x++];
               String ☃xxxxxxxxx = ☃[☃x];
               if (☃xxxxxxxx.length() == 0 || ☃xxxxxxxxx.length() == 0) {
                  throw new bz("commands.stats.failed");
               }

               n.a(☃xxxxx, ☃xxx, ☃xxxxxxxx, ☃xxxxxxxxx);
               a(☃, this, "commands.stats.success", new Object[]{☃xxx.b(), ☃xxxxxxxxx, ☃xxxxxxxx});
            } else if ("clear".equals(☃xx)) {
               n.a(☃xxxxx, ☃xxx, null, null);
               a(☃, this, "commands.stats.cleared", new Object[]{☃xxx.b()});
            }

            if (☃) {
               cj ☃xxxxxxxx = a(☃, ☃, 1, false);
               akw ☃xxxxxxxxx = ☃xxxx.s(☃xxxxxxxx);
               ☃xxxxxxxxx.p_();
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"entity", "block"});
      } else if (☃.length == 2 && ☃[0].equals("entity")) {
         return a(☃, this.d());
      } else if (☃.length >= 2 && ☃.length <= 4 && ☃[0].equals("block")) {
         return a(☃, 1, ☃);
      } else if ((☃.length != 3 || !☃[0].equals("entity")) && (☃.length != 5 || !☃[0].equals("block"))) {
         if ((☃.length != 4 || !☃[0].equals("entity")) && (☃.length != 6 || !☃[0].equals("block"))) {
            return (☃.length != 6 || !☃[0].equals("entity")) && (☃.length != 8 || !☃[0].equals("block")) ? null : a(☃, this.e());
         } else {
            return a(☃, n.a.c());
         }
      } else {
         return a(☃, new String[]{"set", "clear"});
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   protected List<String> e() {
      Collection<auk> ☃ = MinecraftServer.N().a(0).Z().c();
      List<String> ☃x = Lists.newArrayList();

      for (auk ☃xx : ☃) {
         if (!☃xx.c().b()) {
            ☃x.add(☃xx.b());
         }
      }

      return ☃x;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃.length > 0 && ☃[0].equals("entity") && ☃ == 1;
   }
}
