import net.minecraft.server.MinecraftServer;

public class aw extends i {
   @Override
   public String c() {
      return "publish";
   }

   @Override
   public String c(m var1) {
      return "commands.publish.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      String ☃ = MinecraftServer.N().a(adp.a.b, false);
      if (☃ != null) {
         a(☃, this, "commands.publish.started", new Object[]{☃});
      } else {
         a(☃, this, "commands.publish.failed", new Object[0]);
      }
   }
}
