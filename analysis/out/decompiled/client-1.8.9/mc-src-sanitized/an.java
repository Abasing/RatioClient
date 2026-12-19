import java.util.List;
import net.minecraft.server.MinecraftServer;

public class an extends i {
   @Override
   public String c() {
      return "banlist";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public boolean a(m var1) {
      return (MinecraftServer.N().ap().i().b() || MinecraftServer.N().ap().h().b()) && super.a(snowman);
   }

   @Override
   public String c(m var1) {
      return "commands.banlist.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length >= 1 && snowman[0].equalsIgnoreCase("ips")) {
         snowman.a(new fb("commands.banlist.ips", MinecraftServer.N().ap().i().a().length));
         snowman.a(new fa(a(MinecraftServer.N().ap().i().a())));
      } else {
         snowman.a(new fb("commands.banlist.players", MinecraftServer.N().ap().h().a().length));
         snowman.a(new fa(a(MinecraftServer.N().ap().h().a())));
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, new String[]{"players", "ips"}) : null;
   }
}
