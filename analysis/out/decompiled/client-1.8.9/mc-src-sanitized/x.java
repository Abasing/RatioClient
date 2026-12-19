import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class x extends i {
   private static final Logger a = LogManager.getLogger();
   private long b;
   private int c;

   @Override
   public String c() {
      return "debug";
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public String c(m var1) {
      return "commands.debug.usage";
   }

   @Override
   public void a(m var1, String[] var2) throws bz {
      if (snowman.length < 1) {
         throw new cf("commands.debug.usage");
      } else {
         if (snowman[0].equals("start")) {
            if (snowman.length != 1) {
               throw new cf("commands.debug.usage");
            }

            a(snowman, this, "commands.debug.start", new Object[0]);
            MinecraftServer.N().au();
            this.b = MinecraftServer.az();
            this.c = MinecraftServer.N().at();
         } else {
            if (!snowman[0].equals("stop")) {
               throw new cf("commands.debug.usage");
            }

            if (snowman.length != 1) {
               throw new cf("commands.debug.usage");
            }

            if (!MinecraftServer.N().c.a) {
               throw new bz("commands.debug.notStarted");
            }

            long snowman = MinecraftServer.az();
            int snowmanx = MinecraftServer.N().at();
            long snowmanxx = snowman - this.b;
            int snowmanxxx = snowmanx - this.c;
            this.a(snowmanxx, snowmanxxx);
            MinecraftServer.N().c.a = false;
            a(snowman, this, "commands.debug.stop", new Object[]{(float)snowmanxx / 1000.0F, snowmanxxx});
         }
      }
   }

   private void a(long var1, int var3) {
      File snowman = new File(MinecraftServer.N().d("debug"), "profile-results-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".txt");
      snowman.getParentFile().mkdirs();

      try {
         FileWriter snowmanx = new FileWriter(snowman);
         snowmanx.write(this.b(snowman, snowman));
         snowmanx.close();
      } catch (Throwable var6) {
         a.error("Could not save profiler results to " + snowman, var6);
      }
   }

   private String b(long var1, int var3) {
      StringBuilder snowman = new StringBuilder();
      snowman.append("---- Minecraft Profiler Results ----\n");
      snowman.append("// ");
      snowman.append(d());
      snowman.append("\n\n");
      snowman.append("Time span: ").append(snowman).append(" ms\n");
      snowman.append("Tick span: ").append(snowman).append(" ticks\n");
      snowman.append("// This is approximately ")
         .append(String.format("%.2f", snowman / ((float)snowman / 1000.0F)))
         .append(" ticks per second. It should be ")
         .append(20)
         .append(" ticks per second\n\n");
      snowman.append("--- BEGIN PROFILE DUMP ---\n\n");
      this.a(0, "root", snowman);
      snowman.append("--- END PROFILE DUMP ---\n\n");
      return snowman.toString();
   }

   private void a(int var1, String var2, StringBuilder var3) {
      List<nt.a> snowman = MinecraftServer.N().c.b(snowman);
      if (snowman != null && snowman.size() >= 3) {
         for (int snowmanx = 1; snowmanx < snowman.size(); snowmanx++) {
            nt.a snowmanxx = snowman.get(snowmanx);
            snowman.append(String.format("[%02d] ", snowman));

            for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
               snowman.append(" ");
            }

            snowman.append(snowmanxx.c).append(" - ").append(String.format("%.2f", snowmanxx.a)).append("%/").append(String.format("%.2f", snowmanxx.b)).append("%\n");
            if (!snowmanxx.c.equals("unspecified")) {
               try {
                  this.a(snowman + 1, snowman + "." + snowmanxx.c, snowman);
               } catch (Exception var8) {
                  snowman.append("[[ EXCEPTION ").append(var8).append(" ]]");
               }
            }
         }
      }
   }

   private static String d() {
      String[] snowman = new String[]{
         "Shiny numbers!",
         "Am I not running fast enough? :(",
         "I'm working as hard as I can!",
         "Will I ever be good enough for you? :(",
         "Speedy. Zoooooom!",
         "Hello world",
         "40% better than a crash report.",
         "Now with extra numbers",
         "Now with less numbers",
         "Now with the same numbers",
         "You should add flames to things, it makes them go faster!",
         "Do you feel the need for... optimization?",
         "*cracks redstone whip*",
         "Maybe if you treated it better then it'll have more motivation to work faster! Poor server."
      };

      try {
         return snowman[(int)(System.nanoTime() % snowman.length)];
      } catch (Throwable var2) {
         return "Witty comment unavailable :(";
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return snowman.length == 1 ? a(snowman, new String[]{"start", "stop"}) : null;
   }
}
