import com.google.common.collect.Lists;
import java.util.List;

public class abw implements abs {
   private final zx a;
   private final List<zx> b;

   public abw(zx var1, List<zx> var2) {
      this.a = ☃;
      this.b = ☃;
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

   @Override
   public boolean a(xp var1, adm var2) {
      List<zx> ☃ = Lists.newArrayList(this.b);

      for (int ☃x = 0; ☃x < ☃.h(); ☃x++) {
         for (int ☃xx = 0; ☃xx < ☃.i(); ☃xx++) {
            zx ☃xxx = ☃.c(☃xx, ☃x);
            if (☃xxx != null) {
               boolean ☃xxxx = false;

               for (zx ☃xxxxx : ☃) {
                  if (☃xxx.b() == ☃xxxxx.b() && (☃xxxxx.i() == 32767 || ☃xxx.i() == ☃xxxxx.i())) {
                     ☃xxxx = true;
                     ☃.remove(☃xxxxx);
                     break;
                  }
               }

               if (!☃xxxx) {
                  return false;
               }
            }
         }
      }

      return ☃.isEmpty();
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
