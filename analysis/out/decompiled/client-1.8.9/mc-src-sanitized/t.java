import java.util.List;
import net.minecraft.server.MinecraftServer;

public class t extends i {
   @Override
   public String c() {
      return "clear";
   }

   @Override
   public String c(m var1) {
      return "commands.clear.usage";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      lf snowman = snowman.length == 0 ? b(snowman) : a(snowman, snowman[0]);
      zw snowmanx = snowman.length >= 2 ? f(snowman, snowman[1]) : null;
      int snowmanxx = snowman.length >= 3 ? a(snowman[2], -1) : -1;
      int snowmanxxx = snowman.length >= 4 ? a(snowman[3], -1) : -1;
      dn snowmanxxxx = null;
      if (snowman.length >= 5) {
         try {
            snowmanxxxx = ed.a(a(snowman, 4));
         } catch (ec var9) {
            throw new bz("commands.clear.tagError", var9.getMessage());
         }
      }

      if (snowman.length >= 2 && snowmanx == null) {
         throw new bz("commands.clear.failure", snowman.e_());
      } else {
         int snowmanxxxxx = snowman.bi.a(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx);
         snowman.bj.b();
         if (!snowman.bA.d) {
            snowman.o();
         }

         snowman.a(n.a.d, snowmanxxxxx);
         if (snowmanxxxxx == 0) {
            throw new bz("commands.clear.failure", snowman.e_());
         } else {
            if (snowmanxxx == 0) {
               snowman.a(new fb("commands.clear.testing", snowman.e_(), snowmanxxxxx));
            } else {
               a(snowman, this, "commands.clear.success", new Object[]{snowman.e_(), snowmanxxxxx});
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, this.d());
      } else {
         return snowman.length == 2 ? a(snowman, zw.e.c()) : null;
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
