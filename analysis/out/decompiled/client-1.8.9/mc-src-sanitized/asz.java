public class asz extends asw {
   @Override
   public void a(adq var1, pk var2) {
      super.a(snowman, snowman);
   }

   @Override
   public void a() {
      super.a();
   }

   @Override
   public asv a(pk var1) {
      return this.a(ns.c(snowman.aR().a), ns.c(snowman.aR().b + 0.5), ns.c(snowman.aR().c));
   }

   @Override
   public asv a(pk var1, double var2, double var4, double var6) {
      return this.a(ns.c(snowman - snowman.J / 2.0F), ns.c(snowman + 0.5), ns.c(snowman - snowman.J / 2.0F));
   }

   @Override
   public int a(asv[] var1, pk var2, asv var3, asv var4, float var5) {
      int snowman = 0;

      for (cq snowmanx : cq.values()) {
         asv snowmanxx = this.a(snowman, snowman.a + snowmanx.g(), snowman.b + snowmanx.h(), snowman.c + snowmanx.i());
         if (snowmanxx != null && !snowmanxx.i && snowmanxx.a(snowman) < snowman) {
            snowman[snowman++] = snowmanxx;
         }
      }

      return snowman;
   }

   private asv a(pk var1, int var2, int var3, int var4) {
      int snowman = this.b(snowman, snowman, snowman, snowman);
      return snowman == -1 ? this.a(snowman, snowman, snowman) : null;
   }

   private int b(pk var1, int var2, int var3, int var4) {
      cj.a snowman = new cj.a();

      for (int snowmanx = snowman; snowmanx < snowman + this.c; snowmanx++) {
         for (int snowmanxx = snowman; snowmanxx < snowman + this.d; snowmanxx++) {
            for (int snowmanxxx = snowman; snowmanxxx < snowman + this.e; snowmanxxx++) {
               afh snowmanxxxx = this.a.p(snowman.c(snowmanx, snowmanxx, snowmanxxx)).c();
               if (snowmanxxxx.t() != arm.h) {
                  return 0;
               }
            }
         }
      }

      return -1;
   }
}
