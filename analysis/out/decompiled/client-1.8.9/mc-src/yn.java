public class yn extends zw {
   public yn() {
      this.a(yz.c);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else if (☃ != cq.b) {
         return false;
      } else {
         alz ☃ = ☃.p(☃);
         afh ☃x = ☃.c();
         boolean ☃xx = ☃x.a(☃, ☃);
         if (!☃xx) {
            ☃ = ☃.a();
         }

         int ☃xxx = ns.c(☃.y * 4.0F / 360.0F + 0.5) & 3;
         cq ☃xxxx = cq.b(☃xxx);
         cj ☃xxxxx = ☃.a(☃xxxx);
         if (☃.a(☃, ☃, ☃) && ☃.a(☃xxxxx, ☃, ☃)) {
            boolean ☃xxxxxx = ☃.p(☃xxxxx).c().a(☃, ☃xxxxx);
            boolean ☃xxxxxxx = ☃xx || ☃.d(☃);
            boolean ☃xxxxxxxx = ☃xxxxxx || ☃.d(☃xxxxx);
            if (☃xxxxxxx && ☃xxxxxxxx && adm.a(☃, ☃.b()) && adm.a(☃, ☃xxxxx.b())) {
               alz ☃xxxxxxxxx = afi.C.Q().a(afg.b, false).a(afg.O, ☃xxxx).a(afg.a, afg.a.b);
               if (☃.a(☃, ☃xxxxxxxxx, 3)) {
                  alz ☃xxxxxxxxxx = ☃xxxxxxxxx.a(afg.a, afg.a.a);
                  ☃.a(☃xxxxx, ☃xxxxxxxxxx, 3);
               }

               ☃.b--;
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
