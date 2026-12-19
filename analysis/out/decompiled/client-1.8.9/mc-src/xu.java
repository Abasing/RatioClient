public class xu extends xi {
   private final og a;
   private int f;
   private int g;
   private int h;
   private int i;

   public xu(wm var1, og var2) {
      this.a = ☃;
      this.a(new yg(☃, 0, 56, 17));
      this.a(new xt(☃, 1, 56, 53));
      this.a(new xv(☃.d, ☃, 2, 116, 35));

      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 9; ☃x++) {
            this.a(new yg(☃, ☃x + ☃ * 9 + 9, 8 + ☃x * 18, 84 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 9; ☃++) {
         this.a(new yg(☃, ☃, 8 + ☃ * 18, 142));
      }
   }

   @Override
   public void a(xn var1) {
      super.a(☃);
      ☃.a(this, this.a);
   }

   @Override
   public void b() {
      super.b();

      for (int ☃ = 0; ☃ < this.e.size(); ☃++) {
         xn ☃x = this.e.get(☃);
         if (this.f != this.a.a_(2)) {
            ☃x.a(this, 2, this.a.a_(2));
         }

         if (this.h != this.a.a_(0)) {
            ☃x.a(this, 0, this.a.a_(0));
         }

         if (this.i != this.a.a_(1)) {
            ☃x.a(this, 1, this.a.a_(1));
         }

         if (this.g != this.a.a_(3)) {
            ☃x.a(this, 3, this.a.a_(3));
         }
      }

      this.f = this.a.a_(2);
      this.h = this.a.a_(0);
      this.i = this.a.a_(1);
      this.g = this.a.a_(3);
   }

   @Override
   public void b(int var1, int var2) {
      this.a.b(☃, ☃);
   }

   @Override
   public boolean a(wn var1) {
      return this.a.a(☃);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx ☃ = null;
      yg ☃x = this.c.get(☃);
      if (☃x != null && ☃x.e()) {
         zx ☃xx = ☃x.d();
         ☃ = ☃xx.k();
         if (☃ == 2) {
            if (!this.a(☃xx, 3, 39, true)) {
               return null;
            }

            ☃x.a(☃xx, ☃);
         } else if (☃ != 1 && ☃ != 0) {
            if (abo.a().a(☃xx) != null) {
               if (!this.a(☃xx, 0, 1, false)) {
                  return null;
               }
            } else if (alh.c(☃xx)) {
               if (!this.a(☃xx, 1, 2, false)) {
                  return null;
               }
            } else if (☃ >= 3 && ☃ < 30) {
               if (!this.a(☃xx, 30, 39, false)) {
                  return null;
               }
            } else if (☃ >= 30 && ☃ < 39 && !this.a(☃xx, 3, 30, false)) {
               return null;
            }
         } else if (!this.a(☃xx, 3, 39, false)) {
            return null;
         }

         if (☃xx.b == 0) {
            ☃x.d(null);
         } else {
            ☃x.f();
         }

         if (☃xx.b == ☃.b) {
            return null;
         }

         ☃x.a(☃, ☃xx);
      }

      return ☃;
   }
}
