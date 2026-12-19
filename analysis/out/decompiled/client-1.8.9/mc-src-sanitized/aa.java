import java.util.List;
import net.minecraft.server.MinecraftServer;

public class aa extends i {
   @Override
   public String c() {
      return "me";
   }

   @Override
   public int a() {
      return 0;
   }

   @Override
   public String c(m var1) {
      return "commands.me.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length <= 0) {
         throw new cf("commands.me.usage");
      } else {
         eu snowman = b(snowman, snowman, 0, !(snowman instanceof wn));
         MinecraftServer.N().ap().a(new fb("chat.type.emote", snowman.f_(), snowman));
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return a(snowman, MinecraftServer.N().K());
   }
}
