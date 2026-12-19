public class xr extends xi {
   private og a;

   public xr(og var1, og var2) {
      this.a = snowman;

      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
            this.a(new yg(snowman, snowmanx + snowman * 3, 62 + snowmanx * 18, 17 + snowman * 18));
         }
      }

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
         if (snowman < 9) {
            if (!this.a(snowmanxx, 9, 45, true)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 0, 9, false)) {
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
