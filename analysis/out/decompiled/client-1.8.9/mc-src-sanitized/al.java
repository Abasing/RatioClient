import java.util.List;
import net.minecraft.server.MinecraftServer;

public class al extends i {
   @Override
   public String c() {
      return "kick";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.kick.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length > 0 && snowman[0].length() > 1) {
         lf snowman = MinecraftServer.N().ap().a(snowman[0]);
         String snowmanx = "Kicked by an operator.";
         boolean snowmanxx = false;
         if (snowman == null) {
            throw new cd();
         } else {
            if (snowman.length >= 2) {
               snowmanx = a(snowman, snowman, 1).c();
               snowmanxx = true;
            }

            snowman.a.c(snowmanx);
            if (snowmanxx) {
               a(snowman, this, "commands.kick.success.reason", new Object[]{snowman.e_(), snowmanx});
            } else {
               a(snowman, this, "commands.kick.success", new Object[]{snowman.e_()});
            }
         }
      } else {
         throw new cf("commands.kick.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length >= 1 ? a(snowman, MinecraftServer.N().K()) : null;
   }
}
