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

         this.e = this.e + snowman;
         this.c.add(this.e);
         this.d.add(System.nanoTime());
      }
   }

   public void b() {
      if (this.a) {
         long snowman = System.nanoTime();
         long snowmanx = this.d.remove(this.d.size() - 1);
         this.c.remove(this.c.size() - 1);
         long snowmanxx = snowman - snowmanx;
         if (this.f.containsKey(this.e)) {
            this.f.put(this.e, this.f.get(this.e) + snowmanxx);
         } else {
            this.f.put(this.e, snowmanxx);
         }

         if (snowmanxx > 100000000L) {
            b.warn("Something's taking too long! '" + this.e + "' took aprox " + snowmanxx / 1000000.0 + " ms");
         }

         this.e = !this.c.isEmpty() ? this.c.get(this.c.size() - 1) : "";
      }
   }

   public List<nt.a> b(String var1) {
      if (!this.a) {
         return null;
      } else {
         String snowman = snowman;
         long snowmanx = this.f.containsKey("root") ? this.f.get("root") : 0L;
         long snowmanxx = this.f.containsKey(snowman) ? this.f.get(snowman) : -1L;
         List<nt.a> snowmanxxx = Lists.newArrayList();
         if (snowman.length() > 0) {
            snowman = snowman + ".";
         }

         long snowmanxxxx = 0L;

         for (String snowmanxxxxx : this.f.keySet()) {
            if (snowmanxxxxx.length() > snowman.length() && snowmanxxxxx.startsWith(snowman) && snowmanxxxxx.indexOf(".", snowman.length() + 1) < 0) {
               snowmanxxxx += this.f.get(snowmanxxxxx);
            }
         }

         float snowmanxxxxxx = (float)snowmanxxxx;
         if (snowmanxxxx < snowmanxx) {
            snowmanxxxx = snowmanxx;
         }

         if (snowmanx < snowmanxxxx) {
            snowmanx = snowmanxxxx;
         }

         for (String snowmanxxxxxxx : this.f.keySet()) {
            if (snowmanxxxxxxx.length() > snowman.length() && snowmanxxxxxxx.startsWith(snowman) && snowmanxxxxxxx.indexOf(".", snowman.length() + 1) < 0) {
               long snowmanxxxxxxxx = this.f.get(snowmanxxxxxxx);
               double snowmanxxxxxxxxx = snowmanxxxxxxxx * 100.0 / snowmanxxxx;
               double snowmanxxxxxxxxxx = snowmanxxxxxxxx * 100.0 / snowmanx;
               String snowmanxxxxxxxxxxx = snowmanxxxxxxx.substring(snowman.length());
               snowmanxxx.add(new nt.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx));
            }
         }

         for (String snowmanxxxxxxxx : this.f.keySet()) {
            this.f.put(snowmanxxxxxxxx, this.f.get(snowmanxxxxxxxx) * 999L / 1000L);
         }

         if ((float)snowmanxxxx > snowmanxxxxxx) {
            snowmanxxx.add(new nt.a("unspecified", ((float)snowmanxxxx - snowmanxxxxxx) * 100.0 / snowmanxxxx, ((float)snowmanxxxx - snowmanxxxxxx) * 100.0 / snowmanx));
         }

         Collections.sort(snowmanxxx);
         snowmanxxx.add(0, new nt.a(snowman, 100.0, snowmanxxxx * 100.0 / snowmanx));
         return snowmanxxx;
      }
   }

   public void c(String var1) {
      this.b();
      this.a(snowman);
   }

   public String c() {
      return this.c.size() == 0 ? "[UNKNOWN]" : this.c.get(this.c.size() - 1);
   }

   public static final class a implements Comparable<nt.a> {
      public double a;
      public double b;
      public String c;

      public a(String var1, double var2, double var4) {
         this.c = snowman;
         this.a = snowman;
         this.b = snowman;
      }

      public int a(nt.a var1) {
         if (snowman.a < this.a) {
            return -1;
         } else {
            return snowman.a > this.a ? 1 : snowman.c.compareTo(this.c);
         }
      }

      public int a() {
         return (this.c.hashCode() & 11184810) + 4473924;
      }
   }
}
