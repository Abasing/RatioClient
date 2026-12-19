import com.google.common.base.Objects;

public class df implements Comparable<df> {
   public static final df b = new df(0, 0, 0);
   private final int a;
   private final int c;
   private final int d;

   public df(int var1, int var2, int var3) {
      this.a = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   public df(double var1, double var3, double var5) {
      this(ns.c(☃), ns.c(☃), ns.c(☃));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof df)) {
         return false;
      } else {
         df ☃ = (df)☃;
         if (this.n() != ☃.n()) {
            return false;
         } else {
            return this.o() != ☃.o() ? false : this.p() == ☃.p();
         }
      }
   }

   @Override
   public int hashCode() {
      return (this.o() + this.p() * 31) * 31 + this.n();
   }

   public int g(df var1) {
      if (this.o() == ☃.o()) {
         return this.p() == ☃.p() ? this.n() - ☃.n() : this.p() - ☃.p();
      } else {
         return this.o() - ☃.o();
      }
   }

   public int n() {
      return this.a;
   }

   public int o() {
      return this.c;
   }

   public int p() {
      return this.d;
   }

   public df d(df var1) {
      return new df(this.o() * ☃.p() - this.p() * ☃.o(), this.p() * ☃.n() - this.n() * ☃.p(), this.n() * ☃.o() - this.o() * ☃.n());
   }

   public double c(double var1, double var3, double var5) {
      double ☃ = this.n() - ☃;
      double ☃x = this.o() - ☃;
      double ☃xx = this.p() - ☃;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   public double d(double var1, double var3, double var5) {
      double ☃ = this.n() + 0.5 - ☃;
      double ☃x = this.o() + 0.5 - ☃;
      double ☃xx = this.p() + 0.5 - ☃;
      return ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
   }

   public double i(df var1) {
      return this.c(☃.n(), ☃.o(), ☃.p());
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("x", this.n()).add("y", this.o()).add("z", this.p()).toString();
   }
}
