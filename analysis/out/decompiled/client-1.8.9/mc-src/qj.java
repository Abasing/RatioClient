public class qj extends qe {
   private final double a;
   private final double b;
   private String c;

   public qj(qb var1, String var2, double var3, double var5, double var7) {
      super(☃, ☃, ☃);
      this.a = ☃;
      this.b = ☃;
      if (☃ > ☃) {
         throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!");
      } else if (☃ < ☃) {
         throw new IllegalArgumentException("Default value cannot be lower than minimum value!");
      } else if (☃ > ☃) {
         throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
      }
   }

   public qj a(String var1) {
      this.c = ☃;
      return this;
   }

   public String g() {
      return this.c;
   }

   @Override
   public double a(double var1) {
      return ns.a(☃, this.a, this.b);
   }
}
