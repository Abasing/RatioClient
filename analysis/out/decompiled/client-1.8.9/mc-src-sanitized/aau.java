public class aau extends yo {
   private final ahh b;
   private final ahh c;

   public aau(afh var1, ahh var2, ahh var3) {
      super(snowman);
      this.b = snowman;
      this.c = snowman;
      this.d(0);
      this.a(true);
   }

   @Override
   public int a(int var1) {
      return snowman;
   }

   @Override
   public String e_(zx var1) {
      return this.b.b(snowman.i());
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman.b == 0) {
         return false;
      } else if (!snowman.a(snowman.a(snowman), snowman, snowman)) {
         return false;
      } else {
         Object snowman = this.b.a(snowman);
         alz snowmanx = snowman.p(snowman);
         if (snowmanx.c() == this.b) {
            amo snowmanxx = this.b.n();
            Comparable snowmanxxx = snowmanx.b(snowmanxx);
            ahh.a snowmanxxxx = snowmanx.b(ahh.a);
            if ((snowman == cq.b && snowmanxxxx == ahh.a.b || snowman == cq.a && snowmanxxxx == ahh.a.a) && snowmanxxx == snowman) {
               alz snowmanxxxxx = this.c.Q().a(snowmanxx, snowmanxxx);
               if (snowman.b(this.c.a(snowman, snowman, snowmanxxxxx)) && snowman.a(snowman, snowmanxxxxx, 3)) {
                  snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, this.c.H.b(), (this.c.H.d() + 1.0F) / 2.0F, this.c.H.e() * 0.8F);
                  snowman.b--;
               }

               return true;
            }
         }

         return this.a(snowman, snowman, snowman.a(snowman), snowman) ? true : super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, cq var3, wn var4, zx var5) {
      amo snowman = this.b.n();
      Object snowmanx = this.b.a(snowman);
      alz snowmanxx = snowman.p(snowman);
      if (snowmanxx.c() == this.b) {
         boolean snowmanxxx = snowmanxx.b(ahh.a) == ahh.a.a;
         if ((snowman == cq.b && !snowmanxxx || snowman == cq.a && snowmanxxx) && snowmanx == snowmanxx.b(snowman)) {
            return true;
         }
      }

      cj var11 = snowman.a(snowman);
      alz snowmanxxx = snowman.p(var11);
      return snowmanxxx.c() == this.b && snowmanx == snowmanxxx.b(snowman) ? true : super.a(snowman, snowman, snowman, snowman, snowman);
   }

   private boolean a(zx var1, adm var2, cj var3, Object var4) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this.b) {
         Comparable snowmanx = snowman.b((amo<Comparable>)this.b.n());
         if (snowmanx == snowman) {
            alz snowmanxx = this.c.Q().a(this.b.n(), snowmanx);
            if (snowman.b(this.c.a(snowman, snowman, snowmanxx)) && snowman.a(snowman, snowmanxx, 3)) {
               snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, this.c.H.b(), (this.c.H.d() + 1.0F) / 2.0F, this.c.H.e() * 0.8F);
               snowman.b--;
            }

            return true;
         }
      }

      return false;
   }
}
