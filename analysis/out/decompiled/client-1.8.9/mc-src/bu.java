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
      if (☃.length < 3) {
         throw new cf("commands.trigger.usage");
      } else {
         lf ☃;
         if (☃ instanceof lf) {
            ☃ = (lf)☃;
         } else {
            pk ☃x = ☃.f();
            if (!(☃x instanceof lf)) {
               throw new bz("commands.trigger.invalidPlayer");
            }

            ☃ = (lf)☃x;
         }

         auo ☃x = MinecraftServer.N().a(0).Z();
         auk ☃xx = ☃x.b(☃[0]);
         if (☃xx != null && ☃xx.c() == auu.c) {
            int ☃xxx = a(☃[2]);
            if (!☃x.b(☃.e_(), ☃xx)) {
               throw new bz("commands.trigger.invalidObjective", ☃[0]);
            } else {
               aum ☃xxxx = ☃x.c(☃.e_(), ☃xx);
               if (☃xxxx.g()) {
                  throw new bz("commands.trigger.disabled", ☃[0]);
               } else {
                  if ("set".equals(☃[1])) {
                     ☃xxxx.c(☃xxx);
                  } else {
                     if (!"add".equals(☃[1])) {
                        throw new bz("commands.trigger.invalidMode", ☃[1]);
                     }

                     ☃xxxx.a(☃xxx);
                  }

                  ☃xxxx.a(true);
                  if (☃.c.d()) {
                     a(☃, this, "commands.trigger.success", new Object[]{☃[0], ☃[1], ☃[2]});
                  }
               }
            }
         } else {
            throw new bz("commands.trigger.invalidObjective", ☃[0]);
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         auo ☃ = MinecraftServer.N().a(0).Z();
         List<String> ☃x = Lists.newArrayList();

         for (auk ☃xx : ☃.c()) {
            if (☃xx.c() == auu.c) {
               ☃x.add(☃xx.b());
            }
         }

         return a(☃, ☃x.toArray(new String[☃x.size()]));
      } else {
         return ☃.length == 2 ? a(☃, new String[]{"add", "set"}) : null;
      }
   }
}
