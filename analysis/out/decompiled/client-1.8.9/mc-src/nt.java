import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class nt {
   private static final Logger b = LogManager.getLogger();
   private final List<String> c = Lists.newArrayList();
   private final List<Long> d = Lists.newArrayList();
   public boolean a;
   private String e = "";
   private final Map<String, Long> f = Maps.newHashMap();

   public void a() {
      this.f.clear();
      this.e = "";
      this.c.clear();
   }

   public void a(String var1) {
      if (this.a) {
         if (this.e.length() > 0) {
            this.e = this.e + ".";
         }

         this.e = this.e + ☃;
         this.c.add(this.e);
         this.d.add(System.nanoTime());
      }
   }

   public void b() {
      if (this.a) {
         long ☃ = System.nanoTime();
         long ☃x = this.d.remove(this.d.size() - 1);
         this.c.remove(this.c.size() - 1);
         long ☃xx = ☃ - ☃x;
         if (this.f.containsKey(this.e)) {
            this.f.put(this.e, this.f.get(this.e) + ☃xx);
         } else {
            this.f.put(this.e, ☃xx);
         }

         if (☃xx > 100000000L) {
            b.warn("Something's taking too long! '" + this.e + "' took aprox " + ☃xx / 1000000.0 + " ms");
         }

         this.e = !this.c.isEmpty() ? this.c.get(this.c.size() - 1) : "";
      }
   }

   public List<nt.a> b(String var1) {
      if (!this.a) {
         return null;
      } else {
         String ☃ = ☃;
         long ☃x = this.f.containsKey("root") ? this.f.get("root") : 0L;
         long ☃xx = this.f.containsKey(☃) ? this.f.get(☃) : -1L;
         List<nt.a> ☃xxx = Lists.newArrayList();
         if (☃.length() > 0) {
            ☃ = ☃ + ".";
         }

         long ☃xxxx = 0L;

         for (String ☃xxxxx : this.f.keySet()) {
            if (☃xxxxx.length() > ☃.length() && ☃xxxxx.startsWith(☃) && ☃xxxxx.indexOf(".", ☃.length() + 1) < 0) {
               ☃xxxx += this.f.get(☃xxxxx);
            }
         }

         float ☃xxxxxx = (float)☃xxxx;
         if (☃xxxx < ☃xx) {
            ☃xxxx = ☃xx;
         }

         if (☃x < ☃xxxx) {
            ☃x = ☃xxxx;
         }

         for (String ☃xxxxxxx : this.f.keySet()) {
            if (☃xxxxxxx.length() > ☃.length() && ☃xxxxxxx.startsWith(☃) && ☃xxxxxxx.indexOf(".", ☃.length() + 1) < 0) {
               long ☃xxxxxxxx = this.f.get(☃xxxxxxx);
               double ☃xxxxxxxxx = ☃xxxxxxxx * 100.0 / ☃xxxx;
               double ☃xxxxxxxxxx = ☃xxxxxxxx * 100.0 / ☃x;
               String ☃xxxxxxxxxxx = ☃xxxxxxx.substring(☃.length());
               ☃xxx.add(new nt.a(☃xxxxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx));
            }
         }

         for (String ☃xxxxxxxx : this.f.keySet()) {
            this.f.put(☃xxxxxxxx, this.f.get(☃xxxxxxxx) * 999L / 1000L);
         }

         if ((float)☃xxxx > ☃xxxxxx) {
            ☃xxx.add(new nt.a("unspecified", ((float)☃xxxx - ☃xxxxxx) * 100.0 / ☃xxxx, ((float)☃xxxx - ☃xxxxxx) * 100.0 / ☃x));
         }

         Collections.sort(☃xxx);
         ☃xxx.add(0, new nt.a(☃, 100.0, ☃xxxx * 100.0 / ☃x));
         return ☃xxx;
      }
   }

   public void c(String var1) {
      this.b();
      this.a(☃);
   }

   public String c() {
      return this.c.size() == 0 ? "[UNKNOWN]" : this.c.get(this.c.size() - 1);
   }

   public static final class a implements Comparable<nt.a> {
      public double a;
      public double b;
      public String c;

      public a(String var1, double var2, double var4) {
         this.c = ☃;
         this.a = ☃;
         this.b = ☃;
      }

      public int a(nt.a var1) {
         if (☃.a < this.a) {
            return -1;
         } else {
            return ☃.a > this.a ? 1 : ☃.c.compareTo(this.c);
         }
      }

      public int a() {
         return (this.c.hashCode() & 11184810) + 4473924;
      }
   }
}
