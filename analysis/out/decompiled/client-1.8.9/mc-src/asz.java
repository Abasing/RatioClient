public class asz extends asw {
   @Override
   public void a(adq var1, pk var2) {
      super.a(☃, ☃);
   }

   @Override
   public void a() {
      super.a();
   }

   @Override
   public asv a(pk var1) {
      return this.a(ns.c(☃.aR().a), ns.c(☃.aR().b + 0.5), ns.c(☃.aR().c));
   }

   @Override
   public asv a(pk var1, double var2, double var4, double var6) {
      return this.a(ns.c(☃ - ☃.J / 2.0F), ns.c(☃ + 0.5), ns.c(☃ - ☃.J / 2.0F));
   }

   @Override
   public int a(asv[] var1, pk var2, asv var3, asv var4, float var5) {
      int ☃ = 0;

      for (cq ☃x : cq.values()) {
         asv ☃xx = this.a(☃, ☃.a + ☃x.g(), ☃.b + ☃x.h(), ☃.c + ☃x.i());
         if (☃xx != null && !☃xx.i && ☃xx.a(☃) < ☃) {
            ☃[☃++] = ☃xx;
         }
      }

      return ☃;
   }

   private asv a(pk var1, int var2, int var3, int var4) {
      int ☃ = this.b(☃, ☃, ☃, ☃);
      return ☃ == -1 ? this.a(☃, ☃, ☃) : null;
   }

   private int b(pk var1, int var2, int var3, int var4) {
      cj.a ☃ = new cj.a();

      for (int ☃x = ☃; ☃x < ☃ + this.c; ☃x++) {
         for (int ☃xx = ☃; ☃xx < ☃ + this.d; ☃xx++) {
            for (int ☃xxx = ☃; ☃xxx < ☃ + this.e; ☃xxx++) {
               afh ☃xxxx = this.a.p(☃.c(☃x, ☃xx, ☃xxx)).c();
               if (☃xxxx.t() != arm.h) {
                  return 0;
               }
            }
         }
      }

      return -1;
   }
}
