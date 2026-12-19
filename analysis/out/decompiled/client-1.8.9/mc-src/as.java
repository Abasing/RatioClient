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
      return MinecraftServer.N().ap().i().b() && super.a(☃);
   }

   @Override
   public String c(m var1) {
      return "commands.unbanip.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length == 1 && ☃[0].length() > 1) {
         Matcher ☃ = q.a.matcher(☃[0]);
         if (☃.matches()) {
            MinecraftServer.N().ap().i().c(☃[0]);
            a(☃, this, "commands.unbanip.success", new Object[]{☃[0]});
         } else {
            throw new cc("commands.unbanip.invalid");
         }
      } else {
         throw new cf("commands.unbanip.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, MinecraftServer.N().ap().i().a()) : null;
   }
}
