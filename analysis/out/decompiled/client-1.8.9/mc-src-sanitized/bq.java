import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bq extends i {
   @Override
   public String c() {
      return "testfor";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.testfor.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 1) {
         throw new cf("commands.testfor.usage");
      } else {
         pk snowman = b(snowman, snowman[0]);
         dn snowmanx = null;
         if (snowman.length >= 2) {
            try {
               snowmanx = ed.a(a(snowman, 1));
            } catch (ec var6) {
               throw new bz("commands.testfor.tagError", var6.getMessage());
            }
         }

         if (snowmanx != null) {
            dn snowmanxx = new dn();
            snowman.e(snowmanxx);
            if (!dy.a(snowmanx, snowmanxx, true)) {
               throw new bz("commands.testfor.failure", snowman.e_());
            }
         }

         a(snowman, this, "commands.testfor.success", new Object[]{snowman.e_()});
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, MinecraftServer.N().K()) : null;
   }
}
