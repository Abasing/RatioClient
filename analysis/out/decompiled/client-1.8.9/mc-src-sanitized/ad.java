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
      if (snowman.length < 5) {
         throw new cf("commands.execute.usage");
      } else {
         final pk snowman = a(snowman, snowman[0], pk.class);
         final double snowmanx = b(snowman.s, snowman[1], false);
         final double snowmanxx = b(snowman.t, snowman[2], false);
         final double snowmanxxx = b(snowman.u, snowman[3], false);
         final cj snowmanxxxx = new cj(snowmanx, snowmanxx, snowmanxxx);
         int snowmanxxxxx = 4;
         if ("detect".equals(snowman[4]) && snowman.length > 10) {
            adm snowmanxxxxxx = snowman.e();
            double snowmanxxxxxxx = b(snowmanx, snowman[5], false);
            double snowmanxxxxxxxx = b(snowmanxx, snowman[6], false);
            double snowmanxxxxxxxxx = b(snowmanxxx, snowman[7], false);
            afh snowmanxxxxxxxxxx = g(snowman, snowman[8]);
            int snowmanxxxxxxxxxxx = a(snowman[9], -1, 15);
            cj snowmanxxxxxxxxxxxx = new cj(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx);
            alz snowmanxxxxxxxxxxxxx = snowmanxxxxxx.p(snowmanxxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxxx.c() != snowmanxxxxxxxxxx || snowmanxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxxxx.c().c(snowmanxxxxxxxxxxxxx) != snowmanxxxxxxxxxxx) {
               throw new bz("commands.execute.failed", "detect", snowman.e_());
            }

            snowmanxxxxx = 10;
         }

         String snowmanxxxxxx = a(snowman, snowmanxxxxx);
         final m snowmanxxxxxxx = snowman;
         m snowmanxxxxxxxx = new m() {
            @Override
            public String e_() {
               return snowman.e_();
            }

            @Override
            public eu f_() {
               return snowman.f_();
            }

            @Override
            public void a(eu var1) {
               snowman.a(snowman);
            }

            @Override
            public boolean a(int var1, String var2x) {
               return snowman.a(snowman, var2x);
            }

            @Override
            public cj c() {
               return snowman;
            }

            @Override
            public aui d() {
               return new aui(snowman, snowman, snowman);
            }

            @Override
            public adm e() {
               return snowman.o;
            }

            @Override
            public pk f() {
               return snowman;
            }

            @Override
            public boolean u_() {
               MinecraftServer snowmanxxxxxxxxx = MinecraftServer.N();
               return snowmanxxxxxxxxx == null || snowmanxxxxxxxxx.d[0].Q().b("commandBlockOutput");
            }

            @Override
            public void a(n.a var1, int var2x) {
               snowman.a(snowman, var2x);
            }
         };
         l snowmanxxxxxxxxx = MinecraftServer.N().P();

         try {
            int snowmanxxxxxxxxxx = snowmanxxxxxxxxx.a(snowmanxxxxxxxx, snowmanxxxxxx);
            if (snowmanxxxxxxxxxx < 1) {
               throw new bz("commands.execute.allInvocationsFailed", snowmanxxxxxx);
            }
         } catch (Throwable var23) {
            throw new bz("commands.execute.failed", snowmanxxxxxx, snowman.e_());
         }
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         return a(snowman, MinecraftServer.N().K());
      } else if (snowman.length > 1 && snowman.length <= 4) {
         return a(snowman, 1, snowman);
      } else if (snowman.length > 5 && snowman.length <= 8 && "detect".equals(snowman[4])) {
         return a(snowman, 5, snowman);
      } else {
         return snowman.length == 9 && "detect".equals(snowman[4]) ? a(snowman, afh.c.c()) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 0;
   }
}
