import com.google.common.collect.Lists;
import java.util.List;

public class abm implements abs {
   private zx a;

   @Override
   public boolean a(xp var1, adm var2) {
      this.a = null;
      int snowman = 0;
      int snowmanx = 0;
      int snowmanxx = 0;
      int snowmanxxx = 0;
      int snowmanxxxx = 0;
      int snowmanxxxxx = 0;

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman.o_(); snowmanxxxxxx++) {
         zx snowmanxxxxxxx = snowman.a(snowmanxxxxxx);
         if (snowmanxxxxxxx != null) {
            if (snowmanxxxxxxx.b() == zy.H) {
               snowmanx++;
            } else if (snowmanxxxxxxx.b() == zy.cc) {
               snowmanxxx++;
            } else if (snowmanxxxxxxx.b() == zy.aW) {
               snowmanxx++;
            } else if (snowmanxxxxxxx.b() == zy.aK) {
               snowman++;
            } else if (snowmanxxxxxxx.b() == zy.aT) {
               snowmanxxxx++;
            } else if (snowmanxxxxxxx.b() == zy.i) {
               snowmanxxxx++;
            } else if (snowmanxxxxxxx.b() == zy.bL) {
               snowmanxxxxx++;
            } else if (snowmanxxxxxxx.b() == zy.G) {
               snowmanxxxxx++;
            } else if (snowmanxxxxxxx.b() == zy.bx) {
               snowmanxxxxx++;
            } else {
               if (snowmanxxxxxxx.b() != zy.bX) {
                  return false;
               }

               snowmanxxxxx++;
            }
         }
      }

      snowmanxxxx += snowmanxx + snowmanxxxxx;
      if (snowmanx > 3 || snowman > 1) {
         return false;
      } else if (snowmanx >= 1 && snowman == 1 && snowmanxxxx == 0) {
         this.a = new zx(zy.cb);
         if (snowmanxxx > 0) {
            dn snowmanxxxxxxx = new dn();
            dn snowmanxxxxxxxx = new dn();
            du snowmanxxxxxxxxx = new du();

            for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < snowman.o_(); snowmanxxxxxxxxxx++) {
               zx snowmanxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxx);
               if (snowmanxxxxxxxxxxx != null && snowmanxxxxxxxxxxx.b() == zy.cc && snowmanxxxxxxxxxxx.n() && snowmanxxxxxxxxxxx.o().b("Explosion", 10)) {
                  snowmanxxxxxxxxx.a(snowmanxxxxxxxxxxx.o().m("Explosion"));
               }
            }

            snowmanxxxxxxxx.a("Explosions", snowmanxxxxxxxxx);
            snowmanxxxxxxxx.a("Flight", (byte)snowmanx);
            snowmanxxxxxxx.a("Fireworks", snowmanxxxxxxxx);
            this.a.d(snowmanxxxxxxx);
         }

         return true;
      } else if (snowmanx == 1 && snowman == 0 && snowmanxxx == 0 && snowmanxx > 0 && snowmanxxxxx <= 1) {
         this.a = new zx(zy.cc);
         dn snowmanxxxxxxx = new dn();
         dn snowmanxxxxxxxx = new dn();
         byte snowmanxxxxxxxxx = 0;
         List<Integer> snowmanxxxxxxxxxxx = Lists.newArrayList();

         for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowman.o_(); snowmanxxxxxxxxxxxx++) {
            zx snowmanxxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxxx != null) {
               if (snowmanxxxxxxxxxxxxx.b() == zy.aW) {
                  snowmanxxxxxxxxxxx.add(ze.a[snowmanxxxxxxxxxxxxx.i() & 15]);
               } else if (snowmanxxxxxxxxxxxxx.b() == zy.aT) {
                  snowmanxxxxxxxx.a("Flicker", true);
               } else if (snowmanxxxxxxxxxxxxx.b() == zy.i) {
                  snowmanxxxxxxxx.a("Trail", true);
               } else if (snowmanxxxxxxxxxxxxx.b() == zy.bL) {
                  snowmanxxxxxxxxx = 1;
               } else if (snowmanxxxxxxxxxxxxx.b() == zy.G) {
                  snowmanxxxxxxxxx = 4;
               } else if (snowmanxxxxxxxxxxxxx.b() == zy.bx) {
                  snowmanxxxxxxxxx = 2;
               } else if (snowmanxxxxxxxxxxxxx.b() == zy.bX) {
                  snowmanxxxxxxxxx = 3;
               }
            }
         }

         int[] snowmanxxxxxxxxxxxxx = new int[snowmanxxxxxxxxxxx.size()];

         for (int snowmanxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxx.length; snowmanxxxxxxxxxxxxxx++) {
            snowmanxxxxxxxxxxxxx[snowmanxxxxxxxxxxxxxx] = snowmanxxxxxxxxxxx.get(snowmanxxxxxxxxxxxxxx);
         }

         snowmanxxxxxxxx.a("Colors", snowmanxxxxxxxxxxxxx);
         snowmanxxxxxxxx.a("Type", snowmanxxxxxxxxx);
         snowmanxxxxxxx.a("Explosion", snowmanxxxxxxxx);
         this.a.d(snowmanxxxxxxx);
         return true;
      } else if (snowmanx == 0 && snowman == 0 && snowmanxxx == 1 && snowmanxx > 0 && snowmanxx == snowmanxxxx) {
         List<Integer> snowmanxxxxxxx = Lists.newArrayList();

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowman.o_(); snowmanxxxxxxxx++) {
            zx snowmanxxxxxxxxx = snowman.a(snowmanxxxxxxxx);
            if (snowmanxxxxxxxxx != null) {
               if (snowmanxxxxxxxxx.b() == zy.aW) {
                  snowmanxxxxxxx.add(ze.a[snowmanxxxxxxxxx.i() & 15]);
               } else if (snowmanxxxxxxxxx.b() == zy.cc) {
                  this.a = snowmanxxxxxxxxx.k();
                  this.a.b = 1;
               }
            }
         }

         int[] snowmanxxxxxxxxx = new int[snowmanxxxxxxx.size()];

         for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowmanxxxxxxxxx.length; snowmanxxxxxxxxxxx++) {
            snowmanxxxxxxxxx[snowmanxxxxxxxxxxx] = snowmanxxxxxxx.get(snowmanxxxxxxxxxxx);
         }

         if (this.a != null && this.a.n()) {
            dn snowmanxxxxxxxxxxx = this.a.o().m("Explosion");
            if (snowmanxxxxxxxxxxx == null) {
               return false;
            } else {
               snowmanxxxxxxxxxxx.a("FadeColors", snowmanxxxxxxxxx);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public zx a(xp var1) {
      return this.a.k();
   }

   @Override
   public int a() {
      return 10;
   }

   @Override
   public zx b() {
      return this.a;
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
