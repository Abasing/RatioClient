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
      if (☃.length > 1) {
         if (☃[0].equals("set")) {
            int ☃;
            if (☃[1].equals("day")) {
               ☃ = 1000;
            } else if (☃[1].equals("night")) {
               ☃ = 13000;
            } else {
               ☃ = a(☃[1], 0);
            }

            this.a(☃, ☃);
            a(☃, this, "commands.time.set", new Object[]{☃});
            return;
         }

         if (☃[0].equals("add")) {
            int ☃ = a(☃[1], 0);
            this.b(☃, ☃);
            a(☃, this, "commands.time.added", new Object[]{☃});
            return;
         }

         if (☃[0].equals("query")) {
            if (☃[1].equals("daytime")) {
               int ☃ = (int)(☃.e().L() % 2147483647L);
               ☃.a(n.a.e, ☃);
               a(☃, this, "commands.time.query", new Object[]{☃});
               return;
            }

            if (☃[1].equals("gametime")) {
               int ☃ = (int)(☃.e().K() % 2147483647L);
               ☃.a(n.a.e, ☃);
               a(☃, this, "commands.time.query", new Object[]{☃});
               return;
            }
         }
      }

      throw new cf("commands.time.usage");
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"set", "add", "query"});
      } else if (☃.length == 2 && ☃[0].equals("set")) {
         return a(☃, new String[]{"day", "night"});
      } else {
         return ☃.length == 2 && ☃[0].equals("query") ? a(☃, new String[]{"daytime", "gametime"}) : null;
      }
   }

   protected void a(m var1, int var2) {
      for (int ☃ = 0; ☃ < MinecraftServer.N().d.length; ☃++) {
         MinecraftServer.N().d[☃].b(☃);
      }
   }

   protected void b(m var1, int var2) {
      for (int ☃ = 0; ☃ < MinecraftServer.N().d.length; ☃++) {
         le ☃x = MinecraftServer.N().d[☃];
         ☃x.b(☃x.L() + ☃);
      }
   }
}
