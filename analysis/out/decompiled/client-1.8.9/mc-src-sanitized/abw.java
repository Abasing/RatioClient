import com.google.common.collect.Lists;
import java.util.List;

public class abw implements abs {
   private final zx a;
   private final List<zx> b;

   public abw(zx var1, List<zx> var2) {
      this.a = snowman;
      this.b = snowman;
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

   @Override
   public boolean a(xp var1, adm var2) {
      List<zx> snowman = Lists.newArrayList(this.b);

      for (int snowmanx = 0; snowmanx < snowman.h(); snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < snowman.i(); snowmanxx++) {
            zx snowmanxxx = snowman.c(snowmanxx, snowmanx);
            if (snowmanxxx != null) {
               boolean snowmanxxxx = false;

               for (zx snowmanxxxxx : snowman) {
                  if (snowmanxxx.b() == snowmanxxxxx.b() && (snowmanxxxxx.i() == 32767 || snowmanxxx.i() == snowmanxxxxx.i())) {
                     snowmanxxxx = true;
                     snowman.remove(snowmanxxxxx);
                     break;
                  }
               }

               if (!snowmanxxxx) {
                  return false;
               }
            }
         }
      }

      return snowman.isEmpty();
   }

   @Override
   public zx a(xp var1) {
      return this.a.k();
   }

   @Override
   public int a() {
      return this.b.size();
   }
}
