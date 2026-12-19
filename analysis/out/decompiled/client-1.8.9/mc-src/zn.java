import java.util.List;

public class zn extends zw {
   @Override
   public int a(zx var1, int var2) {
      if (☃ != 1) {
         return super.a(☃, ☃);
      } else {
         eb ☃ = a(☃, "Colors");
         if (!(☃ instanceof ds)) {
            return 9079434;
         } else {
            ds ☃x = (ds)☃;
            int[] ☃xx = ☃x.c();
            if (☃xx.length == 1) {
               return ☃xx[0];
            } else {
               int ☃xxx = 0;
               int ☃xxxx = 0;
               int ☃xxxxx = 0;

               for (int ☃xxxxxx : ☃xx) {
                  ☃xxx += (☃xxxxxx & 0xFF0000) >> 16;
                  ☃xxxx += (☃xxxxxx & 0xFF00) >> 8;
                  ☃xxxxx += (☃xxxxxx & 0xFF) >> 0;
               }

               ☃xxx /= ☃xx.length;
               ☃xxxx /= ☃xx.length;
               ☃xxxxx /= ☃xx.length;
               return ☃xxx << 16 | ☃xxxx << 8 | ☃xxxxx;
            }
         }
      }
   }

   public static eb a(zx var0, String var1) {
      if (☃.n()) {
         dn ☃ = ☃.o().m("Explosion");
         if (☃ != null) {
            return ☃.a(☃);
         }
      }

      return null;
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (☃.n()) {
         dn ☃ = ☃.o().m("Explosion");
         if (☃ != null) {
            a(☃, ☃);
         }
      }
   }

   public static void a(dn var0, List<String> var1) {
      byte ☃ = ☃.d("Type");
      if (☃ >= 0 && ☃ <= 4) {
         ☃.add(di.a("item.fireworksCharge.type." + ☃).trim());
      } else {
         ☃.add(di.a("item.fireworksCharge.type").trim());
      }

      int[] ☃x = ☃.l("Colors");
      if (☃x.length > 0) {
         boolean ☃xx = true;
         String ☃xxx = "";

         for (int ☃xxxx : ☃x) {
            if (!☃xx) {
               ☃xxx = ☃xxx + ", ";
            }

            ☃xx = false;
            boolean ☃xxxxx = false;

            for (int ☃xxxxxx = 0; ☃xxxxxx < ze.a.length; ☃xxxxxx++) {
               if (☃xxxx == ze.a[☃xxxxxx]) {
                  ☃xxxxx = true;
                  ☃xxx = ☃xxx + di.a("item.fireworksCharge." + zd.a(☃xxxxxx).d());
                  break;
               }
            }

            if (!☃xxxxx) {
               ☃xxx = ☃xxx + di.a("item.fireworksCharge.customColor");
            }
         }

         ☃.add(☃xxx);
      }

      int[] ☃xx = ☃.l("FadeColors");
      if (☃xx.length > 0) {
         boolean ☃xxx = true;
         String ☃xxxx = di.a("item.fireworksCharge.fadeTo") + " ";

         for (int ☃xxxxx : ☃xx) {
            if (!☃xxx) {
               ☃xxxx = ☃xxxx + ", ";
            }

            ☃xxx = false;
            boolean ☃xxxxxxx = false;

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < 16; ☃xxxxxxxx++) {
               if (☃xxxxx == ze.a[☃xxxxxxxx]) {
                  ☃xxxxxxx = true;
                  ☃xxxx = ☃xxxx + di.a("item.fireworksCharge." + zd.a(☃xxxxxxxx).d());
                  break;
               }
            }

            if (!☃xxxxxxx) {
               ☃xxxx = ☃xxxx + di.a("item.fireworksCharge.customColor");
            }
         }

         ☃.add(☃xxxx);
      }

      boolean ☃xxx = ☃.n("Trail");
      if (☃xxx) {
         ☃.add(di.a("item.fireworksCharge.trail"));
      }

      boolean ☃xxxx = ☃.n("Flicker");
      if (☃xxxx) {
         ☃.add(di.a("item.fireworksCharge.flicker"));
      }
   }
}
