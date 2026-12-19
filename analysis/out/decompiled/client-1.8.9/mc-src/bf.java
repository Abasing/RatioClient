import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bf extends i {
   @Override
   public String c() {
      return "setworldspawn";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.setworldspawn.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      cj ☃;
      if (☃.length == 0) {
         ☃ = b(☃).c();
      } else {
         if (☃.length != 3 || ☃.e() == null) {
            throw new cf("commands.setworldspawn.usage");
         }

         ☃ = a(☃, ☃, 0, true);
      }

      ☃.e().B(☃);
      MinecraftServer.N().ap().a(new ht(☃));
      a(☃, this, "commands.setworldspawn.success", new Object[]{☃.n(), ☃.o(), ☃.p()});
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length > 0 && ☃.length <= 3 ? a(☃, 0, ☃) : null;
   }
}
