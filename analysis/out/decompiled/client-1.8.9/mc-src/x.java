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
      if (☃.length < 1) {
         throw new cf("commands.debug.usage");
      } else {
         if (☃[0].equals("start")) {
            if (☃.length != 1) {
               throw new cf("commands.debug.usage");
            }

            a(☃, this, "commands.debug.start", new Object[0]);
            MinecraftServer.N().au();
            this.b = MinecraftServer.az();
            this.c = MinecraftServer.N().at();
         } else {
            if (!☃[0].equals("stop")) {
               throw new cf("commands.debug.usage");
            }

            if (☃.length != 1) {
               throw new cf("commands.debug.usage");
            }

            if (!MinecraftServer.N().c.a) {
               throw new bz("commands.debug.notStarted");
            }

            long ☃ = MinecraftServer.az();
            int ☃x = MinecraftServer.N().at();
            long ☃xx = ☃ - this.b;
            int ☃xxx = ☃x - this.c;
            this.a(☃xx, ☃xxx);
            MinecraftServer.N().c.a = false;
            a(☃, this, "commands.debug.stop", new Object[]{(float)☃xx / 1000.0F, ☃xxx});
         }
      }
   }

   private void a(long var1, int var3) {
      File ☃ = new File(MinecraftServer.N().d("debug"), "profile-results-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".txt");
      ☃.getParentFile().mkdirs();

      try {
         FileWriter ☃x = new FileWriter(☃);
         ☃x.write(this.b(☃, ☃));
         ☃x.close();
      } catch (Throwable var6) {
         a.error("Could not save profiler results to " + ☃, var6);
      }
   }

   private String b(long var1, int var3) {
      StringBuilder ☃ = new StringBuilder();
      ☃.append("---- Minecraft Profiler Results ----\n");
      ☃.append("// ");
      ☃.append(d());
      ☃.append("\n\n");
      ☃.append("Time span: ").append(☃).append(" ms\n");
      ☃.append("Tick span: ").append(☃).append(" ticks\n");
      ☃.append("// This is approximately ")
         .append(String.format("%.2f", ☃ / ((float)☃ / 1000.0F)))
         .append(" ticks per second. It should be ")
         .append(20)
         .append(" ticks per second\n\n");
      ☃.append("--- BEGIN PROFILE DUMP ---\n\n");
      this.a(0, "root", ☃);
      ☃.append("--- END PROFILE DUMP ---\n\n");
      return ☃.toString();
   }

   private void a(int var1, String var2, StringBuilder var3) {
      List<nt.a> ☃ = MinecraftServer.N().c.b(☃);
      if (☃ != null && ☃.size() >= 3) {
         for (int ☃x = 1; ☃x < ☃.size(); ☃x++) {
            nt.a ☃xx = ☃.get(☃x);
            ☃.append(String.format("[%02d] ", ☃));

            for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
               ☃.append(" ");
            }

            ☃.append(☃xx.c).append(" - ").append(String.format("%.2f", ☃xx.a)).append("%/").append(String.format("%.2f", ☃xx.b)).append("%\n");
            if (!☃xx.c.equals("unspecified")) {
               try {
                  this.a(☃ + 1, ☃ + "." + ☃xx.c, ☃);
               } catch (Exception var8) {
                  ☃.append("[[ EXCEPTION ").append(var8).append(" ]]");
               }
            }
         }
      }
   }

   private static String d() {
      String[] ☃ = new String[]{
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
         return ☃[(int)(System.nanoTime() % ☃.length)];
      } catch (Throwable var2) {
         return "Witty comment unavailable :(";
      }
   }

   @Override
   public List<String> a(m var1, String[] var2, cj var3) {
      return ☃.length == 1 ? a(☃, new String[]{"start", "stop"}) : null;
   }
}
