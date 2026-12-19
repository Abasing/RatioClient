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
      if (snowman.length < 1) {
         throw new cf("commands.stats.usage");
      } else {
         boolean snowman;
         if (snowman[0].equals("entity")) {
            snowman = false;
         } else {
            if (!snowman[0].equals("block")) {
               throw new cf("commands.stats.usage");
            }

            snowman = true;
         }

         int snowmanx;
         if (snowman) {
            if (snowman.length < 5) {
               throw new cf("commands.stats.block.usage");
            }

            snowmanx = 4;
         } else {
            if (snowman.length < 3) {
               throw new cf("commands.stats.entity.usage");
            }

            snowmanx = 2;
         }

         String snowmanxx = snowman[snowmanx++];
         if ("set".equals(snowmanxx)) {
            if (snowman.length < snowmanx + 3) {
               if (snowmanx == 5) {
                  throw new cf("commands.stats.block.set.usage");
               }

               throw new cf("commands.stats.entity.set.usage");
            }
         } else {
            if (!"clear".equals(snowmanxx)) {
               throw new cf("commands.stats.usage");
            }

            if (snowman.length < snowmanx + 1) {
               if (snowmanx == 5) {
                  throw new cf("commands.stats.block.clear.usage");
               }

               throw new cf("commands.stats.entity.clear.usage");
            }
         }

         n.a snowmanxxx = n.a.a(snowman[snowmanx++]);
         if (snowmanxxx == null) {
            throw new bz("commands.stats.failed");
         } else {
            adm snowmanxxxx = snowman.e();
            n snowmanxxxxx;
            if (snowman) {
               cj snowmanxxxxxx = a(snowman, snowman, 1, false);
               akw snowmanxxxxxxx = snowmanxxxx.s(snowmanxxxxxx);
               if (snowmanxxxxxxx == null) {
                  throw new bz("commands.stats.noCompatibleBlock", snowmanxxxxxx.n(), snowmanxxxxxx.o(), snowmanxxxxxx.p());
               }

               if (snowmanxxxxxxx instanceof akz) {
                  snowmanxxxxx = ((akz)snowmanxxxxxxx).c();
               } else {
                  if (!(snowmanxxxxxxx instanceof aln)) {
                     throw new bz("commands.stats.noCompatibleBlock", snowmanxxxxxx.n(), snowmanxxxxxx.o(), snowmanxxxxxx.p());
                  }

                  snowmanxxxxx = ((aln)snowmanxxxxxxx).d();
               }
            } else {
               pk snowmanxxxxxxxx = b(snowman, snowman[1]);
               snowmanxxxxx = snowmanxxxxxxxx.aU();
            }

            if ("set".equals(snowmanxx)) {
               String snowmanxxxxxxxx = snowman[snowmanx++];
               String snowmanxxxxxxxxx = snowman[snowmanx];
               if (snowmanxxxxxxxx.length() == 0 || snowmanxxxxxxxxx.length() == 0) {
                  throw new bz("commands.stats.failed");
               }

               n.a(snowmanxxxxx, snowmanxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx);
               a(snowman, this, "commands.stats.success", new Object[]{snowmanxxx.b(), snowmanxxxxxxxxx, snowmanxxxxxxxx});
            } else if ("clear".equals(snowmanxx)) {
               n.a(snowmanxxxxx, snowmanxxx, null, null);
               a(snowman, this, "commands.stats.cleared", new Object[]{snowmanxxx.b()});
            }

            if (snowman) {
               cj snowmanxxxxxxxx = a(snowman, snowman, 1, false);
               akw snowmanxxxxxxxxx = snowmanxxxx.s(snowmanxxxxxxxx);
               snowmanxxxxxxxxx.p_();
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"entity", "block"});
      } else if (snowman.length == 2 && snowman[0].equals("entity")) {
         return a(snowman, this.d());
      } else if (snowman.length >= 2 && snowman.length <= 4 && snowman[0].equals("block")) {
         return a(snowman, 1, snowman);
      } else if ((snowman.length != 3 || !snowman[0].equals("entity")) && (snowman.length != 5 || !snowman[0].equals("block"))) {
         if ((snowman.length != 4 || !snowman[0].equals("entity")) && (snowman.length != 6 || !snowman[0].equals("block"))) {
            return (snowman.length != 6 || !snowman[0].equals("entity")) && (snowman.length != 8 || !snowman[0].equals("block")) ? null : a(snowman, this.e());
         } else {
            return a(snowman, n.a.c());
         }
      } else {
         return a(snowman, new String[]{"set", "clear"});
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   protected List<String> e() {
      Collection<auk> snowman = MinecraftServer.N().a(0).Z().c();
      List<String> snowmanx = Lists.newArrayList();

      for (auk snowmanxx : snowman) {
         if (!snowmanxx.c().b()) {
            snowmanx.add(snowmanxx.b());
         }
      }

      return snowmanx;
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman.length > 0 && snowman[0].equals("entity") && snowman == 1;
   }
}
