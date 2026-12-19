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
      if (snowman.length == 1 && snowman[0].length() > 0) {
         MinecraftServer snowman = MinecraftServer.N();
         GameProfile snowmanx = snowman.aF().a(snowman[0]);
         if (snowmanx == null) {
            throw new bz("commands.op.failed", snowman[0]);
         } else {
            snowman.ap().a(snowmanx);
            a(snowman, this, "commands.op.success", new Object[]{snowman[0]});
         }
      } else {
         throw new cf("commands.op.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         String snowman = snowman[snowman.length - 1];
         List<String> snowmanx = Lists.newArrayList();

         for (GameProfile snowmanxx : MinecraftServer.N().L()) {
            if (!MinecraftServer.N().ap().h(snowmanxx) && a(snowman, snowmanxx.getName())) {
               snowmanx.add(snowmanxx.getName());
            }
         }

         return snowmanx;
      } else {
         return null;
      }
   }
}
