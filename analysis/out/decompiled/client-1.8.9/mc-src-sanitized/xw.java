public class xw extends xi {
   private final og a;

   public xw(wm var1, og var2, wn var3) {
      this.a = snowman;
      snowman.b(snowman);
      int snowman = 51;

      for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
         this.a(new yg(snowman, snowmanx, 44 + snowmanx * 18, 20));
      }

      for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 9; snowmanxx++) {
            this.a(new yg(snowman, snowmanxx + snowmanx * 9 + 9, 8 + snowmanxx * 18, snowmanx * 18 + snowman));
         }
      }

      for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
         this.a(new yg(snowman, snowmanx, 8 + snowmanx * 18, 58 + snowman));
      }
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
         if (snowman < this.a.o_()) {
            if (!this.a(snowmanxx, this.a.o_(), this.c.size(), true)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 0, this.a.o_(), false)) {
            return null;
         }

         if (snowmanxx.b == 0) {
            snowmanx.d(null);
         } else {
            snowmanx.f();
         }
      }

      return snowman;
   }

   @Override
   public void b(wn var1) {
      super.b(snowman);
      this.a.c(snowman);
   }
}
