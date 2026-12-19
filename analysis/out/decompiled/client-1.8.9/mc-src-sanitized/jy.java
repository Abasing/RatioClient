import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

public class jy {
   protected final String a;
   protected final String b;

   protected jy(int var1, String... var2) {
      this.a = StringUtils.isEmpty(snowman[0]) ? "minecraft" : snowman[0].toLowerCase();
      this.b = snowman[1];
      Validate.notNull(this.b);
   }

   public jy(String var1) {
      this(0, a(snowman));
   }

   public jy(String var1, String var2) {
      this(0, snowman, snowman);
   }

   protected static String[] a(String var0) {
      String[] snowman = new String[]{null, snowman};
      int snowmanx = snowman.indexOf(58);
      if (snowmanx >= 0) {
         snowman[1] = snowman.substring(snowmanx + 1, snowman.length());
         if (snowmanx > 1) {
            snowman[0] = snowman.substring(0, snowmanx);
         }
      }

      return snowman;
   }

   public String a() {
      return this.b;
   }

   public String b() {
      return this.a;
   }

   @Override
   public String toString() {
      return this.a + ':' + this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof jy)) {
         return false;
      } else {
         jy snowman = (jy)snowman;
         return this.a.equals(snowman.a) && this.b.equals(snowman.b);
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.a.hashCode() + this.b.hashCode();
   }
}
