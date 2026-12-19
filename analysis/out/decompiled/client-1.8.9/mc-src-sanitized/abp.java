public class abp implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      int snowman = 0;
      zx snowmanx = null;

      for (int snowmanxx = 0; snowmanxx < snowman.o_(); snowmanxx++) {
         zx snowmanxxx = snowman.a(snowmanxx);
         if (snowmanxxx != null) {
            if (snowmanxxx.b() == zy.bd) {
               if (snowmanx != null) {
                  return false;
               }

               snowmanx = snowmanxxx;
            } else {
               if (snowmanxxx.b() != zy.bV) {
                  return false;
               }

               snowman++;
            }
         }
      }

      return snowmanx != null && snowman > 0;
   }

   @Override
   public zx a(xp var1) {
      int snowman = 0;
      zx snowmanx = null;

      for (int snowmanxx = 0; snowmanxx < snowman.o_(); snowmanxx++) {
         zx snowmanxxx = snowman.a(snowmanxx);
         if (snowmanxxx != null) {
            if (snowmanxxx.b() == zy.bd) {
               if (snowmanx != null) {
                  return null;
               }

               snowmanx = snowmanxxx;
            } else {
               if (snowmanxxx.b() != zy.bV) {
                  return null;
               }

               snowman++;
            }
         }
      }

      if (snowmanx != null && snowman >= 1) {
         zx snowmanxxx = new zx(zy.bd, snowman + 1, snowmanx.i());
         if (snowmanx.s()) {
            snowmanxxx.c(snowmanx.q());
         }

         return snowmanxxx;
      } else {
         return null;
      }
   }

   @Override
   public int a() {
      return 9;
   }

   @Override
   public zx b() {
      return null;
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
}
