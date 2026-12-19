import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.server.MinecraftServer;

public class q extends i {
   public static final Pattern a = Pattern.compile(
      "^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$"
   );

   @Override
   public String c() {
      return "ban-ip";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public boolean a(m var1) {
      return MinecraftServer.N().ap().i().b() && super.a(☃);
   }

   @Override
   public String c(m var1) {
      return "commands.banip.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (☃.length >= 1 && ☃[0].length() > 1) {
         eu ☃ = ☃.length >= 2 ? a(☃, ☃, 1) : null;
         Matcher ☃x = a.matcher(☃[0]);
         if (☃x.matches()) {
            this.a(☃, ☃[0], ☃ == null ? null : ☃.c());
         } else {
            lf ☃xx = MinecraftServer.N().ap().a(☃[0]);
            if (☃xx == null) {
               throw new cd("commands.banip.invalid");
            }

            this.a(☃, ☃xx.w(), ☃ == null ? null : ☃.c());
         }
      } else {
         throw new cf("commands.banip.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, MinecraftServer.N().K()) : null;
   }

   protected void a(m var1, String var2, String var3) {
      lv ☃ = new lv(☃, null, ☃.e_(), null, ☃);
      MinecraftServer.N().ap().i().a(☃);
      List<lf> ☃x = MinecraftServer.N().ap().b(☃);
      String[] ☃xx = new String[☃x.size()];
      int ☃xxx = 0;

      for (lf ☃xxxx : ☃x) {
         ☃xxxx.a.c("You have been IP banned.");
         ☃xx[☃xxx++] = ☃xxxx.e_();
      }

      if (☃x.isEmpty()) {
         a(☃, this, "commands.banip.success", new Object[]{☃});
      } else {
         a(☃, this, "commands.banip.success.players", new Object[]{☃, a(☃xx)});
      }
   }
}
