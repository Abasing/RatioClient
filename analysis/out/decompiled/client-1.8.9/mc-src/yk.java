import java.util.List;
import java.util.Random;

public class yk extends zw {
   public yk() {
      this.a(yz.c);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (☃ == cq.a) {
         return false;
      } else {
         boolean ☃ = ☃.p(☃).c().a(☃, ☃);
         cj ☃x = ☃ ? ☃ : ☃.a(☃);
         if (!☃.a(☃x, ☃, ☃)) {
            return false;
         } else {
            cj ☃xx = ☃x.a();
            boolean ☃xxx = !☃.d(☃x) && !☃.p(☃x).c().a(☃, ☃x);
            ☃xxx |= !☃.d(☃xx) && !☃.p(☃xx).c().a(☃, ☃xx);
            if (☃xxx) {
               return false;
            } else {
               double ☃xxxx = ☃x.n();
               double ☃xxxxx = ☃x.o();
               double ☃xxxxxx = ☃x.p();
               List<pk> ☃xxxxxxx = ☃.b(null, aug.a(☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxx + 1.0, ☃xxxxx + 2.0, ☃xxxxxx + 1.0));
               if (☃xxxxxxx.size() > 0) {
                  return false;
               } else {
                  if (!☃.D) {
                     ☃.g(☃x);
                     ☃.g(☃xx);
                     um ☃xxxxxxxx = new um(☃, ☃xxxx + 0.5, ☃xxxxx, ☃xxxxxx + 0.5);
                     float ☃xxxxxxxxx = ns.d((ns.g(☃.y - 180.0F) + 22.5F) / 45.0F) * 45.0F;
                     ☃xxxxxxxx.b(☃xxxx + 0.5, ☃xxxxx, ☃xxxxxx + 0.5, ☃xxxxxxxxx, 0.0F);
                     this.a(☃xxxxxxxx, ☃.s);
                     dn ☃xxxxxxxxxx = ☃.o();
                     if (☃xxxxxxxxxx != null && ☃xxxxxxxxxx.b("EntityTag", 10)) {
                        dn ☃xxxxxxxxxxx = new dn();
                        ☃xxxxxxxx.d(☃xxxxxxxxxxx);
                        ☃xxxxxxxxxxx.a(☃xxxxxxxxxx.m("EntityTag"));
                        ☃xxxxxxxx.f(☃xxxxxxxxxxx);
                     }

                     ☃.d(☃xxxxxxxx);
                  }

                  ☃.b--;
                  return true;
               }
            }
         }
      }
   }

   private void a(um var1, Random var2) {
      dc ☃ = ☃.t();
      float ☃x = ☃.nextFloat() * 5.0F;
      float ☃xx = ☃.nextFloat() * 20.0F - 10.0F;
      dc ☃xxx = new dc(☃.b() + ☃x, ☃.c() + ☃xx, ☃.d());
      ☃.a(☃xxx);
      ☃ = ☃.u();
      ☃x = ☃.nextFloat() * 10.0F - 5.0F;
      ☃xxx = new dc(☃.b(), ☃.c() + ☃x, ☃.d());
      ☃.b(☃xxx);
   }
}
