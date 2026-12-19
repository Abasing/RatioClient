public class xm extends xi {
   private og a;
   private final yg f;
   private int g;

   public xm(wm var1, og var2) {
      this.a = snowman;
      this.a(new xm.b(snowman.d, snowman, 0, 56, 46));
      this.a(new xm.b(snowman.d, snowman, 1, 79, 53));
      this.a(new xm.b(snowman.d, snowman, 2, 102, 46));
      this.f = this.a(new xm.a(snowman, 3, 79, 17));

      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
            this.a(new yg(snowman, snowmanx + snowman * 9 + 9, 8 + snowmanx * 18, 84 + snowman * 18));
         }
      }

      for (int snowman = 0; snowman < 9; snowman++) {
         this.a(new yg(snowman, snowman, 8 + snowman * 18, 142));
      }
   }

   @Override
   public void a(xn var1) {
      super.a(snowman);
      snowman.a(this, this.a);
   }

   @Override
   public void b() {
      super.b();

      for (int snowman = 0; snowman < this.e.size(); snowman++) {
         xn snowmanx = this.e.get(snowman);
         if (this.g != this.a.a_(0)) {
            snowmanx.a(this, 0, this.a.a_(0));
         }
      }

      this.g = this.a.a_(0);
   }

   @Override
   public void b(int var1, int var2) {
      this.a.b(snowman, snowman);
   }

   @Override
   public boolean a(wn var1) {
      return this.a.a(snowman);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx snowman = null;
      yg snowmanx = this.c.get(snowman);
      if (snowmanx != null && snowmanx.e()) {
         zx snowmanxx = snowmanx.d();
         snowman = snowmanxx.k();
         if ((snowman < 0 || snowman > 2) && snowman != 3) {
            if (!this.f.e() && this.f.a(snowmanxx)) {
               if (!this.a(snowmanxx, 3, 4, false)) {
                  return null;
               }
            } else if (xm.b.b_(snowman)) {
               if (!this.a(snowmanxx, 0, 3, false)) {
                  return null;
               }
            } else if (snowman >= 4 && snowman < 31) {
               if (!this.a(snowmanxx, 31, 40, false)) {
                  return null;
               }
            } else if (snowman >= 31 && snowman < 40) {
               if (!this.a(snowmanxx, 4, 31, false)) {
                  return null;
               }
            } else if (!this.a(snowmanxx, 4, 40, false)) {
               return null;
            }
         } else {
            if (!this.a(snowmanxx, 4, 40, true)) {
               return null;
            }

            snowmanx.a(snowmanxx, snowman);
         }

         if (snowmanxx.b == 0) {
            snowmanx.d(null);
         } else {
            snowmanx.f();
         }

         if (snowmanxx.b == snowman.b) {
            return null;
         }

         snowmanx.a(snowman, snowmanxx);
      }

      return snowman;
   }

   class a extends yg {
      public a(og var2, int var3, int var4, int var5) {
         super(snowman, snowman, snowman, snowman);
      }

      @Override
      public boolean a(zx var1) {
         return snowman != null ? snowman.b().l(snowman) : false;
      }

      @Override
      public int a() {
         return 64;
      }
   }

   static class b extends yg {
      private wn a;

      public b(wn var1, og var2, int var3, int var4, int var5) {
         super(snowman, snowman, snowman, snowman);
         this.a = snowman;
      }

      @Override
      public boolean a(zx var1) {
         return b_(snowman);
      }

      @Override
      public int a() {
         return 1;
      }

      @Override
      public void a(wn var1, zx var2) {
         if (snowman.b() == zy.bz && snowman.i() > 0) {
            this.a.b(mr.B);
         }

         super.a(snowman, snowman);
      }

      public static boolean b_(zx var0) {
         return snowman != null && (snowman.b() == zy.bz || snowman.b() == zy.bA);
      }
   }
}
