import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class nx {
   private static final Pattern a = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

   public static String a(int var0) {
      int snowman = snowman / 20;
      int snowmanx = snowman / 60;
      snowman %= 60;
      return snowman < 10 ? snowmanx + ":0" + snowman : snowmanx + ":" + snowman;
   }

   public static String a(String var0) {
      return a.matcher(snowman).replaceAll("");
   }

   public static boolean b(String var0) {
      return StringUtils.isEmpty(snowman);
   }
}
