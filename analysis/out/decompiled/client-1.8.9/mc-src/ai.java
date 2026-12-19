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
      adk ☃ = this.d();
      String ☃x = ☃.length > 0 ? ☃[0] : "";
      String ☃xx = ☃.length > 1 ? a(☃, 1) : "";
      switch (☃.length) {
         case 0:
            ☃.a(new fa(a(☃.b())));
            break;
         case 1:
            if (!☃.e(☃x)) {
               throw new bz("commands.gamerule.norule", ☃x);
            }

            String ☃xxx = ☃.a(☃x);
            ☃.a(new fa(☃x).a(" = ").a(☃xxx));
            ☃.a(n.a.e, ☃.c(☃x));
            break;
         default:
            if (☃.a(☃x, adk.b.b) && !"true".equals(☃xx) && !"false".equals(☃xx)) {
               throw new bz("commands.generic.boolean.invalid", ☃xx);
            }

            ☃.a(☃x, ☃xx);
            a(☃, ☃x);
            a(☃, this, "commands.gamerule.success", new Object[0]);
      }
   }

   public static void a(adk var0, String var1) {
      if ("reducedDebugInfo".equals(☃)) {
         byte ☃ = (byte)(☃.b(☃) ? 22 : 23);

         for (lf ☃x : MinecraftServer.N().ap().v()) {
            ☃x.a.a(new gi(☃x, ☃));
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, this.d().b());
      } else {
         if (☃.length == 2) {
            adk ☃ = this.d();
            if (☃.a(☃[0], adk.b.b)) {
               return a(☃, new String[]{"true", "false"});
            }
         }

         return null;
      }
   }

   private adk d() {
      return MinecraftServer.N().a(0).Q();
   }
}
