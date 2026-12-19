import org.apache.commons.lang3.StringUtils;

public abstract class st extends rd {
   protected final py e;
   protected boolean f;
   private boolean a;
   private int b;
   private int c;
   private int d;

   public st(py var1, boolean var2) {
      this(☃, ☃, false);
   }

   public st(py var1, boolean var2, boolean var3) {
      this.e = ☃;
      this.f = ☃;
      this.a = ☃;
   }

   @Override
   public boolean b() {
      pr ☃ = this.e.u();
      if (☃ == null) {
         return false;
      } else if (!☃.ai()) {
         return false;
      } else {
         auq ☃x = this.e.bO();
         auq ☃xx = ☃.bO();
         if (☃x != null && ☃xx == ☃x) {
            return false;
         } else {
            double ☃xxx = this.f();
            if (this.e.h(☃) > ☃xxx * ☃xxx) {
               return false;
            } else {
               if (this.f) {
                  if (this.e.t().a(☃)) {
                     this.d = 0;
                  } else if (++this.d > 60) {
                     return false;
                  }
               }

               return !(☃ instanceof wn) || !((wn)☃).bA.a;
            }
         }
      }
   }

   protected double f() {
      qc ☃ = this.e.a(vy.b);
      return ☃ == null ? 16.0 : ☃.e();
   }

   @Override
   public void c() {
      this.b = 0;
      this.c = 0;
      this.d = 0;
   }

   @Override
   public void d() {
      this.e.d(null);
   }

   public static boolean a(ps var0, pr var1, boolean var2, boolean var3) {
      if (☃ == null) {
         return false;
      } else if (☃ == ☃) {
         return false;
      } else if (!☃.ai()) {
         return false;
      } else if (!☃.a((Class<? extends pr>)☃.getClass())) {
         return false;
      } else {
         auq ☃ = ☃.bO();
         auq ☃x = ☃.bO();
         if (☃ != null && ☃x == ☃) {
            return false;
         } else {
            if (☃ instanceof px && StringUtils.isNotEmpty(((px)☃).b())) {
               if (☃ instanceof px && ((px)☃).b().equals(((px)☃).b())) {
                  return false;
               }

               if (☃ == ((px)☃).m_()) {
                  return false;
               }
            } else if (☃ instanceof wn && !☃ && ((wn)☃).bA.a) {
               return false;
            }

            return !☃ || ☃.t().a(☃);
         }
      }
   }

   protected boolean a(pr var1, boolean var2) {
      if (!a(this.e, ☃, ☃, this.f)) {
         return false;
      } else if (!this.e.e(new cj(☃))) {
         return false;
      } else {
         if (this.a) {
            if (--this.c <= 0) {
               this.b = 0;
            }

            if (this.b == 0) {
               this.b = this.a(☃) ? 1 : 2;
            }

            if (this.b == 2) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean a(pr var1) {
      this.c = 10 + this.e.bc().nextInt(5);
      asx ☃ = this.e.s().a(☃);
      if (☃ == null) {
         return false;
      } else {
         asv ☃x = ☃.c();
         if (☃x == null) {
            return false;
         } else {
            int ☃xx = ☃x.a - ns.c(☃.s);
            int ☃xxx = ☃x.c - ns.c(☃.u);
            return ☃xx * ☃xx + ☃xxx * ☃xxx <= 2.25;
         }
      }
   }
}
