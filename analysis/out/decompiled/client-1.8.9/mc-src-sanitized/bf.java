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
      cj snowman;
      if (snowman.length == 0) {
         snowman = b(snowman).c();
      } else {
         if (snowman.length != 3 || snowman.e() == null) {
            throw new cf("commands.setworldspawn.usage");
         }

         snowman = a(snowman, snowman, 0, true);
      }

      snowman.e().B(snowman);
      MinecraftServer.N().ap().a(new ht(snowman));
      a(snowman, this, "commands.setworldspawn.success", new Object[]{snowman.n(), snowman.o(), snowman.p()});
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length > 0 && snowman.length <= 3 ? a(snowman, 0, snowman) : null;
   }
}
