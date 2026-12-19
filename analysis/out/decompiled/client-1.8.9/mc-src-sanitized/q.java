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
      return MinecraftServer.N().ap().i().b() && super.a(snowman);
   }

   @Override
   public String c(m var1) {
      return "commands.banip.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length >= 1 && snowman[0].length() > 1) {
         eu snowman = snowman.length >= 2 ? a(snowman, snowman, 1) : null;
         Matcher snowmanx = a.matcher(snowman[0]);
         if (snowmanx.matches()) {
            this.a(snowman, snowman[0], snowman == null ? null : snowman.c());
         } else {
            lf snowmanxx = MinecraftServer.N().ap().a(snowman[0]);
            if (snowmanxx == null) {
               throw new cd("commands.banip.invalid");
            }

            this.a(snowman, snowmanxx.w(), snowman == null ? null : snowman.c());
         }
      } else {
         throw new cf("commands.banip.usage");
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, MinecraftServer.N().K()) : null;
   }

   protected void a(m var1, String var2, String var3) {
      lv snowman = new lv(snowman, null, snowman.e_(), null, snowman);
      MinecraftServer.N().ap().i().a(snowman);
      List<lf> snowmanx = MinecraftServer.N().ap().b(snowman);
      String[] snowmanxx = new String[snowmanx.size()];
      int snowmanxxx = 0;

      for (lf snowmanxxxx : snowmanx) {
         snowmanxxxx.a.c("You have been IP banned.");
         snowmanxx[snowmanxxx++] = snowmanxxxx.e_();
      }

      if (snowmanx.isEmpty()) {
         a(snowman, this, "commands.banip.success", new Object[]{snowman});
      } else {
         a(snowman, this, "commands.banip.success.players", new Object[]{snowman, a(snowmanxx)});
      }
   }
}
