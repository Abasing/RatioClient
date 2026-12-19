public class xw extends xi {
   private final og a;

   public xw(wm var1, og var2, wn var3) {
      this.a = ☃;
      ☃.b(☃);
      int ☃ = 51;

      for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
         this.a(new yg(☃, ☃x, 44 + ☃x * 18, 20));
      }

      for (int ☃x = 0; ☃x < 3; ☃x++) {
         for (int ☃xx = 0; ☃xx < 9; ☃xx++) {
            this.a(new yg(☃, ☃xx + ☃x * 9 + 9, 8 + ☃xx * 18, ☃x * 18 + ☃));
         }
      }

      for (int ☃x = 0; ☃x < 9; ☃x++) {
         this.a(new yg(☃, ☃x, 8 + ☃x * 18, 58 + ☃));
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
         if (☃ < this.a.o_()) {
            if (!this.a(☃xx, this.a.o_(), this.c.size(), true)) {
               return null;
            }
         } else if (!this.a(☃xx, 0, this.a.o_(), false)) {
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
