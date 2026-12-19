import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class nx {
   private static final Pattern a = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

   public static String a(int var0) {
      int ☃ = ☃ / 20;
      int ☃x = ☃ / 60;
      ☃ %= 60;
      return ☃ < 10 ? ☃x + ":0" + ☃ : ☃x + ":" + ☃;
   }

   public static String a(String var0) {
      return a.matcher(☃).replaceAll("");
   }

   public static boolean b(String var0) {
      return StringUtils.isEmpty(☃);
   }
}
