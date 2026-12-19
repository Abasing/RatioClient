import com.google.common.collect.Lists;
import java.util.List;

public class abh implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      zx ☃ = null;
      List<zx> ☃x = Lists.newArrayList();

      for (int ☃xx = 0; ☃xx < ☃.o_(); ☃xx++) {
         zx ☃xxx = ☃.a(☃xx);
         if (☃xxx != null) {
            if (☃xxx.b() instanceof yj) {
               yj ☃xxxx = (yj)☃xxx.b();
               if (☃xxxx.x_() != yj.a.a || ☃ != null) {
                  return false;
               }

               ☃ = ☃xxx;
            } else {
               if (☃xxx.b() != zy.aW) {
                  return false;
               }

               ☃x.add(☃xxx);
            }
         }
      }

      return ☃ != null && !☃x.isEmpty();
   }

   @Override
   public zx a(xp var1) {
      zx ☃ = null;
      int[] ☃x = new int[3];
      int ☃xx = 0;
      int ☃xxx = 0;
      yj ☃xxxx = null;

      for (int ☃xxxxx = 0; ☃xxxxx < ☃.o_(); ☃xxxxx++) {
         zx ☃xxxxxx = ☃.a(☃xxxxx);
         if (☃xxxxxx != null) {
            if (☃xxxxxx.b() instanceof yj) {
               ☃xxxx = (yj)☃xxxxxx.b();
               if (☃xxxx.x_() != yj.a.a || ☃ != null) {
                  return null;
               }

               ☃ = ☃xxxxxx.k();
               ☃.b = 1;
               if (☃xxxx.d_(☃xxxxxx)) {
                  int ☃xxxxxxx = ☃xxxx.b(☃);
                  float ☃xxxxxxxx = (☃xxxxxxx >> 16 & 0xFF) / 255.0F;
                  float ☃xxxxxxxxx = (☃xxxxxxx >> 8 & 0xFF) / 255.0F;
                  float ☃xxxxxxxxxx = (☃xxxxxxx & 0xFF) / 255.0F;
                  ☃xx = (int)(☃xx + Math.max(☃xxxxxxxx, Math.max(☃xxxxxxxxx, ☃xxxxxxxxxx)) * 255.0F);
                  ☃x[0] = (int)(☃x[0] + ☃xxxxxxxx * 255.0F);
                  ☃x[1] = (int)(☃x[1] + ☃xxxxxxxxx * 255.0F);
                  ☃x[2] = (int)(☃x[2] + ☃xxxxxxxxxx * 255.0F);
                  ☃xxx++;
               }
            } else {
               if (☃xxxxxx.b() != zy.aW) {
                  return null;
               }

               float[] ☃xxxxxxx = tv.a(zd.a(☃xxxxxx.i()));
               int ☃xxxxxxxx = (int)(☃xxxxxxx[0] * 255.0F);
               int ☃xxxxxxxxx = (int)(☃xxxxxxx[1] * 255.0F);
               int ☃xxxxxxxxxx = (int)(☃xxxxxxx[2] * 255.0F);
               ☃xx += Math.max(☃xxxxxxxx, Math.max(☃xxxxxxxxx, ☃xxxxxxxxxx));
               ☃x[0] += ☃xxxxxxxx;
               ☃x[1] += ☃xxxxxxxxx;
               ☃x[2] += ☃xxxxxxxxxx;
               ☃xxx++;
            }
         }
      }

      if (☃xxxx == null) {
         return null;
      } else {
         int ☃xxxxxx = ☃x[0] / ☃xxx;
         int ☃xxxxxxx = ☃x[1] / ☃xxx;
         int ☃xxxxxxxx = ☃x[2] / ☃xxx;
         float ☃xxxxxxxxx = (float)☃xx / ☃xxx;
         float ☃xxxxxxxxxx = Math.max(☃xxxxxx, Math.max(☃xxxxxxx, ☃xxxxxxxx));
         ☃xxxxxx = (int)(☃xxxxxx * ☃xxxxxxxxx / ☃xxxxxxxxxx);
         ☃xxxxxxx = (int)(☃xxxxxxx * ☃xxxxxxxxx / ☃xxxxxxxxxx);
         ☃xxxxxxxx = (int)(☃xxxxxxxx * ☃xxxxxxxxx / ☃xxxxxxxxxx);
         int var25 = (☃xxxxxx << 8) + ☃xxxxxxx;
         var25 = (var25 << 8) + ☃xxxxxxxx;
         ☃xxxx.b(☃, var25);
         return ☃;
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
      zx[] ☃ = new zx[☃.o_()];

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         zx ☃xx = ☃.a(☃x);
         if (☃xx != null && ☃xx.b().r()) {
            ☃[☃x] = new zx(☃xx.b().q());
         }
      }

      return ☃;
   }
}
