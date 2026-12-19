import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public enum a {
   a("BLACK", '0', 0),
   b("DARK_BLUE", '1', 1),
   c("DARK_GREEN", '2', 2),
   d("DARK_AQUA", '3', 3),
   e("DARK_RED", '4', 4),
   f("DARK_PURPLE", '5', 5),
   g("GOLD", '6', 6),
   h("GRAY", '7', 7),
   i("DARK_GRAY", '8', 8),
   j("BLUE", '9', 9),
   k("GREEN", 'a', 10),
   l("AQUA", 'b', 11),
   m("RED", 'c', 12),
   n("LIGHT_PURPLE", 'd', 13),
   o("YELLOW", 'e', 14),
   p("WHITE", 'f', 15),
   q("OBFUSCATED", 'k', true),
   r("BOLD", 'l', true),
   s("STRIKETHROUGH", 'm', true),
   t("UNDERLINE", 'n', true),
   u("ITALIC", 'o', true),
   v("RESET", 'r', -1);

   private static final Map<String, a> w = Maps.newHashMap();
   private static final Pattern x = Pattern.compile("(?i)" + String.valueOf('§') + "[0-9A-FK-OR]");
   private final String y;
   private final char z;
   private final boolean A;
   private final String B;
   private final int C;

   private static String c(String var0) {
      return ☃.toLowerCase().replaceAll("[^a-z]", "");
   }

   private a(String var3, char var4, int var5) {
      this(☃, ☃, false, ☃);
   }

   private a(String var3, char var4, boolean var5) {
      this(☃, ☃, ☃, -1);
   }

   private a(String var3, char var4, boolean var5, int var6) {
      this.y = ☃;
      this.z = ☃;
      this.A = ☃;
      this.C = ☃;
      this.B = "§" + ☃;
   }

   public int b() {
      return this.C;
   }

   public boolean c() {
      return this.A;
   }

   public boolean d() {
      return !this.A && this != v;
   }

   public String e() {
      return this.name().toLowerCase();
   }

   @Override
   public String toString() {
      return this.B;
   }

   public static String a(String var0) {
      return ☃ == null ? null : x.matcher(☃).replaceAll("");
   }

   public static a b(String var0) {
      return ☃ == null ? null : w.get(c(☃));
   }

   public static a a(int var0) {
      if (☃ < 0) {
         return v;
      } else {
         for (a ☃ : values()) {
            if (☃.b() == ☃) {
               return ☃;
            }
         }

         return null;
      }
   }

   public static Collection<String> a(boolean var0, boolean var1) {
      List<String> ☃ = Lists.newArrayList();

      for (a ☃x : values()) {
         if ((!☃x.d() || ☃) && (!☃x.c() || ☃)) {
            ☃.add(☃x.e());
         }
      }

      return ☃;
   }

   static {
      for (a ☃ : values()) {
         w.put(c(☃.y), ☃);
      }
   }
}
