import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ai extends i {
   @Override
   public String c() {
      return "gamerule";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.gamerule.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      adk snowman = this.d();
      String snowmanx = snowman.length > 0 ? snowman[0] : "";
      String snowmanxx = snowman.length > 1 ? a(snowman, 1) : "";
      switch (snowman.length) {
         case 0:
            snowman.a(new fa(a(snowman.b())));
            break;
         case 1:
            if (!snowman.e(snowmanx)) {
               throw new bz("commands.gamerule.norule", snowmanx);
            }

            String snowmanxxx = snowman.a(snowmanx);
            snowman.a(new fa(snowmanx).a(" = ").a(snowmanxxx));
            snowman.a(n.a.e, snowman.c(snowmanx));
            break;
         default:
            if (snowman.a(snowmanx, adk.b.b) && !"true".equals(snowmanxx) && !"false".equals(snowmanxx)) {
               throw new bz("commands.generic.boolean.invalid", snowmanxx);
            }

            snowman.a(snowmanx, snowmanxx);
            a(snowman, snowmanx);
            a(snowman, this, "commands.gamerule.success", new Object[0]);
      }
   }

   public static void a(adk var0, String var1) {
      if ("reducedDebugInfo".equals(snowman)) {
         byte snowman = (byte)(snowman.b(snowman) ? 22 : 23);

         for (lf snowmanx : MinecraftServer.N().ap().v()) {
            snowmanx.a.a(new gi(snowmanx, snowman));
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, this.d().b());
      } else {
         if (snowman.length == 2) {
            adk snowman = this.d();
            if (snowman.a(snowman[0], adk.b.b)) {
               return a(snowman, new String[]{"true", "false"});
            }
         }

         return null;
      }
   }

   private adk d() {
      return MinecraftServer.N().a(0).Q();
   }
}
