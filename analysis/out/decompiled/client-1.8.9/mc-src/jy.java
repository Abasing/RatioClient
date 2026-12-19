import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

public class jy {
   protected final String a;
   protected final String b;

   protected jy(int var1, String... var2) {
      this.a = StringUtils.isEmpty(☃[0]) ? "minecraft" : ☃[0].toLowerCase();
      this.b = ☃[1];
      Validate.notNull(this.b);
   }

   public jy(String var1) {
      this(0, a(☃));
   }

   public jy(String var1, String var2) {
      this(0, ☃, ☃);
   }

   protected static String[] a(String var0) {
      String[] ☃ = new String[]{null, ☃};
      int ☃x = ☃.indexOf(58);
      if (☃x >= 0) {
         ☃[1] = ☃.substring(☃x + 1, ☃.length());
         if (☃x > 1) {
            ☃[0] = ☃.substring(0, ☃x);
         }
      }

      return ☃;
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
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof jy)) {
         return false;
      } else {
         jy ☃ = (jy)☃;
         return this.a.equals(☃.a) && this.b.equals(☃.b);
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.a.hashCode() + this.b.hashCode();
   }
}
