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
      if (☃.length < 2) {
         throw new cf(this.c(☃));
      } else {
         int ☃ = 0;
         String ☃x = ☃[☃++];
         lf ☃xx = a(☃, ☃[☃++]);
         aui ☃xxx = ☃.d();
         double ☃xxxx = ☃xxx.a;
         if (☃.length > ☃) {
            ☃xxxx = b(☃xxxx, ☃[☃++], true);
         }

         double ☃xxxxx = ☃xxx.b;
         if (☃.length > ☃) {
            ☃xxxxx = b(☃xxxxx, ☃[☃++], 0, 0, false);
         }

         double ☃xxxxxx = ☃xxx.c;
         if (☃.length > ☃) {
            ☃xxxxxx = b(☃xxxxxx, ☃[☃++], true);
         }

         double ☃xxxxxxx = 1.0;
         if (☃.length > ☃) {
            ☃xxxxxxx = a(☃[☃++], 0.0, Float.MAX_VALUE);
         }

         double ☃xxxxxxxx = 1.0;
         if (☃.length > ☃) {
            ☃xxxxxxxx = a(☃[☃++], 0.0, 2.0);
         }

         double ☃xxxxxxxxx = 0.0;
         if (☃.length > ☃) {
            ☃xxxxxxxxx = a(☃[☃], 0.0, 1.0);
         }

         double ☃xxxxxxxxxx = ☃xxxxxxx > 1.0 ? ☃xxxxxxx * 16.0 : 16.0;
         double ☃xxxxxxxxxxx = ☃xx.f(☃xxxx, ☃xxxxx, ☃xxxxxx);
         if (☃xxxxxxxxxxx > ☃xxxxxxxxxx) {
            if (☃xxxxxxxxx <= 0.0) {
               throw new bz("commands.playsound.playerTooFar", ☃xx.e_());
            }

            double ☃xxxxxxxxxxxx = ☃xxxx - ☃xx.s;
            double ☃xxxxxxxxxxxxx = ☃xxxxx - ☃xx.t;
            double ☃xxxxxxxxxxxxxx = ☃xxxxxx - ☃xx.u;
            double ☃xxxxxxxxxxxxxxx = Math.sqrt(☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxxxx > 0.0) {
               ☃xxxx = ☃xx.s + ☃xxxxxxxxxxxx / ☃xxxxxxxxxxxxxxx * 2.0;
               ☃xxxxx = ☃xx.t + ☃xxxxxxxxxxxxx / ☃xxxxxxxxxxxxxxx * 2.0;
               ☃xxxxxx = ☃xx.u + ☃xxxxxxxxxxxxxx / ☃xxxxxxxxxxxxxxx * 2.0;
            }

            ☃xxxxxxx = ☃xxxxxxxxx;
         }

         ☃xx.a.a(new gs(☃x, ☃xxxx, ☃xxxxx, ☃xxxxxx, (float)☃xxxxxxx, (float)☃xxxxxxxx));
         a(☃, this, "commands.playsound.success", new Object[]{☃x, ☃xx.e_()});
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 2) {
         return a(☃, MinecraftServer.N().K());
      } else {
         return ☃.length > 2 && ☃.length <= 5 ? a(☃, 2, ☃) : null;
      }
   }

   @Override
   public boolean b(String[] var1, int var2) {
      return ☃ == 1;
   }
}
