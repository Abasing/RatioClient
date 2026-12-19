import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ag extends i {
   @Override
   public String c() {
      return "difficulty";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.difficulty.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length <= 0) {
         throw new cf("commands.difficulty.usage");
      } else {
         oj ☃ = this.e(☃[0]);
         MinecraftServer.N().a(☃);
         a(☃, this, "commands.difficulty.success", new Object[]{new fb(☃.b())});
      }
   }

   protected oj e(String var1) throws cb {
      if (☃.equalsIgnoreCase("peaceful") || ☃.equalsIgnoreCase("p")) {
         return oj.a;
      } else if (☃.equalsIgnoreCase("easy") || ☃.equalsIgnoreCase("e")) {
         return oj.b;
      } else if (☃.equalsIgnoreCase("normal") || ☃.equalsIgnoreCase("n")) {
         return oj.c;
      } else {
         return !☃.equalsIgnoreCase("hard") && !☃.equalsIgnoreCase("h") ? oj.a(a(☃, 0, 3)) : oj.d;
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, new String[]{"peaceful", "easy", "normal", "hard"}) : null;
   }
}
