public class f {
   public static final char[] a = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};

   public static boolean a(char var0) {
      return ☃ != 167 && ☃ >= ' ' && ☃ != 127;
   }

   public static String a(String var0) {
      StringBuilder ☃ = new StringBuilder();

      for (char ☃x : ☃.toCharArray()) {
         if (a(☃x)) {
            ☃.append(☃x);
         }
      }

      return ☃.toString();
   }
}
