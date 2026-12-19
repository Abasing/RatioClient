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
      if (snowman.length <= 0) {
         throw new cf("commands.difficulty.usage");
      } else {
         oj snowman = this.e(snowman[0]);
         MinecraftServer.N().a(snowman);
         a(snowman, this, "commands.difficulty.success", new Object[]{new fb(snowman.b())});
      }
   }

   protected oj e(String var1) throws cb {
      if (snowman.equalsIgnoreCase("peaceful") || snowman.equalsIgnoreCase("p")) {
         return oj.a;
      } else if (snowman.equalsIgnoreCase("easy") || snowman.equalsIgnoreCase("e")) {
         return oj.b;
      } else if (snowman.equalsIgnoreCase("normal") || snowman.equalsIgnoreCase("n")) {
         return oj.c;
      } else {
         return !snowman.equalsIgnoreCase("hard") && !snowman.equalsIgnoreCase("h") ? oj.a(a(snowman, 0, 3)) : oj.d;
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, new String[]{"peaceful", "easy", "normal", "hard"}) : null;
   }
}
