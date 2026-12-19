import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class ak extends i {
   @Override
   public String c() {
      return "help";
   }

   @Override
   public int a() {
      return 0;
   }

   @Override
   public String c(m var1) {
      return "commands.help.usage";
   }

   @Override
   public List<String> b() {
      return Arrays.asList("?");
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      List<k> ☃ = this.d(☃);
      int ☃x = 7;
      int ☃xx = (☃.size() - 1) / 7;
      int ☃xxx = 0;

      try {
         ☃xxx = ☃.length == 0 ? 0 : a(☃[0], 1, ☃xx + 1) - 1;
      } catch (cb var12) {
         Map<String, k> ☃xxxx = this.d();
         k ☃xxxxx = ☃xxxx.get(☃[0]);
         if (☃xxxxx != null) {
            throw new cf(☃xxxxx.c(☃));
         }

         if (ns.a(☃[0], -1) != -1) {
            throw var12;
         }

         throw new ce();
      }

      int ☃xxxxxx = Math.min((☃xxx + 1) * 7, ☃.size());
      fb ☃xxxxxxx = new fb("commands.help.header", ☃xxx + 1, ☃xx + 1);
      ☃xxxxxxx.b().a(a.c);
      ☃.a(☃xxxxxxx);

      for (int ☃xxxxxxxx = ☃xxx * 7; ☃xxxxxxxx < ☃xxxxxx; ☃xxxxxxxx++) {
         k ☃xxxxxxxxx = ☃.get(☃xxxxxxxx);
         fb ☃xxxxxxxxxx = new fb(☃xxxxxxxxx.c(☃));
         ☃xxxxxxxxxx.b().a(new et(et.a.e, "/" + ☃xxxxxxxxx.c() + " "));
         ☃.a(☃xxxxxxxxxx);
      }

      if (☃xxx == 0 && ☃ instanceof wn) {
         fb ☃xxxxxxxx = new fb("commands.help.footer");
         ☃xxxxxxxx.b().a(a.k);
         ☃.a(☃xxxxxxxx);
      }
   }

   protected List<k> d(m var1) {
      List<k> ☃ = MinecraftServer.N().P().a(☃);
      Collections.sort(☃);
      return ☃;
   }

   protected Map<String, k> d() {
      return MinecraftServer.N().P().a();
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (☃.length == 1) {
         Set<String> ☃ = this.d().keySet();
         return a(☃, ☃.toArray(new String[☃.size()]));
      } else {
         return null;
      }
   }
}
