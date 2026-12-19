public class abk implements abs {
   @Override
   public boolean a(xp var1, adm var2) {
      int ☃ = 0;
      zx ☃x = null;

      for (int ☃xx = 0; ☃xx < ☃.o_(); ☃xx++) {
         zx ☃xxx = ☃.a(☃xx);
         if (☃xxx != null) {
            if (☃xxx.b() == zy.bN) {
               if (☃x != null) {
                  return false;
               }

               ☃x = ☃xxx;
            } else {
               if (☃xxx.b() != zy.bM) {
                  return false;
               }

               ☃++;
            }
         }
      }

      return ☃x != null && ☃ > 0;
   }

   @Override
   public zx a(xp var1) {
      int ☃ = 0;
      zx ☃x = null;

      for (int ☃xx = 0; ☃xx < ☃.o_(); ☃xx++) {
         zx ☃xxx = ☃.a(☃xx);
         if (☃xxx != null) {
            if (☃xxx.b() == zy.bN) {
               if (☃x != null) {
                  return null;
               }

               ☃x = ☃xxx;
            } else {
               if (☃xxx.b() != zy.bM) {
                  return null;
               }

               ☃++;
            }
         }
      }

      if (☃x != null && ☃ >= 1 && abd.h(☃x) < 2) {
         zx ☃xxx = new zx(zy.bN, ☃);
         ☃xxx.d((dn)☃x.o().b());
         ☃xxx.o().a("generation", abd.h(☃x) + 1);
         if (☃x.s()) {
            ☃xxx.c(☃x.q());
         }

         return ☃xxx;
      } else {
         return null;
      }
   }

   @Override
   public int a() {
      return 9;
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
         if (☃xx != null && ☃xx.b() instanceof abd) {
            ☃[☃x] = ☃xx;
            break;
         }
      }

      return ☃;
   }
}
