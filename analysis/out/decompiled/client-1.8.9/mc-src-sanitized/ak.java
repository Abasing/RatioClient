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
      List<k> snowman = this.d(snowman);
      int snowmanx = 7;
      int snowmanxx = (snowman.size() - 1) / 7;
      int snowmanxxx = 0;

      try {
         snowmanxxx = snowman.length == 0 ? 0 : a(snowman[0], 1, snowmanxx + 1) - 1;
      } catch (cb var12) {
         Map<String, k> snowmanxxxx = this.d();
         k snowmanxxxxx = snowmanxxxx.get(snowman[0]);
         if (snowmanxxxxx != null) {
            throw new cf(snowmanxxxxx.c(snowman));
         }

         if (ns.a(snowman[0], -1) != -1) {
            throw var12;
         }

         throw new ce();
      }

      int snowmanxxxxxx = Math.min((snowmanxxx + 1) * 7, snowman.size());
      fb snowmanxxxxxxx = new fb("commands.help.header", snowmanxxx + 1, snowmanxx + 1);
      snowmanxxxxxxx.b().a(a.c);
      snowman.a(snowmanxxxxxxx);

      for (int snowmanxxxxxxxx = snowmanxxx * 7; snowmanxxxxxxxx < snowmanxxxxxx; snowmanxxxxxxxx++) {
         k snowmanxxxxxxxxx = snowman.get(snowmanxxxxxxxx);
         fb snowmanxxxxxxxxxx = new fb(snowmanxxxxxxxxx.c(snowman));
         snowmanxxxxxxxxxx.b().a(new et(et.a.e, "/" + snowmanxxxxxxxxx.c() + " "));
         snowman.a(snowmanxxxxxxxxxx);
      }

      if (snowmanxxx == 0 && snowman instanceof wn) {
         fb snowmanxxxxxxxx = new fb("commands.help.footer");
         snowmanxxxxxxxx.b().a(a.k);
         snowman.a(snowmanxxxxxxxx);
      }
   }

   protected List<k> d(m var1) {
      List<k> snowman = MinecraftServer.N().P().a(snowman);
      Collections.sort(snowman);
      return snowman;
   }

   protected Map<String, k> d() {
      return MinecraftServer.N().P().a();
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      if (snowman.length == 1) {
         Set<String> snowman = this.d().keySet();
         return a(snowman, snowman.toArray(new String[snowman.size()]));
      } else {
         return null;
      }
   }
}
