import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bu extends i {
   @Override
   public String c() {
      return "trigger";
   }

   @Override
   public int a() {
      return 0;
   }

   @Override
   public String c(m var1) {
      return "commands.trigger.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 3) {
         throw new cf("commands.trigger.usage");
      } else {
         lf snowman;
         if (snowman instanceof lf) {
            snowman = (lf)snowman;
         } else {
            pk snowmanx = snowman.f();
            if (!(snowmanx instanceof lf)) {
               throw new bz("commands.trigger.invalidPlayer");
            }

            snowman = (lf)snowmanx;
         }

         auo snowmanx = MinecraftServer.N().a(0).Z();
         auk snowmanxx = snowmanx.b(snowman[0]);
         if (snowmanxx != null && snowmanxx.c() == auu.c) {
            int snowmanxxx = a(snowman[2]);
            if (!snowmanx.b(snowman.e_(), snowmanxx)) {
               throw new bz("commands.trigger.invalidObjective", snowman[0]);
            } else {
               aum snowmanxxxx = snowmanx.c(snowman.e_(), snowmanxx);
               if (snowmanxxxx.g()) {
                  throw new bz("commands.trigger.disabled", snowman[0]);
               } else {
                  if ("set".equals(snowman[1])) {
                     snowmanxxxx.c(snowmanxxx);
                  } else {
                     if (!"add".equals(snowman[1])) {
                        throw new bz("commands.trigger.invalidMode", snowman[1]);
                     }

                     snowmanxxxx.a(snowmanxxx);
                  }

                  snowmanxxxx.a(true);
                  if (snowman.c.d()) {
                     a(snowman, this, "commands.trigger.success", new Object[]{snowman[0], snowman[1], snowman[2]});
                  }
               }
            }
         } else {
            throw new bz("commands.trigger.invalidObjective", snowman[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         auo snowman = MinecraftServer.N().a(0).Z();
         List<String> snowmanx = Lists.newArrayList();

         for (auk snowmanxx : snowman.c()) {
            if (snowmanxx.c() == auu.c) {
               snowmanx.add(snowmanxx.b());
            }
         }

         return a(snowman, snowmanx.toArray(new String[snowmanx.size()]));
      } else {
         return snowman.length == 2 ? a(snowman, new String[]{"add", "set"}) : null;
      }
   }
}
