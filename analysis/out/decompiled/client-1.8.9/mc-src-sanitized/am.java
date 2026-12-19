import java.util.List;
import net.minecraft.server.MinecraftServer;

public class am extends i {
   @Override
   public String c() {
      return "kill";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.kill.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length == 0) {
         wn snowman = b(snowman);
         snowman.G();
         a(snowman, this, "commands.kill.successful", new Object[]{snowman.f_()});
      } else {
         pk snowman = b(snowman, snowman[0]);
         snowman.G();
         a(snowman, this, "commands.kill.successful", new Object[]{snowman.f_()});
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
