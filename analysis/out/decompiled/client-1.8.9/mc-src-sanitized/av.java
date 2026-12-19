import java.util.List;
import net.minecraft.server.MinecraftServer;

public class av extends i {
   @Override
   public String c() {
      return "playsound";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.playsound.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 2) {
         throw new cf(this.c(snowman));
      } else {
         int snowman = 0;
         String snowmanx = snowman[snowman++];
         lf snowmanxx = a(snowman, snowman[snowman++]);
         aui snowmanxxx = snowman.d();
         double snowmanxxxx = snowmanxxx.a;
         if (snowman.length > snowman) {
            snowmanxxxx = b(snowmanxxxx, snowman[snowman++], true);
         }

         double snowmanxxxxx = snowmanxxx.b;
         if (snowman.length > snowman) {
            snowmanxxxxx = b(snowmanxxxxx, snowman[snowman++], 0, 0, false);
         }

         double snowmanxxxxxx = snowmanxxx.c;
         if (snowman.length > snowman) {
            snowmanxxxxxx = b(snowmanxxxxxx, snowman[snowman++], true);
         }

         double snowmanxxxxxxx = 1.0;
         if (snowman.length > snowman) {
            snowmanxxxxxxx = a(snowman[snowman++], 0.0, Float.MAX_VALUE);
         }

         double snowmanxxxxxxxx = 1.0;
         if (snowman.length > snowman) {
            snowmanxxxxxxxx = a(snowman[snowman++], 0.0, 2.0);
         }

         double snowmanxxxxxxxxx = 0.0;
         if (snowman.length > snowman) {
            snowmanxxxxxxxxx = a(snowman[snowman], 0.0, 1.0);
         }

         double snowmanxxxxxxxxxx = snowmanxxxxxxx > 1.0 ? snowmanxxxxxxx * 16.0 : 16.0;
         double snowmanxxxxxxxxxxx = snowmanxx.f(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx);
         if (snowmanxxxxxxxxxxx > snowmanxxxxxxxxxx) {
            if (snowmanxxxxxxxxx <= 0.0) {
               throw new bz("commands.playsound.playerTooFar", snowmanxx.e_());
            }

            double snowmanxxxxxxxxxxxx = snowmanxxxx - snowmanxx.s;
            double snowmanxxxxxxxxxxxxx = snowmanxxxxx - snowmanxx.t;
            double snowmanxxxxxxxxxxxxxx = snowmanxxxxxx - snowmanxx.u;
            double snowmanxxxxxxxxxxxxxxx = Math.sqrt(snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxxxxx > 0.0) {
               snowmanxxxx = snowmanxx.s + snowmanxxxxxxxxxxxx / snowmanxxxxxxxxxxxxxxx * 2.0;
               snowmanxxxxx = snowmanxx.t + snowmanxxxxxxxxxxxxx / snowmanxxxxxxxxxxxxxxx * 2.0;
               snowmanxxxxxx = snowmanxx.u + snowmanxxxxxxxxxxxxxx / snowmanxxxxxxxxxxxxxxx * 2.0;
            }

            snowmanxxxxxxx = snowmanxxxxxxxxx;
         }

         snowmanxx.a.a(new gs(snowmanx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, (float)snowmanxxxxxxx, (float)snowmanxxxxxxxx));
         a(snowman, this, "commands.playsound.success", new Object[]{snowmanx, snowmanxx.e_()});
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 2) {
         return a(snowman, MinecraftServer.N().K());
      } else {
         return snowman.length > 2 && snowman.length <= 5 ? a(snowman, 2, snowman) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return snowman == 1;
   }
}
