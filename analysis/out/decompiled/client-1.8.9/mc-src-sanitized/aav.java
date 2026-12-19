public class aav extends yo {
   public aav(afh var1) {
      super(snowman);
      this.d(0);
      this.a(true);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman.b == 0) {
         return false;
      } else if (!snowman.a(snowman, snowman, snowman)) {
         return false;
      } else {
         alz snowman = snowman.p(snowman);
         afh snowmanx = snowman.c();
         cj snowmanxx = snowman;
         if ((snowman != cq.b || snowmanx != this.a) && !snowmanx.a(snowman, snowman)) {
            snowmanxx = snowman.a(snowman);
            snowman = snowman.p(snowmanxx);
            snowmanx = snowman.c();
         }

         if (snowmanx == this.a) {
            int snowmanxxx = snowman.b(ajp.a);
            if (snowmanxxx <= 7) {
               alz snowmanxxxx = snowman.a(ajp.a, snowmanxxx + 1);
               aug snowmanxxxxx = this.a.a(snowman, snowmanxx, snowmanxxxx);
               if (snowmanxxxxx != null && snowman.b(snowmanxxxxx) && snowman.a(snowmanxx, snowmanxxxx, 2)) {
                  snowman.a(snowmanxx.n() + 0.5F, snowmanxx.o() + 0.5F, snowmanxx.p() + 0.5F, this.a.H.b(), (this.a.H.d() + 1.0F) / 2.0F, this.a.H.e() * 0.8F);
                  snowman.b--;
                  return true;
               }
            }
         }

         return super.a(snowman, snowman, snowman, snowmanxx, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public int a(int var1) {
      return snowman;
   }
}
