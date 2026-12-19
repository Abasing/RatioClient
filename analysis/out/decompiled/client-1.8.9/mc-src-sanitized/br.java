import java.util.List;
import net.minecraft.server.MinecraftServer;

public class br extends i {
   @Override
   public String c() {
      return "time";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.time.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length > 1) {
         if (snowman[0].equals("set")) {
            int snowman;
            if (snowman[1].equals("day")) {
               snowman = 1000;
            } else if (snowman[1].equals("night")) {
               snowman = 13000;
            } else {
               snowman = a(snowman[1], 0);
            }

            this.a(snowman, snowman);
            a(snowman, this, "commands.time.set", new Object[]{snowman});
            return;
         }

         if (snowman[0].equals("add")) {
            int snowman = a(snowman[1], 0);
            this.b(snowman, snowman);
            a(snowman, this, "commands.time.added", new Object[]{snowman});
            return;
         }

         if (snowman[0].equals("query")) {
            if (snowman[1].equals("daytime")) {
               int snowman = (int)(snowman.e().L() % 2147483647L);
               snowman.a(n.a.e, snowman);
               a(snowman, this, "commands.time.query", new Object[]{snowman});
               return;
            }

            if (snowman[1].equals("gametime")) {
               int snowman = (int)(snowman.e().K() % 2147483647L);
               snowman.a(n.a.e, snowman);
               a(snowman, this, "commands.time.query", new Object[]{snowman});
               return;
            }
         }
      }

      throw new cf("commands.time.usage");
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"set", "add", "query"});
      } else if (snowman.length == 2 && snowman[0].equals("set")) {
         return a(snowman, new String[]{"day", "night"});
      } else {
         return snowman.length == 2 && snowman[0].equals("query") ? a(snowman, new String[]{"daytime", "gametime"}) : null;
      }
   }

   protected void a(m var1, int var2) {
      for (int snowman = 0; snowman < MinecraftServer.N().d.length; snowman++) {
         MinecraftServer.N().d[snowman].b(snowman);
      }
   }

   protected void b(m var1, int var2) {
      for (int snowman = 0; snowman < MinecraftServer.N().d.length; snowman++) {
         le snowmanx = MinecraftServer.N().d[snowman];
         snowmanx.b(snowmanx.L() + snowman);
      }
   }
}
