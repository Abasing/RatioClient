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
      if (snowman.length <= 0) {
         throw new cf("commands.defaultgamemode.usage");
      } else {
         adp.a snowman = this.h(snowman, snowman[0]);
         this.a(snowman);
         a(snowman, this, "commands.defaultgamemode.success", new Object[]{new fb("gameMode." + snowman.b())});
      }
   }

   protected void a(adp.a var1) {
      MinecraftServer snowman = MinecraftServer.N();
      snowman.a(snowman);
      if (snowman.ax()) {
         for (lf snowmanx : MinecraftServer.N().ap().v()) {
            snowmanx.a(snowman);
            snowmanx.O = 0.0F;
         }
      }
   }
}
