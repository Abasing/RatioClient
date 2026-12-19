import net.minecraft.server.MinecraftServer;

public class bi extends i {
   @Override
   public boolean a(m var1) {
      return MinecraftServer.N().T() || super.a(snowman);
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
      adm snowman = (adm)(snowman instanceof wn ? ((wn)snowman).o : MinecraftServer.N().a(0));
      snowman.a(new fb("commands.seed.success", snowman.J()));
   }
}
