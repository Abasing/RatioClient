import java.util.List;

public class rc extends rd {
   tm a;
   tm b;
   double c;
   private int d;

   public rc(tm var1, double var2) {
      this.a = ☃;
      this.c = ☃;
   }

   @Override
   public boolean a() {
      if (this.a.l() >= 0) {
         return false;
      } else {
         List<tm> ☃ = this.a.o.a((Class<? extends tm>)this.a.getClass(), this.a.aR().b(8.0, 4.0, 8.0));
         tm ☃x = null;
         double ☃xx = Double.MAX_VALUE;

         for (tm ☃xxx : ☃) {
            if (☃xxx.l() >= 0) {
               double ☃xxxx = this.a.h(☃xxx);
               if (!(☃xxxx > ☃xx)) {
                  ☃xx = ☃xxxx;
                  ☃x = ☃xxx;
               }
            }
         }

         if (☃x == null) {
            return false;
         } else if (☃xx < 9.0) {
            return false;
         } else {
            this.b = ☃x;
            return true;
         }
      }
   }

   @Override
   public boolean b() {
      if (this.a.l() >= 0) {
         return false;
      } else if (!this.b.ai()) {
         return false;
      } else {
         double ☃ = this.a.h(this.b);
         return !(☃ < 9.0) && !(☃ > 256.0);
      }
   }

   @Override
   public void c() {
      this.d = 0;
   }

   @Override
   public void d() {
      this.b = null;
   }

   @Override
   public void e() {
      if (--this.d <= 0) {
         this.d = 10;
         this.a.s().a(this.b, this.c);
      }
   }
}
