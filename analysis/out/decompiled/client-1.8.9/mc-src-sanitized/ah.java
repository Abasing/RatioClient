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
      if (snowman.length <= 0) {
         throw new cf("commands.gamemode.usage");
      } else {
         adp.a snowman = this.h(snowman, snowman[0]);
         wn snowmanx = snowman.length >= 2 ? a(snowman, snowman[1]) : b(snowman);
         snowmanx.a(snowman);
         snowmanx.O = 0.0F;
         if (snowman.e().Q().b("sendCommandFeedback")) {
            snowmanx.a(new fb("gameMode.changed"));
         }

         eu snowmanxx = new fb("gameMode." + snowman.b());
         if (snowmanx != snowman) {
            a(snowman, this, 1, "commands.gamemode.success.other", new Object[]{snowmanx.e_(), snowmanxx});
         } else {
            a(snowman, this, 1, "commands.gamemode.success.self", new Object[]{snowmanxx});
         }
      }
   }

   protected adp.a h(m var1, String var2) throws cb {
      if (snowman.equalsIgnoreCase(adp.a.b.b()) || snowman.equalsIgnoreCase("s")) {
         return adp.a.b;
      } else if (snowman.equalsIgnoreCase(adp.a.c.b()) || snowman.equalsIgnoreCase("c")) {
         return adp.a.c;
      } else if (snowman.equalsIgnoreCase(adp.a.d.b()) || snowman.equalsIgnoreCase("a")) {
         return adp.a.d;
      } else {
         return !snowman.equalsIgnoreCase(adp.a.e.b()) && !snowman.equalsIgnoreCase("sp") ? adp.a(a(snowman, 0, adp.a.values().length - 2)) : adp.a.e;
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"survival", "creative", "adventure", "spectator"});
      } else {
         return snowman.length == 2 ? a(snowman, this.d()) : null;
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 1;
   }
}
