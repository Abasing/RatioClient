import com.google.common.collect.Lists;
import java.util.List;

public class abh implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      zx snowman = null;
      List<zx> snowmanx = Lists.newArrayList();

      for (int snowmanxx = 0; snowmanxx < snowman.o_(); snowmanxx++) {
         zx snowmanxxx = snowman.a(snowmanxx);
         if (snowmanxxx != null) {
            if (snowmanxxx.b() instanceof yj) {
               yj snowmanxxxx = (yj)snowmanxxx.b();
               if (snowmanxxxx.x_() != yj.a.a || snowman != null) {
                  return false;
               }

               snowman = snowmanxxx;
            } else {
               if (snowmanxxx.b() != zy.aW) {
                  return false;
               }

               snowmanx.add(snowmanxxx);
            }
         }
      }

      return snowman != null && !snowmanx.isEmpty();
   }

   @Override
   public zx a(xp var1) {
      zx snowman = null;
      int[] snowmanx = new int[3];
      int snowmanxx = 0;
      int snowmanxxx = 0;
      yj snowmanxxxx = null;

      for (int snowmanxxxxx = 0; snowmanxxxxx < snowman.o_(); snowmanxxxxx++) {
         zx snowmanxxxxxx = snowman.a(snowmanxxxxx);
         if (snowmanxxxxxx != null) {
            if (snowmanxxxxxx.b() instanceof yj) {
               snowmanxxxx = (yj)snowmanxxxxxx.b();
               if (snowmanxxxx.x_() != yj.a.a || snowman != null) {
                  return null;
               }

               snowman = snowmanxxxxxx.k();
               snowman.b = 1;
               if (snowmanxxxx.d_(snowmanxxxxxx)) {
                  int snowmanxxxxxxx = snowmanxxxx.b(snowman);
                  float snowmanxxxxxxxx = (snowmanxxxxxxx >> 16 & 0xFF) / 255.0F;
                  float snowmanxxxxxxxxx = (snowmanxxxxxxx >> 8 & 0xFF) / 255.0F;
                  float snowmanxxxxxxxxxx = (snowmanxxxxxxx & 0xFF) / 255.0F;
                  snowmanxx = (int)(snowmanxx + Math.max(snowmanxxxxxxxx, Math.max(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)) * 255.0F);
                  snowmanx[0] = (int)(snowmanx[0] + snowmanxxxxxxxx * 255.0F);
                  snowmanx[1] = (int)(snowmanx[1] + snowmanxxxxxxxxx * 255.0F);
                  snowmanx[2] = (int)(snowmanx[2] + snowmanxxxxxxxxxx * 255.0F);
                  snowmanxxx++;
               }
            } else {
               if (snowmanxxxxxx.b() != zy.aW) {
                  return null;
               }

               float[] snowmanxxxxxxx = tv.a(zd.a(snowmanxxxxxx.i()));
               int snowmanxxxxxxxx = (int)(snowmanxxxxxxx[0] * 255.0F);
               int snowmanxxxxxxxxx = (int)(snowmanxxxxxxx[1] * 255.0F);
               int snowmanxxxxxxxxxx = (int)(snowmanxxxxxxx[2] * 255.0F);
               snowmanxx += Math.max(snowmanxxxxxxxx, Math.max(snowmanxxxxxxxxx, snowmanxxxxxxxxxx));
               snowmanx[0] += snowmanxxxxxxxx;
               snowmanx[1] += snowmanxxxxxxxxx;
               snowmanx[2] += snowmanxxxxxxxxxx;
               snowmanxxx++;
            }
         }
      }

      if (snowmanxxxx == null) {
         return null;
      } else {
         int snowmanxxxxxx = snowmanx[0] / snowmanxxx;
         int snowmanxxxxxxx = snowmanx[1] / snowmanxxx;
         int snowmanxxxxxxxx = snowmanx[2] / snowmanxxx;
         float snowmanxxxxxxxxx = (float)snowmanxx / snowmanxxx;
         float snowmanxxxxxxxxxx = Math.max(snowmanxxxxxx, Math.max(snowmanxxxxxxx, snowmanxxxxxxxx));
         snowmanxxxxxx = (int)(snowmanxxxxxx * snowmanxxxxxxxxx / snowmanxxxxxxxxxx);
         snowmanxxxxxxx = (int)(snowmanxxxxxxx * snowmanxxxxxxxxx / snowmanxxxxxxxxxx);
         snowmanxxxxxxxx = (int)(snowmanxxxxxxxx * snowmanxxxxxxxxx / snowmanxxxxxxxxxx);
         int var25 = (snowmanxxxxxx << 8) + snowmanxxxxxxx;
         var25 = (var25 << 8) + snowmanxxxxxxxx;
         snowmanxxxx.b(snowman, var25);
         return snowman;
      }
   }

   @Override
   public int a() {
      return 10;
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
