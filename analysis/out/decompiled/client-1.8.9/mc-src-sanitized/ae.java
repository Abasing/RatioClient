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
      if (snowman.length <= 0) {
         throw new cf("commands.xp.usage");
      } else {
         String snowman = snowman[0];
         boolean snowmanx = snowman.endsWith("l") || snowman.endsWith("L");
         if (snowmanx && snowman.length() > 1) {
            snowman = snowman.substring(0, snowman.length() - 1);
         }

         int snowmanxx = a(snowman);
         boolean snowmanxxx = snowmanxx < 0;
         if (snowmanxxx) {
            snowmanxx *= -1;
         }

         wn snowmanxxxx = snowman.length > 1 ? a(snowman, snowman[1]) : b(snowman);
         if (snowmanx) {
            snowman.a(n.a.e, snowmanxxxx.bB);
            if (snowmanxxx) {
               snowmanxxxx.a(-snowmanxx);
               a(snowman, this, "commands.xp.success.negative.levels", new Object[]{snowmanxx, snowmanxxxx.e_()});
            } else {
               snowmanxxxx.a(snowmanxx);
               a(snowman, this, "commands.xp.success.levels", new Object[]{snowmanxx, snowmanxxxx.e_()});
            }
         } else {
            snowman.a(n.a.e, snowmanxxxx.bC);
            if (snowmanxxx) {
               throw new bz("commands.xp.failure.widthdrawXp");
            }

            snowmanxxxx.u(snowmanxx);
            a(snowman, this, "commands.xp.success", new Object[]{snowmanxx, snowmanxxxx.e_()});
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 2 ? a(snowman, this.d()) : null;
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 1;
   }
}
