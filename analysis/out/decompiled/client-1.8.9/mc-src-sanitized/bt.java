import net.minecraft.server.MinecraftServer;

public class bt extends i {
   @Override
   public String c() {
      return "toggledownfall";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.downfall.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      this.d();
      a(snowman, this, "commands.downfall.success", new Object[0]);
   }

   protected void d() {
      ato snowman = MinecraftServer.N().d[0].P();
      snowman.b(!snowman.p());
   }
}
