import java.util.List;
import java.util.Random;

public class yk extends zw {
   public yk() {
      this.a(yz.c);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman == cq.a) {
         return false;
      } else {
         boolean snowman = snowman.p(snowman).c().a(snowman, snowman);
         cj snowmanx = snowman ? snowman : snowman.a(snowman);
         if (!snowman.a(snowmanx, snowman, snowman)) {
            return false;
         } else {
            cj snowmanxx = snowmanx.a();
            boolean snowmanxxx = !snowman.d(snowmanx) && !snowman.p(snowmanx).c().a(snowman, snowmanx);
            snowmanxxx |= !snowman.d(snowmanxx) && !snowman.p(snowmanxx).c().a(snowman, snowmanxx);
            if (snowmanxxx) {
               return false;
            } else {
               double snowmanxxxx = snowmanx.n();
               double snowmanxxxxx = snowmanx.o();
               double snowmanxxxxxx = snowmanx.p();
               List<pk> snowmanxxxxxxx = snowman.b(null, aug.a(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxx + 1.0, snowmanxxxxx + 2.0, snowmanxxxxxx + 1.0));
               if (snowmanxxxxxxx.size() > 0) {
                  return false;
               } else {
                  if (!snowman.D) {
                     snowman.g(snowmanx);
                     snowman.g(snowmanxx);
                     um snowmanxxxxxxxx = new um(snowman, snowmanxxxx + 0.5, snowmanxxxxx, snowmanxxxxxx + 0.5);
                     float snowmanxxxxxxxxx = ns.d((ns.g(snowman.y - 180.0F) + 22.5F) / 45.0F) * 45.0F;
                     snowmanxxxxxxxx.b(snowmanxxxx + 0.5, snowmanxxxxx, snowmanxxxxxx + 0.5, snowmanxxxxxxxxx, 0.0F);
                     this.a(snowmanxxxxxxxx, snowman.s);
                     dn snowmanxxxxxxxxxx = snowman.o();
                     if (snowmanxxxxxxxxxx != null && snowmanxxxxxxxxxx.b("EntityTag", 10)) {
                        dn snowmanxxxxxxxxxxx = new dn();
                        snowmanxxxxxxxx.d(snowmanxxxxxxxxxxx);
                        snowmanxxxxxxxxxxx.a(snowmanxxxxxxxxxx.m("EntityTag"));
                        snowmanxxxxxxxx.f(snowmanxxxxxxxxxxx);
                     }

                     snowman.d(snowmanxxxxxxxx);
                  }

                  snowman.b--;
                  return true;
               }
            }
         }
      }
   }

   private void a(um var1, Random var2) {
      dc snowman = snowman.t();
      float snowmanx = snowman.nextFloat() * 5.0F;
      float snowmanxx = snowman.nextFloat() * 20.0F - 10.0F;
      dc snowmanxxx = new dc(snowman.b() + snowmanx, snowman.c() + snowmanxx, snowman.d());
      snowman.a(snowmanxxx);
      snowman = snowman.u();
      snowmanx = snowman.nextFloat() * 10.0F - 5.0F;
      snowmanxxx = new dc(snowman.b(), snowman.c() + snowmanx, snowman.d());
      snowman.b(snowmanxxx);
   }
}
