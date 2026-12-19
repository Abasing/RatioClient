public class yn extends zw {
   public yn() {
      this.a(yz.c);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else if (snowman != cq.b) {
         return false;
      } else {
         alz snowman = snowman.p(snowman);
         afh snowmanx = snowman.c();
         boolean snowmanxx = snowmanx.a(snowman, snowman);
         if (!snowmanxx) {
            snowman = snowman.a();
         }

         int snowmanxxx = ns.c(snowman.y * 4.0F / 360.0F + 0.5) & 3;
         cq snowmanxxxx = cq.b(snowmanxxx);
         cj snowmanxxxxx = snowman.a(snowmanxxxx);
         if (snowman.a(snowman, snowman, snowman) && snowman.a(snowmanxxxxx, snowman, snowman)) {
            boolean snowmanxxxxxx = snowman.p(snowmanxxxxx).c().a(snowman, snowmanxxxxx);
            boolean snowmanxxxxxxx = snowmanxx || snowman.d(snowman);
            boolean snowmanxxxxxxxx = snowmanxxxxxx || snowman.d(snowmanxxxxx);
            if (snowmanxxxxxxx && snowmanxxxxxxxx && adm.a(snowman, snowman.b()) && adm.a(snowman, snowmanxxxxx.b())) {
               alz snowmanxxxxxxxxx = afi.C.Q().a(afg.b, false).a(afg.O, snowmanxxxx).a(afg.a, afg.a.b);
               if (snowman.a(snowman, snowmanxxxxxxxxx, 3)) {
                  alz snowmanxxxxxxxxxx = snowmanxxxxxxxxx.a(afg.a, afg.a.a);
                  snowman.a(snowmanxxxxx, snowmanxxxxxxxxxx, 3);
               }

               snowman.b--;
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }
}
