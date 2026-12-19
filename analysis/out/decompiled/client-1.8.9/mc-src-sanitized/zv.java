public class zv extends zw {
   protected zw.a a;

   public zv(zw.a var1) {
      this.a = snowman;
      this.h = 1;
      this.d(snowman.a());
      this.a(yz.i);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.a(snowman.a(snowman), snowman, snowman)) {
         return false;
      } else {
         alz snowman = snowman.p(snowman);
         afh snowmanx = snowman.c();
         if (snowman != cq.a && snowman.p(snowman.a()).c().t() == arm.a) {
            if (snowmanx == afi.c) {
               return this.a(snowman, snowman, snowman, snowman, afi.ak.Q());
            }

            if (snowmanx == afi.d) {
               switch ((agf.a)snowman.b(agf.a)) {
                  case a:
                     return this.a(snowman, snowman, snowman, snowman, afi.ak.Q());
                  case b:
                     return this.a(snowman, snowman, snowman, snowman, afi.d.Q().a(agf.a, agf.a.a));
               }
            }
         }

         return false;
      }
   }

   protected boolean a(zx var1, wn var2, adm var3, cj var4, alz var5) {
      snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, snowman.c().H.c(), (snowman.c().H.d() + 1.0F) / 2.0F, snowman.c().H.e() * 0.8F);
      if (snowman.D) {
         return true;
      } else {
         snowman.a(snowman, snowman);
         snowman.a(1, snowman);
         return true;
      }
   }

   @Override
   public boolean w_() {
      return true;
   }

   public String g() {
      return this.a.toString();
   }
}
