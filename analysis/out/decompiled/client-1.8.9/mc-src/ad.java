import java.util.List;
import net.minecraft.server.MinecraftServer;

public class ad extends i {
   @Override
   public String c() {
      return "execute";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.execute.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length < 5) {
         throw new cf("commands.execute.usage");
      } else {
         final pk ☃ = a(☃, ☃[0], pk.class);
         final double ☃x = b(☃.s, ☃[1], false);
         final double ☃xx = b(☃.t, ☃[2], false);
         final double ☃xxx = b(☃.u, ☃[3], false);
         final cj ☃xxxx = new cj(☃x, ☃xx, ☃xxx);
         int ☃xxxxx = 4;
         if ("detect".equals(☃[4]) && ☃.length > 10) {
            adm ☃xxxxxx = ☃.e();
            double ☃xxxxxxx = b(☃x, ☃[5], false);
            double ☃xxxxxxxx = b(☃xx, ☃[6], false);
            double ☃xxxxxxxxx = b(☃xxx, ☃[7], false);
            afh ☃xxxxxxxxxx = g(☃, ☃[8]);
            int ☃xxxxxxxxxxx = a(☃[9], -1, 15);
            cj ☃xxxxxxxxxxxx = new cj(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx);
            alz ☃xxxxxxxxxxxxx = ☃xxxxxx.p(☃xxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxx.c() != ☃xxxxxxxxxx || ☃xxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxx.c().c(☃xxxxxxxxxxxxx) != ☃xxxxxxxxxxx) {
               throw new bz("commands.execute.failed", "detect", ☃.e_());
            }

            ☃xxxxx = 10;
         }

         String ☃xxxxxx = a(☃, ☃xxxxx);
         final m ☃xxxxxxx = ☃;
         m ☃xxxxxxxx = new m() {
            @Override
            public String e_() {
               return ☃.e_();
            }

            @Override
            public eu f_() {
               return ☃.f_();
            }

            @Override
            public void a(eu var1) {
               ☃.a(☃);
            }

            @Override
            public boolean a(int var1, String var2x) {
               return ☃.a(☃, var2x);
            }

            @Override
            public cj c() {
               return ☃;
            }

            @Override
            public aui d() {
               return new aui(☃, ☃, ☃);
            }

            @Override
            public adm e() {
               return ☃.o;
            }

            @Override
            public pk f() {
               return ☃;
            }

            @Override
            public boolean u_() {
               MinecraftServer ☃xxxxxxxxx = MinecraftServer.N();
               return ☃xxxxxxxxx == null || ☃xxxxxxxxx.d[0].Q().b("commandBlockOutput");
            }

            @Override
            public void a(n.a var1, int var2x) {
               ☃.a(☃, var2x);
            }
         };
         l ☃xxxxxxxxx = MinecraftServer.N().P();

         try {
            int ☃xxxxxxxxxx = ☃xxxxxxxxx.a(☃xxxxxxxx, ☃xxxxxx);
            if (☃xxxxxxxxxx < 1) {
               throw new bz("commands.execute.allInvocationsFailed", ☃xxxxxx);
            }
         } catch (Throwable var23) {
            throw new bz("commands.execute.failed", ☃xxxxxx, ☃.e_());
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         return a(☃, MinecraftServer.N().K());
      } else if (☃.length > 1 && ☃.length <= 4) {
         return a(☃, 1, ☃);
      } else if (☃.length > 5 && ☃.length <= 8 && "detect".equals(☃[4])) {
         return a(☃, 5, ☃);
      } else {
         return ☃.length == 9 && "detect".equals(☃[4]) ? a(☃, afh.c.c()) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 0;
   }
}
