import com.google.common.base.Objects;

public class df implements Comparable<df> {
   public static final df b = new df(0, 0, 0);
   private final int a;
   private final int c;
   private final int d;

   public df(int var1, int var2, int var3) {
      this.a = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   public df(double var1, double var3, double var5) {
      this(ns.c(snowman), ns.c(snowman), ns.c(snowman));
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof df)) {
         return false;
      } else {
         df snowman = (df)snowman;
         if (this.n() != snowman.n()) {
            return false;
         } else {
            return this.o() != snowman.o() ? false : this.p() == snowman.p();
         }
      }
   }

   @Override
   public int hashCode() {
      return (this.o() + this.p() * 31) * 31 + this.n();
   }

   public int g(df var1) {
      if (this.o() == snowman.o()) {
         return this.p() == snowman.p() ? this.n() - snowman.n() : this.p() - snowman.p();
      } else {
         return this.o() - snowman.o();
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
      return new df(this.o() * snowman.p() - this.p() * snowman.o(), this.p() * snowman.n() - this.n() * snowman.p(), this.n() * snowman.o() - this.o() * snowman.n());
   }

   public double c(double var1, double var3, double var5) {
      double snowman = this.n() - snowman;
      double snowmanx = this.o() - snowman;
      double snowmanxx = this.p() - snowman;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public double d(double var1, double var3, double var5) {
      double snowman = this.n() + 0.5 - snowman;
      double snowmanx = this.o() + 0.5 - snowman;
      double snowmanxx = this.p() + 0.5 - snowman;
      return snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
   }

   public double i(df var1) {
      return this.c(snowman.n(), snowman.o(), snowman.p());
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("x", this.n()).add("y", this.o()).add("z", this.p()).toString();
   }
}
