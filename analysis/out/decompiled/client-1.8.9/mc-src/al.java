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
      if (☃.length > 0 && ☃[0].length() > 1) {
         lf ☃ = MinecraftServer.N().ap().a(☃[0]);
         String ☃x = "Kicked by an operator.";
         boolean ☃xx = false;
         if (☃ == null) {
            throw new cd();
         } else {
            if (☃.length >= 2) {
               ☃x = a(☃, ☃, 1).c();
               ☃xx = true;
            }

            ☃.a.c(☃x);
            if (☃xx) {
               a(☃, this, "commands.kick.success.reason", new Object[]{☃.e_(), ☃x});
            } else {
               a(☃, this, "commands.kick.success", new Object[]{☃.e_()});
            }
         }
      } else {
         throw new cf("commands.kick.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length >= 1 ? a(☃, MinecraftServer.N().K()) : null;
   }
}
