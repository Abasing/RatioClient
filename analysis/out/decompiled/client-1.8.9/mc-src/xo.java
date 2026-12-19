public class xo extends xi {
   private og a;
   private int f;

   public xo(og var1, og var2, wn var3) {
      this.a = ☃;
      this.f = ☃.o_() / 9;
      ☃.b(☃);
      int ☃ = (this.f - 4) * 18;

      for (int ☃x = 0; ☃x < this.f; ☃x++) {
         for (int ☃xx = 0; ☃xx < 9; ☃xx++) {
            this.a(new yg(☃, ☃xx + ☃x * 9, 8 + ☃xx * 18, 18 + ☃x * 18));
         }
      }

      for (int ☃x = 0; ☃x < 3; ☃x++) {
         for (int ☃xx = 0; ☃xx < 9; ☃xx++) {
            this.a(new yg(☃, ☃xx + ☃x * 9 + 9, 8 + ☃xx * 18, 103 + ☃x * 18 + ☃));
         }
      }

      for (int ☃x = 0; ☃x < 9; ☃x++) {
         this.a(new yg(☃, ☃x, 8 + ☃x * 18, 161 + ☃));
      }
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
         if (☃ < this.f * 9) {
            if (!this.a(☃xx, this.f * 9, this.c.size(), true)) {
               return null;
            }
         } else if (!this.a(☃xx, 0, this.f * 9, false)) {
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

   public og e() {
      return this.a;
   }
}
