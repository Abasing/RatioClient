import com.google.common.collect.Lists;
import java.util.List;

public class abm implements abs {
   private zx a;

   @Override
   public boolean a(xp var1, adm var2) {
      this.a = null;
      int ☃ = 0;
      int ☃x = 0;
      int ☃xx = 0;
      int ☃xxx = 0;
      int ☃xxxx = 0;
      int ☃xxxxx = 0;

      for (int ☃xxxxxx = 0; ☃xxxxxx < ☃.o_(); ☃xxxxxx++) {
         zx ☃xxxxxxx = ☃.a(☃xxxxxx);
         if (☃xxxxxxx != null) {
            if (☃xxxxxxx.b() == zy.H) {
               ☃x++;
            } else if (☃xxxxxxx.b() == zy.cc) {
               ☃xxx++;
            } else if (☃xxxxxxx.b() == zy.aW) {
               ☃xx++;
            } else if (☃xxxxxxx.b() == zy.aK) {
               ☃++;
            } else if (☃xxxxxxx.b() == zy.aT) {
               ☃xxxx++;
            } else if (☃xxxxxxx.b() == zy.i) {
               ☃xxxx++;
            } else if (☃xxxxxxx.b() == zy.bL) {
               ☃xxxxx++;
            } else if (☃xxxxxxx.b() == zy.G) {
               ☃xxxxx++;
            } else if (☃xxxxxxx.b() == zy.bx) {
               ☃xxxxx++;
            } else {
               if (☃xxxxxxx.b() != zy.bX) {
                  return false;
               }

               ☃xxxxx++;
            }
         }
      }

      ☃xxxx += ☃xx + ☃xxxxx;
      if (☃x > 3 || ☃ > 1) {
         return false;
      } else if (☃x >= 1 && ☃ == 1 && ☃xxxx == 0) {
         this.a = new zx(zy.cb);
         if (☃xxx > 0) {
            dn ☃xxxxxxx = new dn();
            dn ☃xxxxxxxx = new dn();
            du ☃xxxxxxxxx = new du();

            for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < ☃.o_(); ☃xxxxxxxxxx++) {
               zx ☃xxxxxxxxxxx = ☃.a(☃xxxxxxxxxx);
               if (☃xxxxxxxxxxx != null && ☃xxxxxxxxxxx.b() == zy.cc && ☃xxxxxxxxxxx.n() && ☃xxxxxxxxxxx.o().b("Explosion", 10)) {
                  ☃xxxxxxxxx.a(☃xxxxxxxxxxx.o().m("Explosion"));
               }
            }

            ☃xxxxxxxx.a("Explosions", ☃xxxxxxxxx);
            ☃xxxxxxxx.a("Flight", (byte)☃x);
            ☃xxxxxxx.a("Fireworks", ☃xxxxxxxx);
            this.a.d(☃xxxxxxx);
         }

         return true;
      } else if (☃x == 1 && ☃ == 0 && ☃xxx == 0 && ☃xx > 0 && ☃xxxxx <= 1) {
         this.a = new zx(zy.cc);
         dn ☃xxxxxxx = new dn();
         dn ☃xxxxxxxx = new dn();
         byte ☃xxxxxxxxx = 0;
         List<Integer> ☃xxxxxxxxxxx = Lists.newArrayList();

         for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃.o_(); ☃xxxxxxxxxxxx++) {
            zx ☃xxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxx != null) {
               if (☃xxxxxxxxxxxxx.b() == zy.aW) {
                  ☃xxxxxxxxxxx.add(ze.a[☃xxxxxxxxxxxxx.i() & 15]);
               } else if (☃xxxxxxxxxxxxx.b() == zy.aT) {
                  ☃xxxxxxxx.a("Flicker", true);
               } else if (☃xxxxxxxxxxxxx.b() == zy.i) {
                  ☃xxxxxxxx.a("Trail", true);
               } else if (☃xxxxxxxxxxxxx.b() == zy.bL) {
                  ☃xxxxxxxxx = 1;
               } else if (☃xxxxxxxxxxxxx.b() == zy.G) {
                  ☃xxxxxxxxx = 4;
               } else if (☃xxxxxxxxxxxxx.b() == zy.bx) {
                  ☃xxxxxxxxx = 2;
               } else if (☃xxxxxxxxxxxxx.b() == zy.bX) {
                  ☃xxxxxxxxx = 3;
               }
            }
         }

         int[] ☃xxxxxxxxxxxxx = new int[☃xxxxxxxxxxx.size()];

         for (int ☃xxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxx < ☃xxxxxxxxxxxxx.length; ☃xxxxxxxxxxxxxx++) {
            ☃xxxxxxxxxxxxx[☃xxxxxxxxxxxxxx] = ☃xxxxxxxxxxx.get(☃xxxxxxxxxxxxxx);
         }

         ☃xxxxxxxx.a("Colors", ☃xxxxxxxxxxxxx);
         ☃xxxxxxxx.a("Type", ☃xxxxxxxxx);
         ☃xxxxxxx.a("Explosion", ☃xxxxxxxx);
         this.a.d(☃xxxxxxx);
         return true;
      } else if (☃x == 0 && ☃ == 0 && ☃xxx == 1 && ☃xx > 0 && ☃xx == ☃xxxx) {
         List<Integer> ☃xxxxxxx = Lists.newArrayList();

         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃.o_(); ☃xxxxxxxx++) {
            zx ☃xxxxxxxxx = ☃.a(☃xxxxxxxx);
            if (☃xxxxxxxxx != null) {
               if (☃xxxxxxxxx.b() == zy.aW) {
                  ☃xxxxxxx.add(ze.a[☃xxxxxxxxx.i() & 15]);
               } else if (☃xxxxxxxxx.b() == zy.cc) {
                  this.a = ☃xxxxxxxxx.k();
                  this.a.b = 1;
               }
            }
         }

         int[] ☃xxxxxxxxx = new int[☃xxxxxxx.size()];

         for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃xxxxxxxxx.length; ☃xxxxxxxxxxx++) {
            ☃xxxxxxxxx[☃xxxxxxxxxxx] = ☃xxxxxxx.get(☃xxxxxxxxxxx);
         }

         if (this.a != null && this.a.n()) {
            dn ☃xxxxxxxxxxx = this.a.o().m("Explosion");
            if (☃xxxxxxxxxxx == null) {
               return false;
            } else {
               ☃xxxxxxxxxxx.a("FadeColors", ☃xxxxxxxxx);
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
