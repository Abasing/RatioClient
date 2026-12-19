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
      if (☃.length == 1 && ☃[0].length() > 0) {
         MinecraftServer ☃ = MinecraftServer.N();
         GameProfile ☃x = ☃.ap().m().a(☃[0]);
         if (☃x == null) {
            throw new bz("commands.deop.failed", ☃[0]);
         } else {
            ☃.ap().b(☃x);
            a(☃, this, "commands.deop.success", new Object[]{☃[0]});
         }
      } else {
         throw new cf("commands.deop.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, MinecraftServer.N().ap().n()) : null;
   }
}
