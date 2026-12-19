import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class r extends i {
   @Override
   public String c() {
      return "ban";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.ban.usage";
   }

   @Override
   public boolean a(m var1) {
      return MinecraftServer.N().ap().h().b() && super.a(☃);
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length >= 1 && ☃[0].length() > 0) {
         MinecraftServer ☃ = MinecraftServer.N();
         GameProfile ☃x = ☃.aF().a(☃[0]);
         if (☃x == null) {
            throw new bz("commands.ban.failed", ☃[0]);
         } else {
            String ☃xx = null;
            if (☃.length >= 2) {
               ☃xx = a(☃, ☃, 1).c();
            }

            md ☃xxx = new md(☃x, null, ☃.e_(), null, ☃xx);
            ☃.ap().h().a(☃xxx);
            lf ☃xxxx = ☃.ap().a(☃[0]);
            if (☃xxxx != null) {
               ☃xxxx.a.c("You are banned from this server.");
            }

            a(☃, this, "commands.ban.success", new Object[]{☃[0]});
         }
      } else {
         throw new cf("commands.ban.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length >= 1 ? a(☃, MinecraftServer.N().K()) : null;
   }
}
