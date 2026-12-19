public class nl {
   private static final Integer[] a = new Integer[65535];

   public static Integer a(int var0) {
      return snowman > 0 && snowman < a.length ? a[snowman] : snowman;
   }

   static {
      int snowman = 0;

      for (int snowmanx = a.length; snowman < snowmanx; snowman++) {
         a[snowman] = snowman;
      }
   }
}
