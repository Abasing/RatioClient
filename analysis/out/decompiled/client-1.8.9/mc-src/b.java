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
      this.b = ☃;
      this.c = ☃;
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
            Runtime ☃ = Runtime.getRuntime();
            long ☃x = ☃.maxMemory();
            long ☃xx = ☃.totalMemory();
            long ☃xxx = ☃.freeMemory();
            long ☃xxxx = ☃x / 1024L / 1024L;
            long ☃xxxxx = ☃xx / 1024L / 1024L;
            long ☃xxxxxx = ☃xxx / 1024L / 1024L;
            return ☃xxx + " bytes (" + ☃xxxxxx + " MB) / " + ☃xx + " bytes (" + ☃xxxxx + " MB) up to " + ☃x + " bytes (" + ☃xxxx + " MB)";
         }
      });
      this.d.a("JVM Flags", new Callable<String>() {
         public String a() {
            RuntimeMXBean ☃ = ManagementFactory.getRuntimeMXBean();
            List<String> ☃x = ☃.getInputArguments();
            int ☃xx = 0;
            StringBuilder ☃xxx = new StringBuilder();

            for (String ☃xxxx : ☃x) {
               if (☃xxxx.startsWith("-X")) {
                  if (☃xx++ > 0) {
                     ☃xxx.append(" ");
                  }

                  ☃xxx.append(☃xxxx);
               }
            }

            return String.format("%d total; %s", ☃xx, ☃xxx.toString());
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
         ☃.append("-- Head --\n");
         ☃.append("Stacktrace:\n");

         for (StackTraceElement ☃ : this.h) {
            ☃.append("\t").append("at ").append(☃.toString());
            ☃.append("\n");
         }

         ☃.append("\n");
      }

      for (c ☃ : this.e) {
         ☃.a(☃);
         ☃.append("\n\n");
      }

      this.d.a(☃);
   }

   public String d() {
      StringWriter ☃ = null;
      PrintWriter ☃x = null;
      Throwable ☃xx = this.c;
      if (☃xx.getMessage() == null) {
         if (☃xx instanceof NullPointerException) {
            ☃xx = new NullPointerException(this.b);
         } else if (☃xx instanceof StackOverflowError) {
            ☃xx = new StackOverflowError(this.b);
         } else if (☃xx instanceof OutOfMemoryError) {
            ☃xx = new OutOfMemoryError(this.b);
         }

         ☃xx.setStackTrace(this.c.getStackTrace());
      }

      String ☃xxx = ☃xx.toString();

      try {
         ☃ = new StringWriter();
         ☃x = new PrintWriter(☃);
         ☃xx.printStackTrace(☃x);
         ☃xxx = ☃.toString();
      } finally {
         IOUtils.closeQuietly(☃);
         IOUtils.closeQuietly(☃x);
      }

      return ☃xxx;
   }

   public String e() {
      StringBuilder ☃ = new StringBuilder();
      ☃.append("---- Minecraft Crash Report ----\n");
      ☃.append("// ");
      ☃.append(i());
      ☃.append("\n\n");
      ☃.append("Time: ");
      ☃.append(new SimpleDateFormat().format(new Date()));
      ☃.append("\n");
      ☃.append("Description: ");
      ☃.append(this.b);
      ☃.append("\n\n");
      ☃.append(this.d());
      ☃.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");

      for (int ☃x = 0; ☃x < 87; ☃x++) {
         ☃.append("-");
      }

      ☃.append("\n\n");
      this.a(☃);
      return ☃.toString();
   }

   public File f() {
      return this.f;
   }

   public boolean a(File var1) {
      if (this.f != null) {
         return false;
      } else {
         if (☃.getParentFile() != null) {
            ☃.getParentFile().mkdirs();
         }

         try {
            FileWriter ☃ = new FileWriter(☃);
            ☃.write(this.e());
            ☃.close();
            this.f = ☃;
            return true;
         } catch (Throwable var3) {
            a.error("Could not save crash report to " + ☃, var3);
            return false;
         }
      }
   }

   public c g() {
      return this.d;
   }

   public c a(String var1) {
      return this.a(☃, 1);
   }

   public c a(String var1, int var2) {
      c ☃ = new c(this, ☃);
      if (this.g) {
         int ☃x = ☃.a(☃);
         StackTraceElement[] ☃xx = this.c.getStackTrace();
         StackTraceElement ☃xxx = null;
         StackTraceElement ☃xxxx = null;
         int ☃xxxxx = ☃xx.length - ☃x;
         if (☃xxxxx < 0) {
            System.out.println("Negative index in crash report handler (" + ☃xx.length + "/" + ☃x + ")");
         }

         if (☃xx != null && 0 <= ☃xxxxx && ☃xxxxx < ☃xx.length) {
            ☃xxx = ☃xx[☃xxxxx];
            if (☃xx.length + 1 - ☃x < ☃xx.length) {
               ☃xxxx = ☃xx[☃xx.length + 1 - ☃x];
            }
         }

         this.g = ☃.a(☃xxx, ☃xxxx);
         if (☃x > 0 && !this.e.isEmpty()) {
            c ☃xxxxxx = this.e.get(this.e.size() - 1);
            ☃xxxxxx.b(☃x);
         } else if (☃xx != null && ☃xx.length >= ☃x && 0 <= ☃xxxxx && ☃xxxxx < ☃xx.length) {
            this.h = new StackTraceElement[☃xxxxx];
            System.arraycopy(☃xx, 0, this.h, 0, this.h.length);
         } else {
            this.g = false;
         }
      }

      this.e.add(☃);
      return ☃;
   }

   private static String i() {
      String[] ☃ = new String[]{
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
         return ☃[(int)(System.nanoTime() % ☃.length)];
      } catch (Throwable var2) {
         return "Witty comment unavailable :(";
      }
   }

   public static b a(Throwable var0, String var1) {
      b ☃;
      if (☃ instanceof e) {
         ☃ = ((e)☃).a();
      } else {
         ☃ = new b(☃, ☃);
      }

      return ☃;
   }
}
