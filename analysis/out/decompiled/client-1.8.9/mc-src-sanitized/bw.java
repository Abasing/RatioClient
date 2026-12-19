import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bw extends i {
   @Override
   public String c() {
      return "whitelist";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.whitelist.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 1) {
         throw new cf("commands.whitelist.usage");
      } else {
         MinecraftServer snowman = MinecraftServer.N();
         if (snowman[0].equals("on")) {
            snowman.ap().a(true);
            a(snowman, this, "commands.whitelist.enabled", new Object[0]);
         } else if (snowman[0].equals("off")) {
            snowman.ap().a(false);
            a(snowman, this, "commands.whitelist.disabled", new Object[0]);
         } else if (snowman[0].equals("list")) {
            snowman.a(new fb("commands.whitelist.list", snowman.ap().l().length, snowman.ap().q().length));
            String[] snowmanx = snowman.ap().l();
            snowman.a(new fa(a(snowmanx)));
         } else if (snowman[0].equals("add")) {
            if (snowman.length < 2) {
               throw new cf("commands.whitelist.add.usage");
            }

            GameProfile snowmanx = snowman.aF().a(snowman[1]);
            if (snowmanx == null) {
               throw new bz("commands.whitelist.add.failed", snowman[1]);
            }

            snowman.ap().d(snowmanx);
            a(snowman, this, "commands.whitelist.add.success", new Object[]{snowman[1]});
         } else if (snowman[0].equals("remove")) {
            if (snowman.length < 2) {
               throw new cf("commands.whitelist.remove.usage");
            }

            GameProfile snowmanx = snowman.ap().k().a(snowman[1]);
            if (snowmanx == null) {
               throw new bz("commands.whitelist.remove.failed", snowman[1]);
            }

            snowman.ap().c(snowmanx);
            a(snowman, this, "commands.whitelist.remove.success", new Object[]{snowman[1]});
         } else if (snowman[0].equals("reload")) {
            snowman.ap().a();
            a(snowman, this, "commands.whitelist.reloaded", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, new String[]{"on", "off", "list", "add", "remove", "reload"});
      } else {
         if (snowman.length == 2) {
            if (snowman[0].equals("remove")) {
               return a(snowman, MinecraftServer.N().ap().l());
            }

            if (snowman[0].equals("add")) {
               return a(snowman, MinecraftServer.N().aF().a());
            }
         }

         return null;
      }
   }
}
