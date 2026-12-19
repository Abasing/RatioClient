public class xl extends xi {
   private og a;
   private final xl.a f;

   public xl(og var1, og var2) {
      this.a = snowman;
      this.a(this.f = new xl.a(snowman, 0, 136, 110));
      int snowman = 36;
      int snowmanx = 137;

      for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < 9; snowmanxxx++) {
            this.a(new yg(snowman, snowmanxxx + snowmanxx * 9 + 9, snowman + snowmanxxx * 18, snowmanx + snowmanxx * 18));
         }
      }

      for (int snowmanxx = 0; snowmanxx < 9; snowmanxx++) {
         this.a(new yg(snowman, snowmanxx, snowman + snowmanxx * 18, 58 + snowmanx));
      }
   }

   @Override
   public void a(xn var1) {
      super.a(snowman);
      snowman.a(this, this.a);
   }

   @Override
   public void b(int var1, int var2) {
      this.a.b(snowman, snowman);
   }

   public og e() {
      return this.a;
   }

   @Override
   public void b(wn var1) {
      super.b(snowman);
      if (snowman != null && !snowman.o.D) {
         zx snowman = this.f.a(this.f.a());
         if (snowman != null) {
            snowman.a(snowman, false);
         }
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
         if (snowman == 0) {
            if (!this.a(snowmanxx, 1, 37, true)) {
               return null;
            }

            snowmanx.a(snowmanxx, snowman);
         } else if (!this.f.e() && this.f.a(snowmanxx) && snowmanxx.b == 1) {
            if (!this.a(snowmanxx, 0, 1, false)) {
               return null;
            }
         } else if (snowman >= 1 && snowman < 28) {
            if (!this.a(snowmanxx, 28, 37, false)) {
               return null;
            }
         } else if (snowman >= 28 && snowman < 37) {
            if (!this.a(snowmanxx, 1, 28, false)) {
               return null;
            }
         } else if (!this.a(snowmanxx, 1, 37, false)) {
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

   class a extends yg {
      public a(og var2, int var3, int var4, int var5) {
         super(snowman, snowman, snowman, snowman);
      }

      @Override
      public boolean a(zx var1) {
         return snowman == null ? false : snowman.b() == zy.bO || snowman.b() == zy.i || snowman.b() == zy.k || snowman.b() == zy.j;
      }

      @Override
      public int a() {
         return 1;
      }
   }
}
