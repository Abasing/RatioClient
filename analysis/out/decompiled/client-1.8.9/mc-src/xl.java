public class xl extends xi {
   private og a;
   private final xl.a f;

   public xl(og var1, og var2) {
      this.a = ☃;
      this.a(this.f = new xl.a(☃, 0, 136, 110));
      int ☃ = 36;
      int ☃x = 137;

      for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < 9; ☃xxx++) {
            this.a(new yg(☃, ☃xxx + ☃xx * 9 + 9, ☃ + ☃xxx * 18, ☃x + ☃xx * 18));
         }
      }

      for (int ☃xx = 0; ☃xx < 9; ☃xx++) {
         this.a(new yg(☃, ☃xx, ☃ + ☃xx * 18, 58 + ☃x));
      }
   }

   @Override
   public void a(xn var1) {
      super.a(☃);
      ☃.a(this, this.a);
   }

   @Override
   public void b(int var1, int var2) {
      this.a.b(☃, ☃);
   }

   public og e() {
      return this.a;
   }

   @Override
   public void b(wn var1) {
      super.b(☃);
      if (☃ != null && !☃.o.D) {
         zx ☃ = this.f.a(this.f.a());
         if (☃ != null) {
            ☃.a(☃, false);
         }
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
         if (☃ == 0) {
            if (!this.a(☃xx, 1, 37, true)) {
               return null;
            }

            ☃x.a(☃xx, ☃);
         } else if (!this.f.e() && this.f.a(☃xx) && ☃xx.b == 1) {
            if (!this.a(☃xx, 0, 1, false)) {
               return null;
            }
         } else if (☃ >= 1 && ☃ < 28) {
            if (!this.a(☃xx, 28, 37, false)) {
               return null;
            }
         } else if (☃ >= 28 && ☃ < 37) {
            if (!this.a(☃xx, 1, 28, false)) {
               return null;
            }
         } else if (!this.a(☃xx, 1, 37, false)) {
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

   class a extends yg {
      public a(og var2, int var3, int var4, int var5) {
         super(☃, ☃, ☃, ☃);
      }

      @Override
      public boolean a(zx var1) {
         return ☃ == null ? false : ☃.b() == zy.bO || ☃.b() == zy.i || ☃.b() == zy.k || ☃.b() == zy.j;
      }

      @Override
      public int a() {
         return 1;
      }
   }
}
