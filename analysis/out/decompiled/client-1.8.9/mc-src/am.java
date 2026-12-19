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
      if (☃.length == 0) {
         wn ☃ = b(☃);
         ☃.G();
         a(☃, this, "commands.kill.successful", new Object[]{☃.f_()});
      } else {
         pk ☃ = b(☃, ☃[0]);
         ☃.G();
         a(☃, this, "commands.kill.successful", new Object[]{☃.f_()});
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
