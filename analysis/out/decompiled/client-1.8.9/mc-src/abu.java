import com.google.common.collect.Lists;
import java.util.List;

public class abu implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      List<zx> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
         zx ☃xx = ☃.a(☃x);
         if (☃xx != null) {
            ☃.add(☃xx);
            if (☃.size() > 1) {
               zx ☃xxx = ☃.get(0);
               if (☃xx.b() != ☃xxx.b() || ☃xxx.b != 1 || ☃xx.b != 1 || !☃xxx.b().m()) {
                  return false;
               }
            }
         }
      }

      return ☃.size() == 2;
   }

   @Override
   public zx a(xp var1) {
      List<zx> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < ☃.o_(); ☃x++) {
         zx ☃xx = ☃.a(☃x);
         if (☃xx != null) {
            ☃.add(☃xx);
            if (☃.size() > 1) {
               zx ☃xxx = ☃.get(0);
               if (☃xx.b() != ☃xxx.b() || ☃xxx.b != 1 || ☃xx.b != 1 || !☃xxx.b().m()) {
                  return null;
               }
            }
         }
      }

      if (☃.size() == 2) {
         zx ☃xx = ☃.get(0);
         zx ☃xxx = ☃.get(1);
         if (☃xx.b() == ☃xxx.b() && ☃xx.b == 1 && ☃xxx.b == 1 && ☃xx.b().m()) {
            zw ☃xxxx = ☃xx.b();
            int ☃xxxxx = ☃xxxx.l() - ☃xx.h();
            int ☃xxxxxx = ☃xxxx.l() - ☃xxx.h();
            int ☃xxxxxxx = ☃xxxxx + ☃xxxxxx + ☃xxxx.l() * 5 / 100;
            int ☃xxxxxxxx = ☃xxxx.l() - ☃xxxxxxx;
            if (☃xxxxxxxx < 0) {
               ☃xxxxxxxx = 0;
            }

            return new zx(☃xx.b(), 1, ☃xxxxxxxx);
         }
      }

      return null;
   }

   @Override
   public int a() {
      return 4;
   }

   @Override
   public zx b() {
      return null;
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
