import com.google.common.collect.Lists;
import java.util.List;

public class abu implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      List<zx> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
         zx snowmanxx = snowman.a(snowmanx);
         if (snowmanxx != null) {
            snowman.add(snowmanxx);
            if (snowman.size() > 1) {
               zx snowmanxxx = snowman.get(0);
               if (snowmanxx.b() != snowmanxxx.b() || snowmanxxx.b != 1 || snowmanxx.b != 1 || !snowmanxxx.b().m()) {
                  return false;
               }
            }
         }
      }

      return snowman.size() == 2;
   }

   @Override
   public zx a(xp var1) {
      List<zx> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < snowman.o_(); snowmanx++) {
         zx snowmanxx = snowman.a(snowmanx);
         if (snowmanxx != null) {
            snowman.add(snowmanxx);
            if (snowman.size() > 1) {
               zx snowmanxxx = snowman.get(0);
               if (snowmanxx.b() != snowmanxxx.b() || snowmanxxx.b != 1 || snowmanxx.b != 1 || !snowmanxxx.b().m()) {
                  return null;
               }
            }
         }
      }

      if (snowman.size() == 2) {
         zx snowmanxx = snowman.get(0);
         zx snowmanxxx = snowman.get(1);
         if (snowmanxx.b() == snowmanxxx.b() && snowmanxx.b == 1 && snowmanxxx.b == 1 && snowmanxx.b().m()) {
            zw snowmanxxxx = snowmanxx.b();
            int snowmanxxxxx = snowmanxxxx.l() - snowmanxx.h();
            int snowmanxxxxxx = snowmanxxxx.l() - snowmanxxx.h();
            int snowmanxxxxxxx = snowmanxxxxx + snowmanxxxxxx + snowmanxxxx.l() * 5 / 100;
            int snowmanxxxxxxxx = snowmanxxxx.l() - snowmanxxxxxxx;
            if (snowmanxxxxxxxx < 0) {
               snowmanxxxxxxxx = 0;
            }

            return new zx(snowmanxx.b(), 1, snowmanxxxxxxxx);
         }
      }

      return null;
   }

   @Override
   public int a() {
      return 4;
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
