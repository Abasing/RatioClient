import java.util.List;
import java.util.Random;
import net.minecraft.server.MinecraftServer;

public class bv extends i {
   @Override
   public String c() {
      return "weather";
   }

   @Override
   public int a() {
      return 2;
   }

   @Override
   public String c(m var1) {
      return "commands.weather.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length >= 1 && snowman.length <= 2) {
         int snowman = (300 + new Random().nextInt(600)) * 20;
         if (snowman.length >= 2) {
            snowman = a(snowman[1], 1, 1000000) * 20;
         }

         adm snowmanx = MinecraftServer.N().d[0];
         ato snowmanxx = snowmanx.P();
         if ("clear".equalsIgnoreCase(snowman[0])) {
            snowmanxx.i(snowman);
            snowmanxx.g(0);
            snowmanxx.f(0);
            snowmanxx.b(false);
            snowmanxx.a(false);
            a(snowman, this, "commands.weather.clear", new Object[0]);
         } else if ("rain".equalsIgnoreCase(snowman[0])) {
            snowmanxx.i(0);
            snowmanxx.g(snowman);
            snowmanxx.f(snowman);
            snowmanxx.b(true);
            snowmanxx.a(false);
            a(snowman, this, "commands.weather.rain", new Object[0]);
         } else {
            if (!"thunder".equalsIgnoreCase(snowman[0])) {
               throw new cf("commands.weather.usage");
            }

            snowmanxx.i(0);
            snowmanxx.g(snowman);
            snowmanxx.f(snowman);
            snowmanxx.b(true);
            snowmanxx.a(true);
            a(snowman, this, "commands.weather.thunder", new Object[0]);
         }
      } else {
         throw new cf("commands.weather.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, new String[]{"clear", "rain", "thunder"}) : null;
   }
}
