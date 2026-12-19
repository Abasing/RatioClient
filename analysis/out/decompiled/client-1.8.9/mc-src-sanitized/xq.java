public class xq extends xi {
   public xp a = new xp(this, 3, 3);
   public og f = new ye();
   private adm g;
   private cj h;

   public xq(wm var1, adm var2, cj var3) {
      this.g = snowman;
      this.h = snowman;
      this.a(new yf(snowman.d, this.a, this.f, 0, 124, 35));

      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
            this.a(new yg(this.a, snowmanx + snowman * 3, 30 + snowmanx * 18, 17 + snowman * 18));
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

      this.a(this.a);
   }

   @Override
   public void a(og var1) {
      this.f.a(0, abt.a().a(this.a, this.g));
   }

   @Override
   public void b(wn var1) {
      super.b(snowman);
      if (!this.g.D) {
         for (int snowman = 0; snowman < 9; snowman++) {
            zx snowmanx = this.a.b(snowman);
            if (snowmanx != null) {
               snowman.a(snowmanx, false);
            }
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.g.p(this.h).c() != afi.ai ? false : !(snowman.e(this.h.n() + 0.5, this.h.o() + 0.5, this.h.p() + 0.5) > 64.0);
   }

   @Override
   public zx b(wn var1, int var2) {
      zx snowman = null;
      yg snowmanx = this.c.get(snowman);
      if (snowmanx != null && snowmanx.e()) {
         zx snowmanxx = snowmanx.d();
         snowman = snowmanxx.k();
         if (snowman == 0) {
            if (!this.a(snowmanxx, 10, 46, true)) {
               return null;
            }

            snowmanx.a(snowmanxx, snowman);
         } else if (snowman >= 10 && snowman < 37) {
            if (!this.a(snowmanxx, 37, 46, false)) {
               return null;
            }
         } else if (snowman >= 37 && snowman < 46) {
            if (!this.a(snowmanxx, 10, 37, false)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 10, 46, false)) {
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
   public boolean a(zx var1, yg var2) {
      return snowman.d != this.f && super.a(snowman, snowman);
   }
}
