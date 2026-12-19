public class yb extends xi {
   private acy a;
   private ya f;
   private final adm g;

   public yb(wm var1, acy var2, adm var3) {
      this.a = ☃;
      this.g = ☃;
      this.f = new ya(☃.d, ☃);
      this.a(new yg(this.f, 0, 36, 53));
      this.a(new yg(this.f, 1, 62, 53));
      this.a(new yc(☃.d, ☃, this.f, 2, 120, 53));

      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 9; ☃x++) {
            this.a(new yg(☃, ☃x + ☃ * 9 + 9, 8 + ☃x * 18, 84 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 9; ☃++) {
         this.a(new yg(☃, ☃, 8 + ☃ * 18, 142));
      }
   }

   public ya e() {
      return this.f;
   }

   @Override
   public void a(xn var1) {
      super.a(☃);
   }

   @Override
   public void b() {
      super.b();
   }

   @Override
   public void a(og var1) {
      this.f.h();
      super.a(☃);
   }

   public void d(int var1) {
      this.f.d(☃);
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public boolean a(wn var1) {
      return this.a.v_() == ☃;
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
         } else if (☃ != 0 && ☃ != 1) {
            if (☃ >= 3 && ☃ < 30) {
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

   @Override
   public void b(wn var1) {
      super.b(☃);
      this.a.a_(null);
      super.b(☃);
      if (!this.g.D) {
         zx ☃ = this.f.b(0);
         if (☃ != null) {
            ☃.a(☃, false);
         }

         ☃ = this.f.b(1);
         if (☃ != null) {
            ☃.a(☃, false);
         }
      }
   }
}
