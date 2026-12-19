import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class bnt {
   private static final Splitter b = Splitter.on('=').limit(2);
   private static final Pattern c = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
   Map<String, String> a = Maps.newHashMap();
   private boolean d;

   public synchronized void a(bni var1, List<String> var2) {
      this.a.clear();

      for (String ☃ : ☃) {
         String ☃x = String.format("lang/%s.lang", ☃);

         for (String ☃xx : ☃.a()) {
            try {
               this.a(☃.b(new jy(☃xx, ☃x)));
            } catch (IOException var9) {
            }
         }
      }

      this.b();
   }

   public boolean a() {
      return this.d;
   }

   private void b() {
      this.d = false;
      int ☃ = 0;
      int ☃x = 0;

      for (String ☃xx : this.a.values()) {
         int ☃xxx = ☃xx.length();
         ☃x += ☃xxx;

         for (int ☃xxxx = 0; ☃xxxx < ☃xxx; ☃xxxx++) {
            if (☃xx.charAt(☃xxxx) >= 256) {
               ☃++;
            }
         }
      }

      float ☃xx = (float)☃ / ☃x;
      this.d = ☃xx > 0.1;
   }

   private void a(List<bnh> var1) throws IOException {
      for (bnh ☃ : ☃) {
         InputStream ☃x = ☃.b();

         try {
            this.a(☃x);
         } finally {
            IOUtils.closeQuietly(☃x);
         }
      }
   }

   private void a(InputStream var1) throws IOException {
      for (String ☃ : IOUtils.readLines(☃, Charsets.UTF_8)) {
         if (!☃.isEmpty() && ☃.charAt(0) != '#') {
            String[] ☃x = (String[])Iterables.toArray(b.split(☃), String.class);
            if (☃x != null && ☃x.length == 2) {
               String ☃xx = ☃x[0];
               String ☃xxx = c.matcher(☃x[1]).replaceAll("%$1s");
               this.a.put(☃xx, ☃xxx);
            }
         }
      }
   }

   private String b(String var1) {
      String ☃ = this.a.get(☃);
      return ☃ == null ? ☃ : ☃;
   }

   public String a(String var1, Object[] var2) {
      String ☃ = this.b(☃);

      try {
         return String.format(☃, ☃);
      } catch (IllegalFormatException var5) {
         return "Format error: " + ☃;
      }
   }
}
