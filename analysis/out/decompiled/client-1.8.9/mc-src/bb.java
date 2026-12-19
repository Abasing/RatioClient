import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bb extends i {
   @Override
   public String c() {
      return "say";
   }

   @Override
   public int a() {
      return 1;
   }

   @Override
   public String c(m var1) {
      return "commands.say.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length > 0 && ☃[0].length() > 0) {
         eu ☃ = b(☃, ☃, 0, true);
         MinecraftServer.N().ap().a(new fb("chat.type.announcement", ☃.f_(), ☃));
      } else {
         throw new cf("commands.say.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length >= 1 ? a(☃, MinecraftServer.N().K()) : null;
   }
}
