import net.minecraft.server.MinecraftServer;

public class y extends ah {
   @Override
   public String c() {
      return "defaultgamemode";
   }

   @Override
   public String c(m var1) {
      return "commands.defaultgamemode.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length <= 0) {
         throw new cf("commands.defaultgamemode.usage");
      } else {
         adp.a ☃ = this.h(☃, ☃[0]);
         this.a(☃);
         a(☃, this, "commands.defaultgamemode.success", new Object[]{new fb("gameMode." + ☃.b())});
      }
   }

   protected void a(adp.a var1) {
      MinecraftServer ☃ = MinecraftServer.N();
      ☃.a(☃);
      if (☃.ax()) {
         for (lf ☃x : MinecraftServer.N().ap().v()) {
            ☃x.a(☃);
            ☃x.O = 0.0F;
         }
      }
   }
}
