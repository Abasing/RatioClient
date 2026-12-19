import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bh extends i {
   @Override
   public String c() {
      return "spawnpoint";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.spawnpoint.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length > 1 && snowman.length < 4) {
         throw new cf("commands.spawnpoint.usage");
      } else {
         lf snowman = snowman.length > 0 ? a(snowman, snowman[0]) : b(snowman);
         cj snowmanx = snowman.length > 3 ? a(snowman, snowman, 1, true) : snowman.c();
         if (snowman.o != null) {
            snowman.a(snowmanx, true);
            a(snowman, this, "commands.spawnpoint.success", new Object[]{snowman.e_(), snowmanx.n(), snowmanx.o(), snowmanx.p()});
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, MinecraftServer.N().K());
      } else {
         return snowman.length > 1 && snowman.length <= 4 ? a(snowman, 1, snowman) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
