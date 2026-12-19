import org.apache.commons.lang3.StringUtils;

public class bov extends jy {
   private final String c;

   protected bov(int var1, String... var2) {
      super(0, snowman[0], snowman[1]);
      this.c = StringUtils.isEmpty(snowman[2]) ? "normal" : snowman[2].toLowerCase();
   }

   public bov(String var1) {
      this(0, b(snowman));
   }

   public bov(jy var1, String var2) {
      this(snowman.toString(), snowman);
   }

   public bov(String var1, String var2) {
      this(0, b(snowman + '#' + (snowman == null ? "normal" : snowman)));
   }

   protected static String[] b(String var0) {
      String[] snowman = new String[]{null, snowman, null};
      int snowmanx = snowman.indexOf(35);
      String snowmanxx = snowman;
      if (snowmanx >= 0) {
         snowman[2] = snowman.substring(snowmanx + 1, snowman.length());
         if (snowmanx > 1) {
            snowmanxx = snowman.substring(0, snowmanx);
         }
      }

      System.arraycopy(jy.a(snowmanxx), 0, snowman, 0, 2);
      return snowman;
   }

   public String c() {
      return this.c;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman instanceof bov && super.equals(snowman)) {
         bov snowman = (bov)snowman;
         return this.c.equals(snowman.c);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return 31 * super.hashCode() + this.c.hashCode();
   }

   @Override
   public String toString() {
      return super.toString() + '#' + this.c;
   }
}
