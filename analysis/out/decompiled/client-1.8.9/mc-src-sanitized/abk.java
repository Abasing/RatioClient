public class abk implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      int snowman = 0;
      zx snowmanx = null;

      for (int snowmanxx = 0; snowmanxx < snowman.o_(); snowmanxx++) {
         zx snowmanxxx = snowman.a(snowmanxx);
         if (snowmanxxx != null) {
            if (snowmanxxx.b() == zy.bN) {
               if (snowmanx != null) {
                  return false;
               }

               snowmanx = snowmanxxx;
            } else {
               if (snowmanxxx.b() != zy.bM) {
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
            if (snowmanxxx.b() == zy.bN) {
               if (snowmanx != null) {
                  return null;
               }

               snowmanx = snowmanxxx;
            } else {
               if (snowmanxxx.b() != zy.bM) {
                  return null;
               }

               snowman++;
            }
         }
      }

      if (snowmanx != null && snowman >= 1 && abd.h(snowmanx) < 2) {
         zx snowmanxxx = new zx(zy.bN, snowman);
         snowmanxxx.d((dn)snowmanx.o().b());
         snowmanxxx.o().a("generation", abd.h(snowmanx) + 1);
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
         if (snowmanxx != null && snowmanxx.b() instanceof abd) {
            snowman[snowmanx] = snowmanxx;
            break;
         }
      }

      return snowman;
   }
}
