import java.util.List;

public class zn extends zw {
   @Override
   public int a(zx var1, int var2) {
      if (snowman != 1) {
         return super.a(snowman, snowman);
      } else {
         eb snowman = a(snowman, "Colors");
         if (!(snowman instanceof ds)) {
            return 9079434;
         } else {
            ds snowmanx = (ds)snowman;
            int[] snowmanxx = snowmanx.c();
            if (snowmanxx.length == 1) {
               return snowmanxx[0];
            } else {
               int snowmanxxx = 0;
               int snowmanxxxx = 0;
               int snowmanxxxxx = 0;

               for (int snowmanxxxxxx : snowmanxx) {
                  snowmanxxx += (snowmanxxxxxx & 0xFF0000) >> 16;
                  snowmanxxxx += (snowmanxxxxxx & 0xFF00) >> 8;
                  snowmanxxxxx += (snowmanxxxxxx & 0xFF) >> 0;
               }

               snowmanxxx /= snowmanxx.length;
               snowmanxxxx /= snowmanxx.length;
               snowmanxxxxx /= snowmanxx.length;
               return snowmanxxx << 16 | snowmanxxxx << 8 | snowmanxxxxx;
            }
         }
      }
   }

   public static eb a(zx var0, String var1) {
      if (snowman.n()) {
         dn snowman = snowman.o().m("Explosion");
         if (snowman != null) {
            return snowman.a(snowman);
         }
      }

      return null;
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (snowman.n()) {
         dn snowman = snowman.o().m("Explosion");
         if (snowman != null) {
            a(snowman, snowman);
         }
      }
   }

   public static void a(dn var0, List<String> var1) {
      byte snowman = snowman.d("Type");
      if (snowman >= 0 && snowman <= 4) {
         snowman.add(di.a("item.fireworksCharge.type." + snowman).trim());
      } else {
         snowman.add(di.a("item.fireworksCharge.type").trim());
      }

      int[] snowmanx = snowman.l("Colors");
      if (snowmanx.length > 0) {
         boolean snowmanxx = true;
         String snowmanxxx = "";

         for (int snowmanxxxx : snowmanx) {
            if (!snowmanxx) {
               snowmanxxx = snowmanxxx + ", ";
            }

            snowmanxx = false;
            boolean snowmanxxxxx = false;

            for (int snowmanxxxxxx = 0; snowmanxxxxxx < ze.a.length; snowmanxxxxxx++) {
               if (snowmanxxxx == ze.a[snowmanxxxxxx]) {
                  snowmanxxxxx = true;
                  snowmanxxx = snowmanxxx + di.a("item.fireworksCharge." + zd.a(snowmanxxxxxx).d());
                  break;
               }
            }

            if (!snowmanxxxxx) {
               snowmanxxx = snowmanxxx + di.a("item.fireworksCharge.customColor");
            }
         }

         snowman.add(snowmanxxx);
      }

      int[] snowmanxx = snowman.l("FadeColors");
      if (snowmanxx.length > 0) {
         boolean snowmanxxx = true;
         String snowmanxxxx = di.a("item.fireworksCharge.fadeTo") + " ";

         for (int snowmanxxxxx : snowmanxx) {
            if (!snowmanxxx) {
               snowmanxxxx = snowmanxxxx + ", ";
            }

            snowmanxxx = false;
            boolean snowmanxxxxxxx = false;

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 16; snowmanxxxxxxxx++) {
               if (snowmanxxxxx == ze.a[snowmanxxxxxxxx]) {
                  snowmanxxxxxxx = true;
                  snowmanxxxx = snowmanxxxx + di.a("item.fireworksCharge." + zd.a(snowmanxxxxxxxx).d());
                  break;
               }
            }

            if (!snowmanxxxxxxx) {
               snowmanxxxx = snowmanxxxx + di.a("item.fireworksCharge.customColor");
            }
         }

         snowman.add(snowmanxxxx);
      }

      boolean snowmanxxx = snowman.n("Trail");
      if (snowmanxxx) {
         snowman.add(di.a("item.fireworksCharge.trail"));
      }

      boolean snowmanxxxx = snowman.n("Flicker");
      if (snowmanxxxx) {
         snowman.add(di.a("item.fireworksCharge.flicker"));
      }
   }
}
