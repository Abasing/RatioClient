public class xy extends xi {
   public xp a = new xp(this, 2, 2);
   public og f = new ye();
   public boolean g;
   private final wn h;

   public xy(wm var1, boolean var2, wn var3) {
      this.g = snowman;
      this.h = snowman;
      this.a(new yf(snowman.d, this.a, this.f, 0, 144, 36));

      for (int snowman = 0; snowman < 2; snowman++) {
         for (int snowmanx = 0; snowmanx < 2; snowmanx++) {
            this.a(new yg(this.a, snowmanx + snowman * 2, 88 + snowmanx * 18, 26 + snowman * 18));
         }
      }

      for (int snowman = 0; snowman < 4; snowman++) {
         final int snowmanx = snowman;
         this.a(new yg(snowman, snowman.o_() - 1 - snowman, 8, 8 + snowman * 18) {
            @Override
            public int a() {
               return 1;
            }

            @Override
            public boolean a(zx var1) {
               if (snowman == null) {
                  return false;
               } else if (snowman.b() instanceof yj) {
                  return ((yj)snowman.b()).b == snowman;
               } else {
                  return snowman.b() != zw.a(afi.aU) && snowman.b() != zy.bX ? false : snowman == 0;
               }
            }

            @Override
            public String c() {
               return yj.a[snowman];
            }
         });
      }

      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
            this.a(new yg(snowman, snowmanx + (snowman + 1) * 9, 8 + snowmanx * 18, 84 + snowman * 18));
         }
      }

      for (int snowman = 0; snowman < 9; snowman++) {
         this.a(new yg(snowman, snowman, 8 + snowman * 18, 142));
      }

      this.a(this.a);
   }

   @Override
   public void a(og var1) {
      this.f.a(0, abt.a().a(this.a, this.h.o));
   }

   @Override
   public void b(wn var1) {
      super.b(snowman);

      for (int snowman = 0; snowman < 4; snowman++) {
         zx snowmanx = this.a.b(snowman);
         if (snowmanx != null) {
            snowman.a(snowmanx, false);
         }
      }

      this.f.a(0, null);
   }

   @Override
   public boolean a(wn var1) {
      return true;
   }

   @Override
   public zx b(wn var1, int var2) {
      zx snowman = null;
      yg snowmanx = this.c.get(snowman);
      if (snowmanx != null && snowmanx.e()) {
         zx snowmanxx = snowmanx.d();
         snowman = snowmanxx.k();
         if (snowman == 0) {
            if (!this.a(snowmanxx, 9, 45, true)) {
               return null;
            }

            snowmanx.a(snowmanxx, snowman);
         } else if (snowman >= 1 && snowman < 5) {
            if (!this.a(snowmanxx, 9, 45, false)) {
               return null;
            }
         } else if (snowman >= 5 && snowman < 9) {
            if (!this.a(snowmanxx, 9, 45, false)) {
               return null;
            }
         } else if (snowman.b() instanceof yj && !this.c.get(5 + ((yj)snowman.b()).b).e()) {
            int snowmanxxx = 5 + ((yj)snowman.b()).b;
            if (!this.a(snowmanxx, snowmanxxx, snowmanxxx + 1, false)) {
               return null;
            }
         } else if (snowman >= 9 && snowman < 36) {
            if (!this.a(snowmanxx, 36, 45, false)) {
               return null;
            }
         } else if (snowman >= 36 && snowman < 45) {
            if (!this.a(snowmanxx, 9, 36, false)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 9, 45, false)) {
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
