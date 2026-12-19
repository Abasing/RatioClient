public class xq extends xi {
   public xp a = new xp(this, 3, 3);
   public og f = new ye();
   private adm g;
   private cj h;

   public xq(wm var1, adm var2, cj var3) {
      this.g = ☃;
      this.h = ☃;
      this.a(new yf(☃.d, this.a, this.f, 0, 124, 35));

      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 3; ☃x++) {
            this.a(new yg(this.a, ☃x + ☃ * 3, 30 + ☃x * 18, 17 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 9; ☃x++) {
            this.a(new yg(☃, ☃x + ☃ * 9 + 9, 8 + ☃x * 18, 84 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 9; ☃++) {
         this.a(new yg(☃, ☃, 8 + ☃ * 18, 142));
      }

      this.a(this.a);
   }

   @Override
   public void a(og var1) {
      this.f.a(0, abt.a().a(this.a, this.g));
   }

   @Override
   public void b(wn var1) {
      super.b(☃);
      if (!this.g.D) {
         for (int ☃ = 0; ☃ < 9; ☃++) {
            zx ☃x = this.a.b(☃);
            if (☃x != null) {
               ☃.a(☃x, false);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.g.p(this.h).c() != afi.ai ? false : !(☃.e(this.h.n() + 0.5, this.h.o() + 0.5, this.h.p() + 0.5) > 64.0);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx ☃ = null;
      yg ☃x = this.c.get(☃);
      if (☃x != null && ☃x.e()) {
         zx ☃xx = ☃x.d();
         ☃ = ☃xx.k();
         if (☃ == 0) {
            if (!this.a(☃xx, 10, 46, true)) {
               return null;
            }

            ☃x.a(☃xx, ☃);
         } else if (☃ >= 10 && ☃ < 37) {
            if (!this.a(☃xx, 37, 46, false)) {
               return null;
            }
         } else if (☃ >= 37 && ☃ < 46) {
            if (!this.a(☃xx, 10, 37, false)) {
               return null;
            }
         } else if (!this.a(☃xx, 10, 46, false)) {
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
   public boolean a(zx var1, yg var2) {
      return ☃.d != this.f && super.a(☃, ☃);
   }
}
