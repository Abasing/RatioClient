public class bnr implements Comparable<bnr> {
   private final String a;
   private final String b;
   private final String c;
   private final boolean d;

   public bnr(String var1, String var2, String var3, boolean var4) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   public String a() {
      return this.a;
   }

   public boolean b() {
      return this.d;
   }

   @Override
   public String toString() {
      return String.format("%s (%s)", this.c, this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else {
         return !(☃ instanceof bnr) ? false : this.a.equals(((bnr)☃).a);
      }
   }

   @Override
   public int hashCode() {
      return this.a.hashCode();
   }

   public int a(bnr var1) {
      return this.a.compareTo(☃.a);
   }
}
