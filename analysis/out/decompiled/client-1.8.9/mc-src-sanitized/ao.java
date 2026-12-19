import net.minecraft.server.MinecraftServer;

public class ao extends i {
   @Override
   public String c() {
      return "list";
   }

   @Override
   public int a() {
      return 0;
   }

   @Override
   public String c(m var1) {
      return "commands.players.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      int snowman = MinecraftServer.N().I();
      snowman.a(new fb("commands.players.list", snowman, MinecraftServer.N().J()));
      snowman.a(new fa(MinecraftServer.N().ap().b(snowman.length > 0 && "uuids".equalsIgnoreCase(snowman[0]))));
      snowman.a(n.a.e, snowman);
   }
}
