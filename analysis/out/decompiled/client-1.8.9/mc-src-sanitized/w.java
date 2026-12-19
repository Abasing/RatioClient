import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class w extends i {
   @Override
   public String c() {
      return "deop";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.deop.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length == 1 && snowman[0].length() > 0) {
         MinecraftServer snowman = MinecraftServer.N();
         GameProfile snowmanx = snowman.ap().m().a(snowman[0]);
         if (snowmanx == null) {
            throw new bz("commands.deop.failed", snowman[0]);
         } else {
            snowman.ap().b(snowmanx);
            a(snowman, this, "commands.deop.success", new Object[]{snowman[0]});
         }
      } else {
         throw new cf("commands.deop.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, MinecraftServer.N().ap().n()) : null;
   }
}
