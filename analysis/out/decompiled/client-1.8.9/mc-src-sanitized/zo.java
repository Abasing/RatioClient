import com.google.common.collect.Lists;
import java.util.List;

public class zo extends zw {
   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.D) {
         wt snowman = new wt(snowman, snowman.n() + snowman, snowman.o() + snowman, snowman.p() + snowman, snowman);
         snowman.d(snowman);
         if (!snowman.bA.d) {
            snowman.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (snowman.n()) {
         dn snowman = snowman.o().m("Fireworks");
         if (snowman != null) {
            if (snowman.b("Flight", 99)) {
               snowman.add(di.a("item.fireworks.flight") + " " + snowman.d("Flight"));
            }

            du snowmanx = snowman.c("Explosions", 10);
            if (snowmanx != null && snowmanx.c() > 0) {
               for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
                  dn snowmanxxx = snowmanx.b(snowmanxx);
                  List<String> snowmanxxxx = Lists.newArrayList();
                  zn.a(snowmanxxx, snowmanxxxx);
                  if (snowmanxxxx.size() > 0) {
                     for (int snowmanxxxxx = 1; snowmanxxxxx < snowmanxxxx.size(); snowmanxxxxx++) {
                        snowmanxxxx.set(snowmanxxxxx, "  " + snowmanxxxx.get(snowmanxxxxx));
                     }

                     snowman.addAll(snowmanxxxx);
                  }
               }
            }
         }
      }
   }
}
