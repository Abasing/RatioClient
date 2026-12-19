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
      if (☃.length >= 1 && ☃.length <= 2) {
         int ☃ = (300 + new Random().nextInt(600)) * 20;
         if (☃.length >= 2) {
            ☃ = a(☃[1], 1, 1000000) * 20;
         }

         adm ☃x = MinecraftServer.N().d[0];
         ato ☃xx = ☃x.P();
         if ("clear".equalsIgnoreCase(☃[0])) {
            ☃xx.i(☃);
            ☃xx.g(0);
            ☃xx.f(0);
            ☃xx.b(false);
            ☃xx.a(false);
            a(☃, this, "commands.weather.clear", new Object[0]);
         } else if ("rain".equalsIgnoreCase(☃[0])) {
            ☃xx.i(0);
            ☃xx.g(☃);
            ☃xx.f(☃);
            ☃xx.b(true);
            ☃xx.a(false);
            a(☃, this, "commands.weather.rain", new Object[0]);
         } else {
            if (!"thunder".equalsIgnoreCase(☃[0])) {
               throw new cf("commands.weather.usage");
            }

            ☃xx.i(0);
            ☃xx.g(☃);
            ☃xx.f(☃);
            ☃xx.b(true);
            ☃xx.a(true);
            a(☃, this, "commands.weather.thunder", new Object[0]);
         }
      } else {
         throw new cf("commands.weather.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, new String[]{"clear", "rain", "thunder"}) : null;
   }
}
