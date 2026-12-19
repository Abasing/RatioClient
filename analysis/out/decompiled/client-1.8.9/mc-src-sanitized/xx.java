public class xx extends xi {
   private og a;
   private tp f;

   public xx(og var1, og var2, final tp var3, wn var4) {
      this.a = snowman;
      this.f = snowman;
      int snowman = 3;
      snowman.b(snowman);
      int snowmanx = (snowman - 4) * 18;
      this.a(new yg(snowman, 0, 8, 18) {
         @Override
         public boolean a(zx var1) {
            return super.a(snowman) && snowman.b() == zy.aA && !this.e();
         }
      });
      this.a(new yg(snowman, 1, 8, 36) {
         @Override
         public boolean a(zx var1) {
            return super.a(snowman) && snowman.cO() && tp.a(snowman.b());
         }

         @Override
         public boolean b() {
            return snowman.cO();
         }
      });
      if (snowman.cw()) {
         for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < 5; snowmanxxx++) {
               this.a(new yg(snowman, 2 + snowmanxxx + snowmanxx * 5, 80 + snowmanxxx * 18, 18 + snowmanxx * 18));
            }
         }
      }

      for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < 9; snowmanxxx++) {
            this.a(new yg(snowman, snowmanxxx + snowmanxx * 9 + 9, 8 + snowmanxxx * 18, 102 + snowmanxx * 18 + snowmanx));
         }
      }

      for (int snowmanxx = 0; snowmanxx < 9; snowmanxx++) {
         this.a(new yg(snowman, snowmanxx, 8 + snowmanxx * 18, 160 + snowmanx));
      }
   }

   @Override
   public boolean a(wn var1) {
      return this.a.a(snowman) && this.f.ai() && this.f.g(snowman) < 8.0F;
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
         } else if (this.a(1).a(snowmanxx) && !this.a(1).e()) {
            if (!this.a(snowmanxx, 1, 2, false)) {
               return null;
            }
         } else if (this.a(0).a(snowmanxx)) {
            if (!this.a(snowmanxx, 0, 1, false)) {
               return null;
            }
         } else if (this.a.o_() <= 2 || !this.a(snowmanxx, 2, this.a.o_(), false)) {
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
