public class yp extends zw {
   private afh a;

   public yp(afh var1) {
      this.a = snowman;
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz snowman = snowman.p(snowman);
      afh snowmanx = snowman.c();
      if (snowmanx == afi.aH && snowman.b(ajp.a) < 1) {
         snowman = cq.b;
      } else if (!snowmanx.a(snowman, snowman)) {
         snowman = snowman.a(snowman);
      }

      if (!snowman.a(snowman, snowman, snowman)) {
         return false;
      } else if (snowman.b == 0) {
         return false;
      } else {
         if (snowman.a(this.a, snowman, false, snowman, null, snowman)) {
            alz snowmanxx = this.a.a(snowman, snowman, snowman, snowman, snowman, snowman, 0, snowman);
            if (snowman.a(snowman, snowmanxx, 3)) {
               snowmanxx = snowman.p(snowman);
               if (snowmanxx.c() == this.a) {
                  yo.a(snowman, snowman, snowman, snowman);
                  snowmanxx.c().a(snowman, snowman, snowmanxx, snowman, snowman);
               }

               snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, this.a.H.b(), (this.a.H.d() + 1.0F) / 2.0F, this.a.H.e() * 0.8F);
               snowman.b--;
               return true;
            }
         }

         return false;
      }
   }
}
