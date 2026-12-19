import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class at extends i {
   @Override
   public String c() {
      return "pardon";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.unban.usage";
   }

   @Override
   public boolean a(m var1) {
      return MinecraftServer.N().ap().h().b() && super.a(snowman);
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length == 1 && snowman[0].length() > 0) {
         MinecraftServer snowman = MinecraftServer.N();
         GameProfile snowmanx = snowman.ap().h().a(snowman[0]);
         if (snowmanx == null) {
            throw new bz("commands.unban.failed", snowman[0]);
         } else {
            snowman.ap().h().c(snowmanx);
            a(snowman, this, "commands.unban.success", new Object[]{snowman[0]});
         }
      } else {
         throw new cf("commands.unban.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, MinecraftServer.N().ap().h().a()) : null;
   }
}
