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
      MinecraftServer ☃ = MinecraftServer.N();
      boolean ☃x = false;

      for (int ☃xx = 0; ☃xx < ☃.d.length; ☃xx++) {
         if (☃.d[☃xx] != null) {
            le ☃xxx = ☃.d[☃xx];
            if (!☃xxx.c) {
               ☃xxx.c = true;
               ☃x = true;
            }
         }
      }

      if (☃x) {
         a(☃, this, "commands.save.disabled", new Object[0]);
      } else {
         throw new bz("commands.save-off.alreadyOff");
      }
   }
}
