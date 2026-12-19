import net.minecraft.server.MinecraftServer;

public class ba extends i {
   @Override
   public String c() {
      return "save-on";
   }

   @Override
   public String c(m var1) {
      return "commands.save-on.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      MinecraftServer ☃ = MinecraftServer.N();
      boolean ☃x = false;

      for (int ☃xx = 0; ☃xx < ☃.d.length; ☃xx++) {
         if (☃.d[☃xx] != null) {
            le ☃xxx = ☃.d[☃xx];
            if (☃xxx.c) {
               ☃xxx.c = false;
               ☃x = true;
            }
         }
      }

      if (☃x) {
         a(☃, this, "commands.save.enabled", new Object[0]);
      } else {
         throw new bz("commands.save-on.alreadyOn");
      }
   }
}
