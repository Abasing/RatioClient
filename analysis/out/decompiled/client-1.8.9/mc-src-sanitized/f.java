public class f {
   public static final char[] a = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};

   public static boolean a(char var0) {
      return snowman != 167 && snowman >= ' ' && snowman != 127;
   }

   public static String a(String var0) {
      StringBuilder snowman = new StringBuilder();

      for (char snowmanx : snowman.toCharArray()) {
         if (a(snowmanx)) {
            snowman.append(snowmanx);
         }
      }

      return snowman.toString();
   }
}
