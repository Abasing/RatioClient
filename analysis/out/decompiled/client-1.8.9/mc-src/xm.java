public class xm extends xi {
   private og a;
   private final yg f;
   private int g;

   public xm(wm var1, og var2) {
      this.a = ☃;
      this.a(new xm.b(☃.d, ☃, 0, 56, 46));
      this.a(new xm.b(☃.d, ☃, 1, 79, 53));
      this.a(new xm.b(☃.d, ☃, 2, 102, 46));
      this.f = this.a(new xm.a(☃, 3, 79, 17));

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
         if (this.g != this.a.a_(0)) {
            ☃x.a(this, 0, this.a.a_(0));
         }
      }

      this.g = this.a.a_(0);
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
         if ((☃ < 0 || ☃ > 2) && ☃ != 3) {
            if (!this.f.e() && this.f.a(☃xx)) {
               if (!this.a(☃xx, 3, 4, false)) {
                  return null;
               }
            } else if (xm.b.b_(☃)) {
               if (!this.a(☃xx, 0, 3, false)) {
                  return null;
               }
            } else if (☃ >= 4 && ☃ < 31) {
               if (!this.a(☃xx, 31, 40, false)) {
                  return null;
               }
            } else if (☃ >= 31 && ☃ < 40) {
               if (!this.a(☃xx, 4, 31, false)) {
                  return null;
               }
            } else if (!this.a(☃xx, 4, 40, false)) {
               return null;
            }
         } else {
            if (!this.a(☃xx, 4, 40, true)) {
               return null;
            }

            ☃x.a(☃xx, ☃);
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
         return ☃ != null ? ☃.b().l(☃) : false;
      }

      @Override
      public int a() {
         return 64;
      }
   }

   static class b extends yg {
      private wn a;

      public b(wn var1, og var2, int var3, int var4, int var5) {
         super(☃, ☃, ☃, ☃);
         this.a = ☃;
      }

      @Override
      public boolean a(zx var1) {
         return b_(☃);
      }

      @Override
      public int a() {
         return 1;
      }

      @Override
      public void a(wn var1, zx var2) {
         if (☃.b() == zy.bz && ☃.i() > 0) {
            this.a.b(mr.B);
         }

         super.a(☃, ☃);
      }

      public static boolean b_(zx var0) {
         return ☃ != null && (☃.b() == zy.bz || ☃.b() == zy.bA);
      }
   }
}
