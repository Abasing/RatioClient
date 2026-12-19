import java.util.List;

public class rw extends rd {
   private wi a;
   private pr b;
   private double c;
   private int d;

   public rw(wi var1, double var2) {
      this.a = ☃;
      this.c = ☃;
      this.a(1);
   }

   @Override
   public boolean a() {
      if (this.a.l() >= 0) {
         return false;
      } else if (this.a.bc().nextInt(400) != 0) {
         return false;
      } else {
         List<wi> ☃ = this.a.o.a(wi.class, this.a.aR().b(6.0, 3.0, 6.0));
         double ☃x = Double.MAX_VALUE;

         for (wi ☃xx : ☃) {
            if (☃xx != this.a && !☃xx.cn() && ☃xx.l() < 0) {
               double ☃xxx = ☃xx.h(this.a);
               if (!(☃xxx > ☃x)) {
                  ☃x = ☃xxx;
                  this.b = ☃xx;
               }
            }
         }

         if (this.b == null) {
            aui ☃xxx = tc.a(this.a, 16, 3);
            if (☃xxx == null) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public boolean b() {
      return this.d > 0;
   }

   @Override
   public void c() {
      if (this.b != null) {
         this.a.m(true);
      }

      this.d = 1000;
   }

   @Override
   public void d() {
      this.a.m(false);
      this.b = null;
   }

   @Override
   public void e() {
      this.d--;
      if (this.b != null) {
         if (this.a.h(this.b) > 4.0) {
            this.a.s().a(this.b, this.c);
         }
      } else if (this.a.s().m()) {
         aui ☃ = tc.a(this.a, 16, 3);
         if (☃ == null) {
            return;
         }

         this.a.s().a(☃.a, ☃.b, ☃.c, this.c);
      }
   }
}
