public class abv implements abs {
   private final int a;
   private final int b;
   private final zx[] c;
   private final zx d;
   private boolean e;

   public abv(int var1, int var2, zx[] var3, zx var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   @Override
   public zx b() {
      return this.d;
   }

   @Override
   public zx[] b(xp var1) {
      zx[] snowman = new zx[snowman.o_()];

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         zx snowmanxx = snowman.a(snowmanx);
         if (snowmanxx != null && snowmanxx.b().r()) {
            snowman[snowmanx] = new zx(snowmanxx.b().q());
         }
      }

      return snowman;
   }

   @Override
   public boolean a(xp var1, adm var2) {
      for (int snowman = 0; snowman <= 3 - this.a; snowman++) {
         for (int snowmanx = 0; snowmanx <= 3 - this.b; snowmanx++) {
            if (this.a(snowman, snowman, snowmanx, true)) {
               return true;
            }

            if (this.a(snowman, snowman, snowmanx, false)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean a(xp var1, int var2, int var3, boolean var4) {
      for (int snowman = 0; snowman < 3; snowman++) {
         for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
            int snowmanxx = snowman - snowman;
            int snowmanxxx = snowmanx - snowman;
            zx snowmanxxxx = null;
            if (snowmanxx >= 0 && snowmanxxx >= 0 && snowmanxx < this.a && snowmanxxx < this.b) {
               if (snowman) {
                  snowmanxxxx = this.c[this.a - snowmanxx - 1 + snowmanxxx * this.a];
               } else {
                  snowmanxxxx = this.c[snowmanxx + snowmanxxx * this.a];
               }
            }

            zx snowmanxxxxx = snowman.c(snowman, snowmanx);
            if (snowmanxxxxx != null || snowmanxxxx != null) {
               if (snowmanxxxxx == null && snowmanxxxx != null || snowmanxxxxx != null && snowmanxxxx == null) {
                  return false;
               }

               if (snowmanxxxx.b() != snowmanxxxxx.b()) {
                  return false;
               }

               if (snowmanxxxx.i() != 32767 && snowmanxxxx.i() != snowmanxxxxx.i()) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   @Override
   public zx a(xp var1) {
      zx snowman = this.b().k();
      if (this.e) {
         for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
            zx snowmanxx = snowman.a(snowmanx);
            if (snowmanxx != null && snowmanxx.n()) {
               snowman.d((dn)snowmanxx.o().b());
            }
         }
      }

      return snowman;
   }

   @Override
   public int a() {
      return this.a * this.b;
   }
}
