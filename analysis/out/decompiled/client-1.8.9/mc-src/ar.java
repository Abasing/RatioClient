import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ar extends i {
   @Override
   public String c() {
      return "op";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.op.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length == 1 && ☃[0].length() > 0) {
         MinecraftServer ☃ = MinecraftServer.N();
         GameProfile ☃x = ☃.aF().a(☃[0]);
         if (☃x == null) {
            throw new bz("commands.op.failed", ☃[0]);
         } else {
            ☃.ap().a(☃x);
            a(☃, this, "commands.op.success", new Object[]{☃[0]});
         }
      } else {
         throw new cf("commands.op.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         String ☃ = ☃[☃.length - 1];
         List<String> ☃x = Lists.newArrayList();

         for (GameProfile ☃xx : MinecraftServer.N().L()) {
            if (!MinecraftServer.N().ap().h(☃xx) && a(☃, ☃xx.getName())) {
               ☃x.add(☃xx.getName());
            }
         }

         return ☃x;
      } else {
         return null;
      }
   }
}
