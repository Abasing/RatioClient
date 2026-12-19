import net.minecraft.server.MinecraftServer;

public class bg extends i {
   @Override
   public String c() {
      return "setidletimeout";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.setidletimeout.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length != 1) {
         throw new cf("commands.setidletimeout.usage");
      } else {
         int ☃ = a(☃[0], 0);
         MinecraftServer.N().d(☃);
         a(☃, this, "commands.setidletimeout.success", new Object[]{☃});
      }
   }
}
