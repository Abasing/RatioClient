public class xo extends xi {
   private og a;
   private int f;

   public xo(og var1, og var2, wn var3) {
      this.a = snowman;
      this.f = snowman.o_() / 9;
      snowman.b(snowman);
      int snowman = (this.f - 4) * 18;

      for (int snowmanx = 0; snowmanx < this.f; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 9; snowmanxx++) {
            this.a(new yg(snowman, snowmanxx + snowmanx * 9, 8 + snowmanxx * 18, 18 + snowmanx * 18));
         }
      }

      for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 9; snowmanxx++) {
            this.a(new yg(snowman, snowmanxx + snowmanx * 9 + 9, 8 + snowmanxx * 18, 103 + snowmanx * 18 + snowman));
         }
      }

      for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
         this.a(new yg(snowman, snowmanx, 8 + snowmanx * 18, 161 + snowman));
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
         if (snowman < this.f * 9) {
            if (!this.a(snowmanxx, this.f * 9, this.c.size(), true)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 0, this.f * 9, false)) {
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

   public og e() {
      return this.a;
   }
}
