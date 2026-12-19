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
      if (☃.length < 1) {
         throw new cf("commands.whitelist.usage");
      } else {
         MinecraftServer ☃ = MinecraftServer.N();
         if (☃[0].equals("on")) {
            ☃.ap().a(true);
            a(☃, this, "commands.whitelist.enabled", new Object[0]);
         } else if (☃[0].equals("off")) {
            ☃.ap().a(false);
            a(☃, this, "commands.whitelist.disabled", new Object[0]);
         } else if (☃[0].equals("list")) {
            ☃.a(new fb("commands.whitelist.list", ☃.ap().l().length, ☃.ap().q().length));
            String[] ☃x = ☃.ap().l();
            ☃.a(new fa(a(☃x)));
         } else if (☃[0].equals("add")) {
            if (☃.length < 2) {
               throw new cf("commands.whitelist.add.usage");
            }

            GameProfile ☃x = ☃.aF().a(☃[1]);
            if (☃x == null) {
               throw new bz("commands.whitelist.add.failed", ☃[1]);
            }

            ☃.ap().d(☃x);
            a(☃, this, "commands.whitelist.add.success", new Object[]{☃[1]});
         } else if (☃[0].equals("remove")) {
            if (☃.length < 2) {
               throw new cf("commands.whitelist.remove.usage");
            }

            GameProfile ☃x = ☃.ap().k().a(☃[1]);
            if (☃x == null) {
               throw new bz("commands.whitelist.remove.failed", ☃[1]);
            }

            ☃.ap().c(☃x);
            a(☃, this, "commands.whitelist.remove.success", new Object[]{☃[1]});
         } else if (☃[0].equals("reload")) {
            ☃.ap().a();
            a(☃, this, "commands.whitelist.reloaded", new Object[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, new String[]{"on", "off", "list", "add", "remove", "reload"});
      } else {
         if (☃.length == 2) {
            if (☃[0].equals("remove")) {
               return a(☃, MinecraftServer.N().ap().l());
            }

            if (☃[0].equals("add")) {
               return a(☃, MinecraftServer.N().aF().a());
            }
         }

         return null;
      }
   }
}
