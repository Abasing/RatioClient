import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.util.IllegalFormatException;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class dj {
   private static final Pattern a = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
   private static final Splitter b = Splitter.on('=').limit(2);
   private static dj c = new dj();
   private final Map<String, String> d = Maps.newHashMap();
   private long e;

   public dj() {
      try {
         InputStream ☃ = dj.class.getResourceAsStream("/assets/minecraft/lang/en_US.lang");

         for (String ☃x : IOUtils.readLines(☃, Charsets.UTF_8)) {
            if (!☃x.isEmpty() && ☃x.charAt(0) != '#') {
               String[] ☃xx = (String[])Iterables.toArray(b.split(☃x), String.class);
               if (☃xx != null && ☃xx.length == 2) {
                  String ☃xxx = ☃xx[0];
                  String ☃xxxx = a.matcher(☃xx[1]).replaceAll("%$1s");
                  this.d.put(☃xxx, ☃xxxx);
               }
            }
         }

         this.e = System.currentTimeMillis();
      } catch (IOException var7) {
      }
   }

   static dj a() {
      return c;
   }

   public static synchronized void a(Map<String, String> var0) {
      c.d.clear();
      c.d.putAll(☃);
      c.e = System.currentTimeMillis();
   }

   public synchronized String a(String var1) {
      return this.c(☃);
   }

   public synchronized String a(String var1, Object... var2) {
      String ☃ = this.c(☃);

      try {
         return String.format(☃, ☃);
      } catch (IllegalFormatException var5) {
         return "Format error: " + ☃;
      }
   }

   private String c(String var1) {
      String ☃ = this.d.get(☃);
      return ☃ == null ? ☃ : ☃;
   }

   public synchronized boolean b(String var1) {
      return this.d.containsKey(☃);
   }

   public long c() {
      return this.e;
   }
}
