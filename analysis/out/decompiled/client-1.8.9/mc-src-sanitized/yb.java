public class yb extends xi {
   private acy a;
   private ya f;
   private final adm g;

   public yb(wm var1, acy var2, adm var3) {
      this.a = snowman;
      this.g = snowman;
      this.f = new ya(snowman.d, snowman);
      this.a(new yg(this.f, 0, 36, 53));
      this.a(new yg(this.f, 1, 62, 53));
      this.a(new yc(snowman.d, snowman, this.f, 2, 120, 53));

      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
            this.a(new yg(snowman, snowmanx + snowman * 9 + 9, 8 + snowmanx * 18, 84 + snowman * 18));
         }
      }

      for (int snowman = 0; snowman < 9; snowman++) {
         this.a(new yg(snowman, snowman, 8 + snowman * 18, 142));
      }
   }

   public ya e() {
      return this.f;
   }

   @Override
   public void a(xn var1) {
      super.a(snowman);
   }

   @Override
   public void b() {
      super.b();
   }

   @Override
   public void a(og var1) {
      this.f.h();
      super.a(snowman);
   }

   public void d(int var1) {
      this.f.d(snowman);
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public boolean a(wn var1) {
      return this.a.v_() == snowman;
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
         } else if (snowman != 0 && snowman != 1) {
            if (snowman >= 3 && snowman < 30) {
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

   @Override
   public void b(wn var1) {
      super.b(snowman);
      this.a.a_(null);
      super.b(snowman);
      if (!this.g.D) {
         zx snowman = this.f.b(0);
         if (snowman != null) {
            snowman.a(snowman, false);
         }

         snowman = this.f.b(1);
         if (snowman != null) {
            snowman.a(snowman, false);
         }
      }
   }
}
