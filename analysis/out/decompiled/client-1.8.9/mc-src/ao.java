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
      int ☃ = MinecraftServer.N().I();
      ☃.a(new fb("commands.players.list", ☃, MinecraftServer.N().J()));
      ☃.a(new fa(MinecraftServer.N().ap().b(☃.length > 0 && "uuids".equalsIgnoreCase(☃[0]))));
      ☃.a(n.a.e, ☃);
   }
}
