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
      if (☃.length > 1 && ☃.length < 4) {
         throw new cf("commands.spawnpoint.usage");
      } else {
         lf ☃ = ☃.length > 0 ? a(☃, ☃[0]) : b(☃);
         cj ☃x = ☃.length > 3 ? a(☃, ☃, 1, true) : ☃.c();
         if (☃.o != null) {
            ☃.a(☃x, true);
            a(☃, this, "commands.spawnpoint.success", new Object[]{☃.e_(), ☃x.n(), ☃x.o(), ☃x.p()});
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, MinecraftServer.N().K());
      } else {
         return ☃.length > 1 && ☃.length <= 4 ? a(☃, 1, ☃) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
