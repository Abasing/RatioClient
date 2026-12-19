import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.Callable;

public class c {
   private final b a;
   private final String b;
   private final List<c.a> c = Lists.newArrayList();
   private StackTraceElement[] d = new StackTraceElement[0];

   public c(b var1, String var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public static String a(double var0, double var2, double var4) {
      return String.format("%.2f,%.2f,%.2f - %s", ☃, ☃, ☃, a(new cj(☃, ☃, ☃)));
   }

   public static String a(cj var0) {
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();
      StringBuilder ☃xxx = new StringBuilder();

      try {
         ☃xxx.append(String.format("World: (%d,%d,%d)", ☃, ☃x, ☃xx));
      } catch (Throwable var17) {
         ☃xxx.append("(Error finding world loc)");
      }

      ☃xxx.append(", ");

      try {
         int ☃xxxx = ☃ >> 4;
         int ☃xxxxx = ☃xx >> 4;
         int ☃xxxxxx = ☃ & 15;
         int ☃xxxxxxx = ☃x >> 4;
         int ☃xxxxxxxx = ☃xx & 15;
         int ☃xxxxxxxxx = ☃xxxx << 4;
         int ☃xxxxxxxxxx = ☃xxxxx << 4;
         int ☃xxxxxxxxxxx = (☃xxxx + 1 << 4) - 1;
         int ☃xxxxxxxxxxxx = (☃xxxxx + 1 << 4) - 1;
         ☃xxx.append(
            String.format(
               "Chunk: (at %d,%d,%d in %d,%d; contains blocks %d,0,%d to %d,255,%d)",
               ☃xxxxxx,
               ☃xxxxxxx,
               ☃xxxxxxxx,
               ☃xxxx,
               ☃xxxxx,
               ☃xxxxxxxxx,
               ☃xxxxxxxxxx,
               ☃xxxxxxxxxxx,
               ☃xxxxxxxxxxxx
            )
         );
      } catch (Throwable var16) {
         ☃xxx.append("(Error finding chunk loc)");
      }

      ☃xxx.append(", ");

      try {
         int ☃xxxx = ☃ >> 9;
         int ☃xxxxx = ☃xx >> 9;
         int ☃xxxxxx = ☃xxxx << 5;
         int ☃xxxxxxx = ☃xxxxx << 5;
         int ☃xxxxxxxx = (☃xxxx + 1 << 5) - 1;
         int ☃xxxxxxxxx = (☃xxxxx + 1 << 5) - 1;
         int ☃xxxxxxxxxx = ☃xxxx << 9;
         int ☃xxxxxxxxxxx = ☃xxxxx << 9;
         int ☃xxxxxxxxxxxx = (☃xxxx + 1 << 9) - 1;
         int ☃xxxxxxxxxxxxx = (☃xxxxx + 1 << 9) - 1;
         ☃xxx.append(
            String.format(
               "Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,0,%d to %d,255,%d)",
               ☃xxxx,
               ☃xxxxx,
               ☃xxxxxx,
               ☃xxxxxxx,
               ☃xxxxxxxx,
               ☃xxxxxxxxx,
               ☃xxxxxxxxxx,
               ☃xxxxxxxxxxx,
               ☃xxxxxxxxxxxx,
               ☃xxxxxxxxxxxxx
            )
         );
      } catch (Throwable var15) {
         ☃xxx.append("(Error finding world loc)");
      }

      return ☃xxx.toString();
   }

   public void a(String var1, Callable<String> var2) {
      try {
         this.a(☃, ☃.call());
      } catch (Throwable var4) {
         this.a(☃, var4);
      }
   }

   public void a(String var1, Object var2) {
      this.c.add(new c.a(☃, ☃));
   }

   public void a(String var1, Throwable var2) {
      this.a(☃, (Object)☃);
   }

   public int a(int var1) {
      StackTraceElement[] ☃ = Thread.currentThread().getStackTrace();
      if (☃.length <= 0) {
         return 0;
      } else {
         this.d = new StackTraceElement[☃.length - 3 - ☃];
         System.arraycopy(☃, 3 + ☃, this.d, 0, this.d.length);
         return this.d.length;
      }
   }

   public boolean a(StackTraceElement var1, StackTraceElement var2) {
      if (this.d.length != 0 && ☃ != null) {
         StackTraceElement ☃ = this.d[0];
         if (☃.isNativeMethod() == ☃.isNativeMethod()
            && ☃.getClassName().equals(☃.getClassName())
            && ☃.getFileName().equals(☃.getFileName())
            && ☃.getMethodName().equals(☃.getMethodName())) {
            if (☃ != null != this.d.length > 1) {
               return false;
            } else if (☃ != null && !this.d[1].equals(☃)) {
               return false;
            } else {
               this.d[0] = ☃;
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
      StackTraceElement[] ☃ = new StackTraceElement[this.d.length - ☃];
      System.arraycopy(this.d, 0, ☃, 0, ☃.length);
      this.d = ☃;
   }

   public void a(StringBuilder var1) {
      ☃.append("-- ").append(this.b).append(" --\n");
      ☃.append("Details:");

      for (c.a ☃ : this.c) {
         ☃.append("\n\t");
         ☃.append(☃.a());
         ☃.append(": ");
         ☃.append(☃.b());
      }

      if (this.d != null && this.d.length > 0) {
         ☃.append("\nStacktrace:");

         for (StackTraceElement ☃ : this.d) {
            ☃.append("\n\tat ");
            ☃.append(☃.toString());
         }
      }
   }

   public StackTraceElement[] a() {
      return this.d;
   }

   public static void a(c var0, final cj var1, final afh var2, final int var3) {
      final int ☃ = afh.a(☃);
      ☃.a("Block type", new Callable<String>() {
         public String a() throws Exception {
            try {
               return String.format("ID #%d (%s // %s)", ☃, ☃.a(), ☃.getClass().getCanonicalName());
            } catch (Throwable var2x) {
               return "ID #" + ☃;
            }
         }
      });
      ☃.a("Block data value", new Callable<String>() {
         public String a() throws Exception {
            if (☃ < 0) {
               return "Unknown? (Got " + ☃ + ")";
            } else {
               String ☃ = String.format("%4s", Integer.toBinaryString(☃)).replace(" ", "0");
               return String.format("%1$d / 0x%1$X / 0b%2$s", ☃, ☃);
            }
         }
      });
      ☃.a("Block location", new Callable<String>() {
         public String a() throws Exception {
            return c.a(☃);
         }
      });
   }

   public static void a(c var0, final cj var1, final alz var2) {
      ☃.a("Block", new Callable<String>() {
         public String a() throws Exception {
            return ☃.toString();
         }
      });
      ☃.a("Block location", new Callable<String>() {
         public String a() throws Exception {
            return c.a(☃);
         }
      });
   }

   static class a {
      private final String a;
      private final String b;

      public a(String var1, Object var2) {
         this.a = ☃;
         if (☃ == null) {
            this.b = "~~NULL~~";
         } else if (☃ instanceof Throwable) {
            Throwable ☃ = (Throwable)☃;
            this.b = "~~ERROR~~ " + ☃.getClass().getSimpleName() + ": " + ☃.getMessage();
         } else {
            this.b = ☃.toString();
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
