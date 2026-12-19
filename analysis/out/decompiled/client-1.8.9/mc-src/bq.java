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
      if (☃.length < 1) {
         throw new cf("commands.testfor.usage");
      } else {
         pk ☃ = b(☃, ☃[0]);
         dn ☃x = null;
         if (☃.length >= 2) {
            try {
               ☃x = ed.a(a(☃, 1));
            } catch (ec var6) {
               throw new bz("commands.testfor.tagError", var6.getMessage());
            }
         }

         if (☃x != null) {
            dn ☃xx = new dn();
            ☃.e(☃xx);
            if (!dy.a(☃x, ☃xx, true)) {
               throw new bz("commands.testfor.failure", ☃.e_());
            }
         }

         a(☃, this, "commands.testfor.success", new Object[]{☃.e_()});
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, MinecraftServer.N().K()) : null;
   }
}
