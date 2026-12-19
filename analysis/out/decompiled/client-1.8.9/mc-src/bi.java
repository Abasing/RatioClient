import net.minecraft.server.MinecraftServer;

public class bi extends i {
   @Override
   public boolean a(m var1) {
      return MinecraftServer.N().T() || super.a(☃);
   }

   @Override
   public String c() {
      return "seed";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.seed.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      adm ☃ = (adm)(☃ instanceof wn ? ((wn)☃).o : MinecraftServer.N().a(0));
      ☃.a(new fb("commands.seed.success", ☃.J()));
   }
}
