public class xx extends xi {
   private og a;
   private tp f;

   public xx(og var1, og var2, final tp var3, wn var4) {
      this.a = ☃;
      this.f = ☃;
      int ☃ = 3;
      ☃.b(☃);
      int ☃x = (☃ - 4) * 18;
      this.a(new yg(☃, 0, 8, 18) {
         @Override
         public boolean a(zx var1) {
            return super.a(☃) && ☃.b() == zy.aA && !this.e();
         }
      });
      this.a(new yg(☃, 1, 8, 36) {
         @Override
         public boolean a(zx var1) {
            return super.a(☃) && ☃.cO() && tp.a(☃.b());
         }

         @Override
         public boolean b() {
            return ☃.cO();
         }
      });
      if (☃.cw()) {
         for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < 5; ☃xxx++) {
               this.a(new yg(☃, 2 + ☃xxx + ☃xx * 5, 80 + ☃xxx * 18, 18 + ☃xx * 18));
            }
         }
      }

      for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < 9; ☃xxx++) {
            this.a(new yg(☃, ☃xxx + ☃xx * 9 + 9, 8 + ☃xxx * 18, 102 + ☃xx * 18 + ☃x));
         }
      }

      for (int ☃xx = 0; ☃xx < 9; ☃xx++) {
         this.a(new yg(☃, ☃xx, 8 + ☃xx * 18, 160 + ☃x));
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.a.a(☃) && this.f.ai() && this.f.g(☃) < 8.0F;
   }

   @Override
   public zx b(wn var1, int var2) {
      zx ☃ = null;
      yg ☃x = this.c.get(☃);
      if (☃x != null && ☃x.e()) {
         zx ☃xx = ☃x.d();
         ☃ = ☃xx.k();
         if (☃ < this.a.o_()) {
            if (!this.a(☃xx, this.a.o_(), this.c.size(), true)) {
               return null;
            }
         } else if (this.a(1).a(☃xx) && !this.a(1).e()) {
            if (!this.a(☃xx, 1, 2, false)) {
               return null;
            }
         } else if (this.a(0).a(☃xx)) {
            if (!this.a(☃xx, 0, 1, false)) {
               return null;
            }
         } else if (this.a.o_() <= 2 || !this.a(☃xx, 2, this.a.o_(), false)) {
            return null;
         }

         if (☃xx.b == 0) {
            ☃x.d(null);
         } else {
            ☃x.f();
         }
      }

      return ☃;
   }

   @Override
   public void b(wn var1) {
      super.b(☃);
      this.a.c(☃);
   }
}
