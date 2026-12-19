public class abv implements abs {
   private final int a;
   private final int b;
   private final zx[] c;
   private final zx d;
   private boolean e;

   public abv(int var1, int var2, zx[] var3, zx var4) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   @Override
   public zx b() {
      return this.d;
   }

   @Override
   public zx[] b(xp var1) {
      zx[] ☃ = new zx[☃.o_()];

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         zx ☃xx = ☃.a(☃x);
         if (☃xx != null && ☃xx.b().r()) {
            ☃[☃x] = new zx(☃xx.b().q());
         }
      }

      return ☃;
   }

   @Override
   public boolean a(xp var1, adm var2) {
      for (int ☃ = 0; ☃ <= 3 - this.a; ☃++) {
         for (int ☃x = 0; ☃x <= 3 - this.b; ☃x++) {
            if (this.a(☃, ☃, ☃x, true)) {
               return true;
            }

            if (this.a(☃, ☃, ☃x, false)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean a(xp var1, int var2, int var3, boolean var4) {
      for (int ☃ = 0; ☃ < 3; ☃++) {
         for (int ☃x = 0; ☃x < 3; ☃x++) {
            int ☃xx = ☃ - ☃;
            int ☃xxx = ☃x - ☃;
            zx ☃xxxx = null;
            if (☃xx >= 0 && ☃xxx >= 0 && ☃xx < this.a && ☃xxx < this.b) {
               if (☃) {
                  ☃xxxx = this.c[this.a - ☃xx - 1 + ☃xxx * this.a];
               } else {
                  ☃xxxx = this.c[☃xx + ☃xxx * this.a];
               }
            }

            zx ☃xxxxx = ☃.c(☃, ☃x);
            if (☃xxxxx != null || ☃xxxx != null) {
               if (☃xxxxx == null && ☃xxxx != null || ☃xxxxx != null && ☃xxxx == null) {
                  return false;
               }

               if (☃xxxx.b() != ☃xxxxx.b()) {
                  return false;
               }

               if (☃xxxx.i() != 32767 && ☃xxxx.i() != ☃xxxxx.i()) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   @Override
   public zx a(xp var1) {
      zx ☃ = this.b().k();
      if (this.e) {
         for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
            zx ☃xx = ☃.a(☃x);
            if (☃xx != null && ☃xx.n()) {
               ☃.d((dn)☃xx.o().b());
            }
         }
      }

      return ☃;
   }

   @Override
   public int a() {
      return this.a * this.b;
   }
}
