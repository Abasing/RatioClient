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
      if (snowman.length < 2) {
         throw new cf("commands.message.usage");
      } else {
         wn snowman = a(snowman, snowman[0]);
         if (snowman == snowman) {
            throw new cd("commands.message.sameTarget");
         } else {
            eu snowmanx = b(snowman, snowman, 1, !(snowman instanceof wn));
            fb snowmanxx = new fb("commands.message.display.incoming", snowman.f_(), snowmanx.f());
            fb snowmanxxx = new fb("commands.message.display.outgoing", snowman.f_(), snowmanx.f());
            snowmanxx.b().a(a.h).b(true);
            snowmanxxx.b().a(a.h).b(true);
            snowman.a(snowmanxx);
            snowman.a(snowmanxxx);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return a(snowman, MinecraftServer.N().K());
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
