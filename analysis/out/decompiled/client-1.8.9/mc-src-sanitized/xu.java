public class xu extends xi {
   private final og a;
   private int f;
   private int g;
   private int h;
   private int i;

   public xu(wm var1, og var2) {
      this.a = snowman;
      this.a(new yg(snowman, 0, 56, 17));
      this.a(new xt(snowman, 1, 56, 53));
      this.a(new xv(snowman.d, snowman, 2, 116, 35));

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
         if (this.f != this.a.a_(2)) {
            snowmanx.a(this, 2, this.a.a_(2));
         }

         if (this.h != this.a.a_(0)) {
            snowmanx.a(this, 0, this.a.a_(0));
         }

         if (this.i != this.a.a_(1)) {
            snowmanx.a(this, 1, this.a.a_(1));
         }

         if (this.g != this.a.a_(3)) {
            snowmanx.a(this, 3, this.a.a_(3));
         }
      }

      this.f = this.a.a_(2);
      this.h = this.a.a_(0);
      this.i = this.a.a_(1);
      this.g = this.a.a_(3);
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
         if (snowman == 2) {
            if (!this.a(snowmanxx, 3, 39, true)) {
               return null;
            }

            snowmanx.a(snowmanxx, snowman);
         } else if (snowman != 1 && snowman != 0) {
            if (abo.a().a(snowmanxx) != null) {
               if (!this.a(snowmanxx, 0, 1, false)) {
                  return null;
               }
            } else if (alh.c(snowmanxx)) {
               if (!this.a(snowmanxx, 1, 2, false)) {
                  return null;
               }
            } else if (snowman >= 3 && snowman < 30) {
               if (!this.a(snowmanxx, 30, 39, false)) {
                  return null;
               }
            } else if (snowman >= 30 && snowman < 39 && !this.a(snowmanxx, 3, 30, false)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 3, 39, false)) {
            return null;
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
}
