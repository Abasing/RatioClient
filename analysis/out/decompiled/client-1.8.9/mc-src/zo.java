import com.google.common.collect.Lists;
import java.util.List;

public class zo extends zw {
   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (!☃.D) {
         wt ☃ = new wt(☃, ☃.n() + ☃, ☃.o() + ☃, ☃.p() + ☃, ☃);
         ☃.d(☃);
         if (!☃.bA.d) {
            ☃.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      if (☃.n()) {
         dn ☃ = ☃.o().m("Fireworks");
         if (☃ != null) {
            if (☃.b("Flight", 99)) {
               ☃.add(di.a("item.fireworks.flight") + " " + ☃.d("Flight"));
            }

            du ☃x = ☃.c("Explosions", 10);
            if (☃x != null && ☃x.c() > 0) {
               for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
                  dn ☃xxx = ☃x.b(☃xx);
                  List<String> ☃xxxx = Lists.newArrayList();
                  zn.a(☃xxx, ☃xxxx);
                  if (☃xxxx.size() > 0) {
                     for (int ☃xxxxx = 1; ☃xxxxx < ☃xxxx.size(); ☃xxxxx++) {
                        ☃xxxx.set(☃xxxxx, "  " + ☃xxxx.get(☃xxxxx));
                     }

                     ☃.addAll(☃xxxx);
                  }
               }
            }
         }
      }
   }
}
