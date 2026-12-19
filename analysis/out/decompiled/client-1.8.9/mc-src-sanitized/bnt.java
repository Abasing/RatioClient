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

      for (String snowman : snowman) {
         String snowmanx = String.format("lang/%s.lang", snowman);

         for (String snowmanxx : snowman.a()) {
            try {
               this.a(snowman.b(new jy(snowmanxx, snowmanx)));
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
      int snowman = 0;
      int snowmanx = 0;

      for (String snowmanxx : this.a.values()) {
         int snowmanxxx = snowmanxx.length();
         snowmanx += snowmanxxx;

         for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx; snowmanxxxx++) {
            if (snowmanxx.charAt(snowmanxxxx) >= 256) {
               snowman++;
            }
         }
      }

      float snowmanxx = (float)snowman / snowmanx;
      this.d = snowmanxx > 0.1;
   }

   private void a(List<bnh> var1) throws IOException {
      for (bnh snowman : snowman) {
         InputStream snowmanx = snowman.b();

         try {
            this.a(snowmanx);
         } finally {
            IOUtils.closeQuietly(snowmanx);
         }
      }
   }

   private void a(InputStream var1) throws IOException {
      for (String snowman : IOUtils.readLines(snowman, Charsets.UTF_8)) {
         if (!snowman.isEmpty() && snowman.charAt(0) != '#') {
            String[] snowmanx = (String[])Iterables.toArray(b.split(snowman), String.class);
            if (snowmanx != null && snowmanx.length == 2) {
               String snowmanxx = snowmanx[0];
               String snowmanxxx = c.matcher(snowmanx[1]).replaceAll("%$1s");
               this.a.put(snowmanxx, snowmanxxx);
            }
         }
      }
   }

   private String b(String var1) {
      String snowman = this.a.get(snowman);
      return snowman == null ? snowman : snowman;
   }

   public String a(String var1, Object[] var2) {
      String snowman = this.b(snowman);

      try {
         return String.format(snowman, snowman);
      } catch (IllegalFormatException var5) {
         return "Format error: " + snowman;
      }
   }
}
