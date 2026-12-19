import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ah extends i {
   @Override
   public String c() {
      return "gamemode";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.gamemode.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length <= 0) {
         throw new cf("commands.gamemode.usage");
      } else {
         adp.a ☃ = this.h(☃, ☃[0]);
         wn ☃x = ☃.length >= 2 ? a(☃, ☃[1]) : b(☃);
         ☃x.a(☃);
         ☃x.O = 0.0F;
         if (☃.e().Q().b("sendCommandFeedback")) {
            ☃x.a(new fb("gameMode.changed"));
         }

         eu ☃xx = new fb("gameMode." + ☃.b());
         if (☃x != ☃) {
            a(☃, this, 1, "commands.gamemode.success.other", new Object[]{☃x.e_(), ☃xx});
         } else {
            a(☃, this, 1, "commands.gamemode.success.self", new Object[]{☃xx});
         }
      }
   }

   protected adp.a h(m var1, String var2) throws cb {
      if (☃.equalsIgnoreCase(adp.a.b.b()) || ☃.equalsIgnoreCase("s")) {
         return adp.a.b;
      } else if (☃.equalsIgnoreCase(adp.a.c.b()) || ☃.equalsIgnoreCase("c")) {
         return adp.a.c;
      } else if (☃.equalsIgnoreCase(adp.a.d.b()) || ☃.equalsIgnoreCase("a")) {
         return adp.a.d;
      } else {
         return !☃.equalsIgnoreCase(adp.a.e.b()) && !☃.equalsIgnoreCase("sp") ? adp.a(a(☃, 0, adp.a.values().length - 2)) : adp.a.e;
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"survival", "creative", "adventure", "spectator"});
      } else {
         return ☃.length == 2 ? a(☃, this.d()) : null;
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 1;
   }
}
