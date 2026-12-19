public class xy extends xi {
   public xp a = new xp(this, 2, 2);
   public og f = new ye();
   public boolean g;
   private final wn h;

   public xy(wm var1, boolean var2, wn var3) {
      this.g = ☃;
      this.h = ☃;
      this.a(new yf(☃.d, this.a, this.f, 0, 144, 36));

      for (int ☃ = 0; ☃ < 2; ☃++) {
         for (int ☃x = 0; ☃x < 2; ☃x++) {
            this.a(new yg(this.a, ☃x + ☃ * 2, 88 + ☃x * 18, 26 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 4; ☃++) {
         final int ☃x = ☃;
         this.a(new yg(☃, ☃.o_() - 1 - ☃, 8, 8 + ☃ * 18) {
            @Override
            public int a() {
               return 1;
            }

            @Override
            public boolean a(zx var1) {
               if (☃ == null) {
                  return false;
               } else if (☃.b() instanceof yj) {
                  return ((yj)☃.b()).b == ☃;
               } else {
                  return ☃.b() != zw.a(afi.aU) && ☃.b() != zy.bX ? false : ☃ == 0;
               }
            }

            @Override
            public String c() {
               return yj.a[☃];
            }
         });
      }

      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 9; ☃x++) {
            this.a(new yg(☃, ☃x + (☃ + 1) * 9, 8 + ☃x * 18, 84 + ☃ * 18));
         }
      }

      for (int ☃ = 0; ☃ < 9; ☃++) {
         this.a(new yg(☃, ☃, 8 + ☃ * 18, 142));
      }

      this.a(this.a);
   }

   @Override
   public void a(og var1) {
      this.f.a(0, abt.a().a(this.a, this.h.o));
   }

   @Override
   public void b(wn var1) {
      super.b(☃);

      for (int ☃ = 0; ☃ < 4; ☃++) {
         zx ☃x = this.a.b(☃);
         if (☃x != null) {
            ☃.a(☃x, false);
         }
      }

      this.f.a(0, null);
   }

   @Override
   public boolean a(wn var1) {
      return true;
   }

   @Override
   public zx b(wn var1, int var2) {
      zx ☃ = null;
      yg ☃x = this.c.get(☃);
      if (☃x != null && ☃x.e()) {
         zx ☃xx = ☃x.d();
         ☃ = ☃xx.k();
         if (☃ == 0) {
            if (!this.a(☃xx, 9, 45, true)) {
               return null;
            }

            ☃x.a(☃xx, ☃);
         } else if (☃ >= 1 && ☃ < 5) {
            if (!this.a(☃xx, 9, 45, false)) {
               return null;
            }
         } else if (☃ >= 5 && ☃ < 9) {
            if (!this.a(☃xx, 9, 45, false)) {
               return null;
            }
         } else if (☃.b() instanceof yj && !this.c.get(5 + ((yj)☃.b()).b).e()) {
            int ☃xxx = 5 + ((yj)☃.b()).b;
            if (!this.a(☃xx, ☃xxx, ☃xxx + 1, false)) {
               return null;
            }
         } else if (☃ >= 9 && ☃ < 36) {
            if (!this.a(☃xx, 36, 45, false)) {
               return null;
            }
         } else if (☃ >= 36 && ☃ < 45) {
            if (!this.a(☃xx, 9, 36, false)) {
               return null;
            }
         } else if (!this.a(☃xx, 9, 45, false)) {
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
