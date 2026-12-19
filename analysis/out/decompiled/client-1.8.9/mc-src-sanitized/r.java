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
      return MinecraftServer.N().ap().h().b() && super.a(snowman);
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length >= 1 && snowman[0].length() > 0) {
         MinecraftServer snowman = MinecraftServer.N();
         GameProfile snowmanx = snowman.aF().a(snowman[0]);
         if (snowmanx == null) {
            throw new bz("commands.ban.failed", snowman[0]);
         } else {
            String snowmanxx = null;
            if (snowman.length >= 2) {
               snowmanxx = a(snowman, snowman, 1).c();
            }

            md snowmanxxx = new md(snowmanx, null, snowman.e_(), null, snowmanxx);
            snowman.ap().h().a(snowmanxxx);
            lf snowmanxxxx = snowman.ap().a(snowman[0]);
            if (snowmanxxxx != null) {
               snowmanxxxx.a.c("You are banned from this server.");
            }

            a(snowman, this, "commands.ban.success", new Object[]{snowman[0]});
         }
      } else {
         throw new cf("commands.ban.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length >= 1 ? a(snowman, MinecraftServer.N().K()) : null;
   }
}
