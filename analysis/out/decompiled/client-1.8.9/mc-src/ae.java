import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ae extends i {
   @Override
   public String c() {
      return "xp";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.xp.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length <= 0) {
         throw new cf("commands.xp.usage");
      } else {
         String ☃ = ☃[0];
         boolean ☃x = ☃.endsWith("l") || ☃.endsWith("L");
         if (☃x && ☃.length() > 1) {
            ☃ = ☃.substring(0, ☃.length() - 1);
         }

         int ☃xx = a(☃);
         boolean ☃xxx = ☃xx < 0;
         if (☃xxx) {
            ☃xx *= -1;
         }

         wn ☃xxxx = ☃.length > 1 ? a(☃, ☃[1]) : b(☃);
         if (☃x) {
            ☃.a(n.a.e, ☃xxxx.bB);
            if (☃xxx) {
               ☃xxxx.a(-☃xx);
               a(☃, this, "commands.xp.success.negative.levels", new Object[]{☃xx, ☃xxxx.e_()});
            } else {
               ☃xxxx.a(☃xx);
               a(☃, this, "commands.xp.success.levels", new Object[]{☃xx, ☃xxxx.e_()});
            }
         } else {
            ☃.a(n.a.e, ☃xxxx.bC);
            if (☃xxx) {
               throw new bz("commands.xp.failure.widthdrawXp");
            }

            ☃xxxx.u(☃xx);
            a(☃, this, "commands.xp.success", new Object[]{☃xx, ☃xxxx.e_()});
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 2 ? a(☃, this.d()) : null;
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 1;
   }
}
