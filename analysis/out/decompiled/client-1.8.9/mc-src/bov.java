import org.apache.commons.lang3.StringUtils;

public class bov extends jy {
   private final String c;

   protected bov(int var1, String... var2) {
      super(0, ☃[0], ☃[1]);
      this.c = StringUtils.isEmpty(☃[2]) ? "normal" : ☃[2].toLowerCase();
   }

   public bov(String var1) {
      this(0, b(☃));
   }

   public bov(jy var1, String var2) {
      this(☃.toString(), ☃);
   }

   public bov(String var1, String var2) {
      this(0, b(☃ + '#' + (☃ == null ? "normal" : ☃)));
   }

   protected static String[] b(String var0) {
      String[] ☃ = new String[]{null, ☃, null};
      int ☃x = ☃.indexOf(35);
      String ☃xx = ☃;
      if (☃x >= 0) {
         ☃[2] = ☃.substring(☃x + 1, ☃.length());
         if (☃x > 1) {
            ☃xx = ☃.substring(0, ☃x);
         }
      }

      System.arraycopy(jy.a(☃xx), 0, ☃, 0, 2);
      return ☃;
   }

   public String c() {
      return this.c;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ instanceof bov && super.equals(☃)) {
         bov ☃ = (bov)☃;
         return this.c.equals(☃.c);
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
