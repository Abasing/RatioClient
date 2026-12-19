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
      return MinecraftServer.N().ap().h().b() && super.a(☃);
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length == 1 && ☃[0].length() > 0) {
         MinecraftServer ☃ = MinecraftServer.N();
         GameProfile ☃x = ☃.ap().h().a(☃[0]);
         if (☃x == null) {
            throw new bz("commands.unban.failed", ☃[0]);
         } else {
            ☃.ap().h().c(☃x);
            a(☃, this, "commands.unban.success", new Object[]{☃[0]});
         }
      } else {
         throw new cf("commands.unban.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, MinecraftServer.N().ap().h().a()) : null;
   }
}
