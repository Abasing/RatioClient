import java.util.Arrays;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ap extends i {
   @Override
   public List<String> b() {
      return Arrays.asList("w", "msg");
   }

   @Override
   public String c() {
      return "tell";
   }

   @Override
   public int a() {
      return 0;
   }

   @Override
   public String c(m var1) {
      return "commands.message.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 2) {
         throw new cf("commands.message.usage");
      } else {
         wn ☃ = a(☃, ☃[0]);
         if (☃ == ☃) {
            throw new cd("commands.message.sameTarget");
         } else {
            eu ☃x = b(☃, ☃, 1, !(☃ instanceof wn));
            fb ☃xx = new fb("commands.message.display.incoming", ☃.f_(), ☃x.f());
            fb ☃xxx = new fb("commands.message.display.outgoing", ☃.f_(), ☃x.f());
            ☃xx.b().a(a.h).b(true);
            ☃xxx.b().a(a.h).b(true);
            ☃.a(☃xx);
            ☃.a(☃xxx);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return a(☃, MinecraftServer.N().K());
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
