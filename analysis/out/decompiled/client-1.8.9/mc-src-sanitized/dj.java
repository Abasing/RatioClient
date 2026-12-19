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
         InputStream snowman = dj.class.getResourceAsStream("/assets/minecraft/lang/en_US.lang");

         for (String snowmanx : IOUtils.readLines(snowman, Charsets.UTF_8)) {
            if (!snowmanx.isEmpty() && snowmanx.charAt(0) != '#') {
               String[] snowmanxx = (String[])Iterables.toArray(b.split(snowmanx), String.class);
               if (snowmanxx != null && snowmanxx.length == 2) {
                  String snowmanxxx = snowmanxx[0];
                  String snowmanxxxx = a.matcher(snowmanxx[1]).replaceAll("%$1s");
                  this.d.put(snowmanxxx, snowmanxxxx);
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
      c.d.putAll(snowman);
      c.e = System.currentTimeMillis();
   }

   public synchronized String a(String var1) {
      return this.c(snowman);
   }

   public synchronized String a(String var1, Object... var2) {
      String snowman = this.c(snowman);

      try {
         return String.format(snowman, snowman);
      } catch (IllegalFormatException var5) {
         return "Format error: " + snowman;
      }
   }

   private String c(String var1) {
      String snowman = this.d.get(snowman);
      return snowman == null ? snowman : snowman;
   }

   public synchronized boolean b(String var1) {
      return this.d.containsKey(snowman);
   }

   public long c() {
      return this.e;
   }
}
