import net.minecraft.server.MinecraftServer;

public class bl extends i {
   @Override
   public String c() {
      return "stop";
   }

   @Override
   public String c(m var1) {
      return "commands.stop.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (MinecraftServer.N().d != null) {
         a(snowman, this, "commands.stop.start", new Object[0]);
      }

      MinecraftServer.N().w();
   }
}
