import net.minecraft.server.MinecraftServer;

public class az extends i {
   @Override
   public String c() {
      return "save-off";
   }

   @Override
   public String c(m var1) {
      return "commands.save-off.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      MinecraftServer snowman = MinecraftServer.N();
      boolean snowmanx = false;

      for (int snowmanxx = 0; snowmanxx < snowman.d.length; snowmanxx++) {
         if (snowman.d[snowmanxx] != null) {
            le snowmanxxx = snowman.d[snowmanxx];
            if (!snowmanxxx.c) {
               snowmanxxx.c = true;
               snowmanx = true;
            }
         }
      }

      if (snowmanx) {
         a(snowman, this, "commands.save.disabled", new Object[0]);
      } else {
         throw new bz("commands.save-off.alreadyOff");
      }
   }
}
