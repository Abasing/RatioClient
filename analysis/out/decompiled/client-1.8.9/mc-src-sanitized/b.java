import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class b {
   private static final Logger a = LogManager.getLogger();
   private final String b;
   private final Throwable c;
   private final c d = new c(this, "System Details");
   private final List<c> e = Lists.newArrayList();
   private File f;
   private boolean g = true;
   private StackTraceElement[] h = new StackTraceElement[0];

   public b(String var1, Throwable var2) {
      this.b = snowman;
      this.c = snowman;
      this.h();
   }

   private void h() {
      this.d.a("Minecraft Version", new Callable<String>() {
         public String a() {
            return "1.8.9";
         }
      });
      this.d.a("Operating System", new Callable<String>() {
         public String a() {
            return System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version");
         }
      });
      this.d.a("Java Version", new Callable<String>() {
         public String a() {
            return System.getProperty("java.version") + ", " + System.getProperty("java.vendor");
         }
      });
      this.d.a("Java VM Version", new Callable<String>() {
         public String a() {
            return System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor");
         }
      });
      this.d.a("Memory", new Callable<String>() {
         public String a() {
            Runtime snowman = Runtime.getRuntime();
            long snowmanx = snowman.maxMemory();
            long snowmanxx = snowman.totalMemory();
            long snowmanxxx = snowman.freeMemory();
            long snowmanxxxx = snowmanx / 1024L / 1024L;
            long snowmanxxxxx = snowmanxx / 1024L / 1024L;
            long snowmanxxxxxx = snowmanxxx / 1024L / 1024L;
            return snowmanxxx + " bytes (" + snowmanxxxxxx + " MB) / " + snowmanxx + " bytes (" + snowmanxxxxx + " MB) up to " + snowmanx + " bytes (" + snowmanxxxx + " MB)";
         }
      });
      this.d.a("JVM Flags", new Callable<String>() {
         public String a() {
            RuntimeMXBean snowman = ManagementFactory.getRuntimeMXBean();
            List<String> snowmanx = snowman.getInputArguments();
            int snowmanxx = 0;
            StringBuilder snowmanxxx = new StringBuilder();

            for (String snowmanxxxx : snowmanx) {
               if (snowmanxxxx.startsWith("-X")) {
                  if (snowmanxx++ > 0) {
                     snowmanxxx.append(" ");
                  }

                  snowmanxxx.append(snowmanxxxx);
               }
            }

            return String.format("%d total; %s", snowmanxx, snowmanxxx.toString());
         }
      });
      this.d.a("IntCache", new Callable<String>() {
         public String a() throws Exception {
            return asc.b();
         }
      });
   }

   public String a() {
      return this.b;
   }

   public Throwable b() {
      return this.c;
   }

   public void a(StringBuilder var1) {
      if ((this.h == null || this.h.length <= 0) && this.e.size() > 0) {
         this.h = (StackTraceElement[])ArrayUtils.subarray(this.e.get(0).a(), 0, 1);
      }

      if (this.h != null && this.h.length > 0) {
         snowman.append("-- Head --\n");
         snowman.append("Stacktrace:\n");

         for (StackTraceElement snowman : this.h) {
            snowman.append("\t").append("at ").append(snowman.toString());
            snowman.append("\n");
         }

         snowman.append("\n");
      }

      for (c snowman : this.e) {
         snowman.a(snowman);
         snowman.append("\n\n");
      }

      this.d.a(snowman);
   }

   public String d() {
      StringWriter snowman = null;
      PrintWriter snowmanx = null;
      Throwable snowmanxx = this.c;
      if (snowmanxx.getMessage() == null) {
         if (snowmanxx instanceof NullPointerException) {
            snowmanxx = new NullPointerException(this.b);
         } else if (snowmanxx instanceof StackOverflowError) {
            snowmanxx = new StackOverflowError(this.b);
         } else if (snowmanxx instanceof OutOfMemoryError) {
            snowmanxx = new OutOfMemoryError(this.b);
         }

         snowmanxx.setStackTrace(this.c.getStackTrace());
      }

      String snowmanxxx = snowmanxx.toString();

      try {
         snowman = new StringWriter();
         snowmanx = new PrintWriter(snowman);
         snowmanxx.printStackTrace(snowmanx);
         snowmanxxx = snowman.toString();
      } finally {
         IOUtils.closeQuietly(snowman);
         IOUtils.closeQuietly(snowmanx);
      }

      return snowmanxxx;
   }

   public String e() {
      StringBuilder snowman = new StringBuilder();
      snowman.append("---- Minecraft Crash Report ----\n");
      snowman.append("// ");
      snowman.append(i());
      snowman.append("\n\n");
      snowman.append("Time: ");
      snowman.append(new SimpleDateFormat().format(new Date()));
      snowman.append("\n");
      snowman.append("Description: ");
      snowman.append(this.b);
      snowman.append("\n\n");
      snowman.append(this.d());
      snowman.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");

      for (int snowmanx = 0; snowmanx < 87; snowmanx++) {
         snowman.append("-");
      }

      snowman.append("\n\n");
      this.a(snowman);
      return snowman.toString();
   }

   public File f() {
      return this.f;
   }

   public boolean a(File var1) {
      if (this.f != null) {
         return false;
      } else {
         if (snowman.getParentFile() != null) {
            snowman.getParentFile().mkdirs();
         }

         try {
            FileWriter snowman = new FileWriter(snowman);
            snowman.write(this.e());
            snowman.close();
            this.f = snowman;
            return true;
         } catch (Throwable var3) {
            a.error("Could not save crash report to " + snowman, var3);
            return false;
         }
      }
   }

   public c g() {
      return this.d;
   }

   public c a(String var1) {
      return this.a(snowman, 1);
   }

   public c a(String var1, int var2) {
      c snowman = new c(this, snowman);
      if (this.g) {
         int snowmanx = snowman.a(snowman);
         StackTraceElement[] snowmanxx = this.c.getStackTrace();
         StackTraceElement snowmanxxx = null;
         StackTraceElement snowmanxxxx = null;
         int snowmanxxxxx = snowmanxx.length - snowmanx;
         if (snowmanxxxxx < 0) {
            System.out.println("Negative index in crash report handler (" + snowmanxx.length + "/" + snowmanx + ")");
         }

         if (snowmanxx != null && 0 <= snowmanxxxxx && snowmanxxxxx < snowmanxx.length) {
            snowmanxxx = snowmanxx[snowmanxxxxx];
            if (snowmanxx.length + 1 - snowmanx < snowmanxx.length) {
               snowmanxxxx = snowmanxx[snowmanxx.length + 1 - snowmanx];
            }
         }

         this.g = snowman.a(snowmanxxx, snowmanxxxx);
         if (snowmanx > 0 && !this.e.isEmpty()) {
            c snowmanxxxxxx = this.e.get(this.e.size() - 1);
            snowmanxxxxxx.b(snowmanx);
         } else if (snowmanxx != null && snowmanxx.length >= snowmanx && 0 <= snowmanxxxxx && snowmanxxxxx < snowmanxx.length) {
            this.h = new StackTraceElement[snowmanxxxxx];
            System.arraycopy(snowmanxx, 0, this.h, 0, this.h.length);
         } else {
            this.g = false;
         }
      }

      this.e.add(snowman);
      return snowman;
   }

   private static String i() {
      String[] snowman = new String[]{
         "Who set us up the TNT?",
         "Everything's going to plan. No, really, that was supposed to happen.",
         "Uh... Did I do that?",
         "Oops.",
         "Why did you do that?",
         "I feel sad now :(",
         "My bad.",
         "I'm sorry, Dave.",
         "I let you down. Sorry :(",
         "On the bright side, I bought you a teddy bear!",
         "Daisy, daisy...",
         "Oh - I know what I did wrong!",
         "Hey, that tickles! Hehehe!",
         "I blame Dinnerbone.",
         "You should try our sister game, Minceraft!",
         "Don't be sad. I'll do better next time, I promise!",
         "Don't be sad, have a hug! <3",
         "I just don't know what went wrong :(",
         "Shall we play a game?",
         "Quite honestly, I wouldn't worry myself about that.",
         "I bet Cylons wouldn't have this problem.",
         "Sorry :(",
         "Surprise! Haha. Well, this is awkward.",
         "Would you like a cupcake?",
         "Hi. I'm Minecraft, and I'm a crashaholic.",
         "Ooh. Shiny.",
         "This doesn't make any sense!",
         "Why is it breaking :(",
         "Don't do that.",
         "Ouch. That hurt :(",
         "You're mean.",
         "This is a token for 1 free hug. Redeem at your nearest Mojangsta: [~~HUG~~]",
         "There are four lights!",
         "But it works on my machine."
      };

      try {
         return snowman[(int)(System.nanoTime() % snowman.length)];
      } catch (Throwable var2) {
         return "Witty comment unavailable :(";
      }
   }

   public static b a(Throwable var0, String var1) {
      b snowman;
      if (snowman instanceof e) {
         snowman = ((e)snowman).a();
      } else {
         snowman = new b(snowman, snowman);
      }

      return snowman;
   }
}
