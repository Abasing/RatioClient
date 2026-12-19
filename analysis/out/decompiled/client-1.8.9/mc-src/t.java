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
      lf ☃ = ☃.length == 0 ? b(☃) : a(☃, ☃[0]);
      zw ☃x = ☃.length >= 2 ? f(☃, ☃[1]) : null;
      int ☃xx = ☃.length >= 3 ? a(☃[2], -1) : -1;
      int ☃xxx = ☃.length >= 4 ? a(☃[3], -1) : -1;
      dn ☃xxxx = null;
      if (☃.length >= 5) {
         try {
            ☃xxxx = ed.a(a(☃, 4));
         } catch (ec var9) {
            throw new bz("commands.clear.tagError", var9.getMessage());
         }
      }

      if (☃.length >= 2 && ☃x == null) {
         throw new bz("commands.clear.failure", ☃.e_());
      } else {
         int ☃xxxxx = ☃.bi.a(☃x, ☃xx, ☃xxx, ☃xxxx);
         ☃.bj.b();
         if (!☃.bA.d) {
            ☃.o();
         }

         ☃.a(n.a.d, ☃xxxxx);
         if (☃xxxxx == 0) {
            throw new bz("commands.clear.failure", ☃.e_());
         } else {
            if (☃xxx == 0) {
               ☃.a(new fb("commands.clear.testing", ☃.e_(), ☃xxxxx));
            } else {
               a(☃, this, "commands.clear.success", new Object[]{☃.e_(), ☃xxxxx});
            }
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, this.d());
      } else {
         return ☃.length == 2 ? a(☃, zw.e.c()) : null;
      }
   }

   protected String[] d() {
      return MinecraftServer.N().K();
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
