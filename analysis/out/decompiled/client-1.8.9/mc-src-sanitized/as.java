import java.util.List;
import java.util.regex.Matcher;
import net.minecraft.server.MinecraftServer;

public class as extends i {
   @Override
   public String c() {
      return "pardon-ip";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public boolean a(m var1) {
      return MinecraftServer.N().ap().i().b() && super.a(snowman);
   }

   @Override
   public String c(m var1) {
      return "commands.unbanip.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length == 1 && snowman[0].length() > 1) {
         Matcher snowman = q.a.matcher(snowman[0]);
         if (snowman.matches()) {
            MinecraftServer.N().ap().i().c(snowman[0]);
            a(snowman, this, "commands.unbanip.success", new Object[]{snowman[0]});
         } else {
            throw new cc("commands.unbanip.invalid");
         }
      } else {
         throw new cf("commands.unbanip.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, MinecraftServer.N().ap().i().a()) : null;
   }
}
