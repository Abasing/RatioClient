import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.Callable;

public class c {
   private final b a;
   private final String b;
   private final List<c.a> c = Lists.newArrayList();
   private StackTraceElement[] d = new StackTraceElement[0];

   public c(b var1, String var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public static String a(double var0, double var2, double var4) {
      return String.format("%.2f,%.2f,%.2f - %s", snowman, snowman, snowman, a(new cj(snowman, snowman, snowman)));
   }

   public static String a(cj var0) {
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();
      StringBuilder snowmanxxx = new StringBuilder();

      try {
         snowmanxxx.append(String.format("World: (%d,%d,%d)", snowman, snowmanx, snowmanxx));
      } catch (Throwable var17) {
         snowmanxxx.append("(Error finding world loc)");
      }

      snowmanxxx.append(", ");

      try {
         int snowmanxxxx = snowman >> 4;
         int snowmanxxxxx = snowmanxx >> 4;
         int snowmanxxxxxx = snowman & 15;
         int snowmanxxxxxxx = snowmanx >> 4;
         int snowmanxxxxxxxx = snowmanxx & 15;
         int snowmanxxxxxxxxx = snowmanxxxx << 4;
         int snowmanxxxxxxxxxx = snowmanxxxxx << 4;
         int snowmanxxxxxxxxxxx = (snowmanxxxx + 1 << 4) - 1;
         int snowmanxxxxxxxxxxxx = (snowmanxxxxx + 1 << 4) - 1;
         snowmanxxx.append(
            String.format(
               "Chunk: (at %d,%d,%d in %d,%d; contains blocks %d,0,%d to %d,255,%d)",
               snowmanxxxxxx,
               snowmanxxxxxxx,
               snowmanxxxxxxxx,
               snowmanxxxx,
               snowmanxxxxx,
               snowmanxxxxxxxxx,
               snowmanxxxxxxxxxx,
               snowmanxxxxxxxxxxx,
               snowmanxxxxxxxxxxxx
            )
         );
      } catch (Throwable var16) {
         snowmanxxx.append("(Error finding chunk loc)");
      }

      snowmanxxx.append(", ");

      try {
         int snowmanxxxx = snowman >> 9;
         int snowmanxxxxx = snowmanxx >> 9;
         int snowmanxxxxxx = snowmanxxxx << 5;
         int snowmanxxxxxxx = snowmanxxxxx << 5;
         int snowmanxxxxxxxx = (snowmanxxxx + 1 << 5) - 1;
         int snowmanxxxxxxxxx = (snowmanxxxxx + 1 << 5) - 1;
         int snowmanxxxxxxxxxx = snowmanxxxx << 9;
         int snowmanxxxxxxxxxxx = snowmanxxxxx << 9;
         int snowmanxxxxxxxxxxxx = (snowmanxxxx + 1 << 9) - 1;
         int snowmanxxxxxxxxxxxxx = (snowmanxxxxx + 1 << 9) - 1;
         snowmanxxx.append(
            String.format(
               "Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,0,%d to %d,255,%d)",
               snowmanxxxx,
               snowmanxxxxx,
               snowmanxxxxxx,
               snowmanxxxxxxx,
               snowmanxxxxxxxx,
               snowmanxxxxxxxxx,
               snowmanxxxxxxxxxx,
               snowmanxxxxxxxxxxx,
               snowmanxxxxxxxxxxxx,
               snowmanxxxxxxxxxxxxx
            )
         );
      } catch (Throwable var15) {
         snowmanxxx.append("(Error finding world loc)");
      }

      return snowmanxxx.toString();
   }

   public void a(String var1, Callable<String> var2) {
      try {
         this.a(snowman, snowman.call());
      } catch (Throwable var4) {
         this.a(snowman, var4);
      }
   }

   public void a(String var1, Object var2) {
      this.c.add(new c.a(snowman, snowman));
   }

   public void a(String var1, Throwable var2) {
      this.a(snowman, (Object)snowman);
   }

   public int a(int var1) {
      StackTraceElement[] snowman = Thread.currentThread().getStackTrace();
      if (snowman.length <= 0) {
         return 0;
      } else {
         this.d = new StackTraceElement[snowman.length - 3 - snowman];
         System.arraycopy(snowman, 3 + snowman, this.d, 0, this.d.length);
         return this.d.length;
      }
   }

   public boolean a(StackTraceElement var1, StackTraceElement var2) {
      if (this.d.length != 0 && snowman != null) {
         StackTraceElement snowman = this.d[0];
         if (snowman.isNativeMethod() == snowman.isNativeMethod()
            && snowman.getClassName().equals(snowman.getClassName())
            && snowman.getFileName().equals(snowman.getFileName())
            && snowman.getMethodName().equals(snowman.getMethodName())) {
            if (snowman != null != this.d.length > 1) {
               return false;
            } else if (snowman != null && !this.d[1].equals(snowman)) {
               return false;
            } else {
               this.d[0] = snowman;
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void b(int var1) {
      StackTraceElement[] snowman = new StackTraceElement[this.d.length - snowman];
      System.arraycopy(this.d, 0, snowman, 0, snowman.length);
      this.d = snowman;
   }

   public void a(StringBuilder var1) {
      snowman.append("-- ").append(this.b).append(" --\n");
      snowman.append("Details:");

      for (c.a snowman : this.c) {
         snowman.append("\n\t");
         snowman.append(snowman.a());
         snowman.append(": ");
         snowman.append(snowman.b());
      }

      if (this.d != null && this.d.length > 0) {
         snowman.append("\nStacktrace:");

         for (StackTraceElement snowman : this.d) {
            snowman.append("\n\tat ");
            snowman.append(snowman.toString());
         }
      }
   }

   public StackTraceElement[] a() {
      return this.d;
   }

   public static void a(c var0, final cj var1, final afh var2, final int var3) {
      final int snowman = afh.a(snowman);
      snowman.a("Block type", new Callable<String>() {
         public String a() throws Exception {
            try {
               return String.format("ID #%d (%s // %s)", snowman, snowman.a(), snowman.getClass().getCanonicalName());
            } catch (Throwable var2x) {
               return "ID #" + snowman;
            }
         }
      });
      snowman.a("Block data value", new Callable<String>() {
         public String a() throws Exception {
            if (snowman < 0) {
               return "Unknown? (Got " + snowman + ")";
            } else {
               String snowman = String.format("%4s", Integer.toBinaryString(snowman)).replace(" ", "0");
               return String.format("%1$d / 0x%1$X / 0b%2$s", snowman, snowman);
            }
         }
      });
      snowman.a("Block location", new Callable<String>() {
         public String a() throws Exception {
            return c.a(snowman);
         }
      });
   }

   public static void a(c var0, final cj var1, final alz var2) {
      snowman.a("Block", new Callable<String>() {
         public String a() throws Exception {
            return snowman.toString();
         }
      });
      snowman.a("Block location", new Callable<String>() {
         public String a() throws Exception {
            return c.a(snowman);
         }
      });
   }

   static class a {
      private final String a;
      private final String b;

      public a(String var1, Object var2) {
         this.a = snowman;
         if (snowman == null) {
            this.b = "~~NULL~~";
         } else if (snowman instanceof Throwable) {
            Throwable snowman = (Throwable)snowman;
            this.b = "~~ERROR~~ " + snowman.getClass().getSimpleName() + ": " + snowman.getMessage();
         } else {
            this.b = snowman.toString();
         }
      }

      public String a() {
         return this.a;
      }

      public String b() {
         return this.b;
      }
   }
}
